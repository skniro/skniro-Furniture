package com.skniro.skniro_furniture.block.renderer;

import com.mojang.datafixers.util.Pair;
import com.skniro.skniro_furniture.block.entity.AbstractBannerDecoratedBlockEntity;
import com.skniro.skniro_furniture.block.entity.FurnitureBedBlockEntity;
import com.skniro.skniro_furniture.block.init.FurnitureBedBlock;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BannerPattern;
import net.minecraft.block.enums.BedPart;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.TexturedRenderLayers;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.block.entity.BlockEntityRenderer;
import net.minecraft.client.render.block.entity.BlockEntityRendererFactory;
import net.minecraft.client.render.model.ModelLoader;
import net.minecraft.client.texture.Sprite;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.DyeColor;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.RotationAxis;
import org.joml.Matrix3f;
import org.joml.Matrix4f;

import java.util.List;

public class FurnitureBedBlockEntityRenderer implements BlockEntityRenderer<FurnitureBedBlockEntity> {
    private static final float PX = 1.0F / 16.0F;
    private static final float SHEET_Y = 7.51F * PX;
    private static final float LAYER_STEP = 0.005F * PX;
    private static final float X_MIN = 1.0F * PX;
    private static final float X_MAX = 15.0F * PX;
    private static final float Z_MIN = -15.0F * PX;
    private static final float Z_MAX = 7.5F * PX;
    private static final float U_MIN = 1.0F / 64.0F;
    private static final float U_MAX = 21.0F / 64.0F;
    private static final float V_MIN = 1.0F / 64.0F;
    private static final float V_MAX = 41.0F / 64.0F;

    public FurnitureBedBlockEntityRenderer(BlockEntityRendererFactory.Context context) {
    }

    @Override
    public void render(FurnitureBedBlockEntity entity, float tickDelta, MatrixStack matrices,
                       VertexConsumerProvider vertexConsumers, int light, int overlay) {
        if (!entity.hasDecoration()) {
            return;
        }
        BlockState state = entity.getCachedState();
        if (state.get(FurnitureBedBlock.PART) != BedPart.FOOT) {
            return;
        }
        Direction facing = state.get(FurnitureBedBlock.FACING);
        matrices.push();
        matrices.translate(0.5F, 0.0F, 0.5F);
        matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(180.0F - facing.asRotation()));
        matrices.translate(-0.5F, 0.0F, -0.5F);

        RenderLayer renderLayer = RenderLayer.getEntityNoOutline(TexturedRenderLayers.BANNER_PATTERNS_ATLAS_TEXTURE);
        VertexConsumer consumer = vertexConsumers.getBuffer(renderLayer);
        Sprite baseSprite = ModelLoader.BANNER_BASE.getSprite();
        drawSheet(matrices.peek(), consumer, baseSprite, entity.getBaseColor(), SHEET_Y, light, overlay);

        List<Pair<RegistryEntry<BannerPattern>, DyeColor>> patterns = entity.getPatterns();
        int count = Math.min(16, Math.max(0, patterns.size() - 1));
        for (int i = 0; i < count; i++) {
            Pair<RegistryEntry<BannerPattern>, DyeColor> layer = patterns.get(i + 1);
            var keyOpt = layer.getFirst().getKey();
            if (keyOpt.isPresent()) {
                Sprite sprite = TexturedRenderLayers.getBannerPatternTextureId(keyOpt.get()).getSprite();
                drawSheet(matrices.peek(), consumer, sprite, layer.getSecond(),
                        SHEET_Y + (i + 1) * LAYER_STEP, light, overlay);
            }
        }
        matrices.pop();
    }

    private static float interpU(Sprite s, float frac) {
        return s.getMinU() + frac * (s.getMaxU() - s.getMinU());
    }

    private static float interpV(Sprite s, float frac) {
        return s.getMinV() + frac * (s.getMaxV() - s.getMinV());
    }

    private static void drawSheet(MatrixStack.Entry entry, VertexConsumer consumer, Sprite sprite,
                                  DyeColor color, float y, int light, int overlay) {
        float[] c = color.getColorComponents();
        float u0 = interpU(sprite, U_MIN);
        float u1 = interpU(sprite, U_MAX);
        float v0 = interpV(sprite, V_MIN);
        float v1 = interpV(sprite, V_MAX);
        Matrix4f pos = entry.getPositionMatrix();
        Matrix3f norm = entry.getNormalMatrix();
        consumer.vertex(pos, X_MIN, y, Z_MIN).color(c[0], c[1], c[2], 1.0F).texture(u0, v0).overlay(overlay).light(light).normal(norm, 0.0F, 1.0F, 0.0F).next();
        consumer.vertex(pos, X_MIN, y, Z_MAX).color(c[0], c[1], c[2], 1.0F).texture(u0, v1).overlay(overlay).light(light).normal(norm, 0.0F, 1.0F, 0.0F).next();
        consumer.vertex(pos, X_MAX, y, Z_MAX).color(c[0], c[1], c[2], 1.0F).texture(u1, v1).overlay(overlay).light(light).normal(norm, 0.0F, 1.0F, 0.0F).next();
        consumer.vertex(pos, X_MAX, y, Z_MIN).color(c[0], c[1], c[2], 1.0F).texture(u1, v0).overlay(overlay).light(light).normal(norm, 0.0F, 1.0F, 0.0F).next();
    }
}
