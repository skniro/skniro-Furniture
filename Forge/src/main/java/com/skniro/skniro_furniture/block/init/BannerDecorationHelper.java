package com.skniro.skniro_furniture.block.init;

import com.skniro.skniro_furniture.block.entity.AbstractBannerDecoratedBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BannerPatternItem;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.DyeItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BannerPattern;
import net.minecraft.world.level.block.entity.BannerPatternLayers;
import net.minecraft.world.level.block.state.BlockState;

import java.util.List;
import java.util.function.Consumer;

public final class BannerDecorationHelper {
    private static final int MAX_PATTERNS = 6;

    private BannerDecorationHelper() {
    }

    public static ItemInteractionResult useItemOn(ItemStack stack, Level world, BlockPos pos, BlockState state,
                                                  Player player, InteractionHand hand) {
        if (!(state.getBlock() instanceof BannerDecoratedBlock holder)) {
            return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
        }
        if (stack.isEmpty()) {
            return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
        }

        List<BlockPos> positions = holder.getDecorationPositions(world, pos, state);

        if (stack.getItem() instanceof DyeItem dyeItem) {
            if (!world.isClientSide()) {
                DyeColor dyeColor = dyeItem.getDyeColor();
                apply(world, positions, be -> be.setBaseColor(dyeColor));
                world.playSound(null, pos, SoundEvents.DYE_USE, SoundSource.BLOCKS, 1.0F, 1.0F);
                stack.consume(1, player);
            }
            return ItemInteractionResult.SUCCESS;
        }

        if (stack.getItem() instanceof BannerPatternItem patternItem) {
            InteractionHand otherHand = hand == InteractionHand.MAIN_HAND ? InteractionHand.OFF_HAND : InteractionHand.MAIN_HAND;
            ItemStack otherStack = player.getItemInHand(otherHand);
            if (otherStack.getItem() instanceof DyeItem dyeItem) {
                if (!world.isClientSide()) {
                    var registry = world.registryAccess().registryOrThrow(Registries.BANNER_PATTERN);
                    var it = registry.getTagOrEmpty(patternItem.getBannerPattern()).iterator();
                    if (it.hasNext()) {
                        Holder<BannerPattern> pattern = it.next();
                        DyeColor layerColor = dyeItem.getDyeColor();
                        apply(world, positions, be -> {
                            if (be.getPatterns().layers().size() < MAX_PATTERNS) {
                                BannerPatternLayers layers = new BannerPatternLayers.Builder()
                                        .addAll(be.getPatterns())
                                        .add(pattern, layerColor)
                                        .build();
                                be.setPatterns(layers);
                            }
                        });
                        world.playSound(null, pos, SoundEvents.DYE_USE, SoundSource.BLOCKS, 1.0F, 1.0F);
                        otherStack.consume(1, player);
                    }
                }
                return ItemInteractionResult.SUCCESS;
            }
        }

        return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
    }

    public static boolean hasDecorations(Level world, List<BlockPos> positions) {
        for (BlockPos pos : positions) {
            if (world.getBlockEntity(pos) instanceof AbstractBannerDecoratedBlockEntity be && be.isDecorated()) {
                return true;
            }
        }
        return false;
    }

    public static boolean clearIfDecorated(Level world, BlockPos soundPos, List<BlockPos> positions) {
        if (!hasDecorations(world, positions)) {
            return false;
        }
        if (!world.isClientSide()) {
            apply(world, positions, AbstractBannerDecoratedBlockEntity::clearDecorations);
            world.playSound(null, soundPos, SoundEvents.WOOL_PLACE, SoundSource.BLOCKS, 1.0F, 1.0F);
        }
        return true;
    }

    private static void apply(Level world, List<BlockPos> positions, Consumer<AbstractBannerDecoratedBlockEntity> action) {
        for (BlockPos pos : positions) {
            if (world.getBlockEntity(pos) instanceof AbstractBannerDecoratedBlockEntity be) {
                action.accept(be);
            }
        }
    }
}
