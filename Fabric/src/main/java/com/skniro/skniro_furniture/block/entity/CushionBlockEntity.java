package com.skniro.skniro_furniture.block.entity;

import com.skniro.skniro_furniture.block.init.CushionBlock;
import net.minecraft.block.BlockState;
import net.minecraft.util.DyeColor;
import net.minecraft.util.math.BlockPos;

public class CushionBlockEntity extends AbstractBannerDecoratedBlockEntity {
    public CushionBlockEntity(BlockPos pos, BlockState state) {
        super(FurnitureBlockEntityType.Cushion_BLOCK_ENTITY, pos, state);
    }

    @Override
    public DyeColor getFallbackBaseColor() {
        if (this.getCachedState().getBlock() instanceof CushionBlock cushion) {
            return cushion.getColor();
        }
        return DyeColor.WHITE;
    }
}
