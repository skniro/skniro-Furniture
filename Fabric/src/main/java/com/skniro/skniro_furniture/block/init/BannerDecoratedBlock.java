package com.skniro.skniro_furniture.block.init;

import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

import java.util.List;

/**
 * Marker interface for furniture blocks whose surfaces can hold a player-applied banner decoration.
 */
public interface BannerDecoratedBlock {
    List<BlockPos> getDecorationPositions(World world, BlockPos pos, BlockState state);
}
