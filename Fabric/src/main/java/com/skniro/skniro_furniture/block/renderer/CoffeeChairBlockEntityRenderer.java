package com.skniro.skniro_furniture.block.renderer;

import com.skniro.skniro_furniture.block.entity.CoffeeChairBlockEntity;
import com.skniro.skniro_furniture.block.init.CoffeeChairBlock;
import net.minecraft.block.BlockState;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.TexturedRenderLayers;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.block.entity.BlockEntityRenderer;
import net.minecraft.client.render.block.entity.BlockEntityRendererFactory;
import net.minecraft.client.texture.Sprite;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.component.type.BannerPatternsComponent;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.RotationAxis;

/** Draws banner decorations on the wool seat of a coffee chair. */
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

    public CoffeeChairBlockEntityRenderer(BlockEntityRendererFactory.Context context) {
    }

    @Override
    public void render(CoffeeChairBlockEntity entity, float tickDelta, MatrixStack matrices,
                       VertexConsumerProvider vertexConsumers, int light, int overlay) {
        if (!entity.isDecorated()) {
            return;
        }
        BlockState blockState = entity.getCachedState();
        Direction facing = blockState.get(CoffeeChairBlock.FACING);
        RenderLayer renderLayer = RenderLayer.getEntityNoOutline(TexturedRenderLayers.BANNER_PATTERNS_ATLAS_TEXTURE);
        VertexConsumer consumer = vertexConsumers.getBuffer(renderLayer);
        Sprite baseSprite = TexturedRenderLayers.BANNER_BASE.getSprite();
        int baseColor = 0xFF000000 | entity.getBaseColor().getEntityColor();

        matrices.push();
        switch (facing) {
            case SOUTH -> {
                matrices.translate(1.0F, 0.0F, 1.0F);
                matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(180.0F));
            }
            case WEST -> {
                matrices.translate(0.0F, 0.0F, 1.0F);
                matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(90.0F));
            }
            case EAST -> {
                matrices.translate(1.0F, 0.0F, 0.0F);
                matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(270.0F));
            }
            default -> {
            }
        }

        drawTop(matrices.peek(), consumer, baseSprite, baseColor, SURFACE_Y, light);
        BannerPatternsComponent patterns = entity.getPatterns();
        int count = Math.min(patterns.layers().size(), MAX_RENDERED_LAYERS);
        for (int i = 0; i < count; i++) {
            BannerPatternsComponent.Layer layer = patterns.layers().get(i);
            Sprite sprite = TexturedRenderLayers.getBannerPatternTextureId(layer.pattern()).getSprite();
            int color = 0xFF000000 | layer.color().getEntityColor();
            drawTop(matrices.peek(), consumer, sprite, color, SURFACE_Y + (i + 1) * LAYER_STEP, light);
        }
        matrices.pop();
    }

    private static float lerpU(Sprite sprite, float frac) {
        return sprite.getMinU() + frac * (sprite.getMaxU() - sprite.getMinU());
    }

    private static float lerpV(Sprite sprite, float frac) {
        return sprite.getMinV() + frac * (sprite.getMaxV() - sprite.getMinV());
    }

    private static void drawTop(MatrixStack.Entry entry, VertexConsumer consumer, Sprite sprite,
                                int argb, float y, int light) {
        float uMin = lerpU(sprite, U_MIN);
        float uMax = lerpU(sprite, U_MAX);
        float vMin = lerpV(sprite, V_MIN);
        float vMax = lerpV(sprite, V_MAX);
        vertex(entry, consumer, CLOTH_MIN, y, CLOTH_MIN, uMin, vMax, argb, light);
        vertex(entry, consumer, CLOTH_MIN, y, CLOTH_MAX, uMin, vMin, argb, light);
        vertex(entry, consumer, CLOTH_MAX, y, CLOTH_MAX, uMax, vMin, argb, light);
        vertex(entry, consumer, CLOTH_MAX, y, CLOTH_MIN, uMax, vMax, argb, light);
    }

    private static void vertex(MatrixStack.Entry entry, VertexConsumer consumer, float x, float y, float z,
                               float u, float v, int argb, int light) {
        consumer.vertex(entry, x, y, z)
                .color(argb)
                .texture(u, v)
                .overlay(OverlayTexture.DEFAULT_UV)
                .light(light)
                .normal(entry, 0.0F, 1.0F, 0.0F);
    }
}
