package com.skniro.skniro_furniture.block.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import com.skniro.skniro_furniture.block.entity.CoffeeChairBlockEntity;
import com.skniro.skniro_furniture.block.init.CoffeeChairBlock;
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

public class CoffeeChairBlockEntityRenderer implements BlockEntityRenderer<CoffeeChairBlockEntity> {
    private static final float U_MIN = 1.0F / 64.0F;
    private static final float U_MAX = 21.0F / 64.0F;
    private static final float V_MIN = 11.0F / 64.0F;
    private static final float V_MAX = 31.0F / 64.0F;
    private static final float PX = 1.0F / 16.0F;
    private static final float SURFACE_Y = 8.51F * PX;
    private static final float LAYER_STEP = 0.005F * PX;
    private static final float CLOTH_MIN = 2.5F * PX;
    private static final float CLOTH_MAX = 13.5F * PX;
    private static final int MAX_RENDERED_LAYERS = 16;

    public CoffeeChairBlockEntityRenderer(BlockEntityRendererProvider.Context context) {
    }

    @Override
    public void render(CoffeeChairBlockEntity entity, float tickDelta, PoseStack poseStack,
                       MultiBufferSource bufferSource, int light, int overlay) {
        if (!entity.isDecorated()) {
            return;
        }
        BlockState blockState = entity.getBlockState();
        Direction facing = blockState.getValue(CoffeeChairBlock.FACING);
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

        drawTop(poseStack.last(), consumer, baseSprite, baseColor, SURFACE_Y, light);
        BannerPatternLayers patterns = entity.getPatterns();
        int count = Math.min(patterns.layers().size(), MAX_RENDERED_LAYERS);
        for (int i = 0; i < count; i++) {
            BannerPatternLayers.Layer layer = patterns.layers().get(i);
            TextureAtlasSprite sprite = Sheets.getBannerMaterial(layer.pattern()).sprite();
            int color = 0xFF000000 | layer.color().getTextureDiffuseColor();
            drawTop(poseStack.last(), consumer, sprite, color, SURFACE_Y + (i + 1) * LAYER_STEP, light);
        }
        poseStack.popPose();
    }

    private static float lerpU(TextureAtlasSprite sprite, float frac) {
        return sprite.getU0() + frac * (sprite.getU1() - sprite.getU0());
    }

    private static float lerpV(TextureAtlasSprite sprite, float frac) {
        return sprite.getV0() + frac * (sprite.getV1() - sprite.getV0());
    }

    private static void drawTop(PoseStack.Pose pose, VertexConsumer consumer, TextureAtlasSprite sprite,
                                int argb, float y, int light) {
        float uMin = lerpU(sprite, U_MIN);
        float uMax = lerpU(sprite, U_MAX);
        float vMin = lerpV(sprite, V_MIN);
        float vMax = lerpV(sprite, V_MAX);
        vertex(pose, consumer, CLOTH_MIN, y, CLOTH_MIN, uMin, vMax, argb, light);
        vertex(pose, consumer, CLOTH_MIN, y, CLOTH_MAX, uMin, vMin, argb, light);
        vertex(pose, consumer, CLOTH_MAX, y, CLOTH_MAX, uMax, vMin, argb, light);
        vertex(pose, consumer, CLOTH_MAX, y, CLOTH_MIN, uMax, vMax, argb, light);
    }

    private static void vertex(PoseStack.Pose pose, VertexConsumer consumer, float x, float y, float z,
                               float u, float v, int argb, int light) {
        consumer.addVertex(pose, x, y, z)
                .setColor(argb)
                .setUv(u, v)
                .setOverlay(OverlayTexture.NO_OVERLAY)
                .setLight(light)
                .setNormal(pose, 0.0F, 1.0F, 0.0F);
    }
}
