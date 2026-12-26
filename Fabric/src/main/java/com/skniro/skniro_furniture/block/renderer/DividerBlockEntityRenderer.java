package com.skniro.skniro_furniture.block.renderer;

import com.skniro.skniro_furniture.block.entity.DividerBlockEntity;
import com.skniro.skniro_furniture.block.init.DividerBlock;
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

/** Draws banner patterns on the cloth of a divider. */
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

    public DividerBlockEntityRenderer(BlockEntityRendererFactory.Context context) {
    }

    @Override
    public void render(DividerBlockEntity entity, float tickDelta, MatrixStack matrices,
                       VertexConsumerProvider vertexConsumers, int light, int overlay) {
        if (!entity.isDecorated()) {
            return;
        }
        BlockState blockState = entity.getCachedState();
        Direction facing = blockState.get(DividerBlock.FACING);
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

        float northZ = CLOTH_Z - FACE_OFFSET;
        float southZ = CLOTH_Z + FACE_OFFSET;
        drawFace(matrices.peek(), consumer, baseSprite, baseColor, CLOTH_MIN_X, CLOTH_MAX_X, CLOTH_MIN_Y, CLOTH_MAX_Y, northZ, -1.0F, light);
        drawFace(matrices.peek(), consumer, baseSprite, baseColor, CLOTH_MIN_X, CLOTH_MAX_X, CLOTH_MIN_Y, CLOTH_MAX_Y, southZ, 1.0F, light);

        BannerPatternsComponent patterns = entity.getPatterns();
        int count = Math.min(patterns.layers().size(), MAX_RENDERED_LAYERS);
        for (int i = 0; i < count; i++) {
            BannerPatternsComponent.Layer layer = patterns.layers().get(i);
            Sprite sprite = TexturedRenderLayers.getBannerPatternTextureId(layer.pattern()).getSprite();
            int color = 0xFF000000 | layer.color().getEntityColor();
            drawFace(matrices.peek(), consumer, sprite, color, CLOTH_MIN_X, CLOTH_MAX_X, CLOTH_MIN_Y, CLOTH_MAX_Y, northZ - (i + 1) * LAYER_STEP, -1.0F, light);
            drawFace(matrices.peek(), consumer, sprite, color, CLOTH_MIN_X, CLOTH_MAX_X, CLOTH_MIN_Y, CLOTH_MAX_Y, southZ + (i + 1) * LAYER_STEP, 1.0F, light);
        }
        matrices.pop();
    }

    private static float lerpU(Sprite sprite, float frac) {
        return sprite.getMinU() + frac * (sprite.getMaxU() - sprite.getMinU());
    }

    private static float lerpV(Sprite sprite, float frac) {
        return sprite.getMinV() + frac * (sprite.getMaxV() - sprite.getMinV());
    }

    private static void drawFace(MatrixStack.Entry entry, VertexConsumer consumer, Sprite sprite, int color,
                                 float x0, float x1, float y0, float y1, float z, float normalZ, int light) {
        float uMin = lerpU(sprite, U_MIN);
        float uMax = lerpU(sprite, U_MAX);
        float vMin = lerpV(sprite, V_MIN);
        float vMax = lerpV(sprite, V_MAX);
        if (normalZ < 0.0F) {
            vertex(entry, consumer, x0, y0, z, uMin, vMax, color, light, -1.0F);
            vertex(entry, consumer, x0, y1, z, uMin, vMin, color, light, -1.0F);
            vertex(entry, consumer, x1, y1, z, uMax, vMin, color, light, -1.0F);
            vertex(entry, consumer, x1, y0, z, uMax, vMax, color, light, -1.0F);
        } else {
            vertex(entry, consumer, x0, y0, z, uMin, vMax, color, light, 1.0F);
            vertex(entry, consumer, x1, y0, z, uMax, vMax, color, light, 1.0F);
            vertex(entry, consumer, x1, y1, z, uMax, vMin, color, light, 1.0F);
            vertex(entry, consumer, x0, y1, z, uMin, vMin, color, light, 1.0F);
        }
    }

    private static void vertex(MatrixStack.Entry entry, VertexConsumer consumer, float x, float y, float z,
                               float u, float v, int color, int light, float normalZ) {
        consumer.vertex(entry, x, y, z)
                .color(color)
                .texture(u, v)
                .overlay(OverlayTexture.DEFAULT_UV)
                .light(light)
                .normal(entry, 0.0F, 0.0F, normalZ);
    }
}
