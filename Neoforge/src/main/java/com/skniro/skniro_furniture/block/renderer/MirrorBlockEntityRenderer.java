package com.skniro.skniro_furniture.block.renderer;

import com.mojang.blaze3d.ProjectionType;
import com.mojang.blaze3d.platform.Lighting;
import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.renderpearl.api.GpuFormat;
import com.mojang.renderpearl.api.buffers.GpuBufferSlice;
import com.mojang.renderpearl.api.commands.CommandEncoder;
import com.mojang.renderpearl.api.commands.RenderPass;
import com.mojang.renderpearl.api.device.GpuDevice;
import com.mojang.renderpearl.api.textures.FilterMode;
import com.mojang.renderpearl.api.textures.GpuSampler;
import com.mojang.renderpearl.api.textures.GpuTexture;
import com.mojang.renderpearl.api.textures.GpuTextureView;
import com.skniro.skniro_furniture.Furniture;
import com.skniro.skniro_furniture.block.entity.MirrorBlockEntity;
import com.skniro.skniro_furniture.block.init.MirrorBlock;
import com.skniro.skniro_furniture.block.renderer.state.MirrorBlockEntityRendererState;
import com.skniro.skniro_furniture.client.compat.IrisCompat;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.ProjectionMatrixBuffer;
import net.minecraft.client.renderer.RenderPassLayouts;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.SubmitNodeStorage;
import net.minecraft.client.renderer.block.BlockAndTintGetter;
import net.minecraft.client.renderer.block.MovingBlockRenderState;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderDispatcher;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.feature.FeatureRenderDispatcher;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.state.level.LevelRenderState;
import net.minecraft.client.renderer.texture.*;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.util.LightCoordsUtil;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.ColorResolver;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix4f;
import org.joml.Matrix4fStack;
import org.joml.Quaternionf;
import org.joml.Vector4f;

import java.io.IOException;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.Set;

/**
 * Renders a real-time 3D planar reflection of the room, block entities, and nearby entities
 * into an offscreen render target using an off-axis virtual camera frustum aligned to the
 * mirror glass opening.
 */
public class MirrorBlockEntityRenderer implements BlockEntityRenderer<MirrorBlockEntity, MirrorBlockEntityRendererState> {
    /** Offscreen resolution matching the 12:28 glass aspect ratio (16 texels per block pixel). */
    private static final int TEXTURE_WIDTH = 192;
    private static final int TEXTURE_HEIGHT = 448;

    private static final float GLASS_MIN_X = 2.0F / 16.0F;
    private static final float GLASS_MAX_X = 14.0F / 16.0F;
    private static final float GLASS_MIN_Y = 2.0F / 16.0F;
    private static final float GLASS_MAX_Y = 30.0F / 16.0F;

    /** Placed just in front of the model's glass pane (15.6/16) and behind the frame front (14.9/16). */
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

    private static final Identifier SHEEN_TEXTURE_ID =
            Identifier.fromNamespaceAndPath(Furniture.MOD_ID, "dynamic/mirror_glass_sheen");
    @Nullable
    private static TextureResources sheenTexture;

    private static final Map<Long, MirrorSlot> SLOT_CACHE = new LinkedHashMap<>(16, 0.75F, true);
    private static final SubmitNodeStorage MIRROR_SUBMIT_STORAGE = new SubmitNodeStorage();
    private static long currentFrame = 0L;

    private final EntityRenderDispatcher entityRenderDispatcher;
    private final BlockEntityRenderDispatcher blockEntityRenderDispatcher;

    public MirrorBlockEntityRenderer(BlockEntityRendererProvider.Context context) {
        this.entityRenderDispatcher = context.entityRenderer();
        this.blockEntityRenderDispatcher = context.blockEntityRenderDispatcher();
    }

    @Override
    public MirrorBlockEntityRendererState createRenderState() {
        return new MirrorBlockEntityRendererState();
    }

    @Override
    public int getViewDistance() {
        return 32;
    }

    @Override
    public AABB getRenderBoundingBox(MirrorBlockEntity blockEntity) {
        BlockPos pos = blockEntity.getBlockPos();
        return new AABB(pos.getX(), pos.getY(), pos.getZ(), pos.getX() + 1.0D, pos.getY() + 2.0D, pos.getZ() + 1.0D);
    }

    @Override
    public void extractRenderState(MirrorBlockEntity entity, MirrorBlockEntityRendererState state, float tickProgress,
                                   Vec3 cameraPos, @Nullable ModelFeatureRenderer.CrumblingOverlay crumblingOverlay) {
        BlockEntityRenderer.super.extractRenderState(entity, state, tickProgress, cameraPos, crumblingOverlay);
        state.facing = entity.getBlockState().getValue(MirrorBlock.FACING);
        state.cameraPos = cameraPos;
        state.tickProgress = tickProgress;
        state.shouldRenderReflection = false;
        state.renderedTextureId = null;
        state.reflectedEntities.clear();
        state.reflectedBlocks.clear();
        state.reflectedBlockEntities.clear();

        if (entity.getBlockState().getValue(MirrorBlock.HALF) != DoubleBlockHalf.LOWER) {
            return;
        }
        Level level = entity.getLevel();
        if (level == null) {
            return;
        }

        BlockPos pos = entity.getBlockPos();
        Direction facing = state.facing;
        Vec3 mirrorCenter = getMirrorCenter(pos, facing);
        double normalX = facing.getStepX();
        double normalZ = facing.getStepZ();
        double frontDistance = (cameraPos.x - mirrorCenter.x) * normalX + (cameraPos.z - mirrorCenter.z) * normalZ;
        if (frontDistance <= 0.02D || frontDistance > MAX_REFLECTION_DISTANCE) {
            return;
        }
        if (cameraPos.distanceToSqr(mirrorCenter) > MAX_REFLECTION_DISTANCE * MAX_REFLECTION_DISTANCE) {
            return;
        }

        state.shouldRenderReflection = true;
        extractReflectedBlocks(level, pos, facing, state);
        extractReflectedEntities(level, pos, facing, mirrorCenter, tickProgress, state);
    }

    private void extractReflectedBlocks(Level level, BlockPos mirrorPos, Direction facing,
                                        MirrorBlockEntityRendererState state) {
        int fx = facing.getStepX();
        int fz = facing.getStepZ();
        int rx = -fz;
        int rz = fx;
        BlockPos.MutableBlockPos scanPos = new BlockPos.MutableBlockPos();

        for (int depth = 1; depth <= ROOM_SCAN_DEPTH; depth++) {
            for (int lateral = -ROOM_SCAN_HALF_WIDTH; lateral <= ROOM_SCAN_HALF_WIDTH; lateral++) {
                for (int dy = -ROOM_SCAN_BELOW; dy <= ROOM_SCAN_ABOVE; dy++) {
                    int bx = mirrorPos.getX() + fx * depth + rx * lateral;
                    int by = mirrorPos.getY() + dy;
                    int bz = mirrorPos.getZ() + fz * depth + rz * lateral;
                    if (by < level.getMinY() || by > level.getMaxY()) {
                        continue;
                    }
                    scanPos.set(bx, by, bz);
                    BlockState blockState = level.getBlockState(scanPos);
                    if (blockState.isAir()) {
                        continue;
                    }

                    if (blockState.getRenderShape() == RenderShape.MODEL && hasExposedFace(level, scanPos)) {
                        BlockPos immutablePos = scanPos.immutable();
                        LevelBackedMovingBlockRenderState movingState = new LevelBackedMovingBlockRenderState(level);
                        movingState.blockPos = immutablePos;
                        movingState.randomSeedPos = immutablePos;
                        movingState.blockState = blockState;
                        movingState.biome = level.getBiome(immutablePos);
                        if (level instanceof ClientLevel clientLevel) {
                            movingState.cardinalLighting = clientLevel.cardinalLighting();
                        }
                        movingState.lightEngine = level.getLightEngine();
                        state.reflectedBlocks.add(movingState);
                    }

                    if (blockState.hasBlockEntity()) {
                        BlockEntity be = level.getBlockEntity(scanPos);
                        if (be != null && !(be instanceof MirrorBlockEntity)) {
                            BlockEntityRenderer<?, ?> renderer = this.blockEntityRenderDispatcher.getRenderer(be);
                            if (renderer != null) {
                                BlockEntityRenderState beState = this.blockEntityRenderDispatcher.tryExtractRenderState(
                                        be, state.tickProgress, null, renderer.shouldRenderOffScreen());
                                if (beState != null) {
                                    state.reflectedBlockEntities.add(
                                            new MirrorBlockEntityRendererState.ReflectedBlockEntity(be.getBlockPos(), beState));
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    private static boolean hasExposedFace(Level level, BlockPos pos) {
        BlockPos.MutableBlockPos neighbor = new BlockPos.MutableBlockPos();
        for (Direction dir : Direction.values()) {
            neighbor.setWithOffset(pos, dir);
            if (!level.getBlockState(neighbor).isSolidRender()) {
                return true;
            }
        }
        return false;
    }

    private void extractReflectedEntities(Level level, BlockPos pos, Direction facing, Vec3 mirrorCenter,
                                          float tickProgress, MirrorBlockEntityRendererState state) {
        double fx = facing.getStepX();
        double fz = facing.getStepZ();
        AABB searchBox = new AABB(
                pos.getX() - ENTITY_SCAN_RANGE, pos.getY() - 3.0D, pos.getZ() - ENTITY_SCAN_RANGE,
                pos.getX() + 1.0D + ENTITY_SCAN_RANGE, pos.getY() + 6.0D, pos.getZ() + 1.0D + ENTITY_SCAN_RANGE);

        List<Entity> entities = level.getEntities((Entity) null, searchBox,
                e -> !e.isInvisible() && !(e instanceof Player p && p.isSpectator()));
        Set<Integer> seenIds = new HashSet<>();

        for (Entity target : entities) {
            seenIds.add(target.getId());
            addReflectedEntity(target, mirrorCenter, fx, fz, tickProgress, state);
        }

        LocalPlayer localPlayer = Minecraft.getInstance().player;
        if (localPlayer != null && !localPlayer.isInvisible() && !localPlayer.isSpectator()
                && !seenIds.contains(localPlayer.getId())
                && localPlayer.position().distanceToSqr(mirrorCenter) <= ENTITY_SCAN_RANGE * ENTITY_SCAN_RANGE) {
            addReflectedEntity(localPlayer, mirrorCenter, fx, fz, tickProgress, state);
        }
    }

    private void addReflectedEntity(Entity target, Vec3 mirrorCenter, double fx, double fz,
                                    float tickProgress, MirrorBlockEntityRendererState state) {
        Vec3 interpPos = target.getPosition(tickProgress);
        double frontDist = (interpPos.x - mirrorCenter.x) * fx + (interpPos.z - mirrorCenter.z) * fz;
        if (frontDist < -0.35D || frontDist > ENTITY_SCAN_RANGE) {
            return;
        }
        EntityRenderState extracted = this.entityRenderDispatcher.extractEntity(target, tickProgress);
        extracted.shadowRadius = 0.0F;
        extracted.shadowPieces.clear();
        extracted.outlineColor = EntityRenderState.NO_OUTLINE;
        if (extracted instanceof LivingEntityRenderState living) {
            living.nameTag = null;
            living.scoreText = null;
            living.displayFireAnimation = false;
        }
        state.reflectedEntities.add(new MirrorBlockEntityRendererState.ReflectedEntity(interpPos, extracted));
    }

    /**
     * Renders offscreen mirror reflections before {@code LevelRenderer.render} starts so that shader
     * mods (e.g. Iris) have not entered level/shadow rendering or bound G-buffer overrides yet.
     */
    public static void renderPendingReflections(@Nullable LevelRenderState levelRenderState,
                                                @Nullable GpuBufferSlice worldFog) {
        currentFrame++;
        if (levelRenderState == null || levelRenderState.blockEntityRenderStates.isEmpty()) {
            return;
        }

        boolean hasMirror = false;
        for (BlockEntityRenderState beState : levelRenderState.blockEntityRenderStates) {
            if (beState instanceof MirrorBlockEntityRendererState mirrorState && mirrorState.shouldRenderReflection) {
                hasMirror = true;
                break;
            }
        }
        if (!hasMirror) {
            return;
        }

        Minecraft mc = Minecraft.getInstance();
        EntityRenderDispatcher entityDispatcher = mc.getEntityRenderDispatcher();
        BlockEntityRenderDispatcher blockEntityDispatcher = mc.getBlockEntityRenderDispatcher();

        IrisCompat.runWithoutIrisOverrides(() -> {
            mc.gameRenderer.lighting().setupFor(Lighting.Entry.LEVEL);
            if (worldFog != null) {
                RenderSystem.setShaderFog(worldFog);
            }
            for (BlockEntityRenderState beState : levelRenderState.blockEntityRenderStates) {
                if (beState instanceof MirrorBlockEntityRendererState mirrorState && mirrorState.shouldRenderReflection) {
                    MirrorSlot slot = acquireSlot(mirrorState.blockPos);
                    if (slot != null) {
                        renderReflectionToSlot(mirrorState, levelRenderState.cameraRenderState, slot,
                                entityDispatcher, blockEntityDispatcher);
                        mirrorState.renderedTextureId = slot.textureId;
                    }
                }
            }
        });
    }

    @Override
    public void submit(MirrorBlockEntityRendererState state, PoseStack poseStack, SubmitNodeCollector collector,
                       CameraRenderState cameraState) {
        if (IrisCompat.isRenderingShadowPass() || !state.shouldRenderReflection) {
            return;
        }

        Identifier textureId = state.renderedTextureId;
        if (textureId == null) {
            if (IrisCompat.isShaderPackInUse() || RenderSystem.isRenderingLevel) {
                return;
            }
            MirrorSlot slot = acquireSlot(state.blockPos);
            if (slot == null) {
                return;
            }
            renderReflectionToSlot(state, cameraState, slot,
                    this.entityRenderDispatcher, this.blockEntityRenderDispatcher);
            textureId = slot.textureId;
        }

        submitMirrorQuad(state, poseStack, collector, textureId);
        submitGlassSheenOverlay(state, poseStack, collector);
    }

    private static void renderReflectionToSlot(MirrorBlockEntityRendererState state, CameraRenderState cameraState,
                                               MirrorSlot slot, EntityRenderDispatcher entityDispatcher,
                                               BlockEntityRenderDispatcher blockEntityDispatcher) {
        Direction facing = state.facing;
        BlockPos pos = state.blockPos;
        double fx = facing.getStepX();
        double fz = facing.getStepZ();
        double rx = -fz;
        double rz = fx;

        Vec3 mirrorCenter = getMirrorCenter(pos, facing);
        Vec3 eye = state.cameraPos;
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
        float scaleToFar = Z_FAR / (float) frontDist;
        boolean zZeroToOne = RenderSystem.getDevice().getDeviceInfo().isZZeroToOne();
        Matrix4f projMatrix = new Matrix4f().setFrustum(
                left * scaleToFar, right * scaleToFar,
                bottom * scaleToFar, top * scaleToFar,
                Z_FAR, zNear, zZeroToOne);

        // Camera view rotation matrix: camera looks along +forward (= normal), +up = (0,1,0), +right = (-nz,0,nx)
        Matrix4f viewRot = new Matrix4f(
                (float) rx, 0.0F, (float) -fx, 0.0F,
                0.0F, 1.0F, 0.0F, 0.0F,
                (float) rz, 0.0F, (float) -fz, 0.0F,
                0.0F, 0.0F, 0.0F, 1.0F);

        CameraRenderState mirrorCam = new CameraRenderState();
        mirrorCam.initialized = true;
        mirrorCam.isFirstPerson = false;
        mirrorCam.pos = virtualEye;
        mirrorCam.blockPos = BlockPos.containing(virtualEye);
        mirrorCam.orientation = new Quaternionf().lookAlong((float) fx, 0.0F, (float) fz, 0.0F, 1.0F, 0.0F);
        mirrorCam.viewRotationMatrix = viewRot;
        mirrorCam.projectionMatrix = projMatrix;
        mirrorCam.fogData = cameraState.fogData;
        mirrorCam.fogType = cameraState.fogType;

        Vector4f clearColor = new Vector4f(0.55F, 0.72F, 0.88F, 1.0F);
        if (cameraState.fogData != null && cameraState.fogData.color != null) {
            clearColor.set(cameraState.fogData.color.x, cameraState.fogData.color.y, cameraState.fogData.color.z, 1.0F);
        }

        CommandEncoder encoder = RenderSystem.getDevice().createCommandEncoder();
        encoder.clearColorAndDepthTextures(slot.colorTexture, clearColor, slot.depthTexture, 0.0D);

        SubmitNodeStorage storage = MIRROR_SUBMIT_STORAGE;
        storage.drainPhases(phase -> {});
        PoseStack mirrorPose = new PoseStack();

        GpuBufferSlice projSlice = slot.projectionBuffer.getBuffer(projMatrix);
        RenderSystem.backupProjectionMatrix();
        Matrix4fStack mv = RenderSystem.getModelViewStack();
        mv.pushMatrix();
        try {
            for (MovingBlockRenderState block : state.reflectedBlocks) {
                mirrorPose.pushPose();
                mirrorPose.translate(
                        block.blockPos.getX() - virtualEye.x,
                        block.blockPos.getY() - virtualEye.y,
                        block.blockPos.getZ() - virtualEye.z);
                storage.submitMovingBlock(mirrorPose, block, 0);
                mirrorPose.popPose();
            }

            for (MirrorBlockEntityRendererState.ReflectedBlockEntity be : state.reflectedBlockEntities) {
                mirrorPose.pushPose();
                mirrorPose.translate(
                        be.pos().getX() - virtualEye.x,
                        be.pos().getY() - virtualEye.y,
                        be.pos().getZ() - virtualEye.z);
                blockEntityDispatcher.submit(be.renderState(), mirrorPose, storage, mirrorCam);
                mirrorPose.popPose();
            }

            for (MirrorBlockEntityRendererState.ReflectedEntity ent : state.reflectedEntities) {
                Vec3 ep = ent.position();
                entityDispatcher.submit(
                        ent.renderState(), mirrorCam,
                        ep.x - virtualEye.x, ep.y - virtualEye.y, ep.z - virtualEye.z,
                        mirrorPose, storage);
            }

            RenderSystem.setProjectionMatrix(projSlice, ProjectionType.PERSPECTIVE);
            mv.identity();
            mv.mul(viewRot);

            FeatureRenderDispatcher dispatcher = Minecraft.getInstance().gameRenderer.featureRenderDispatcher();
            try (FeatureRenderDispatcher.PreparedFrame prepared = dispatcher.prepareFrame(storage);
                 RenderPass renderPass = encoder.createRenderPass(
                         () -> "Mirror reflection",
                         RenderPassLayouts.COLOR_DEPTH,
                         slot.colorTextureView,
                         slot.depthTextureView)) {
                RenderSystem.bindDefaultUniforms(renderPass);
                FeatureRenderDispatcher.renderAllFeatures(renderPass, prepared);
            }
        } finally {
            storage.drainPhases(phase -> {});
            mv.popMatrix();
            RenderSystem.restoreProjectionMatrix();
        }
    }

    private static void submitMirrorQuad(MirrorBlockEntityRendererState state, PoseStack poseStack,
                                         SubmitNodeCollector collector, Identifier textureId) {
        RenderType renderType = RenderTypes.entitySolid(textureId);
        int light = LightCoordsUtil.FULL_BRIGHT;
        float nx = state.facing.getStepX();
        float nz = state.facing.getStepZ();

        collector.submitCustomGeometry(poseStack, renderType, (pose, consumer) -> {
            float min = GLASS_MIN_X;
            float max = GLASS_MAX_X;
            float bottom = GLASS_MIN_Y;
            float top = GLASS_MAX_Y;
            switch (state.facing) {
                case NORTH -> {
                    float z = REFLECTION_PLANE_OFFSET;
                    vertex(consumer, pose, min, bottom, z, 0.0F, 0.0F, light, nx, nz, MIRROR_TINT_COLOR);
                    vertex(consumer, pose, min, top, z, 0.0F, 1.0F, light, nx, nz, MIRROR_TINT_COLOR);
                    vertex(consumer, pose, max, top, z, 1.0F, 1.0F, light, nx, nz, MIRROR_TINT_COLOR);
                    vertex(consumer, pose, max, bottom, z, 1.0F, 0.0F, light, nx, nz, MIRROR_TINT_COLOR);
                }
                case SOUTH -> {
                    float z = 1.0F - REFLECTION_PLANE_OFFSET;
                    vertex(consumer, pose, min, bottom, z, 1.0F, 0.0F, light, nx, nz, MIRROR_TINT_COLOR);
                    vertex(consumer, pose, max, bottom, z, 0.0F, 0.0F, light, nx, nz, MIRROR_TINT_COLOR);
                    vertex(consumer, pose, max, top, z, 0.0F, 1.0F, light, nx, nz, MIRROR_TINT_COLOR);
                    vertex(consumer, pose, min, top, z, 1.0F, 1.0F, light, nx, nz, MIRROR_TINT_COLOR);
                }
                case EAST -> {
                    float x = 1.0F - REFLECTION_PLANE_OFFSET;
                    vertex(consumer, pose, x, bottom, min, 0.0F, 0.0F, light, nx, nz, MIRROR_TINT_COLOR);
                    vertex(consumer, pose, x, top, min, 0.0F, 1.0F, light, nx, nz, MIRROR_TINT_COLOR);
                    vertex(consumer, pose, x, top, max, 1.0F, 1.0F, light, nx, nz, MIRROR_TINT_COLOR);
                    vertex(consumer, pose, x, bottom, max, 1.0F, 0.0F, light, nx, nz, MIRROR_TINT_COLOR);
                }
                case WEST -> {
                    float x = REFLECTION_PLANE_OFFSET;
                    vertex(consumer, pose, x, bottom, min, 1.0F, 0.0F, light, nx, nz, MIRROR_TINT_COLOR);
                    vertex(consumer, pose, x, bottom, max, 0.0F, 0.0F, light, nx, nz, MIRROR_TINT_COLOR);
                    vertex(consumer, pose, x, top, max, 0.0F, 1.0F, light, nx, nz, MIRROR_TINT_COLOR);
                    vertex(consumer, pose, x, top, min, 1.0F, 1.0F, light, nx, nz, MIRROR_TINT_COLOR);
                }
                default -> {
                }
            }
        });
    }

    private static void submitGlassSheenOverlay(MirrorBlockEntityRendererState state, PoseStack poseStack,
                                                SubmitNodeCollector collector) {
        ensureSheenTextureRegistered();
        RenderType renderType = RenderTypes.entityTranslucent(SHEEN_TEXTURE_ID);
        int light = state.lightCoords;
        float nx = state.facing.getStepX();
        float nz = state.facing.getStepZ();

        collector.submitCustomGeometry(poseStack, renderType, (pose, consumer) -> {
            float min = GLASS_MIN_X;
            float max = GLASS_MAX_X;
            float bottom = GLASS_MIN_Y;
            float top = GLASS_MAX_Y;
            switch (state.facing) {
                case NORTH -> {
                    float z = REFLECTION_PLANE_OFFSET - SHEEN_OFFSET;
                    vertex(consumer, pose, min, bottom, z, 0.0F, 1.0F, light, nx, nz, SHEEN_COLOR);
                    vertex(consumer, pose, min, top, z, 0.0F, 0.0F, light, nx, nz, SHEEN_COLOR);
                    vertex(consumer, pose, max, top, z, 1.0F, 0.0F, light, nx, nz, SHEEN_COLOR);
                    vertex(consumer, pose, max, bottom, z, 1.0F, 1.0F, light, nx, nz, SHEEN_COLOR);
                }
                case SOUTH -> {
                    float z = 1.0F - REFLECTION_PLANE_OFFSET + SHEEN_OFFSET;
                    vertex(consumer, pose, min, bottom, z, 0.0F, 1.0F, light, nx, nz, SHEEN_COLOR);
                    vertex(consumer, pose, max, bottom, z, 1.0F, 1.0F, light, nx, nz, SHEEN_COLOR);
                    vertex(consumer, pose, max, top, z, 1.0F, 0.0F, light, nx, nz, SHEEN_COLOR);
                    vertex(consumer, pose, min, top, z, 0.0F, 0.0F, light, nx, nz, SHEEN_COLOR);
                }
                case EAST -> {
                    float x = 1.0F - REFLECTION_PLANE_OFFSET + SHEEN_OFFSET;
                    vertex(consumer, pose, x, bottom, min, 0.0F, 1.0F, light, nx, nz, SHEEN_COLOR);
                    vertex(consumer, pose, x, top, min, 0.0F, 0.0F, light, nx, nz, SHEEN_COLOR);
                    vertex(consumer, pose, x, top, max, 1.0F, 0.0F, light, nx, nz, SHEEN_COLOR);
                    vertex(consumer, pose, x, bottom, max, 1.0F, 1.0F, light, nx, nz, SHEEN_COLOR);
                }
                case WEST -> {
                    float x = REFLECTION_PLANE_OFFSET - SHEEN_OFFSET;
                    vertex(consumer, pose, x, bottom, min, 0.0F, 1.0F, light, nx, nz, SHEEN_COLOR);
                    vertex(consumer, pose, x, bottom, max, 1.0F, 1.0F, light, nx, nz, SHEEN_COLOR);
                    vertex(consumer, pose, x, top, max, 1.0F, 0.0F, light, nx, nz, SHEEN_COLOR);
                    vertex(consumer, pose, x, top, min, 0.0F, 0.0F, light, nx, nz, SHEEN_COLOR);
                }
                default -> {
                }
            }
        });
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

    private static void vertex(VertexConsumer consumer, PoseStack.Pose pose, float x, float y, float z,
                               float u, float v, int light, float normalX, float normalZ, int color) {
        consumer.addVertex(pose, x, y, z)
                .setColor(color)
                .setUv(u, v)
                .setOverlay(OverlayTexture.NO_OVERLAY)
                .setLight(light)
                .setNormal(pose, normalX, 0.0F, normalZ);
    }

    private static boolean sheenRegistered = false;

    private static void ensureSheenTextureRegistered() {
        if (sheenRegistered) {
            return;
        }
        sheenRegistered = true;
        Minecraft.getInstance().getTextureManager()
                .registerProvider(SHEEN_TEXTURE_ID, new SheenTextureProvider());
    }

    private record SheenTextureProvider()
            implements TextureProvider<TextureProvider.IntermediaryResources, TextureResources> {
        private static final TextureProvider.IntermediaryResources EMPTY = () -> {};

        @Override
        public TextureProvider.IntermediaryResources prepareState(ResourceManager resourceManager, Identifier id) {
            return EMPTY;
        }

        @Override
        public TextureProvider.IntermediaryResources missingState() {
            return EMPTY;
        }

        @Override
        public TextureResources createTexture(TextureProvider.IntermediaryResources state, Identifier id) {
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
                    image.setPixel(x, y, argb);
                }
            }
            GpuSampler sampler = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST);
            try {
                return TextureResources.from2dImage(() -> "Mirror glass sheen", image, sampler);
            } finally {
                image.close();
            }
        }

        @Override
        public void dumpContents(Identifier id, Path outputDirectory, TextureResources texture) {
            texture.dumpContents(id, outputDirectory);
        }

        @Override
        public void releaseTexture(TextureResources texture) {
            texture.close();
        }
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

    private static final class LevelBackedMovingBlockRenderState extends MovingBlockRenderState {
        private final Level level;

        private LevelBackedMovingBlockRenderState(Level level) {
            this.level = level;
        }

        @Override
        public BlockState getBlockState(BlockPos pos) {
            return this.level.getBlockState(pos);
        }

        @Override
        public FluidState getFluidState(BlockPos pos) {
            return this.level.getFluidState(pos);
        }

        @Override
        public BlockEntity getBlockEntity(BlockPos pos) {
            return this.level.getBlockEntity(pos);
        }

        @Override
        public int getBlockTint(BlockPos pos, ColorResolver resolver) {
            if (this.level instanceof BlockAndTintGetter tintGetter) {
                return tintGetter.getBlockTint(pos, resolver);
            }
            return super.getBlockTint(pos, resolver);
        }

        @Override
        public int getHeight() {
            return this.level.getHeight();
        }

        @Override
        public int getMinY() {
            return this.level.getMinY();
        }
    }

    private static final class MirrorSlot implements TextureProvider, AutoCloseable, TextureHandle {
        final Identifier textureId;
        final GpuTexture colorTexture;
        final GpuTextureView colorTextureView;
        final GpuTexture depthTexture;
        final GpuTextureView depthTextureView;
        final ProjectionMatrixBuffer projectionBuffer;
        private static final TextureProvider.IntermediaryResources EMPTY = () -> {};
        long lastUsedFrame = -1L;
        private boolean closed = false;

        MirrorSlot(long key) {
            String suffix = Long.toUnsignedString(key, 16);
            this.textureId = Identifier.fromNamespaceAndPath(Furniture.MOD_ID, "dynamic/mirror_" + suffix);
            GpuDevice device = RenderSystem.getDevice();
            int colorUsage = GpuTexture.USAGE_COPY_DST | GpuTexture.USAGE_TEXTURE_BINDING | GpuTexture.USAGE_RENDER_ATTACHMENT;
            int depthUsage = GpuTexture.USAGE_COPY_DST | GpuTexture.USAGE_RENDER_ATTACHMENT;

            this.colorTexture = device.createTexture(
                    () -> "Mirror color " + suffix, colorUsage, GpuFormat.RGBA8_UNORM,
                    TEXTURE_WIDTH, TEXTURE_HEIGHT, 1, 1);
            this.colorTextureView = device.createTextureView(this.colorTexture);
            this.depthTexture = device.createTexture(
                    () -> "Mirror depth " + suffix, depthUsage, GpuFormat.D32_FLOAT,
                    TEXTURE_WIDTH, TEXTURE_HEIGHT, 1, 1);
            this.depthTextureView = device.createTextureView(this.depthTexture);

/*            this.texture = this.colorTexture;
            this.textureView = this.colorTextureView;*/
            this.projectionBuffer = new ProjectionMatrixBuffer("Mirror projection " + suffix);

            TextureManager textureManager = Minecraft.getInstance().getTextureManager();
            textureManager.registerProvider(this.textureId, this);
        }

        boolean isClosed() {
            return this.closed || this.colorTexture.isClosed();
        }

        @Override
        public void close() {
            if (this.closed) {
                return;
            }
            this.closed = true;
            this.colorTextureView.close();
            this.colorTexture.close();
            this.depthTextureView.close();
            this.depthTexture.close();
            this.projectionBuffer.close();
        }

        @Override
        public TextureProvider.IntermediaryResources prepareState(ResourceManager resourceManager, Identifier id) {
            return EMPTY;
        }

        @Override
        public TextureProvider.IntermediaryResources missingState() {
            return EMPTY;
        }

        @Override
        public MirrorSlot createTexture(TextureProvider.IntermediaryResources state, Identifier id) {
            return this;
        }

        @Override
        public void dumpContents(Identifier identifier, Path path, TextureHandle textureHandle) {

        }

        @Override
        public void releaseTexture(TextureHandle textureHandle) {
            this.close();
        }

        @Override
        public GpuTextureView textureView() {
            return this.colorTextureView;
        }

        @Override
        public GpuSampler sampler() {
            return RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST);
        }
    }
}
