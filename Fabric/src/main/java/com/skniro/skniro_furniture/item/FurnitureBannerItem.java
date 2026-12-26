package com.skniro.skniro_furniture.item;

import com.skniro.skniro_furniture.block.init.CoffeeChairBlock;
import com.skniro.skniro_furniture.block.init.CushionBlock;
import com.skniro.skniro_furniture.block.init.FurnitureBedBlock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.item.BannerItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.util.DyeColor;

/**
 * A banner item that wraps furniture blocks implementing {@link com.skniro.skniro_furniture.block.init.BannerDecoratedBlock}.
 */
public class FurnitureBannerItem extends BannerItem {
    public FurnitureBannerItem(Block block, Item.Settings settings) {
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

    @Override
    protected BlockState getPlacementState(ItemPlacementContext context) {
        BlockState state = this.getBlock().getPlacementState(context);
        return state != null && this.canPlace(context, state) ? state : null;
    }
}
