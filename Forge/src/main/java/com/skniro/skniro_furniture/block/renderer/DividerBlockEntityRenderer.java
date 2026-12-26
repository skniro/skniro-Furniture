package com.skniro.skniro_furniture.block.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import com.skniro.skniro_furniture.block.entity.DividerBlockEntity;
import com.skniro.skniro_furniture.block.init.DividerBlock;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.entity.BannerPatternLayers;
import net.minecraft.world.level.block.state.BlockState;

public class DividerBlockEntityRenderer implements BlockEntityRenderer<DividerBlockEntity> {
    private static final float U_MIN = 1.0F / 64.0F;
    private static final float U_MAX = 21.0F / 64.0F;
    private static final float V_MIN = 11.0F / 64.0F;
    private static final float V_MAX = 31.0F / 64.0F;
    private static final float PX = 1.0F / 16.0F;
    private static final float FACE_OFFSET = 0.006F;
    private static final float LAYER_STEP = 0.001F;
    private static final float CLOTH_MIN_X = 0.0F;
    private static final float CLOTH_MAX_X = 1.0F;
    private static final float CLOTH_MIN_Y = 0.0F;
    private static final float CLOTH_MAX_Y = 15.0F * PX;
    private static final float CLOTH_Z = 15.5F * PX;
    private static final int MAX_RENDERED_LAYERS = 16;

    public DividerBlockEntityRenderer(BlockEntityRendererProvider.Context context) {
    }

    @Override
    public void render(DividerBlockEntity entity, float tickDelta, PoseStack poseStack,
                       MultiBufferSource bufferSource, int light, int overlay) {
        if (!entity.isDecorated()) {
            return;
        }
        BlockState blockState = entity.getBlockState();
        Direction facing = blockState.getValue(DividerBlock.FACING);
        RenderType renderType = RenderType.entityNoOutline(Sheets.BANNER_SHEET);
        VertexConsumer consumer = bufferSource.getBuffer(renderType);
        TextureAtlasSprite baseSprite = Sheets.BANNER_BASE.sprite();
        int baseColor = 0xFF000000 | entity.getBaseColor().getTextureDiffuseColor();

        poseStack.pushPose();
        switch (facing) {
            case SOUTH -> {
                poseStack.translate(1.0F, 0.0F, 1.0F);
                poseStack.mulPose(Axis.YP.rotationDegrees(180.0F));
            }
            case WEST -> {
                poseStack.translate(0.0F, 0.0F, 1.0F);
                poseStack.mulPose(Axis.YP.rotationDegrees(90.0F));
            }
            case EAST -> {
                poseStack.translate(1.0F, 0.0F, 0.0F);
                poseStack.mulPose(Axis.YP.rotationDegrees(270.0F));
            }
            default -> {
            }
        }

        float northZ = CLOTH_Z - FACE_OFFSET;
        float southZ = CLOTH_Z + FACE_OFFSET;
        drawFace(poseStack.last(), consumer, baseSprite, baseColor, CLOTH_MIN_X, CLOTH_MAX_X, CLOTH_MIN_Y, CLOTH_MAX_Y, northZ, -1.0F, light);
        drawFace(poseStack.last(), consumer, baseSprite, baseColor, CLOTH_MIN_X, CLOTH_MAX_X, CLOTH_MIN_Y, CLOTH_MAX_Y, southZ, 1.0F, light);

        BannerPatternLayers patterns = entity.getPatterns();
        int count = Math.min(patterns.layers().size(), MAX_RENDERED_LAYERS);
        for (int i = 0; i < count; i++) {
            BannerPatternLayers.Layer layer = patterns.layers().get(i);
            TextureAtlasSprite sprite = Sheets.getBannerMaterial(layer.pattern()).sprite();
            int color = 0xFF000000 | layer.color().getTextureDiffuseColor();
            drawFace(poseStack.last(), consumer, sprite, color, CLOTH_MIN_X, CLOTH_MAX_X, CLOTH_MIN_Y, CLOTH_MAX_Y, northZ - (i + 1) * LAYER_STEP, -1.0F, light);
            drawFace(poseStack.last(), consumer, sprite, color, CLOTH_MIN_X, CLOTH_MAX_X, CLOTH_MIN_Y, CLOTH_MAX_Y, southZ + (i + 1) * LAYER_STEP, 1.0F, light);
        }
        poseStack.popPose();
    }

    private static float lerpU(TextureAtlasSprite sprite, float frac) {
        return sprite.getU0() + frac * (sprite.getU1() - sprite.getU0());
    }

    private static float lerpV(TextureAtlasSprite sprite, float frac) {
        return sprite.getV0() + frac * (sprite.getV1() - sprite.getV0());
    }

    private static void drawFace(PoseStack.Pose pose, VertexConsumer consumer, TextureAtlasSprite sprite,
                                 int color, float x0, float x1, float y0, float y1, float z, float normalZ, int light) {
        float uMin = lerpU(sprite, U_MIN);
        float uMax = lerpU(sprite, U_MAX);
        float vMin = lerpV(sprite, V_MIN);
        float vMax = lerpV(sprite, V_MAX);
        if (normalZ < 0.0F) {
            vertex(pose, consumer, x0, y0, z, uMin, vMax, color, light, -1.0F);
            vertex(pose, consumer, x0, y1, z, uMin, vMin, color, light, -1.0F);
            vertex(pose, consumer, x1, y1, z, uMax, vMin, color, light, -1.0F);
            vertex(pose, consumer, x1, y0, z, uMax, vMax, color, light, -1.0F);
        } else {
            vertex(pose, consumer, x0, y0, z, uMin, vMax, color, light, 1.0F);
            vertex(pose, consumer, x1, y0, z, uMax, vMax, color, light, 1.0F);
            vertex(pose, consumer, x1, y1, z, uMax, vMin, color, light, 1.0F);
            vertex(pose, consumer, x0, y1, z, uMin, vMin, color, light, 1.0F);
        }
    }

    private static void vertex(PoseStack.Pose pose, VertexConsumer consumer, float x, float y, float z,
                               float u, float v, int color, int light, float normalZ) {
        consumer.addVertex(pose, x, y, z)
                .setColor(color)
                .setUv(u, v)
                .setOverlay(OverlayTexture.NO_OVERLAY)
                .setLight(light)
                .setNormal(pose, 0.0F, 0.0F, normalZ);
    }
}
