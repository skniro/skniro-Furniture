package com.skniro.skniro_furniture.block.entity;

import com.skniro.skniro_furniture.block.init.DividerBlock;
import net.minecraft.block.BlockState;
import net.minecraft.util.DyeColor;
import net.minecraft.util.math.BlockPos;

public class DividerBlockEntity extends AbstractBannerDecoratedBlockEntity {
    public DividerBlockEntity(BlockPos pos, BlockState state) {
        super(FurnitureBlockEntityType.Divider_BLOCK_ENTITY, pos, state);
    }

    @Override
    protected DyeColor getDefaultColor() {
        return this.getCachedState().getBlock() instanceof DividerBlock divider ? divider.getColor() : DyeColor.WHITE;
    }
}
