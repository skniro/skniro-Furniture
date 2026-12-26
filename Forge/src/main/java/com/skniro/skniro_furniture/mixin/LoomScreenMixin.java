package com.skniro.skniro_furniture.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.datafixers.util.Pair;
import com.skniro.skniro_furniture.block.init.BannerDecoratedBlock;
import com.skniro.skniro_furniture.block.init.FurnitureBedBlock;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.LoomScreen;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BannerRenderer;
import net.minecraft.client.resources.model.Material;
import net.minecraft.core.Holder;
import net.minecraft.world.item.BannerItem;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BannerPattern;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

@Mixin(LoomScreen.class)
public class LoomScreenMixin {
    @Shadow
    private ItemStack bannerStack;

    @Redirect(
            method = "renderBg",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/renderer/blockentity/BannerRenderer;renderPatterns(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;IILnet/minecraft/client/model/geom/ModelPart;Lnet/minecraft/client/resources/model/Material;ZLjava/util/List;)V"
            )
    )
    private void skniroFurniture$skipVanillaPreview(PoseStack poseStack, MultiBufferSource bufferSource,
                                                    int packedLight, int packedOverlay, ModelPart flagPart,
                                                    Material baseMaterial, boolean isBanner,
                                                    List<Pair<Holder<BannerPattern>, DyeColor>> patterns) {
        ItemStack preview = this.skniroFurniture$previewStack();
        if (preview.getItem() instanceof BannerItem banner && banner.getBlock() instanceof BannerDecoratedBlock) {
            return;
        }
        BannerRenderer.renderPatterns(poseStack, bufferSource, packedLight, packedOverlay, flagPart, baseMaterial, isBanner, patterns);
    }

    @Inject(method = "renderBg", at = @At("RETURN"))
    private void skniroFurniture$renderFurniturePreview(GuiGraphics graphics, float partialTick, int mouseX, int mouseY, CallbackInfo ci) {
        ItemStack preview = this.skniroFurniture$previewStack();
        if (!(preview.getItem() instanceof BannerItem banner) || !(banner.getBlock() instanceof BannerDecoratedBlock)) {
            return;
        }
        float scale = banner.getBlock() instanceof FurnitureBedBlock ? 0.85F : 1.25F;
        AbstractContainerScreenAccessor accessor = (AbstractContainerScreenAccessor) (Object) this;
        graphics.pose().pushPose();
        graphics.pose().translate(accessor.skniroFurniture$getLeftPos() + 141.0F,
                accessor.skniroFurniture$getTopPos() + 18.0F, 200.0F);
        graphics.pose().scale(scale, scale, 1.0F);
        graphics.renderItem(preview, 0, 0);
        graphics.pose().popPose();
    }

    private ItemStack skniroFurniture$previewStack() {
        ItemStack result = ((LoomScreen) (Object) this).getMenu().getResultSlot().getItem();
        return result.isEmpty() ? this.bannerStack : result;
    }
}
