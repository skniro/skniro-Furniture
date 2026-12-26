package com.skniro.skniro_furniture.client.renderer;

import com.mojang.datafixers.util.Pair;
import com.skniro.skniro_furniture.block.init.BannerDecoratedBlock;
import com.skniro.skniro_furniture.block.init.CoffeeChairBlock;
import com.skniro.skniro_furniture.block.init.CushionBlock;
import com.skniro.skniro_furniture.block.init.DividerBlock;
import com.skniro.skniro_furniture.block.init.FurnitureBedBlock;
import net.minecraft.block.Block;
import net.minecraft.block.entity.BannerPattern;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.TexturedRenderLayers;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.model.ModelLoader;
import net.minecraft.client.texture.Sprite;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.BannerItem;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.DyeColor;
import org.joml.Matrix3f;
import org.joml.Matrix4f;

import java.util.List;

/** Draws banner pattern overlays onto decorated furniture item models in 1.20.1. */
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
        Sprite baseSprite = ModelLoader.BANNER_BASE.getSprite();

        if (block instanceof FurnitureBedBlock) {
            drawTopQuad(matrices.peek(), consumer, baseSprite, decoration.baseColor(),
                    BED_X_MIN, BED_X_MAX, BED_Z_MIN, BED_Z_MAX, BED_SHEET_Y, U_MIN, U_MAX, BED_V_MIN, BED_V_MAX, light, overlay);
            renderLayers(decoration.patterns(), (i, sprite, color) ->
                    drawTopQuad(matrices.peek(), consumer, sprite, color,
                            BED_X_MIN, BED_X_MAX, BED_Z_MIN, BED_Z_MAX,
                            BED_SHEET_Y + (i + 1) * BED_LAYER_STEP, U_MIN, U_MAX, BED_V_MIN, BED_V_MAX, light, overlay));
        } else if (block instanceof DividerBlock) {
            drawVerticalQuad(matrices.peek(), consumer, baseSprite, decoration.baseColor(),
                    0.0F, 1.0F, 0.0F, DIV_CLOTH_MAX_Y, DIV_CLOTH_Z - DIV_FACE_OFFSET, -1.0F, light, overlay);
            drawVerticalQuad(matrices.peek(), consumer, baseSprite, decoration.baseColor(),
                    0.0F, 1.0F, 0.0F, DIV_CLOTH_MAX_Y, DIV_CLOTH_Z + DIV_FACE_OFFSET, 1.0F, light, overlay);
            renderLayers(decoration.patterns(), (i, sprite, color) -> {
                drawVerticalQuad(matrices.peek(), consumer, sprite, color,
                        0.0F, 1.0F, 0.0F, DIV_CLOTH_MAX_Y, DIV_CLOTH_Z - DIV_FACE_OFFSET - (i + 1) * DIV_LAYER_STEP, -1.0F, light, overlay);
                drawVerticalQuad(matrices.peek(), consumer, sprite, color,
                        0.0F, 1.0F, 0.0F, DIV_CLOTH_MAX_Y, DIV_CLOTH_Z + DIV_FACE_OFFSET + (i + 1) * DIV_LAYER_STEP, 1.0F, light, overlay);
            });
        } else if (block instanceof CushionBlock) {
            drawTopQuad(matrices.peek(), consumer, baseSprite, decoration.baseColor(),
                    CUSHION_MIN, CUSHION_MAX, CUSHION_MIN, CUSHION_MAX, CUSHION_Y, U_MIN, U_MAX, CROP_V_MIN, CROP_V_MAX, light, overlay);
            renderLayers(decoration.patterns(), (i, sprite, color) ->
                    drawTopQuad(matrices.peek(), consumer, sprite, color,
                            CUSHION_MIN, CUSHION_MAX, CUSHION_MIN, CUSHION_MAX,
                            CUSHION_Y + (i + 1) * BED_LAYER_STEP, U_MIN, U_MAX, CROP_V_MIN, CROP_V_MAX, light, overlay));
        } else if (block instanceof CoffeeChairBlock) {
            drawTopQuad(matrices.peek(), consumer, baseSprite, decoration.baseColor(),
                    CHAIR_MIN, CHAIR_MAX, CHAIR_MIN, CHAIR_MAX, CHAIR_Y, U_MIN, U_MAX, CROP_V_MIN, CROP_V_MAX, light, overlay);
            renderLayers(decoration.patterns(), (i, sprite, color) ->
                    drawTopQuad(matrices.peek(), consumer, sprite, color,
                            CHAIR_MIN, CHAIR_MAX, CHAIR_MIN, CHAIR_MAX,
                            CHAIR_Y + (i + 1) * BED_LAYER_STEP, U_MIN, U_MAX, CROP_V_MIN, CROP_V_MAX, light, overlay));
        }
    }

    @FunctionalInterface
    private interface LayerDrawer {
        void draw(int index, Sprite sprite, DyeColor color);
    }

    private static void renderLayers(List<Pair<RegistryEntry<BannerPattern>, DyeColor>> layers, LayerDrawer drawer) {
        int count = Math.min(16, Math.max(0, layers.size() - 1));
        for (int i = 0; i < count; i++) {
            Pair<RegistryEntry<BannerPattern>, DyeColor> layer = layers.get(i + 1);
            var keyOpt = layer.getFirst().getKey();
            if (keyOpt.isPresent()) {
                Sprite sprite = TexturedRenderLayers.getBannerPatternTextureId(keyOpt.get()).getSprite();
                drawer.draw(i, sprite, layer.getSecond());
            }
        }
    }

    private static float interpU(Sprite s, float frac) {
        return s.getMinU() + frac * (s.getMaxU() - s.getMinU());
    }

    private static float interpV(Sprite s, float frac) {
        return s.getMinV() + frac * (s.getMaxV() - s.getMinV());
    }

    private static void drawTopQuad(MatrixStack.Entry entry, VertexConsumer consumer, Sprite sprite, DyeColor color,
                                    float xMin, float xMax, float zMin, float zMax, float y,
                                    float uMinF, float uMaxF, float vMinF, float vMaxF, int light, int overlay) {
        float[] c = color.getColorComponents();
        float u0 = interpU(sprite, uMinF);
        float u1 = interpU(sprite, uMaxF);
        float v0 = interpV(sprite, vMinF);
        float v1 = interpV(sprite, vMaxF);
        Matrix4f pos = entry.getPositionMatrix();
        Matrix3f norm = entry.getNormalMatrix();
        consumer.vertex(pos, xMin, y, zMin).color(c[0], c[1], c[2], 1.0F).texture(u0, v0).overlay(overlay).light(light).normal(norm, 0.0F, 1.0F, 0.0F).next();
        consumer.vertex(pos, xMin, y, zMax).color(c[0], c[1], c[2], 1.0F).texture(u0, v1).overlay(overlay).light(light).normal(norm, 0.0F, 1.0F, 0.0F).next();
        consumer.vertex(pos, xMax, y, zMax).color(c[0], c[1], c[2], 1.0F).texture(u1, v1).overlay(overlay).light(light).normal(norm, 0.0F, 1.0F, 0.0F).next();
        consumer.vertex(pos, xMax, y, zMin).color(c[0], c[1], c[2], 1.0F).texture(u1, v0).overlay(overlay).light(light).normal(norm, 0.0F, 1.0F, 0.0F).next();
    }

    private static void drawVerticalQuad(MatrixStack.Entry entry, VertexConsumer consumer, Sprite sprite, DyeColor color,
                                         float xMin, float xMax, float yMin, float yMax, float z, float normalZ,
                                         int light, int overlay) {
        float[] c = color.getColorComponents();
        float u0 = interpU(sprite, U_MIN);
        float u1 = interpU(sprite, U_MAX);
        float v0 = interpV(sprite, 1.0F / 64.0F);
        float v1 = interpV(sprite, 41.0F / 64.0F);
        Matrix4f pos = entry.getPositionMatrix();
        Matrix3f norm = entry.getNormalMatrix();
        if (normalZ > 0.0F) {
            consumer.vertex(pos, xMin, yMax, z).color(c[0], c[1], c[2], 1.0F).texture(u0, v0).overlay(overlay).light(light).normal(norm, 0.0F, 0.0F, normalZ).next();
            consumer.vertex(pos, xMin, yMin, z).color(c[0], c[1], c[2], 1.0F).texture(u0, v1).overlay(overlay).light(light).normal(norm, 0.0F, 0.0F, normalZ).next();
            consumer.vertex(pos, xMax, yMin, z).color(c[0], c[1], c[2], 1.0F).texture(u1, v1).overlay(overlay).light(light).normal(norm, 0.0F, 0.0F, normalZ).next();
            consumer.vertex(pos, xMax, yMax, z).color(c[0], c[1], c[2], 1.0F).texture(u1, v0).overlay(overlay).light(light).normal(norm, 0.0F, 0.0F, normalZ).next();
        } else {
            consumer.vertex(pos, xMax, yMax, z).color(c[0], c[1], c[2], 1.0F).texture(u0, v0).overlay(overlay).light(light).normal(norm, 0.0F, 0.0F, normalZ).next();
            consumer.vertex(pos, xMax, yMin, z).color(c[0], c[1], c[2], 1.0F).texture(u0, v1).overlay(overlay).light(light).normal(norm, 0.0F, 0.0F, normalZ).next();
            consumer.vertex(pos, xMin, yMin, z).color(c[0], c[1], c[2], 1.0F).texture(u1, v1).overlay(overlay).light(light).normal(norm, 0.0F, 0.0F, normalZ).next();
            consumer.vertex(pos, xMin, yMax, z).color(c[0], c[1], c[2], 1.0F).texture(u1, v0).overlay(overlay).light(light).normal(norm, 0.0F, 0.0F, normalZ).next();
        }
    }
}
