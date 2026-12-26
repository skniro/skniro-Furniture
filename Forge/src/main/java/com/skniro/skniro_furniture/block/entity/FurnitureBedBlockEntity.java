package com.skniro.skniro_furniture.block.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.state.BlockState;

public class FurnitureBedBlockEntity extends AbstractBannerDecoratedBlockEntity {
    private final DyeColor blockColor;

    public FurnitureBedBlockEntity(BlockPos pos, BlockState state) {
        this(pos, state, DyeColor.WHITE);
    }

    public FurnitureBedBlockEntity(BlockPos pos, BlockState state, DyeColor baseColor) {
        super(FurnitureBlockEntityType.Bed_BLOCK_ENTITY.get(), pos, state);
        this.blockColor = baseColor;
    }

    @Override
    public DyeColor getFallbackBaseColor() {
        return this.blockColor;
    }
}
