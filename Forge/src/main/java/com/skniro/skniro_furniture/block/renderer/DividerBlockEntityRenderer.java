package com.skniro.skniro_furniture.block.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.datafixers.util.Pair;
import com.mojang.math.Axis;
import com.skniro.skniro_furniture.block.entity.DividerBlockEntity;
import com.skniro.skniro_furniture.block.init.DividerBlock;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.ModelBakery;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.entity.BannerPattern;
import net.minecraft.world.level.block.state.BlockState;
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

    public DividerBlockEntityRenderer(BlockEntityRendererProvider.Context context) {
    }

    @Override
    public void render(DividerBlockEntity entity, float tickDelta, PoseStack matrices,
                       MultiBufferSource vertexConsumers, int light, int overlay) {
        if (!entity.hasDecoration()) {
            return;
        }
        BlockState state = entity.getBlockState();
        Direction facing = state.getValue(DividerBlock.FACING);

        matrices.pushPose();
        matrices.translate(0.5F, 0.0F, 0.5F);
        matrices.mulPose(Axis.YP.rotationDegrees(180.0F - facing.toYRot()));
        matrices.translate(-0.5F, 0.0F, -0.5F);

        RenderType layerType = RenderType.entityNoOutline(Sheets.BANNER_SHEET);
        VertexConsumer consumer = vertexConsumers.getBuffer(layerType);
        TextureAtlasSprite baseSprite = ModelBakery.BANNER_BASE.sprite();

        drawQuad(matrices.last(), consumer, baseSprite, entity.getBaseColor(), CLOTH_Z - FACE_OFFSET, -1.0F, light, overlay);
        drawQuad(matrices.last(), consumer, baseSprite, entity.getBaseColor(), CLOTH_Z + FACE_OFFSET, 1.0F, light, overlay);

        List<Pair<Holder<BannerPattern>, DyeColor>> patterns = entity.getPatterns();
        int count = Math.min(16, Math.max(0, patterns.size() - 1));
        for (int i = 0; i < count; i++) {
            Pair<Holder<BannerPattern>, DyeColor> layer = patterns.get(i + 1);
            var keyOpt = layer.getFirst().unwrapKey();
            if (keyOpt.isPresent()) {
                TextureAtlasSprite sprite = Sheets.getBannerMaterial(keyOpt.get()).sprite();
                float offset = FACE_OFFSET + (i + 1) * LAYER_STEP;
                drawQuad(matrices.last(), consumer, sprite, layer.getSecond(), CLOTH_Z - offset, -1.0F, light, overlay);
                drawQuad(matrices.last(), consumer, sprite, layer.getSecond(), CLOTH_Z + offset, 1.0F, light, overlay);
            }
        }
        matrices.popPose();
    }

    private static float interpU(TextureAtlasSprite s, float frac) {
        return s.getU0() + frac * (s.getU1() - s.getU0());
    }

    private static float interpV(TextureAtlasSprite s, float frac) {
        return s.getV0() + frac * (s.getV1() - s.getV0());
    }

    private static void drawQuad(PoseStack.Pose entry, VertexConsumer consumer, TextureAtlasSprite sprite,
                                 DyeColor color, float z, float normalZ, int light, int overlay) {
        float[] c = color.getTextureDiffuseColors();
        float u0 = interpU(sprite, U_MIN);
        float u1 = interpU(sprite, U_MAX);
        float v0 = interpV(sprite, V_MIN);
        float v1 = interpV(sprite, V_MAX);
        Matrix4f pos = entry.pose();
        Matrix3f norm = entry.normal();
        if (normalZ > 0.0F) {
            consumer.vertex(pos, 0.0F, CLOTH_MAX_Y, z).color(c[0], c[1], c[2], 1.0F).uv(u0, v0).overlayCoords(overlay).uv2(light).normal(norm, 0.0F, 0.0F, normalZ).endVertex();
            consumer.vertex(pos, 0.0F, 0.0F, z).color(c[0], c[1], c[2], 1.0F).uv(u0, v1).overlayCoords(overlay).uv2(light).normal(norm, 0.0F, 0.0F, normalZ).endVertex();
            consumer.vertex(pos, 1.0F, 0.0F, z).color(c[0], c[1], c[2], 1.0F).uv(u1, v1).overlayCoords(overlay).uv2(light).normal(norm, 0.0F, 0.0F, normalZ).endVertex();
            consumer.vertex(pos, 1.0F, CLOTH_MAX_Y, z).color(c[0], c[1], c[2], 1.0F).uv(u1, v0).overlayCoords(overlay).uv2(light).normal(norm, 0.0F, 0.0F, normalZ).endVertex();
        } else {
            consumer.vertex(pos, 1.0F, CLOTH_MAX_Y, z).color(c[0], c[1], c[2], 1.0F).uv(u0, v0).overlayCoords(overlay).uv2(light).normal(norm, 0.0F, 0.0F, normalZ).endVertex();
            consumer.vertex(pos, 1.0F, 0.0F, z).color(c[0], c[1], c[2], 1.0F).uv(u0, v1).overlayCoords(overlay).uv2(light).normal(norm, 0.0F, 0.0F, normalZ).endVertex();
            consumer.vertex(pos, 0.0F, 0.0F, z).color(c[0], c[1], c[2], 1.0F).uv(u1, v1).overlayCoords(overlay).uv2(light).normal(norm, 0.0F, 0.0F, normalZ).endVertex();
            consumer.vertex(pos, 0.0F, CLOTH_MAX_Y, z).color(c[0], c[1], c[2], 1.0F).uv(u1, v0).overlayCoords(overlay).uv2(light).normal(norm, 0.0F, 0.0F, normalZ).endVertex();
        }
    }
}
