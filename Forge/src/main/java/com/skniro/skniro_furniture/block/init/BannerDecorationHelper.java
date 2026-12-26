package com.skniro.skniro_furniture.block.init;

import com.skniro.skniro_furniture.block.entity.AbstractBannerDecoratedBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.ListTag;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BannerItem;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BannerBlockEntity;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

import java.util.List;

public final class BannerDecorationHelper {
    private BannerDecorationHelper() {
    }

    public static InteractionResult onUseWithBanner(ItemStack stack, Level world, BlockPos pos, BlockState state, Player player) {
        if (!(stack.getItem() instanceof BannerItem bannerItem) || bannerItem.getBlock() instanceof BannerDecoratedBlock) {
            return InteractionResult.PASS;
        }
        if (!(state.getBlock() instanceof BannerDecoratedBlock decorated)) {
            return InteractionResult.PASS;
        }
        if (!world.isClientSide) {
            DyeColor baseColor = bannerItem.getColor();
            ListTag patterns = BannerBlockEntity.getItemPatterns(stack);
            Component customName = stack.hasCustomHoverName() ? stack.getHoverName() : null;
            for (BlockPos targetPos : decorated.getDecorationPositions(world, pos, state)) {
                BlockEntity be = world.getBlockEntity(targetPos);
                if (be instanceof AbstractBannerDecoratedBlockEntity entity) {
                    entity.setDecoration(baseColor, patterns, customName);
                }
            }
            if (!player.getAbilities().instabuild) {
                stack.shrink(1);
            }
            world.playSound(null, pos, SoundEvents.BOOK_PAGE_TURN, SoundSource.BLOCKS, 0.8F, 1.0F);
        }
        return InteractionResult.sidedSuccess(world.isClientSide);
    }

    public static boolean clearIfDecorated(Level world, BlockPos pos, List<BlockPos> positions) {
        boolean anyDecorated = false;
        for (BlockPos targetPos : positions) {
            BlockEntity be = world.getBlockEntity(targetPos);
            if (be instanceof AbstractBannerDecoratedBlockEntity entity && entity.hasDecoration()) {
                anyDecorated = true;
                break;
            }
        }
        if (!anyDecorated) {
            return false;
        }
        if (!world.isClientSide) {
            for (BlockPos targetPos : positions) {
                BlockEntity be = world.getBlockEntity(targetPos);
                if (be instanceof AbstractBannerDecoratedBlockEntity entity) {
                    entity.setDecoration(null, null, null);
                }
            }
            world.playSound(null, pos, SoundEvents.WOOL_BREAK, SoundSource.BLOCKS, 0.7F, 1.2F);
        }
        return true;
    }
}
