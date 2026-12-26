package com.skniro.skniro_furniture.block.init;

import com.skniro.skniro_furniture.block.entity.AbstractBannerDecoratedBlockEntity;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BannerBlockEntity;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.BannerItem;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtList;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.DyeColor;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

import java.util.List;

public final class BannerDecorationHelper {
    private BannerDecorationHelper() {
    }

    public static ActionResult onUseWithBanner(ItemStack stack, World world, BlockPos pos, BlockState state, PlayerEntity player) {
        if (!(stack.getItem() instanceof BannerItem bannerItem) || bannerItem.getBlock() instanceof BannerDecoratedBlock) {
            return ActionResult.PASS;
        }
        if (!(state.getBlock() instanceof BannerDecoratedBlock decorated)) {
            return ActionResult.PASS;
        }
        if (!world.isClient) {
            DyeColor baseColor = bannerItem.getColor();
            NbtList patterns = BannerBlockEntity.getPatternListNbt(stack);
            Text customName = stack.hasCustomName() ? stack.getName() : null;
            for (BlockPos targetPos : decorated.getDecorationPositions(world, pos, state)) {
                BlockEntity be = world.getBlockEntity(targetPos);
                if (be instanceof AbstractBannerDecoratedBlockEntity entity) {
                    entity.setDecoration(baseColor, patterns, customName);
                }
            }
            if (!player.getAbilities().creativeMode) {
                stack.decrement(1);
            }
            world.playSound(null, pos, SoundEvents.ITEM_BOOK_PAGE_TURN, SoundCategory.BLOCKS, 0.8F, 1.0F);
        }
        return ActionResult.SUCCESS;
    }

    public static boolean clearIfDecorated(World world, BlockPos pos, List<BlockPos> positions) {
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
        if (!world.isClient) {
            for (BlockPos targetPos : positions) {
                BlockEntity be = world.getBlockEntity(targetPos);
                if (be instanceof AbstractBannerDecoratedBlockEntity entity) {
                    entity.setDecoration(null, null, null);
                }
            }
            world.playSound(null, pos, SoundEvents.BLOCK_WOOL_BREAK, SoundCategory.BLOCKS, 0.7F, 1.2F);
        }
        return true;
    }
}
