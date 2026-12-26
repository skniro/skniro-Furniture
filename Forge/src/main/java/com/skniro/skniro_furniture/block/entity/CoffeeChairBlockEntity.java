package com.skniro.skniro_furniture.block.entity;

import com.skniro.skniro_furniture.block.init.CoffeeChairBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.state.BlockState;

public class CoffeeChairBlockEntity extends AbstractBannerDecoratedBlockEntity {
    public CoffeeChairBlockEntity(BlockPos pos, BlockState state) {
        super(FurnitureBlockEntityType.CoffeeChair_BLOCK_ENTITY.get(), pos, state);
    }

    @Override
    public DyeColor getFallbackBaseColor() {
        if (this.getBlockState().getBlock() instanceof CoffeeChairBlock chair) {
            return chair.getColor();
        }
        return DyeColor.WHITE;
    }
}
