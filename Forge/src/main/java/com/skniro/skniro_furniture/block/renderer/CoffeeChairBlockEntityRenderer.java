package com.skniro.skniro_furniture.block.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.datafixers.util.Pair;
import com.mojang.math.Axis;
import com.skniro.skniro_furniture.block.entity.CoffeeChairBlockEntity;
import com.skniro.skniro_furniture.block.init.CoffeeChairBlock;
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

public class CoffeeChairBlockEntityRenderer implements BlockEntityRenderer<CoffeeChairBlockEntity> {
    private static final float PX = 1.0F / 16.0F;
    private static final float SURFACE_Y = 8.51F * PX;
    private static final float LAYER_STEP = 0.005F * PX;
    private static final float X_MIN = 2.5F * PX;
    private static final float X_MAX = 13.5F * PX;
    private static final float Z_MIN = 2.5F * PX;
    private static final float Z_MAX = 13.5F * PX;
    private static final float U_MIN = 1.0F / 64.0F;
    private static final float U_MAX = 21.0F / 64.0F;
    private static final float V_MIN = 11.0F / 64.0F;
    private static final float V_MAX = 31.0F / 64.0F;

    public CoffeeChairBlockEntityRenderer(BlockEntityRendererProvider.Context context) {
    }

    @Override
    public void render(CoffeeChairBlockEntity entity, float tickDelta, PoseStack matrices,
                       MultiBufferSource vertexConsumers, int light, int overlay) {
        if (!entity.hasDecoration()) {
            return;
        }
        BlockState state = entity.getBlockState();
        Direction facing = state.getValue(CoffeeChairBlock.FACING);

        matrices.pushPose();
        matrices.translate(0.5F, 0.0F, 0.5F);
        matrices.mulPose(Axis.YP.rotationDegrees(180.0F - facing.toYRot()));
        matrices.translate(-0.5F, 0.0F, -0.5F);

        RenderType layerType = RenderType.entityNoOutline(Sheets.BANNER_SHEET);
        VertexConsumer consumer = vertexConsumers.getBuffer(layerType);
        TextureAtlasSprite baseSprite = ModelBakery.BANNER_BASE.sprite();
        drawTopQuad(matrices.last(), consumer, baseSprite, entity.getBaseColor(), SURFACE_Y, light, overlay);

        List<Pair<Holder<BannerPattern>, DyeColor>> patterns = entity.getPatterns();
        int count = Math.min(16, Math.max(0, patterns.size() - 1));
        for (int i = 0; i < count; i++) {
            Pair<Holder<BannerPattern>, DyeColor> layer = patterns.get(i + 1);
            var keyOpt = layer.getFirst().unwrapKey();
            if (keyOpt.isPresent()) {
                TextureAtlasSprite sprite = Sheets.getBannerMaterial(keyOpt.get()).sprite();
                drawTopQuad(matrices.last(), consumer, sprite, layer.getSecond(),
                        SURFACE_Y + (i + 1) * LAYER_STEP, light, overlay);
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

    private static void drawTopQuad(PoseStack.Pose entry, VertexConsumer consumer, TextureAtlasSprite sprite,
                                    DyeColor color, float y, int light, int overlay) {
        float[] c = color.getTextureDiffuseColors();
        float u0 = interpU(sprite, U_MIN);
        float u1 = interpU(sprite, U_MAX);
        float v0 = interpV(sprite, V_MIN);
        float v1 = interpV(sprite, V_MAX);
        Matrix4f pos = entry.pose();
        Matrix3f norm = entry.normal();
        consumer.vertex(pos, X_MIN, y, Z_MIN).color(c[0], c[1], c[2], 1.0F).uv(u0, v0).overlayCoords(overlay).uv2(light).normal(norm, 0.0F, 1.0F, 0.0F).endVertex();
        consumer.vertex(pos, X_MIN, y, Z_MAX).color(c[0], c[1], c[2], 1.0F).uv(u0, v1).overlayCoords(overlay).uv2(light).normal(norm, 0.0F, 1.0F, 0.0F).endVertex();
        consumer.vertex(pos, X_MAX, y, Z_MAX).color(c[0], c[1], c[2], 1.0F).uv(u1, v1).overlayCoords(overlay).uv2(light).normal(norm, 0.0F, 1.0F, 0.0F).endVertex();
        consumer.vertex(pos, X_MAX, y, Z_MIN).color(c[0], c[1], c[2], 1.0F).uv(u1, v0).overlayCoords(overlay).uv2(light).normal(norm, 0.0F, 1.0F, 0.0F).endVertex();
    }
}
