package com.skniro.skniro_furniture.mixin;

import com.skniro.skniro_furniture.block.init.BannerDecoratedBlock;
import com.skniro.skniro_furniture.block.init.FurnitureBedBlock;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.LoomScreen;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.block.entity.BannerBlockEntityRenderer;
import net.minecraft.client.util.SpriteIdentifier;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.component.type.BannerPatternsComponent;
import net.minecraft.item.BannerItem;
import net.minecraft.item.ItemStack;
import net.minecraft.util.DyeColor;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LoomScreen.class)
public class LoomScreenMixin {
    @Shadow
    private ItemStack banner;

    @Redirect(
            method = "drawBackground",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/render/block/entity/BannerBlockEntityRenderer;renderCanvas(Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;IILnet/minecraft/client/model/ModelPart;Lnet/minecraft/client/util/SpriteIdentifier;ZLnet/minecraft/util/DyeColor;Lnet/minecraft/component/type/BannerPatternsComponent;)V"
            )
    )
    private void skniroFurniture$skipVanillaPreview(MatrixStack matrices, VertexConsumerProvider vertexConsumers,
                                                    int light, int overlay, ModelPart canvas,
                                                    SpriteIdentifier baseSprite, boolean isBanner,
                                                    DyeColor color, BannerPatternsComponent patterns) {
        ItemStack preview = this.skniroFurniture$previewStack();
        if (preview.getItem() instanceof BannerItem bannerItem && bannerItem.getBlock() instanceof BannerDecoratedBlock) {
            return;
        }
        BannerBlockEntityRenderer.renderCanvas(matrices, vertexConsumers, light, overlay, canvas, baseSprite, isBanner, color, patterns);
    }

    @Inject(method = "drawBackground", at = @At("RETURN"))
    private void skniroFurniture$renderFurniturePreview(DrawContext context, float delta, int mouseX, int mouseY, CallbackInfo ci) {
        ItemStack preview = this.skniroFurniture$previewStack();
        if (!(preview.getItem() instanceof BannerItem bannerItem) || !(bannerItem.getBlock() instanceof BannerDecoratedBlock)) {
            return;
        }
        float scale = bannerItem.getBlock() instanceof FurnitureBedBlock ? 0.85F : 1.25F;
        HandledScreenAccessor accessor = (HandledScreenAccessor) (Object) this;
        context.getMatrices().push();
        context.getMatrices().translate(accessor.skniroFurniture$getX() + 141.0F,
                accessor.skniroFurniture$getY() + 18.0F, 200.0F);
        context.getMatrices().scale(scale, scale, 1.0F);
        context.drawItem(preview, 0, 0);
        context.getMatrices().pop();
    }

    private ItemStack skniroFurniture$previewStack() {
        ItemStack result = ((LoomScreen) (Object) this).getScreenHandler().getOutputSlot().getStack();
        return result.isEmpty() ? this.banner : result;
    }
}
