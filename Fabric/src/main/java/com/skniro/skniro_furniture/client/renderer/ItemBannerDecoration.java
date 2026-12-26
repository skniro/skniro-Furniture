package com.skniro.skniro_furniture.client.renderer;

import com.skniro.skniro_furniture.item.FurnitureBannerItem;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.BannerPatternsComponent;
import net.minecraft.item.ItemStack;
import net.minecraft.util.DyeColor;
import org.jetbrains.annotations.Nullable;

/** The banner data carried by a decorated furniture item (beds, dividers, cushions, coffee chairs). */
public record ItemBannerDecoration(int baseColor, BannerPatternsComponent patterns) {
    @Nullable
    public static ItemBannerDecoration of(ItemStack stack) {
        DyeColor fallback = stack.getItem() instanceof FurnitureBannerItem item ? item.getColor() : DyeColor.WHITE;
        return of(stack, fallback);
    }

    @Nullable
    public static ItemBannerDecoration of(ItemStack stack, DyeColor fallback) {
        boolean hasBaseOverride = stack.contains(DataComponentTypes.BASE_COLOR);
        BannerPatternsComponent patterns = stack.getOrDefault(DataComponentTypes.BANNER_PATTERNS, BannerPatternsComponent.DEFAULT);
        if (!hasBaseOverride && patterns.layers().isEmpty()) {
            return null;
        }
        DyeColor color = stack.get(DataComponentTypes.BASE_COLOR);
        if (color == null) {
            color = fallback;
        }
        return new ItemBannerDecoration(0xFF000000 | color.getEntityColor(), patterns);
    }
}
