package com.skniro.skniro_furniture.block.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import com.skniro.skniro_furniture.block.entity.FurnitureBedBlockEntity;
import com.skniro.skniro_furniture.block.init.FurnitureBedBlock;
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
import net.minecraft.world.level.block.state.properties.BedPart;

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

    public FurnitureBedBlockEntityRenderer(BlockEntityRendererProvider.Context context) {
    }

    @Override
    public void render(FurnitureBedBlockEntity entity, float tickDelta, PoseStack poseStack,
                       MultiBufferSource bufferSource, int light, int overlay) {
        if (!entity.isDecorated()) {
            return;
        }
        BlockState blockState = entity.getBlockState();
        Direction facing = blockState.getValue(FurnitureBedBlock.FACING);
        BedPart part = blockState.getValue(FurnitureBedBlock.PART);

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

        drawSheet(poseStack.last(), consumer, baseSprite, baseColor, part, SHEET_Y, light);
        BannerPatternLayers patterns = entity.getPatterns();
        int count = Math.min(patterns.layers().size(), MAX_RENDERED_LAYERS);
        for (int i = 0; i < count; i++) {
            BannerPatternLayers.Layer layer = patterns.layers().get(i);
            TextureAtlasSprite sprite = Sheets.getBannerMaterial(layer.pattern()).sprite();
            int color = 0xFF000000 | layer.color().getTextureDiffuseColor();
            drawSheet(poseStack.last(), consumer, sprite, color, part, SHEET_Y + (i + 1) * LAYER_STEP, light);
        }
        poseStack.popPose();
    }

    private static float lerpU(TextureAtlasSprite sprite, float frac) {
        return sprite.getU0() + frac * (sprite.getU1() - sprite.getU0());
    }

    private static float lerpV(TextureAtlasSprite sprite, float frac) {
        return sprite.getV0() + frac * (sprite.getV1() - sprite.getV0());
    }

    private static void drawSheet(PoseStack.Pose pose, VertexConsumer consumer, TextureAtlasSprite sprite, int argb, BedPart part, float y, int light) {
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
        vertex(pose, consumer, WIDTH_MIN, y, zMin, uLeft, vMin, argb, light);
        vertex(pose, consumer, WIDTH_MIN, y, zMax, uLeft, vMax, argb, light);
        vertex(pose, consumer, WIDTH_MAX, y, zMax, uRight, vMax, argb, light);
        vertex(pose, consumer, WIDTH_MAX, y, zMin, uRight, vMin, argb, light);
    }

    private static void vertex(PoseStack.Pose pose, VertexConsumer consumer, float x, float y, float z, float u, float v, int argb, int light) {
        consumer.addVertex(pose, x, y, z)
                .setColor(argb)
                .setUv(u, v)
                .setOverlay(OverlayTexture.NO_OVERLAY)
                .setLight(light)
                .setNormal(pose, 0.0F, 1.0F, 0.0F);
    }
}
