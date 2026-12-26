package com.skniro.skniro_furniture.block.init;

import com.skniro.skniro_furniture.block.entity.AbstractBannerDecoratedBlockEntity;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BannerPattern;
import net.minecraft.component.type.BannerPatternsComponent;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.BannerPatternItem;
import net.minecraft.item.DyeItem;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.DyeColor;
import net.minecraft.util.Hand;
import net.minecraft.util.ItemActionResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

import java.util.List;
import java.util.function.Consumer;

/** Shared dye/banner interaction logic for {@link BannerDecoratedBlock}s. */
public final class BannerDecorationHelper {
    private static final int MAX_PATTERNS = 6;

    private BannerDecorationHelper() {
    }

    public static ItemActionResult onUseWithItem(ItemStack stack, World world, BlockPos pos, BlockState state,
                                                 PlayerEntity player, Hand hand) {
        if (!(state.getBlock() instanceof BannerDecoratedBlock holder)) {
            return ItemActionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
        }
        if (stack.isEmpty()) {
            return ItemActionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
        }

        List<BlockPos> positions = holder.getDecorationPositions(world, pos, state);

        if (stack.getItem() instanceof DyeItem dyeItem) {
            if (!world.isClient()) {
                DyeColor dyeColor = dyeItem.getColor();
                apply(world, positions, be -> be.setBaseColor(dyeColor));
                world.playSound(null, pos, SoundEvents.ITEM_DYE_USE, SoundCategory.BLOCKS, 1.0F, 1.0F);
                stack.decrementUnlessCreative(1, player);
            }
            return ItemActionResult.SUCCESS;
        }

        if (stack.getItem() instanceof BannerPatternItem patternItem) {
            Hand otherHand = hand == Hand.MAIN_HAND ? Hand.OFF_HAND : Hand.MAIN_HAND;
            ItemStack otherStack = player.getStackInHand(otherHand);
            if (otherStack.getItem() instanceof DyeItem dyeItem) {
                if (!world.isClient()) {
                    var registry = world.getRegistryManager().get(RegistryKeys.BANNER_PATTERN);
                    var it = registry.iterateEntries(patternItem.getPattern()).iterator();
                    if (it.hasNext()) {
                        RegistryEntry<BannerPattern> pattern = it.next();
                        DyeColor layerColor = dyeItem.getColor();
                        apply(world, positions, be -> {
                            if (be.getPatterns().layers().size() < MAX_PATTERNS) {
                                BannerPatternsComponent layers = new BannerPatternsComponent.Builder()
                                        .addAll(be.getPatterns())
                                        .add(pattern, layerColor)
                                        .build();
                                be.setPatterns(layers);
                            }
                        });
                        world.playSound(null, pos, SoundEvents.ITEM_DYE_USE, SoundCategory.BLOCKS, 1.0F, 1.0F);
                        otherStack.decrementUnlessCreative(1, player);
                    }
                }
                return ItemActionResult.SUCCESS;
            }
        }

        return ItemActionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
    }

    public static boolean hasDecorations(World world, List<BlockPos> positions) {
        for (BlockPos pos : positions) {
            if (world.getBlockEntity(pos) instanceof AbstractBannerDecoratedBlockEntity be && be.isDecorated()) {
                return true;
            }
        }
        return false;
    }

    public static boolean clearIfDecorated(World world, BlockPos soundPos, List<BlockPos> positions) {
        if (!hasDecorations(world, positions)) {
            return false;
        }
        if (!world.isClient()) {
            apply(world, positions, AbstractBannerDecoratedBlockEntity::clearDecorations);
            world.playSound(null, soundPos, SoundEvents.BLOCK_WOOL_PLACE, SoundCategory.BLOCKS, 1.0F, 1.0F);
        }
        return true;
    }

    private static void apply(World world, List<BlockPos> positions, Consumer<AbstractBannerDecoratedBlockEntity> action) {
        for (BlockPos pos : positions) {
            if (world.getBlockEntity(pos) instanceof AbstractBannerDecoratedBlockEntity be) {
                action.accept(be);
            }
        }
    }
}
