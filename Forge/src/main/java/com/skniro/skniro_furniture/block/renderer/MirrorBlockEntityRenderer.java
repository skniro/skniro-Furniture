package com.skniro.skniro_furniture.block.renderer;

import com.mojang.blaze3d.pipeline.TextureTarget;
import com.mojang.blaze3d.platform.Lighting;
import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.VertexSorting;
import com.skniro.skniro_furniture.Furniture;
import com.skniro.skniro_furniture.block.entity.MirrorBlockEntity;
import com.skniro.skniro_furniture.block.init.MirrorBlock;
import com.skniro.skniro_furniture.client.compat.IrisCompat;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.block.BlockRenderDispatcher;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderDispatcher;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.level.chunk.ChunkStatus;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix3f;
import org.joml.Matrix4f;
import org.lwjgl.opengl.GL11;

import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Renders a real-time 3D planar reflection into an offscreen FBO before LevelRenderer.renderLevel runs (1.20.1).
 */
public class MirrorBlockEntityRenderer implements BlockEntityRenderer<MirrorBlockEntity> {
    private static final int TEXTURE_WIDTH = 192;
    private static final int TEXTURE_HEIGHT = 448;

    private static final float GLASS_MIN_X = 2.0F / 16.0F;
    private static final float GLASS_MAX_X = 14.0F / 16.0F;
    private static final float GLASS_MIN_Y = 2.0F / 16.0F;
    private static final float GLASS_MAX_Y = 30.0F / 16.0F;

    private static final float REFLECTION_PLANE_OFFSET = 15.55F / 16.0F;
    private static final float SHEEN_OFFSET = 0.002F;

    private static final double MAX_REFLECTION_DISTANCE = 14.0D;
    private static final double ENTITY_SCAN_RANGE = 12.0D;
    private static final int ROOM_SCAN_DEPTH = 8;
    private static final int ROOM_SCAN_HALF_WIDTH = 5;
    private static final int ROOM_SCAN_BELOW = 2;
    private static final int ROOM_SCAN_ABOVE = 4;

    private static final float Z_FAR = 64.0F;
    private static final int MIRROR_TINT_COLOR = 0xFFE6EEF6;
    private static final int SHEEN_COLOR = 0xFFFFFFFF;
    private static final int MAX_CACHED_SLOTS = 12;

    private static final ResourceLocation SHEEN_TEXTURE_ID =
            ResourceLocation.fromNamespaceAndPath(Furniture.MOD_ID, "dynamic/mirror_glass_sheen");
    @Nullable
    private static DynamicTexture sheenTexture;

    private static final Map<Long, MirrorSlot> SLOT_CACHE = new LinkedHashMap<>(16, 0.75F, true);
    private static final Set<Long> RENDERED_THIS_FRAME = new HashSet<>();
    private static final BufferBuilder MIRROR_BUFFER = new BufferBuilder(65536);
    private static long currentFrame = 0L;

    public MirrorBlockEntityRenderer(BlockEntityRendererProvider.Context context) {
    }

    @Override
    public int getViewDistance() {
        return 32;
    }

    public static void renderPendingReflections(Camera camera, float tickDelta) {
        currentFrame++;
        RENDERED_THIS_FRAME.clear();
        Minecraft mc = Minecraft.getInstance();
        ClientLevel world = mc.level;
        if (world == null || camera == null) {
            return;
        }

        Vec3 camPos = camera.getPosition();
        ChunkPos centerChunk = new ChunkPos(camera.getBlockPosition());

        boolean anyRendered = false;
        for (int cx = centerChunk.x - 1; cx <= centerChunk.x + 1; cx++) {
            for (int cz = centerChunk.z - 1; cz <= centerChunk.z + 1; cz++) {
                LevelChunk chunk = (LevelChunk) world.getChunk(cx, cz, ChunkStatus.FULL, false);
                if (chunk == null) {
                    continue;
                }
                for (BlockEntity be : new java.util.ArrayList<>(chunk.getBlockEntities().values())) {
                    if (!(be instanceof MirrorBlockEntity mirror)) {
                        continue;
                    }
                    BlockState state = mirror.getBlockState();
                    if (!state.hasProperty(MirrorBlock.HALF) || state.getValue(MirrorBlock.HALF) != DoubleBlockHalf.LOWER) {
                        continue;
                    }
                    BlockPos pos = mirror.getBlockPos();
                    Direction facing = state.getValue(MirrorBlock.FACING);
                    Vec3 mirrorCenter = getMirrorCenter(pos, facing);
                    double frontDistance = (camPos.x - mirrorCenter.x) * facing.getStepX()
                            + (camPos.z - mirrorCenter.z) * facing.getStepZ();
                    if (frontDistance <= 0.02D || frontDistance > MAX_REFLECTION_DISTANCE) {
                        continue;
                    }
                    if (camPos.distanceToSqr(mirrorCenter) > MAX_REFLECTION_DISTANCE * MAX_REFLECTION_DISTANCE) {
                        continue;
                    }

                    if (!anyRendered) {
                        anyRendered = true;
                    }
                    final boolean[] ok = {false};
                    MirrorSlot slot = acquireSlot(pos);
                    if (slot != null) {
                        IrisCompat.runWithoutIrisOverrides(() -> {
                            renderReflectionToSlot(world, camera, pos, facing, camPos, tickDelta, slot, mc);
                            ok[0] = true;
                        });
                        if (ok[0]) {
                            RENDERED_THIS_FRAME.add(pos.asLong());
                        }
                    }
                }
            }
        }
        if (anyRendered) {
            mc.getMainRenderTarget().bindWrite(true);
        }
    }

    @Override
    public void render(MirrorBlockEntity entity, float tickDelta, PoseStack matrices,
                       MultiBufferSource vertexConsumers, int light, int overlay) {
        if (IrisCompat.isRenderingShadowPass()) {
            return;
        }
        BlockState state = entity.getBlockState();
        if (state.getValue(MirrorBlock.HALF) != DoubleBlockHalf.LOWER) {
            return;
        }
        long key = entity.getBlockPos().asLong();
        if (!RENDERED_THIS_FRAME.contains(key)) {
            return;
        }
        MirrorSlot slot = SLOT_CACHE.get(key);
        if (slot == null || slot.isClosed()) {
            return;
        }
        Direction facing = state.getValue(MirrorBlock.FACING);
        submitMirrorQuad(facing, matrices, vertexConsumers, slot.textureId);
        submitGlassSheenOverlay(facing, matrices, vertexConsumers, light);
    }

    private static void renderReflectionToSlot(ClientLevel world, Camera camera, BlockPos pos, Direction facing,
                                               Vec3 eye, float tickDelta, MirrorSlot slot, Minecraft mc) {
        double fx = facing.getStepX();
        double fz = facing.getStepZ();
        double rx = -fz;
        double rz = fx;

        Vec3 mirrorCenter = getMirrorCenter(pos, facing);
        double frontDist = (eye.x - mirrorCenter.x) * fx + (eye.z - mirrorCenter.z) * fz;
        if (frontDist <= 0.02D) {
            return;
        }

        Vec3 virtualEye = new Vec3(eye.x - 2.0D * frontDist * fx, eye.y, eye.z - 2.0D * frontDist * fz);

        double gMinX = pos.getX() + GLASS_MIN_X;
        double gMaxX = pos.getX() + GLASS_MAX_X;
        double gMinZ = pos.getZ() + GLASS_MIN_X;
        double gMaxZ = pos.getZ() + GLASS_MAX_X;

        double c0r;
        double c1r;
        if (facing.getAxis() == Direction.Axis.Z) {
            c0r = (gMinX - virtualEye.x) * rx + (mirrorCenter.z - virtualEye.z) * rz;
            c1r = (gMaxX - virtualEye.x) * rx + (mirrorCenter.z - virtualEye.z) * rz;
        } else {
            c0r = (mirrorCenter.x - virtualEye.x) * rx + (gMinZ - virtualEye.z) * rz;
            c1r = (mirrorCenter.x - virtualEye.x) * rx + (gMaxZ - virtualEye.z) * rz;
        }
        float left = (float) Math.min(c0r, c1r);
        float right = (float) Math.max(c0r, c1r);
        float bottom = (float) (pos.getY() + GLASS_MIN_Y - virtualEye.y);
        float top = (float) (pos.getY() + GLASS_MAX_Y - virtualEye.y);

        float zNear = (float) Math.max(frontDist, 0.05D);
        float scaleToNear = zNear / (float) frontDist;
        Matrix4f projMatrix = new Matrix4f().frustum(
                left * scaleToNear, right * scaleToNear,
                bottom * scaleToNear, top * scaleToNear,
                zNear, Z_FAR);

        Matrix4f viewRot = new Matrix4f(
                (float) rx, 0.0F, (float) -fx, 0.0F,
                0.0F, 1.0F, 0.0F, 0.0F,
                (float) rz, 0.0F, (float) -fz, 0.0F,
                0.0F, 0.0F, 0.0F, 1.0F);

        slot.fbo.bindWrite(true);
        RenderSystem.clearColor(0.55F, 0.72F, 0.88F, 1.0F);
        RenderSystem.clear(GL11.GL_COLOR_BUFFER_BIT | GL11.GL_DEPTH_BUFFER_BIT, Minecraft.ON_OSX);

        RenderSystem.backupProjectionMatrix();
        RenderSystem.setProjectionMatrix(projMatrix, VertexSorting.DISTANCE_TO_ORIGIN);
        PoseStack mv = RenderSystem.getModelViewStack();
        mv.pushPose();
        mv.setIdentity();
        mv.mulPoseMatrix(viewRot);
        RenderSystem.applyModelViewMatrix();

        Lighting.setupLevel(new Matrix4f(viewRot));
        mc.gameRenderer.lightTexture().turnOnLightLayer();

        EntityRenderDispatcher entityDispatcher = mc.getEntityRenderDispatcher();
        BlockEntityRenderDispatcher blockEntityDispatcher = mc.getBlockEntityRenderDispatcher();
        blockEntityDispatcher.prepare(world, camera, mc.hitResult);
        entityDispatcher.prepare(world, camera, mc.crosshairPickEntity);
        BlockRenderDispatcher blockRenderer = mc.getBlockRenderer();

        MultiBufferSource.BufferSource immediate = MultiBufferSource.immediate(MIRROR_BUFFER);
        PoseStack pose = new PoseStack();
        RandomSource random = RandomSource.create();

        int ifx = facing.getStepX();
        int ifz = facing.getStepZ();
        int irx = -ifz;
        int irz = ifx;
        BlockPos.MutableBlockPos scanPos = new BlockPos.MutableBlockPos();

        try {
            for (int depth = 1; depth <= ROOM_SCAN_DEPTH; depth++) {
                for (int lateral = -ROOM_SCAN_HALF_WIDTH; lateral <= ROOM_SCAN_HALF_WIDTH; lateral++) {
                    for (int dy = -ROOM_SCAN_BELOW; dy <= ROOM_SCAN_ABOVE; dy++) {
                        int bx = pos.getX() + ifx * depth + irx * lateral;
                        int by = pos.getY() + dy;
                        int bz = pos.getZ() + ifz * depth + irz * lateral;
                        if (by < world.getMinBuildHeight() || by >= world.getMaxBuildHeight()) {
                            continue;
                        }
                        scanPos.set(bx, by, bz);
                        BlockState bs = world.getBlockState(scanPos);
                        if (bs.isAir()) {
                            continue;
                        }
                        if (bs.getRenderShape() == RenderShape.MODEL && hasExposedFace(world, scanPos)) {
                            pose.pushPose();
                            pose.translate(bx - virtualEye.x, by - virtualEye.y, bz - virtualEye.z);
                            random.setSeed(bs.getSeed(scanPos));
                            blockRenderer.renderBatched(bs, scanPos, world, pose,
                                    immediate.getBuffer(ItemBlockRenderTypes.getChunkRenderType(bs)), true, random);
                            pose.popPose();
                        }
                        if (bs.hasBlockEntity()) {
                            BlockEntity be = world.getBlockEntity(scanPos);
                            if (be != null && !(be instanceof MirrorBlockEntity)) {
                                pose.pushPose();
                                pose.translate(bx - virtualEye.x, by - virtualEye.y, bz - virtualEye.z);
                                blockEntityDispatcher.render(be, tickDelta, pose, immediate);
                                pose.popPose();
                            }
                        }
                    }
                }
            }

            AABB searchBox = new AABB(
                    pos.getX() - ENTITY_SCAN_RANGE, pos.getY() - 3.0D, pos.getZ() - ENTITY_SCAN_RANGE,
                    pos.getX() + 1.0D + ENTITY_SCAN_RANGE, pos.getY() + 6.0D, pos.getZ() + 1.0D + ENTITY_SCAN_RANGE);
            List<Entity> entities = world.getEntities((Entity) null, searchBox,
                    e -> !e.isInvisible() && !(e instanceof Player p && p.isSpectator()));
            Set<Integer> seenIds = new HashSet<>();

            entityDispatcher.setRenderShadow(false);
            try {
                for (Entity target : entities) {
                    seenIds.add(target.getId());
                    renderReflectedEntity(target, mirrorCenter, fx, fz, virtualEye, tickDelta, pose, immediate, entityDispatcher, world);
                }
                LocalPlayer localPlayer = mc.player;
                if (localPlayer != null && !localPlayer.isInvisible() && !localPlayer.isSpectator()
                        && !seenIds.contains(localPlayer.getId())
                        && localPlayer.position().distanceToSqr(mirrorCenter) <= ENTITY_SCAN_RANGE * ENTITY_SCAN_RANGE) {
                    renderReflectedEntity(localPlayer, mirrorCenter, fx, fz, virtualEye, tickDelta, pose, immediate, entityDispatcher, world);
                }
            } finally {
                entityDispatcher.setRenderShadow(true);
            }

            immediate.endBatch();
        } finally {
            mc.gameRenderer.lightTexture().turnOffLightLayer();
            mv.popPose();
            RenderSystem.applyModelViewMatrix();
            RenderSystem.restoreProjectionMatrix();
        }
    }

    private static void renderReflectedEntity(Entity target, Vec3 mirrorCenter, double fx, double fz,
                                              Vec3 virtualEye, float tickDelta, PoseStack pose,
                                              MultiBufferSource immediate, EntityRenderDispatcher dispatcher,
                                              ClientLevel world) {
        Vec3 interpPos = target.getPosition(tickDelta);
        double frontDist = (interpPos.x - mirrorCenter.x) * fx + (interpPos.z - mirrorCenter.z) * fz;
        if (frontDist < -0.35D || frontDist > ENTITY_SCAN_RANGE) {
            return;
        }
        int light = LevelRenderer.getLightColor(world, BlockPos.containing(interpPos));
        dispatcher.render(target,
                interpPos.x - virtualEye.x, interpPos.y - virtualEye.y, interpPos.z - virtualEye.z,
                target.getViewYRot(tickDelta), tickDelta, pose, immediate, light);
    }

    private static boolean hasExposedFace(Level level, BlockPos pos) {
        BlockPos.MutableBlockPos neighbor = new BlockPos.MutableBlockPos();
        for (Direction dir : Direction.values()) {
            neighbor.setWithOffset(pos, dir);
            if (!level.getBlockState(neighbor).isSolidRender(level, neighbor)) {
                return true;
            }
        }
        return false;
    }

    private static void submitMirrorQuad(Direction facing, PoseStack matrices,
                                         MultiBufferSource vertexConsumers, ResourceLocation textureId) {
        VertexConsumer consumer = vertexConsumers.getBuffer(RenderType.entitySolid(textureId));
        PoseStack.Pose entry = matrices.last();
        int light = LightTexture.FULL_BRIGHT;
        float nx = facing.getStepX();
        float nz = facing.getStepZ();

        float min = GLASS_MIN_X;
        float max = GLASS_MAX_X;
        float bottom = GLASS_MIN_Y;
        float top = GLASS_MAX_Y;
        switch (facing) {
            case NORTH -> {
                float z = REFLECTION_PLANE_OFFSET;
                vertex(consumer, entry, min, bottom, z, 0.0F, 0.0F, light, nx, nz, MIRROR_TINT_COLOR);
                vertex(consumer, entry, min, top, z, 0.0F, 1.0F, light, nx, nz, MIRROR_TINT_COLOR);
                vertex(consumer, entry, max, top, z, 1.0F, 1.0F, light, nx, nz, MIRROR_TINT_COLOR);
                vertex(consumer, entry, max, bottom, z, 1.0F, 0.0F, light, nx, nz, MIRROR_TINT_COLOR);
            }
            case SOUTH -> {
                float z = 1.0F - REFLECTION_PLANE_OFFSET;
                vertex(consumer, entry, min, bottom, z, 1.0F, 0.0F, light, nx, nz, MIRROR_TINT_COLOR);
                vertex(consumer, entry, max, bottom, z, 0.0F, 0.0F, light, nx, nz, MIRROR_TINT_COLOR);
                vertex(consumer, entry, max, top, z, 0.0F, 1.0F, light, nx, nz, MIRROR_TINT_COLOR);
                vertex(consumer, entry, min, top, z, 1.0F, 1.0F, light, nx, nz, MIRROR_TINT_COLOR);
            }
            case EAST -> {
                float x = 1.0F - REFLECTION_PLANE_OFFSET;
                vertex(consumer, entry, x, bottom, min, 0.0F, 0.0F, light, nx, nz, MIRROR_TINT_COLOR);
                vertex(consumer, entry, x, top, min, 0.0F, 1.0F, light, nx, nz, MIRROR_TINT_COLOR);
                vertex(consumer, entry, x, top, max, 1.0F, 1.0F, light, nx, nz, MIRROR_TINT_COLOR);
                vertex(consumer, entry, x, bottom, max, 1.0F, 0.0F, light, nx, nz, MIRROR_TINT_COLOR);
            }
            case WEST -> {
                float x = REFLECTION_PLANE_OFFSET;
                vertex(consumer, entry, x, bottom, min, 1.0F, 0.0F, light, nx, nz, MIRROR_TINT_COLOR);
                vertex(consumer, entry, x, bottom, max, 0.0F, 0.0F, light, nx, nz, MIRROR_TINT_COLOR);
                vertex(consumer, entry, x, top, max, 0.0F, 1.0F, light, nx, nz, MIRROR_TINT_COLOR);
                vertex(consumer, entry, x, top, min, 1.0F, 1.0F, light, nx, nz, MIRROR_TINT_COLOR);
            }
            default -> {
            }
        }
    }

    private static void submitGlassSheenOverlay(Direction facing, PoseStack matrices,
                                                MultiBufferSource vertexConsumers, int light) {
        ensureSheenTextureRegistered();
        VertexConsumer consumer = vertexConsumers.getBuffer(RenderType.entityTranslucent(SHEEN_TEXTURE_ID));
        PoseStack.Pose entry = matrices.last();
        float nx = facing.getStepX();
        float nz = facing.getStepZ();

        float min = GLASS_MIN_X;
        float max = GLASS_MAX_X;
        float bottom = GLASS_MIN_Y;
        float top = GLASS_MAX_Y;
        switch (facing) {
            case NORTH -> {
                float z = REFLECTION_PLANE_OFFSET - SHEEN_OFFSET;
                vertex(consumer, entry, min, bottom, z, 0.0F, 1.0F, light, nx, nz, SHEEN_COLOR);
                vertex(consumer, entry, min, top, z, 0.0F, 0.0F, light, nx, nz, SHEEN_COLOR);
                vertex(consumer, entry, max, top, z, 1.0F, 0.0F, light, nx, nz, SHEEN_COLOR);
                vertex(consumer, entry, max, bottom, z, 1.0F, 1.0F, light, nx, nz, SHEEN_COLOR);
            }
            case SOUTH -> {
                float z = 1.0F - REFLECTION_PLANE_OFFSET + SHEEN_OFFSET;
                vertex(consumer, entry, min, bottom, z, 0.0F, 1.0F, light, nx, nz, SHEEN_COLOR);
                vertex(consumer, entry, max, bottom, z, 1.0F, 1.0F, light, nx, nz, SHEEN_COLOR);
                vertex(consumer, entry, max, top, z, 1.0F, 0.0F, light, nx, nz, SHEEN_COLOR);
                vertex(consumer, entry, min, top, z, 0.0F, 0.0F, light, nx, nz, SHEEN_COLOR);
            }
            case EAST -> {
                float x = 1.0F - REFLECTION_PLANE_OFFSET + SHEEN_OFFSET;
                vertex(consumer, entry, x, bottom, min, 0.0F, 1.0F, light, nx, nz, SHEEN_COLOR);
                vertex(consumer, entry, x, top, min, 0.0F, 0.0F, light, nx, nz, SHEEN_COLOR);
                vertex(consumer, entry, x, top, max, 1.0F, 0.0F, light, nx, nz, SHEEN_COLOR);
                vertex(consumer, entry, x, bottom, max, 1.0F, 1.0F, light, nx, nz, SHEEN_COLOR);
            }
            case WEST -> {
                float x = REFLECTION_PLANE_OFFSET - SHEEN_OFFSET;
                vertex(consumer, entry, x, bottom, min, 0.0F, 1.0F, light, nx, nz, SHEEN_COLOR);
                vertex(consumer, entry, x, bottom, max, 1.0F, 1.0F, light, nx, nz, SHEEN_COLOR);
                vertex(consumer, entry, x, top, max, 1.0F, 0.0F, light, nx, nz, SHEEN_COLOR);
                vertex(consumer, entry, x, top, min, 0.0F, 0.0F, light, nx, nz, SHEEN_COLOR);
            }
            default -> {
            }
        }
    }

    private static Vec3 getMirrorCenter(BlockPos pos, Direction facing) {
        double cx = pos.getX() + 0.5D;
        double cy = pos.getY() + 1.0D;
        double cz = pos.getZ() + 0.5D;
        switch (facing) {
            case NORTH -> cz = pos.getZ() + REFLECTION_PLANE_OFFSET;
            case SOUTH -> cz = pos.getZ() + (1.0D - REFLECTION_PLANE_OFFSET);
            case EAST -> cx = pos.getX() + (1.0D - REFLECTION_PLANE_OFFSET);
            case WEST -> cx = pos.getX() + REFLECTION_PLANE_OFFSET;
            default -> {
            }
        }
        return new Vec3(cx, cy, cz);
    }

    private static void vertex(VertexConsumer consumer, PoseStack.Pose entry, float x, float y, float z,
                               float u, float v, int light, float normalX, float normalZ, int argb) {
        Matrix4f pos = entry.pose();
        Matrix3f norm = entry.normal();
        int a = (argb >>> 24) & 0xFF;
        int r = (argb >>> 16) & 0xFF;
        int g = (argb >>> 8) & 0xFF;
        int b = argb & 0xFF;
        consumer.vertex(pos, x, y, z)
                .color(r, g, b, a)
                .uv(u, v)
                .overlayCoords(OverlayTexture.NO_OVERLAY)
                .uv2(light)
                .normal(norm, normalX, 0.0F, normalZ)
                .endVertex();
    }

    private static int argbToAbgr(int argb) {
        return (argb & 0xFF00FF00) | ((argb & 0xFF) << 16) | ((argb >>> 16) & 0xFF);
    }

    private static void ensureSheenTextureRegistered() {
        if (sheenTexture != null && sheenTexture.getId() != -1) {
            return;
        }
        NativeImage image = new NativeImage(24, 56, false);
        for (int y = 0; y < 56; y++) {
            for (int x = 0; x < 24; x++) {
                boolean border = x == 0 || x == 23 || y == 0 || y == 55;
                int diag1 = x + y;
                boolean glint1 = (diag1 >= 8 && diag1 <= 10) || diag1 == 13;
                int diag2 = (23 - x) + (55 - y);
                boolean glint2 = (diag2 >= 7 && diag2 <= 8);

                int argb;
                if (border) {
                    argb = 0x30101820;
                } else if (glint1 && y < 18) {
                    argb = 0x2EEAF6FF;
                } else if (glint2 && y > 38) {
                    argb = 0x24EAF6FF;
                } else {
                    argb = 0x0CDAEAF6;
                }
                image.setPixelRGBA(x, y, argbToAbgr(argb));
            }
        }
        sheenTexture = new DynamicTexture(image);
        Minecraft.getInstance().getTextureManager().register(SHEEN_TEXTURE_ID, sheenTexture);
    }

    @Nullable
    private static MirrorSlot acquireSlot(BlockPos pos) {
        long key = pos.asLong();
        MirrorSlot existing = SLOT_CACHE.get(key);
        if (existing != null) {
            if (!existing.isClosed()) {
                existing.lastUsedFrame = currentFrame;
                return existing;
            }
            SLOT_CACHE.remove(key);
        }

        if (SLOT_CACHE.size() >= MAX_CACHED_SLOTS) {
            Iterator<Map.Entry<Long, MirrorSlot>> it = SLOT_CACHE.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<Long, MirrorSlot> entry = it.next();
                if (entry.getValue().lastUsedFrame < currentFrame - 1L) {
                    Minecraft.getInstance().getTextureManager().release(entry.getValue().textureId);
                    it.remove();
                    break;
                }
            }
        }
        if (SLOT_CACHE.size() >= MAX_CACHED_SLOTS) {
            return null;
        }

        MirrorSlot created = new MirrorSlot(key);
        created.lastUsedFrame = currentFrame;
        SLOT_CACHE.put(key, created);
        return created;
    }

    private static final class MirrorSlot extends AbstractTexture {
        final ResourceLocation textureId;
        final TextureTarget fbo;
        long lastUsedFrame = -1L;
        private boolean closed = false;

        MirrorSlot(long key) {
            String suffix = Long.toUnsignedString(key, 16);
            this.textureId = ResourceLocation.fromNamespaceAndPath(Furniture.MOD_ID, "dynamic/mirror_" + suffix);
            this.fbo = new TextureTarget(TEXTURE_WIDTH, TEXTURE_HEIGHT, true, Minecraft.ON_OSX);
            this.fbo.setFilterMode(GL11.GL_NEAREST);
            this.id = this.fbo.getColorTextureId();
            Minecraft.getInstance().getTextureManager().register(this.textureId, this);
        }

        boolean isClosed() {
            return this.closed || this.id == -1;
        }

        @Override
        public void load(ResourceManager manager) {
        }

        @Override
        public void close() {
            if (this.closed) {
                return;
            }
            this.closed = true;
            this.id = -1;
            this.fbo.destroyBuffers();
        }
    }
}
