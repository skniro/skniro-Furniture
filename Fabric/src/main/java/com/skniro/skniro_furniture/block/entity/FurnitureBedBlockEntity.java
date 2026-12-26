package com.skniro.skniro_furniture.block.entity;

import com.skniro.skniro_furniture.block.init.FurnitureBedBlock;
import net.minecraft.block.BlockState;
import net.minecraft.util.DyeColor;
import net.minecraft.util.math.BlockPos;

public class FurnitureBedBlockEntity extends AbstractBannerDecoratedBlockEntity {
    public FurnitureBedBlockEntity(BlockPos pos, BlockState state) {
        super(FurnitureBlockEntityType.Bed_BLOCK_ENTITY, pos, state);
    }

    @Override
    protected DyeColor getDefaultColor() {
        return this.getCachedState().getBlock() instanceof FurnitureBedBlock bed ? bed.getColor() : DyeColor.WHITE;
    }
}
