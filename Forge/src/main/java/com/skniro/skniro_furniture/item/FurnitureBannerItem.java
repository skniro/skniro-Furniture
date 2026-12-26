package com.skniro.skniro_furniture.item;

import com.skniro.skniro_furniture.block.init.CoffeeChairBlock;
import com.skniro.skniro_furniture.block.init.CushionBlock;
import com.skniro.skniro_furniture.block.init.FurnitureBedBlock;
import net.minecraft.world.item.BannerItem;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

public class FurnitureBannerItem extends BannerItem {
    public FurnitureBannerItem(Block block, Item.Properties settings) {
        super(block, block, settings);
    }

    @Override
    public DyeColor getColor() {
        Block block = this.getBlock();
        if (block instanceof FurnitureBedBlock bed) {
            return bed.getColor();
        }
        if (block instanceof CushionBlock cushion) {
            return cushion.getColor();
        }
        if (block instanceof CoffeeChairBlock chair) {
            return chair.getColor();
        }
        return DyeColor.WHITE;
    }

    @Nullable
    @Override
    protected BlockState getPlacementState(BlockPlaceContext context) {
        BlockState state = this.getBlock().getStateForPlacement(context);
        return state != null && this.canPlace(context, state) ? state : null;
    }
}
