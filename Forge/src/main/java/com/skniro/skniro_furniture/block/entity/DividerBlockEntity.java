package com.skniro.skniro_furniture.block.entity;

import com.skniro.skniro_furniture.block.init.DividerBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.state.BlockState;

public class DividerBlockEntity extends AbstractBannerDecoratedBlockEntity {
    public DividerBlockEntity(BlockPos pos, BlockState state) {
        super(FurnitureBlockEntityType.Divider_BLOCK_ENTITY.get(), pos, state);
    }

    @Override
    public DyeColor getFallbackBaseColor() {
        if (this.getBlockState().getBlock() instanceof DividerBlock divider) {
            return divider.getColor();
        }
        return DyeColor.WHITE;
    }
}
