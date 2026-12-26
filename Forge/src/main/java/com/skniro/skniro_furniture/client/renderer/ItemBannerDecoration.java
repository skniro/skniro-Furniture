package com.skniro.skniro_furniture.client.renderer;

import com.mojang.datafixers.util.Pair;
import net.minecraft.core.Holder;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BannerBlockEntity;
import net.minecraft.world.level.block.entity.BannerPattern;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public record ItemBannerDecoration(DyeColor baseColor, List<Pair<Holder<BannerPattern>, DyeColor>> patterns) {
    @Nullable
    public static ItemBannerDecoration of(ItemStack stack, DyeColor fallbackBaseColor) {
        CompoundTag beTag = BlockItem.getBlockEntityData(stack);
        if (beTag == null) {
            return null;
        }
        boolean hasBase = beTag.contains("Base", Tag.TAG_ANY_NUMERIC);
        boolean hasPatterns = beTag.contains(BannerBlockEntity.TAG_PATTERNS, Tag.TAG_LIST);
        if (!hasBase && !hasPatterns) {
            return null;
        }
        DyeColor base = hasBase ? DyeColor.byId(beTag.getInt("Base")) : fallbackBaseColor;
        ListTag list = hasPatterns ? beTag.getList(BannerBlockEntity.TAG_PATTERNS, Tag.TAG_COMPOUND) : new ListTag();
        return new ItemBannerDecoration(base, BannerBlockEntity.createPatterns(base, list));
    }
}
