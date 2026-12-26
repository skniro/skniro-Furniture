package com.skniro.skniro_furniture.client.renderer;

import com.mojang.datafixers.util.Pair;
import net.minecraft.block.entity.BannerBlockEntity;
import net.minecraft.block.entity.BannerPattern;
import net.minecraft.item.BlockItem;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtElement;
import net.minecraft.nbt.NbtList;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.DyeColor;
import org.jetbrains.annotations.Nullable;

import java.util.List;

/** Resolved banner decoration read from an ItemStack's BlockEntityTag NBT. */
public record ItemBannerDecoration(DyeColor baseColor, List<Pair<RegistryEntry<BannerPattern>, DyeColor>> patterns) {
    @Nullable
    public static ItemBannerDecoration of(ItemStack stack, DyeColor fallbackBaseColor) {
        NbtCompound beTag = BlockItem.getBlockEntityNbt(stack);
        if (beTag == null) {
            return null;
        }
        boolean hasBase = beTag.contains("Base", NbtElement.NUMBER_TYPE);
        boolean hasPatterns = beTag.contains(BannerBlockEntity.PATTERNS_KEY, NbtElement.LIST_TYPE);
        if (!hasBase && !hasPatterns) {
            return null;
        }
        DyeColor base = hasBase ? DyeColor.byId(beTag.getInt("Base")) : fallbackBaseColor;
        NbtList list = hasPatterns ? beTag.getList(BannerBlockEntity.PATTERNS_KEY, NbtElement.COMPOUND_TYPE) : new NbtList();
        return new ItemBannerDecoration(base, BannerBlockEntity.getPatternsFromNbt(base, list));
    }
}
