package com.skniro.skniro_furniture.block.entity;

import net.minecraft.block.BlockState;
import net.minecraft.util.DyeColor;
import net.minecraft.util.math.BlockPos;

public class FurnitureBedBlockEntity extends AbstractBannerDecoratedBlockEntity {
    private final DyeColor blockColor;

    public FurnitureBedBlockEntity(BlockPos pos, BlockState state) {
        this(pos, state, DyeColor.WHITE);
    }

    public FurnitureBedBlockEntity(BlockPos pos, BlockState state, DyeColor baseColor) {
        super(FurnitureBlockEntityType.Bed_BLOCK_ENTITY, pos, state);
        this.blockColor = baseColor;
    }

    @Override
    public DyeColor getFallbackBaseColor() {
        return this.blockColor;
    }
}
