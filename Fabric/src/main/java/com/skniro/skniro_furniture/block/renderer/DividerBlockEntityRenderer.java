package com.skniro.skniro_furniture.block.renderer;

import com.mojang.datafixers.util.Pair;
import com.skniro.skniro_furniture.block.entity.DividerBlockEntity;
import com.skniro.skniro_furniture.block.init.DividerBlock;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BannerPattern;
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

public class DividerBlockEntityRenderer implements BlockEntityRenderer<DividerBlockEntity> {
    private static final float PX = 1.0F / 16.0F;
    private static final float CLOTH_MAX_Y = 15.0F * PX;
    private static final float CLOTH_Z = 15.5F * PX;
    private static final float FACE_OFFSET = 0.006F;
    private static final float LAYER_STEP = 0.001F;
    private static final float U_MIN = 1.0F / 64.0F;
    private static final float U_MAX = 21.0F / 64.0F;
    private static final float V_MIN = 1.0F / 64.0F;
    private static final float V_MAX = 41.0F / 64.0F;

    public DividerBlockEntityRenderer(BlockEntityRendererFactory.Context context) {
    }

    @Override
    public void render(DividerBlockEntity entity, float tickDelta, MatrixStack matrices,
                       VertexConsumerProvider vertexConsumers, int light, int overlay) {
        if (!entity.hasDecoration()) {
            return;
        }
        BlockState state = entity.getCachedState();
        Direction facing = state.get(DividerBlock.FACING);

        matrices.push();
        matrices.translate(0.5F, 0.0F, 0.5F);
        matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(180.0F - facing.asRotation()));
        matrices.translate(-0.5F, 0.0F, -0.5F);

        RenderLayer layerType = RenderLayer.getEntityNoOutline(TexturedRenderLayers.BANNER_PATTERNS_ATLAS_TEXTURE);
        VertexConsumer consumer = vertexConsumers.getBuffer(layerType);
        Sprite baseSprite = ModelLoader.BANNER_BASE.getSprite();

        drawQuad(matrices.peek(), consumer, baseSprite, entity.getBaseColor(), CLOTH_Z - FACE_OFFSET, -1.0F, light, overlay);
        drawQuad(matrices.peek(), consumer, baseSprite, entity.getBaseColor(), CLOTH_Z + FACE_OFFSET, 1.0F, light, overlay);

        List<Pair<RegistryEntry<BannerPattern>, DyeColor>> patterns = entity.getPatterns();
        int count = Math.min(16, Math.max(0, patterns.size() - 1));
        for (int i = 0; i < count; i++) {
            Pair<RegistryEntry<BannerPattern>, DyeColor> layer = patterns.get(i + 1);
            var keyOpt = layer.getFirst().getKey();
            if (keyOpt.isPresent()) {
                Sprite sprite = TexturedRenderLayers.getBannerPatternTextureId(keyOpt.get()).getSprite();
                float offset = FACE_OFFSET + (i + 1) * LAYER_STEP;
                drawQuad(matrices.peek(), consumer, sprite, layer.getSecond(), CLOTH_Z - offset, -1.0F, light, overlay);
                drawQuad(matrices.peek(), consumer, sprite, layer.getSecond(), CLOTH_Z + offset, 1.0F, light, overlay);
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

    private static void drawQuad(MatrixStack.Entry entry, VertexConsumer consumer, Sprite sprite,
                                 DyeColor color, float z, float normalZ, int light, int overlay) {
        float[] c = color.getColorComponents();
        float u0 = interpU(sprite, U_MIN);
        float u1 = interpU(sprite, U_MAX);
        float v0 = interpV(sprite, V_MIN);
        float v1 = interpV(sprite, V_MAX);
        Matrix4f pos = entry.getPositionMatrix();
        Matrix3f norm = entry.getNormalMatrix();
        if (normalZ > 0.0F) {
            consumer.vertex(pos, 0.0F, CLOTH_MAX_Y, z).color(c[0], c[1], c[2], 1.0F).texture(u0, v0).overlay(overlay).light(light).normal(norm, 0.0F, 0.0F, normalZ).next();
            consumer.vertex(pos, 0.0F, 0.0F, z).color(c[0], c[1], c[2], 1.0F).texture(u0, v1).overlay(overlay).light(light).normal(norm, 0.0F, 0.0F, normalZ).next();
            consumer.vertex(pos, 1.0F, 0.0F, z).color(c[0], c[1], c[2], 1.0F).texture(u1, v1).overlay(overlay).light(light).normal(norm, 0.0F, 0.0F, normalZ).next();
            consumer.vertex(pos, 1.0F, CLOTH_MAX_Y, z).color(c[0], c[1], c[2], 1.0F).texture(u1, v0).overlay(overlay).light(light).normal(norm, 0.0F, 0.0F, normalZ).next();
        } else {
            consumer.vertex(pos, 1.0F, CLOTH_MAX_Y, z).color(c[0], c[1], c[2], 1.0F).texture(u0, v0).overlay(overlay).light(light).normal(norm, 0.0F, 0.0F, normalZ).next();
            consumer.vertex(pos, 1.0F, 0.0F, z).color(c[0], c[1], c[2], 1.0F).texture(u0, v1).overlay(overlay).light(light).normal(norm, 0.0F, 0.0F, normalZ).next();
            consumer.vertex(pos, 0.0F, 0.0F, z).color(c[0], c[1], c[2], 1.0F).texture(u1, v1).overlay(overlay).light(light).normal(norm, 0.0F, 0.0F, normalZ).next();
            consumer.vertex(pos, 0.0F, CLOTH_MAX_Y, z).color(c[0], c[1], c[2], 1.0F).texture(u1, v0).overlay(overlay).light(light).normal(norm, 0.0F, 0.0F, normalZ).next();
        }
    }
}
