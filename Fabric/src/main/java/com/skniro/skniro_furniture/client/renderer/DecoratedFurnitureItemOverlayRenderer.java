package com.skniro.skniro_furniture.client.renderer;

import com.skniro.skniro_furniture.block.init.BannerDecoratedBlock;
import com.skniro.skniro_furniture.block.init.CoffeeChairBlock;
import com.skniro.skniro_furniture.block.init.CushionBlock;
import com.skniro.skniro_furniture.block.init.DividerBlock;
import com.skniro.skniro_furniture.block.init.FurnitureBedBlock;
import net.minecraft.block.Block;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.TexturedRenderLayers;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.texture.Sprite;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.component.type.BannerPatternsComponent;
import net.minecraft.item.BannerItem;
import net.minecraft.item.ItemStack;
import net.minecraft.util.DyeColor;

/** Draws banner pattern overlays onto decorated furniture item models. */
public final class DecoratedFurnitureItemOverlayRenderer {
    private static final float PX = 1.0F / 16.0F;
    private static final float U_MIN = 1.0F / 64.0F;
    private static final float U_MAX = 21.0F / 64.0F;

    private static final float BED_SHEET_Y = 7.51F * PX;
    private static final float BED_LAYER_STEP = 0.005F * PX;
    private static final float BED_X_MIN = 1.0F * PX;
    private static final float BED_X_MAX = 15.0F * PX;
    private static final float BED_Z_MIN = -15.0F * PX;
    private static final float BED_Z_MAX = 7.5F * PX;
    private static final float BED_V_MIN = 1.0F / 64.0F;
    private static final float BED_V_MAX = 41.0F / 64.0F;

    private static final float CROP_V_MIN = 11.0F / 64.0F;
    private static final float CROP_V_MAX = 31.0F / 64.0F;

    private static final float DIV_FACE_OFFSET = 0.006F;
    private static final float DIV_LAYER_STEP = 0.001F;
    private static final float DIV_CLOTH_MAX_Y = 15.0F * PX;
    private static final float DIV_CLOTH_Z = 15.5F * PX;

    private static final float CUSHION_Y = 3.51F * PX;
    private static final float CUSHION_MIN = 0.5F * PX;
    private static final float CUSHION_MAX = 15.5F * PX;

    private static final float CHAIR_Y = 8.51F * PX;
    private static final float CHAIR_MIN = 2.5F * PX;
    private static final float CHAIR_MAX = 13.5F * PX;

    private DecoratedFurnitureItemOverlayRenderer() {
    }

    public static void renderOverlay(ItemStack stack, MatrixStack matrices,
                                     VertexConsumerProvider vertexConsumers, int light, int overlay) {
        if (!(stack.getItem() instanceof BannerItem banner) || !(banner.getBlock() instanceof BannerDecoratedBlock)) {
            return;
        }
        Block block = banner.getBlock();
        DyeColor fallback = banner.getColor();
        ItemBannerDecoration decoration = ItemBannerDecoration.of(stack, fallback);
        if (decoration == null) {
            return;
        }

        RenderLayer layerType = RenderLayer.getEntityNoOutline(TexturedRenderLayers.BANNER_PATTERNS_ATLAS_TEXTURE);
        VertexConsumer consumer = vertexConsumers.getBuffer(layerType);
        Sprite baseSprite = TexturedRenderLayers.BANNER_BASE.getSprite();

        if (block instanceof FurnitureBedBlock) {
            drawTopQuad(matrices.peek(), consumer, baseSprite, decoration.baseColor(),
                    BED_X_MIN, BED_X_MAX, BED_Z_MIN, BED_Z_MAX, BED_SHEET_Y, U_MIN, U_MAX, BED_V_MIN, BED_V_MAX, light, overlay);
            renderLayers(matrices.peek(), consumer, decoration.patterns(), (i, sprite, color) ->
                    drawTopQuad(matrices.peek(), consumer, sprite, color,
                            BED_X_MIN, BED_X_MAX, BED_Z_MIN, BED_Z_MAX,
                            BED_SHEET_Y + (i + 1) * BED_LAYER_STEP, U_MIN, U_MAX, BED_V_MIN, BED_V_MAX, light, overlay));
        } else if (block instanceof DividerBlock) {
            drawVerticalQuad(matrices.peek(), consumer, baseSprite, decoration.baseColor(),
                    0.0F, 1.0F, 0.0F, DIV_CLOTH_MAX_Y, DIV_CLOTH_Z - DIV_FACE_OFFSET, -1.0F, light, overlay);
            drawVerticalQuad(matrices.peek(), consumer, baseSprite, decoration.baseColor(),
                    0.0F, 1.0F, 0.0F, DIV_CLOTH_MAX_Y, DIV_CLOTH_Z + DIV_FACE_OFFSET, 1.0F, light, overlay);
            renderLayers(matrices.peek(), consumer, decoration.patterns(), (i, sprite, color) -> {
                drawVerticalQuad(matrices.peek(), consumer, sprite, color,
                        0.0F, 1.0F, 0.0F, DIV_CLOTH_MAX_Y, DIV_CLOTH_Z - DIV_FACE_OFFSET - (i + 1) * DIV_LAYER_STEP, -1.0F, light, overlay);
                drawVerticalQuad(matrices.peek(), consumer, sprite, color,
                        0.0F, 1.0F, 0.0F, DIV_CLOTH_MAX_Y, DIV_CLOTH_Z + DIV_FACE_OFFSET + (i + 1) * DIV_LAYER_STEP, 1.0F, light, overlay);
            });
        } else if (block instanceof CushionBlock) {
            drawTopQuad(matrices.peek(), consumer, baseSprite, decoration.baseColor(),
                    CUSHION_MIN, CUSHION_MAX, CUSHION_MIN, CUSHION_MAX, CUSHION_Y, U_MIN, U_MAX, CROP_V_MIN, CROP_V_MAX, light, overlay);
            renderLayers(matrices.peek(), consumer, decoration.patterns(), (i, sprite, color) ->
                    drawTopQuad(matrices.peek(), consumer, sprite, color,
                            CUSHION_MIN, CUSHION_MAX, CUSHION_MIN, CUSHION_MAX,
                            CUSHION_Y + (i + 1) * BED_LAYER_STEP, U_MIN, U_MAX, CROP_V_MIN, CROP_V_MAX, light, overlay));
        } else if (block instanceof CoffeeChairBlock) {
            drawTopQuad(matrices.peek(), consumer, baseSprite, decoration.baseColor(),
                    CHAIR_MIN, CHAIR_MAX, CHAIR_MIN, CHAIR_MAX, CHAIR_Y, U_MIN, U_MAX, CROP_V_MIN, CROP_V_MAX, light, overlay);
            renderLayers(matrices.peek(), consumer, decoration.patterns(), (i, sprite, color) ->
                    drawTopQuad(matrices.peek(), consumer, sprite, color,
                            CHAIR_MIN, CHAIR_MAX, CHAIR_MIN, CHAIR_MAX,
                            CHAIR_Y + (i + 1) * BED_LAYER_STEP, U_MIN, U_MAX, CROP_V_MIN, CROP_V_MAX, light, overlay));
        }
    }

    private interface LayerDrawer {
        void draw(int index, Sprite sprite, int color);
    }

    private static void renderLayers(MatrixStack.Entry entry, VertexConsumer consumer,
                                     BannerPatternsComponent patterns, LayerDrawer drawer) {
        int count = Math.min(patterns.layers().size(), 16);
        for (int i = 0; i < count; i++) {
            BannerPatternsComponent.Layer layer = patterns.layers().get(i);
            Sprite sprite = TexturedRenderLayers.getBannerPatternTextureId(layer.pattern()).getSprite();
            int color = 0xFF000000 | layer.color().getEntityColor();
            drawer.draw(i, sprite, color);
        }
    }

    private static float lerpU(Sprite sprite, float frac) {
        return sprite.getMinU() + frac * (sprite.getMaxU() - sprite.getMinU());
    }

    private static float lerpV(Sprite sprite, float frac) {
        return sprite.getMinV() + frac * (sprite.getMaxV() - sprite.getMinV());
    }

    private static void drawTopQuad(MatrixStack.Entry entry, VertexConsumer consumer, Sprite sprite, int argb,
                                    float xMin, float xMax, float zMin, float zMax, float y,
                                    float u0, float u1, float v0, float v1, int light, int overlay) {
        float su0 = lerpU(sprite, u0);
        float su1 = lerpU(sprite, u1);
        float sv0 = lerpV(sprite, v0);
        float sv1 = lerpV(sprite, v1);
        // For cushions/chairs/beds pattern top is at +Z (v0 at zMax, v1 at zMin)
        vertex(entry, consumer, xMin, y, zMin, su0, sv1, argb, light, overlay, 0.0F, 1.0F, 0.0F);
        vertex(entry, consumer, xMin, y, zMax, su0, sv0, argb, light, overlay, 0.0F, 1.0F, 0.0F);
        vertex(entry, consumer, xMax, y, zMax, su1, sv0, argb, light, overlay, 0.0F, 1.0F, 0.0F);
        vertex(entry, consumer, xMax, y, zMin, su1, sv1, argb, light, overlay, 0.0F, 1.0F, 0.0F);
    }

    private static void drawVerticalQuad(MatrixStack.Entry entry, VertexConsumer consumer, Sprite sprite, int argb,
                                         float x0, float x1, float y0, float y1, float z, float normalZ,
                                         int light, int overlay) {
        float su0 = lerpU(sprite, U_MIN);
        float su1 = lerpU(sprite, U_MAX);
        float sv0 = lerpV(sprite, CROP_V_MIN);
        float sv1 = lerpV(sprite, CROP_V_MAX);
        if (normalZ < 0.0F) {
            vertex(entry, consumer, x0, y0, z, su0, sv1, argb, light, overlay, 0.0F, 0.0F, -1.0F);
            vertex(entry, consumer, x0, y1, z, su0, sv0, argb, light, overlay, 0.0F, 0.0F, -1.0F);
            vertex(entry, consumer, x1, y1, z, su1, sv0, argb, light, overlay, 0.0F, 0.0F, -1.0F);
            vertex(entry, consumer, x1, y0, z, su1, sv1, argb, light, overlay, 0.0F, 0.0F, -1.0F);
        } else {
            vertex(entry, consumer, x0, y0, z, su0, sv1, argb, light, overlay, 0.0F, 0.0F, 1.0F);
            vertex(entry, consumer, x1, y0, z, su1, sv1, argb, light, overlay, 0.0F, 0.0F, 1.0F);
            vertex(entry, consumer, x1, y1, z, su1, sv0, argb, light, overlay, 0.0F, 0.0F, 1.0F);
            vertex(entry, consumer, x0, y1, z, su0, sv0, argb, light, overlay, 0.0F, 0.0F, 1.0F);
        }
    }

    private static void vertex(MatrixStack.Entry entry, VertexConsumer consumer, float x, float y, float z,
                               float u, float v, int argb, int light, int overlay,
                               float nx, float ny, float nz) {
        consumer.vertex(entry, x, y, z)
                .color(argb)
                .texture(u, v)
                .overlay(overlay)
                .light(light)
                .normal(entry, nx, ny, nz);
    }
}
