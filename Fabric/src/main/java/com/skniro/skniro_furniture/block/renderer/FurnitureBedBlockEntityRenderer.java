package com.skniro.skniro_furniture.block.renderer;

import com.skniro.skniro_furniture.block.entity.FurnitureBedBlockEntity;
import com.skniro.skniro_furniture.block.init.FurnitureBedBlock;
import net.minecraft.block.BlockState;
import net.minecraft.block.enums.BedPart;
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

public class FurnitureBedBlockEntityRenderer implements BlockEntityRenderer<FurnitureBedBlockEntity> {
    private static final float PX = 1.0F / 16.0F;
    private static final float SHEET_Y = 7.51F * PX;
    private static final float LAYER_STEP = 0.005F * PX;
    private static final float WIDTH_MIN = 0.99F * PX;
    private static final float WIDTH_MAX = 15.01F * PX;
    private static final float HEAD_Z_MIN = 8.51F * PX;
    private static final float HEAD_Z_MAX = 16.0F * PX;
    private static final float FOOT_Z_MIN = 0.01F * PX;
    private static final float FOOT_Z_MAX = 15.03F * PX;
    private static final float BANNER_PATTERN_HEIGHT = 40.0F;
    private static final float BED_SHEET_LENGTH_PX = 22.52F;
    private static final float UV_LEFT = 1.0F / 64.0F;
    private static final float UV_RIGHT = 21.0F / 64.0F;
    private static final float UV_TOP = 1.0F / 64.0F;
    private static final float UV_BOTTOM = 41.0F / 64.0F;
    private static final float V_MID = (1.0F + BANNER_PATTERN_HEIGHT * (7.50F / BED_SHEET_LENGTH_PX)) / 64.0F;
    private static final int MAX_RENDERED_LAYERS = 16;

    public FurnitureBedBlockEntityRenderer(BlockEntityRendererFactory.Context context) {
    }

    @Override
    public void render(FurnitureBedBlockEntity entity, float tickDelta, MatrixStack matrices,
                       VertexConsumerProvider vertexConsumers, int light, int overlay) {
        if (!entity.isDecorated()) {
            return;
        }
        BlockState blockState = entity.getCachedState();
        Direction facing = blockState.get(FurnitureBedBlock.FACING);
        BedPart part = blockState.get(FurnitureBedBlock.PART);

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

        drawSheet(matrices.peek(), consumer, baseSprite, baseColor, part, SHEET_Y, light);
        BannerPatternsComponent patterns = entity.getPatterns();
        int count = Math.min(patterns.layers().size(), MAX_RENDERED_LAYERS);
        for (int i = 0; i < count; i++) {
            BannerPatternsComponent.Layer layer = patterns.layers().get(i);
            Sprite sprite = TexturedRenderLayers.getBannerPatternTextureId(layer.pattern()).getSprite();
            int color = 0xFF000000 | layer.color().getEntityColor();
            float y = SHEET_Y + (i + 1) * LAYER_STEP;
            drawSheet(matrices.peek(), consumer, sprite, color, part, y, light);
        }
        matrices.pop();
    }

    private static float lerpU(Sprite sprite, float frac) {
        return sprite.getMinU() + frac * (sprite.getMaxU() - sprite.getMinU());
    }

    private static float lerpV(Sprite sprite, float frac) {
        return sprite.getMinV() + frac * (sprite.getMaxV() - sprite.getMinV());
    }

    private static void drawSheet(MatrixStack.Entry entry, VertexConsumer consumer, Sprite sprite, int argb, BedPart part, float y, int light) {
        float uLeft = lerpU(sprite, UV_LEFT);
        float uRight = lerpU(sprite, UV_RIGHT);
        float vTop = lerpV(sprite, UV_TOP);
        float vMid = lerpV(sprite, V_MID);
        float vBottom = lerpV(sprite, UV_BOTTOM);
        float zMin;
        float zMax;
        float vMin;
        float vMax;
        if (part == BedPart.HEAD) {
            zMin = HEAD_Z_MIN;
            zMax = HEAD_Z_MAX;
            vMin = vTop;
            vMax = vMid;
        } else {
            zMin = FOOT_Z_MIN;
            zMax = FOOT_Z_MAX;
            vMin = vMid;
            vMax = vBottom;
        }
        vertex(entry, consumer, WIDTH_MIN, y, zMin, uLeft, vMin, argb, light);
        vertex(entry, consumer, WIDTH_MIN, y, zMax, uLeft, vMax, argb, light);
        vertex(entry, consumer, WIDTH_MAX, y, zMax, uRight, vMax, argb, light);
        vertex(entry, consumer, WIDTH_MAX, y, zMin, uRight, vMin, argb, light);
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
