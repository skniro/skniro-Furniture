package com.skniro.skniro_furniture.block.entity;

import com.skniro.skniro_furniture.block.init.CoffeeChairBlock;
import net.minecraft.block.BlockState;
import net.minecraft.util.DyeColor;
import net.minecraft.util.math.BlockPos;

public class CoffeeChairBlockEntity extends AbstractBannerDecoratedBlockEntity {
    public CoffeeChairBlockEntity(BlockPos pos, BlockState state) {
        super(FurnitureBlockEntityType.CoffeeChair_BLOCK_ENTITY, pos, state);
    }

    @Override
    protected DyeColor getDefaultColor() {
        return this.getCachedState().getBlock() instanceof CoffeeChairBlock chair
                ? chair.getColor()
                : DyeColor.WHITE;
    }
}
