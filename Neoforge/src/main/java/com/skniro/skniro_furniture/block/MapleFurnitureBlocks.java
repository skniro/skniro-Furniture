package com.skniro.skniro_furniture.block;

import com.skniro.skniro_furniture.Furniture;
import com.skniro.skniro_furniture.block.init.*;
import com.skniro.skniro_furniture.item.FurnitureBannerItem;
import com.skniro.skniro_furniture.item.FurnitureItems;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.BannerItem;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;
import java.util.function.ToIntFunction;

public class MapleFurnitureBlocks {
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(BuiltInRegistries.BLOCK, Furniture.MOD_ID);

    // OAK Cushion Blocks
    public static final Supplier<Block> CUSHION_OAK_WHITE = registerBlock("oak_white_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)));
    public static final Supplier<Block> CUSHION_OAK_ORANGE = registerBlock("oak_orange_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)));
    public static final Supplier<Block> CUSHION_OAK_MAGENTA = registerBlock("oak_magenta_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)));
    public static final Supplier<Block> CUSHION_OAK_LIGHT_BLUE = registerBlock("oak_light_blue_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)));
    public static final Supplier<Block> CUSHION_OAK_YELLOW = registerBlock("oak_yellow_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)));
    public static final Supplier<Block> CUSHION_OAK_LIME = registerBlock("oak_lime_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)));
    public static final Supplier<Block> CUSHION_OAK_PINK = registerBlock("oak_pink_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)));
    public static final Supplier<Block> CUSHION_OAK_GRAY = registerBlock("oak_gray_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)));
    public static final Supplier<Block> CUSHION_OAK_LIGHT_GRAY = registerBlock("oak_light_gray_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)));
    public static final Supplier<Block> CUSHION_OAK_CYAN = registerBlock("oak_cyan_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)));
    public static final Supplier<Block> CUSHION_OAK_PURPLE = registerBlock("oak_purple_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)));
    public static final Supplier<Block> CUSHION_OAK_BLUE = registerBlock("oak_blue_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)));
    public static final Supplier<Block> CUSHION_OAK_BROWN = registerBlock("oak_brown_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)));
    public static final Supplier<Block> CUSHION_OAK_GREEN = registerBlock("oak_green_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)));
    public static final Supplier<Block> CUSHION_OAK_RED = registerBlock("oak_red_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)));
    public static final Supplier<Block> CUSHION_OAK_BLACK = registerBlock("oak_black_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)));


    // SPRUCE Cushion Blocks
    public static final Supplier<Block> CUSHION_SPRUCE_WHITE = registerBlock("spruce_white_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SPRUCE_PLANKS)));
    public static final Supplier<Block> CUSHION_SPRUCE_ORANGE = registerBlock("spruce_orange_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SPRUCE_PLANKS)));
    public static final Supplier<Block> CUSHION_SPRUCE_MAGENTA = registerBlock("spruce_magenta_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SPRUCE_PLANKS)));
    public static final Supplier<Block> CUSHION_SPRUCE_LIGHT_BLUE = registerBlock("spruce_light_blue_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SPRUCE_PLANKS)));
    public static final Supplier<Block> CUSHION_SPRUCE_YELLOW = registerBlock("spruce_yellow_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SPRUCE_PLANKS)));
    public static final Supplier<Block> CUSHION_SPRUCE_LIME = registerBlock("spruce_lime_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SPRUCE_PLANKS)));
    public static final Supplier<Block> CUSHION_SPRUCE_PINK = registerBlock("spruce_pink_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SPRUCE_PLANKS)));
    public static final Supplier<Block> CUSHION_SPRUCE_GRAY = registerBlock("spruce_gray_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SPRUCE_PLANKS)));
    public static final Supplier<Block> CUSHION_SPRUCE_LIGHT_GRAY = registerBlock("spruce_light_gray_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SPRUCE_PLANKS)));
    public static final Supplier<Block> CUSHION_SPRUCE_CYAN = registerBlock("spruce_cyan_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SPRUCE_PLANKS)));
    public static final Supplier<Block> CUSHION_SPRUCE_PURPLE = registerBlock("spruce_purple_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SPRUCE_PLANKS)));
    public static final Supplier<Block> CUSHION_SPRUCE_BLUE = registerBlock("spruce_blue_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SPRUCE_PLANKS)));
    public static final Supplier<Block> CUSHION_SPRUCE_BROWN = registerBlock("spruce_brown_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SPRUCE_PLANKS)));
    public static final Supplier<Block> CUSHION_SPRUCE_GREEN = registerBlock("spruce_green_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SPRUCE_PLANKS)));
    public static final Supplier<Block> CUSHION_SPRUCE_RED = registerBlock("spruce_red_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SPRUCE_PLANKS)));
    public static final Supplier<Block> CUSHION_SPRUCE_BLACK = registerBlock("spruce_black_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SPRUCE_PLANKS)));

    // BIRCH Cushion Blocks
    public static final Supplier<Block> CUSHION_BIRCH_WHITE = registerBlock("birch_white_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BIRCH_PLANKS)));
    public static final Supplier<Block> CUSHION_BIRCH_ORANGE = registerBlock("birch_orange_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BIRCH_PLANKS)));
    public static final Supplier<Block> CUSHION_BIRCH_MAGENTA = registerBlock("birch_magenta_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BIRCH_PLANKS)));
    public static final Supplier<Block> CUSHION_BIRCH_LIGHT_BLUE = registerBlock("birch_light_blue_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BIRCH_PLANKS)));
    public static final Supplier<Block> CUSHION_BIRCH_YELLOW = registerBlock("birch_yellow_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BIRCH_PLANKS)));
    public static final Supplier<Block> CUSHION_BIRCH_LIME = registerBlock("birch_lime_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BIRCH_PLANKS)));
    public static final Supplier<Block> CUSHION_BIRCH_PINK = registerBlock("birch_pink_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BIRCH_PLANKS)));
    public static final Supplier<Block> CUSHION_BIRCH_GRAY = registerBlock("birch_gray_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BIRCH_PLANKS)));
    public static final Supplier<Block> CUSHION_BIRCH_LIGHT_GRAY = registerBlock("birch_light_gray_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BIRCH_PLANKS)));
    public static final Supplier<Block> CUSHION_BIRCH_CYAN = registerBlock("birch_cyan_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BIRCH_PLANKS)));
    public static final Supplier<Block> CUSHION_BIRCH_PURPLE = registerBlock("birch_purple_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BIRCH_PLANKS)));
    public static final Supplier<Block> CUSHION_BIRCH_BLUE = registerBlock("birch_blue_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BIRCH_PLANKS)));
    public static final Supplier<Block> CUSHION_BIRCH_BROWN = registerBlock("birch_brown_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BIRCH_PLANKS)));
    public static final Supplier<Block> CUSHION_BIRCH_GREEN = registerBlock("birch_green_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BIRCH_PLANKS)));
    public static final Supplier<Block> CUSHION_BIRCH_RED = registerBlock("birch_red_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BIRCH_PLANKS)));
    public static final Supplier<Block> CUSHION_BIRCH_BLACK = registerBlock("birch_black_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BIRCH_PLANKS)));

    // JUNGLE Cushion Blocks
    public static final Supplier<Block> CUSHION_JUNGLE_WHITE = registerBlock("jungle_white_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.JUNGLE_PLANKS)));
    public static final Supplier<Block> CUSHION_JUNGLE_ORANGE = registerBlock("jungle_orange_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.JUNGLE_PLANKS)));
    public static final Supplier<Block> CUSHION_JUNGLE_MAGENTA = registerBlock("jungle_magenta_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.JUNGLE_PLANKS)));
    public static final Supplier<Block> CUSHION_JUNGLE_LIGHT_BLUE = registerBlock("jungle_light_blue_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.JUNGLE_PLANKS)));
    public static final Supplier<Block> CUSHION_JUNGLE_YELLOW = registerBlock("jungle_yellow_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.JUNGLE_PLANKS)));
    public static final Supplier<Block> CUSHION_JUNGLE_LIME = registerBlock("jungle_lime_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.JUNGLE_PLANKS)));
    public static final Supplier<Block> CUSHION_JUNGLE_PINK = registerBlock("jungle_pink_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.JUNGLE_PLANKS)));
    public static final Supplier<Block> CUSHION_JUNGLE_GRAY = registerBlock("jungle_gray_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.JUNGLE_PLANKS)));
    public static final Supplier<Block> CUSHION_JUNGLE_LIGHT_GRAY = registerBlock("jungle_light_gray_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.JUNGLE_PLANKS)));
    public static final Supplier<Block> CUSHION_JUNGLE_CYAN = registerBlock("jungle_cyan_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.JUNGLE_PLANKS)));
    public static final Supplier<Block> CUSHION_JUNGLE_PURPLE = registerBlock("jungle_purple_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.JUNGLE_PLANKS)));
    public static final Supplier<Block> CUSHION_JUNGLE_BLUE = registerBlock("jungle_blue_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.JUNGLE_PLANKS)));
    public static final Supplier<Block> CUSHION_JUNGLE_BROWN = registerBlock("jungle_brown_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.JUNGLE_PLANKS)));
    public static final Supplier<Block> CUSHION_JUNGLE_GREEN = registerBlock("jungle_green_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.JUNGLE_PLANKS)));
    public static final Supplier<Block> CUSHION_JUNGLE_RED = registerBlock("jungle_red_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.JUNGLE_PLANKS)));
    public static final Supplier<Block> CUSHION_JUNGLE_BLACK = registerBlock("jungle_black_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.JUNGLE_PLANKS)));

    // ACACIA Cushion Blocks
    public static final Supplier<Block> CUSHION_ACACIA_WHITE = registerBlock("acacia_white_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.ACACIA_PLANKS)));
    public static final Supplier<Block> CUSHION_ACACIA_ORANGE = registerBlock("acacia_orange_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.ACACIA_PLANKS)));
    public static final Supplier<Block> CUSHION_ACACIA_MAGENTA = registerBlock("acacia_magenta_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.ACACIA_PLANKS)));
    public static final Supplier<Block> CUSHION_ACACIA_LIGHT_BLUE = registerBlock("acacia_light_blue_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.ACACIA_PLANKS)));
    public static final Supplier<Block> CUSHION_ACACIA_YELLOW = registerBlock("acacia_yellow_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.ACACIA_PLANKS)));
    public static final Supplier<Block> CUSHION_ACACIA_LIME = registerBlock("acacia_lime_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.ACACIA_PLANKS)));
    public static final Supplier<Block> CUSHION_ACACIA_PINK = registerBlock("acacia_pink_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.ACACIA_PLANKS)));
    public static final Supplier<Block> CUSHION_ACACIA_GRAY = registerBlock("acacia_gray_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.ACACIA_PLANKS)));
    public static final Supplier<Block> CUSHION_ACACIA_LIGHT_GRAY = registerBlock("acacia_light_gray_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.ACACIA_PLANKS)));
    public static final Supplier<Block> CUSHION_ACACIA_CYAN = registerBlock("acacia_cyan_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.ACACIA_PLANKS)));
    public static final Supplier<Block> CUSHION_ACACIA_PURPLE = registerBlock("acacia_purple_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.ACACIA_PLANKS)));
    public static final Supplier<Block> CUSHION_ACACIA_BLUE = registerBlock("acacia_blue_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.ACACIA_PLANKS)));
    public static final Supplier<Block> CUSHION_ACACIA_BROWN = registerBlock("acacia_brown_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.ACACIA_PLANKS)));
    public static final Supplier<Block> CUSHION_ACACIA_GREEN = registerBlock("acacia_green_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.ACACIA_PLANKS)));
    public static final Supplier<Block> CUSHION_ACACIA_RED = registerBlock("acacia_red_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.ACACIA_PLANKS)));
    public static final Supplier<Block> CUSHION_ACACIA_BLACK = registerBlock("acacia_black_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.ACACIA_PLANKS)));

    // DARK OAK Cushion Blocks
    public static final Supplier<Block> CUSHION_DARK_OAK_WHITE = registerBlock("dark_oak_white_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DARK_OAK_PLANKS)));
    public static final Supplier<Block> CUSHION_DARK_OAK_ORANGE = registerBlock("dark_oak_orange_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DARK_OAK_PLANKS)));
    public static final Supplier<Block> CUSHION_DARK_OAK_MAGENTA = registerBlock("dark_oak_magenta_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DARK_OAK_PLANKS)));
    public static final Supplier<Block> CUSHION_DARK_OAK_LIGHT_BLUE = registerBlock("dark_oak_light_blue_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DARK_OAK_PLANKS)));
    public static final Supplier<Block> CUSHION_DARK_OAK_YELLOW = registerBlock("dark_oak_yellow_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DARK_OAK_PLANKS)));
    public static final Supplier<Block> CUSHION_DARK_OAK_LIME = registerBlock("dark_oak_lime_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DARK_OAK_PLANKS)));
    public static final Supplier<Block> CUSHION_DARK_OAK_PINK = registerBlock("dark_oak_pink_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DARK_OAK_PLANKS)));
    public static final Supplier<Block> CUSHION_DARK_OAK_GRAY = registerBlock("dark_oak_gray_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DARK_OAK_PLANKS)));
    public static final Supplier<Block> CUSHION_DARK_OAK_LIGHT_GRAY = registerBlock("dark_oak_light_gray_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DARK_OAK_PLANKS)));
    public static final Supplier<Block> CUSHION_DARK_OAK_CYAN = registerBlock("dark_oak_cyan_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DARK_OAK_PLANKS)));
    public static final Supplier<Block> CUSHION_DARK_OAK_PURPLE = registerBlock("dark_oak_purple_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DARK_OAK_PLANKS)));
    public static final Supplier<Block> CUSHION_DARK_OAK_BLUE = registerBlock("dark_oak_blue_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DARK_OAK_PLANKS)));
    public static final Supplier<Block> CUSHION_DARK_OAK_BROWN = registerBlock("dark_oak_brown_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DARK_OAK_PLANKS)));
    public static final Supplier<Block> CUSHION_DARK_OAK_GREEN = registerBlock("dark_oak_green_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DARK_OAK_PLANKS)));
    public static final Supplier<Block> CUSHION_DARK_OAK_RED = registerBlock("dark_oak_red_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DARK_OAK_PLANKS)));
    public static final Supplier<Block> CUSHION_DARK_OAK_BLACK = registerBlock("dark_oak_black_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DARK_OAK_PLANKS)));


    // CRIMSON Cushion Blocks
    public static final Supplier<Block> CUSHION_CRIMSON_WHITE = registerBlock("crimson_white_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CRIMSON_PLANKS)));
    public static final Supplier<Block> CUSHION_CRIMSON_ORANGE = registerBlock("crimson_orange_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CRIMSON_PLANKS)));
    public static final Supplier<Block> CUSHION_CRIMSON_MAGENTA = registerBlock("crimson_magenta_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CRIMSON_PLANKS)));
    public static final Supplier<Block> CUSHION_CRIMSON_LIGHT_BLUE = registerBlock("crimson_light_blue_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CRIMSON_PLANKS)));
    public static final Supplier<Block> CUSHION_CRIMSON_YELLOW = registerBlock("crimson_yellow_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CRIMSON_PLANKS)));
    public static final Supplier<Block> CUSHION_CRIMSON_LIME = registerBlock("crimson_lime_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CRIMSON_PLANKS)));
    public static final Supplier<Block> CUSHION_CRIMSON_PINK = registerBlock("crimson_pink_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CRIMSON_PLANKS)));
    public static final Supplier<Block> CUSHION_CRIMSON_GRAY = registerBlock("crimson_gray_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CRIMSON_PLANKS)));
    public static final Supplier<Block> CUSHION_CRIMSON_LIGHT_GRAY = registerBlock("crimson_light_gray_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CRIMSON_PLANKS)));
    public static final Supplier<Block> CUSHION_CRIMSON_CYAN = registerBlock("crimson_cyan_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CRIMSON_PLANKS)));
    public static final Supplier<Block> CUSHION_CRIMSON_PURPLE = registerBlock("crimson_purple_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CRIMSON_PLANKS)));
    public static final Supplier<Block> CUSHION_CRIMSON_BLUE = registerBlock("crimson_blue_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CRIMSON_PLANKS)));
    public static final Supplier<Block> CUSHION_CRIMSON_BROWN = registerBlock("crimson_brown_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CRIMSON_PLANKS)));
    public static final Supplier<Block> CUSHION_CRIMSON_GREEN = registerBlock("crimson_green_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CRIMSON_PLANKS)));
    public static final Supplier<Block> CUSHION_CRIMSON_RED = registerBlock("crimson_red_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CRIMSON_PLANKS)));
    public static final Supplier<Block> CUSHION_CRIMSON_BLACK = registerBlock("crimson_black_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CRIMSON_PLANKS)));

    // WARPED Cushion Blocks
    public static final Supplier<Block> CUSHION_WARPED_WHITE = registerBlock("warped_white_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WARPED_PLANKS)));
    public static final Supplier<Block> CUSHION_WARPED_ORANGE = registerBlock("warped_orange_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WARPED_PLANKS)));
    public static final Supplier<Block> CUSHION_WARPED_MAGENTA = registerBlock("warped_magenta_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WARPED_PLANKS)));
    public static final Supplier<Block> CUSHION_WARPED_LIGHT_BLUE = registerBlock("warped_light_blue_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WARPED_PLANKS)));
    public static final Supplier<Block> CUSHION_WARPED_YELLOW = registerBlock("warped_yellow_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WARPED_PLANKS)));
    public static final Supplier<Block> CUSHION_WARPED_LIME = registerBlock("warped_lime_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WARPED_PLANKS)));
    public static final Supplier<Block> CUSHION_WARPED_PINK = registerBlock("warped_pink_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WARPED_PLANKS)));
    public static final Supplier<Block> CUSHION_WARPED_GRAY = registerBlock("warped_gray_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WARPED_PLANKS)));
    public static final Supplier<Block> CUSHION_WARPED_LIGHT_GRAY = registerBlock("warped_light_gray_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WARPED_PLANKS)));
    public static final Supplier<Block> CUSHION_WARPED_CYAN = registerBlock("warped_cyan_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WARPED_PLANKS)));
    public static final Supplier<Block> CUSHION_WARPED_PURPLE = registerBlock("warped_purple_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WARPED_PLANKS)));
    public static final Supplier<Block> CUSHION_WARPED_BLUE = registerBlock("warped_blue_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WARPED_PLANKS)));
    public static final Supplier<Block> CUSHION_WARPED_BROWN = registerBlock("warped_brown_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WARPED_PLANKS)));
    public static final Supplier<Block> CUSHION_WARPED_GREEN = registerBlock("warped_green_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WARPED_PLANKS)));
    public static final Supplier<Block> CUSHION_WARPED_RED = registerBlock("warped_red_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WARPED_PLANKS)));
    public static final Supplier<Block> CUSHION_WARPED_BLACK = registerBlock("warped_black_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WARPED_PLANKS)));

    // MANGROVE Cushion Blocks
    public static final Supplier<Block> CUSHION_MANGROVE_WHITE = registerBlock("mangrove_white_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.MANGROVE_PLANKS)));
    public static final Supplier<Block> CUSHION_MANGROVE_ORANGE = registerBlock("mangrove_orange_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.MANGROVE_PLANKS)));
    public static final Supplier<Block> CUSHION_MANGROVE_MAGENTA = registerBlock("mangrove_magenta_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.MANGROVE_PLANKS)));
    public static final Supplier<Block> CUSHION_MANGROVE_LIGHT_BLUE = registerBlock("mangrove_light_blue_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.MANGROVE_PLANKS)));
    public static final Supplier<Block> CUSHION_MANGROVE_YELLOW = registerBlock("mangrove_yellow_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.MANGROVE_PLANKS)));
    public static final Supplier<Block> CUSHION_MANGROVE_LIME = registerBlock("mangrove_lime_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.MANGROVE_PLANKS)));
    public static final Supplier<Block> CUSHION_MANGROVE_PINK = registerBlock("mangrove_pink_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.MANGROVE_PLANKS)));
    public static final Supplier<Block> CUSHION_MANGROVE_GRAY = registerBlock("mangrove_gray_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.MANGROVE_PLANKS)));
    public static final Supplier<Block> CUSHION_MANGROVE_LIGHT_GRAY = registerBlock("mangrove_light_gray_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.MANGROVE_PLANKS)));
    public static final Supplier<Block> CUSHION_MANGROVE_CYAN = registerBlock("mangrove_cyan_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.MANGROVE_PLANKS)));
    public static final Supplier<Block> CUSHION_MANGROVE_PURPLE = registerBlock("mangrove_purple_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.MANGROVE_PLANKS)));
    public static final Supplier<Block> CUSHION_MANGROVE_BLUE = registerBlock("mangrove_blue_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.MANGROVE_PLANKS)));
    public static final Supplier<Block> CUSHION_MANGROVE_BROWN = registerBlock("mangrove_brown_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.MANGROVE_PLANKS)));
    public static final Supplier<Block> CUSHION_MANGROVE_GREEN = registerBlock("mangrove_green_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.MANGROVE_PLANKS)));
    public static final Supplier<Block> CUSHION_MANGROVE_RED = registerBlock("mangrove_red_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.MANGROVE_PLANKS)));
    public static final Supplier<Block> CUSHION_MANGROVE_BLACK = registerBlock("mangrove_black_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.MANGROVE_PLANKS)));

    // CHERRY Cushion Blocks
    public static final Supplier<Block> CUSHION_CHERRY_WHITE = registerBlock("cherry_white_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_PLANKS)));
    public static final Supplier<Block> CUSHION_CHERRY_ORANGE = registerBlock("cherry_orange_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_PLANKS)));
    public static final Supplier<Block> CUSHION_CHERRY_MAGENTA = registerBlock("cherry_magenta_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_PLANKS)));
    public static final Supplier<Block> CUSHION_CHERRY_LIGHT_BLUE = registerBlock("cherry_light_blue_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_PLANKS)));
    public static final Supplier<Block> CUSHION_CHERRY_YELLOW = registerBlock("cherry_yellow_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_PLANKS)));
    public static final Supplier<Block> CUSHION_CHERRY_LIME = registerBlock("cherry_lime_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_PLANKS)));
    public static final Supplier<Block> CUSHION_CHERRY_PINK = registerBlock("cherry_pink_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_PLANKS)));
    public static final Supplier<Block> CUSHION_CHERRY_GRAY = registerBlock("cherry_gray_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_PLANKS)));
    public static final Supplier<Block> CUSHION_CHERRY_LIGHT_GRAY = registerBlock("cherry_light_gray_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_PLANKS)));
    public static final Supplier<Block> CUSHION_CHERRY_CYAN = registerBlock("cherry_cyan_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_PLANKS)));
    public static final Supplier<Block> CUSHION_CHERRY_PURPLE = registerBlock("cherry_purple_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_PLANKS)));
    public static final Supplier<Block> CUSHION_CHERRY_BLUE = registerBlock("cherry_blue_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_PLANKS)));
    public static final Supplier<Block> CUSHION_CHERRY_BROWN = registerBlock("cherry_brown_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_PLANKS)));
    public static final Supplier<Block> CUSHION_CHERRY_GREEN = registerBlock("cherry_green_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_PLANKS)));
    public static final Supplier<Block> CUSHION_CHERRY_RED = registerBlock("cherry_red_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_PLANKS)));
    public static final Supplier<Block> CUSHION_CHERRY_BLACK = registerBlock("cherry_black_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_PLANKS)));

    // BAMBOO Cushion Blocks
    public static final Supplier<Block> CUSHION_BAMBOO_WHITE = registerBlock("bamboo_white_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BAMBOO_PLANKS)));
    public static final Supplier<Block> CUSHION_BAMBOO_ORANGE = registerBlock("bamboo_orange_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BAMBOO_PLANKS)));
    public static final Supplier<Block> CUSHION_BAMBOO_MAGENTA = registerBlock("bamboo_magenta_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BAMBOO_PLANKS)));
    public static final Supplier<Block> CUSHION_BAMBOO_LIGHT_BLUE = registerBlock("bamboo_light_blue_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BAMBOO_PLANKS)));
    public static final Supplier<Block> CUSHION_BAMBOO_YELLOW = registerBlock("bamboo_yellow_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BAMBOO_PLANKS)));
    public static final Supplier<Block> CUSHION_BAMBOO_LIME = registerBlock("bamboo_lime_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BAMBOO_PLANKS)));
    public static final Supplier<Block> CUSHION_BAMBOO_PINK = registerBlock("bamboo_pink_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BAMBOO_PLANKS)));
    public static final Supplier<Block> CUSHION_BAMBOO_GRAY = registerBlock("bamboo_gray_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BAMBOO_PLANKS)));
    public static final Supplier<Block> CUSHION_BAMBOO_LIGHT_GRAY = registerBlock("bamboo_light_gray_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BAMBOO_PLANKS)));
    public static final Supplier<Block> CUSHION_BAMBOO_CYAN = registerBlock("bamboo_cyan_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BAMBOO_PLANKS)));
    public static final Supplier<Block> CUSHION_BAMBOO_PURPLE = registerBlock("bamboo_purple_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BAMBOO_PLANKS)));
    public static final Supplier<Block> CUSHION_BAMBOO_BLUE = registerBlock("bamboo_blue_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BAMBOO_PLANKS)));
    public static final Supplier<Block> CUSHION_BAMBOO_BROWN = registerBlock("bamboo_brown_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BAMBOO_PLANKS)));
    public static final Supplier<Block> CUSHION_BAMBOO_GREEN = registerBlock("bamboo_green_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BAMBOO_PLANKS)));
    public static final Supplier<Block> CUSHION_BAMBOO_RED = registerBlock("bamboo_red_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BAMBOO_PLANKS)));
    public static final Supplier<Block> CUSHION_BAMBOO_BLACK = registerBlock("bamboo_black_cushion",
            ()-> new CushionBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BAMBOO_PLANKS)));


    // Table Blocks
    public static final Supplier<Block> TABLE_OAK = registerBlock("oak_table",
            ()-> new TableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).noOcclusion()));
    public static final Supplier<Block> TABLE_SPRUCE = registerBlock("spruce_table",
            ()-> new TableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SPRUCE_PLANKS).noOcclusion()));
    public static final Supplier<Block> TABLE_BIRCH = registerBlock("birch_table",
            ()-> new TableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BIRCH_PLANKS).noOcclusion()));
    public static final Supplier<Block> TABLE_JUNGLE = registerBlock("jungle_table",
            ()-> new TableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.JUNGLE_PLANKS).noOcclusion()));
    public static final Supplier<Block> TABLE_ACACIA = registerBlock("acacia_table",
            ()-> new TableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.ACACIA_PLANKS).noOcclusion()));
    public static final Supplier<Block> TABLE_DARK_OAK = registerBlock("dark_oak_table",
            ()-> new TableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DARK_OAK_PLANKS).noOcclusion()));
    public static final Supplier<Block> TABLE_CRIMSON = registerBlock("crimson_table",
            ()-> new TableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CRIMSON_PLANKS).noOcclusion()));
    public static final Supplier<Block> TABLE_WARPED = registerBlock("warped_table",
            ()-> new TableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WARPED_PLANKS).noOcclusion()));
    public static final Supplier<Block> TABLE_MANGROVE = registerBlock("mangrove_table",
            ()-> new TableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.MANGROVE_PLANKS).noOcclusion()));
    public static final Supplier<Block> TABLE_BAMBOO = registerBlock("bamboo_table",
            ()-> new TableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BAMBOO_PLANKS).noOcclusion()));
    public static final Supplier<Block> TABLE_CHERRY = registerBlock("cherry_table",
            ()-> new TableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_PLANKS).noOcclusion()));

    //WindowBlockSetType.OAK),
    public static final Supplier<Block> Window_WOOD_OAK = registerBlock("oak_wood_window",
            ()-> new WindowBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).noOcclusion(), BlockSetType.OAK));
    public static final Supplier<Block> Window_WOOD_BIRCH = registerBlock("birch_wood_window",
            ()-> new WindowBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BIRCH_PLANKS).noOcclusion(),BlockSetType.WARPED));
    public static final Supplier<Block> Window_WOOD_SPRUCE = registerBlock("spruce_wood_window",
            ()-> new WindowBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SPRUCE_PLANKS).noOcclusion(), BlockSetType.SPRUCE));
    public static final Supplier<Block> Window_WOOD_JUNGLE = registerBlock("jungle_wood_window",
            ()-> new WindowBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.JUNGLE_PLANKS).noOcclusion(), BlockSetType.JUNGLE));
    public static final Supplier<Block> Window_WOOD_DARK_OAK = registerBlock("dark_oak_wood_window",
            ()-> new WindowBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DARK_OAK_PLANKS).noOcclusion(), BlockSetType.DARK_OAK));
    public static final Supplier<Block> Window_WOOD_ACACIA = registerBlock("acacia_wood_window",
            ()-> new WindowBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.ACACIA_PLANKS).noOcclusion(),BlockSetType.ACACIA));
    public static final Supplier<Block> Window_WOOD_MANGROVE = registerBlock("mangrove_wood_window",
            ()-> new WindowBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.MANGROVE_PLANKS).noOcclusion(), BlockSetType.MANGROVE));
    public static final Supplier<Block> Window_WOOD_CHERRY = registerBlock("cherry_wood_window",
            ()-> new WindowBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_PLANKS).noOcclusion(), BlockSetType.CHERRY));
    public static final Supplier<Block> Window_WOOD_BAMBOO = registerBlock("bamboo_wood_window",
            ()-> new WindowBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BAMBOO_PLANKS).noOcclusion(), BlockSetType.BAMBOO));
    public static final Supplier<Block> Window_WOOD_CRIMSON = registerBlock("crimson_wood_window",
            ()-> new WindowBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CRIMSON_PLANKS).noOcclusion(), BlockSetType.CRIMSON));
    public static final Supplier<Block> Window_WOOD_WARPED = registerBlock("warped_wood_window",
            ()-> new WindowBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WARPED_PLANKS).noOcclusion(),BlockSetType.WARPED));
    public static final Supplier<Block> Window_PLANK_OAK = registerBlock("oak_plank_window",
            ()-> new WindowBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).noOcclusion(),BlockSetType.OAK));
    public static final Supplier<Block> Window_PLANK_BIRCH = registerBlock("birch_plank_window",
            ()-> new WindowBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BIRCH_PLANKS).noOcclusion(), BlockSetType.BIRCH));
    public static final Supplier<Block> Window_PLANK_SPRUCE = registerBlock("spruce_plank_window",
            ()-> new WindowBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SPRUCE_PLANKS).noOcclusion(), BlockSetType.SPRUCE));
    public static final Supplier<Block> Window_PLANK_JUNGLE = registerBlock("jungle_plank_window",
            ()-> new WindowBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.JUNGLE_PLANKS).noOcclusion(), BlockSetType.JUNGLE));
    public static final Supplier<Block> Window_PLANK_DARK_OAK = registerBlock("dark_oak_plank_window",
            ()-> new WindowBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DARK_OAK_PLANKS).noOcclusion(), BlockSetType.DARK_OAK));
    public static final Supplier<Block> Window_PLANK_ACACIA = registerBlock("acacia_plank_window",
            ()-> new WindowBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.ACACIA_PLANKS).noOcclusion(),BlockSetType.ACACIA));
    public static final Supplier<Block> Window_PLANK_MANGROVE = registerBlock("mangrove_plank_window",
            ()-> new WindowBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.MANGROVE_PLANKS).noOcclusion(), BlockSetType.MANGROVE));
    public static final Supplier<Block> Window_PLANK_CHERRY = registerBlock("cherry_plank_window",
            ()-> new WindowBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_PLANKS).noOcclusion(), BlockSetType.CHERRY));
    public static final Supplier<Block> Window_PLANK_BAMBOO = registerBlock("bamboo_plank_window",
            ()-> new WindowBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BAMBOO_PLANKS).noOcclusion(), BlockSetType.BAMBOO));
    public static final Supplier<Block> Window_PLANK_CRIMSON = registerBlock("crimson_plank_window",
            ()-> new WindowBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CRIMSON_PLANKS).noOcclusion(), BlockSetType.CRIMSON));
    public static final Supplier<Block> Window_PLANK_WARPED = registerBlock("warped_plank_window",
            ()-> new WindowBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WARPED_PLANKS).noOcclusion(), BlockSetType.WARPED));

    //Window Style2
    public static final Supplier<Block> Window_WOOD_OAK_STYLE2 = registerBlock("oak_wood_window_style2",
            ()-> new WindowBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).noOcclusion(), BlockSetType.OAK));
    public static final Supplier<Block> Window_WOOD_BIRCH_STYLE2 = registerBlock("birch_wood_window_style2",
            ()-> new WindowBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BIRCH_PLANKS).noOcclusion(), BlockSetType.BIRCH));
    public static final Supplier<Block> Window_WOOD_SPRUCE_STYLE2 = registerBlock("spruce_wood_window_style2",
            ()-> new WindowBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SPRUCE_PLANKS).noOcclusion(), BlockSetType.SPRUCE));
    public static final Supplier<Block> Window_WOOD_JUNGLE_STYLE2 = registerBlock("jungle_wood_window_style2",
            ()-> new WindowBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.JUNGLE_PLANKS).noOcclusion(), BlockSetType.JUNGLE));
    public static final Supplier<Block> Window_WOOD_DARK_OAK_STYLE2 = registerBlock("dark_oak_wood_window_style2",
            ()-> new WindowBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DARK_OAK_PLANKS).noOcclusion(), BlockSetType.DARK_OAK));
    public static final Supplier<Block> Window_WOOD_ACACIA_STYLE2 = registerBlock("acacia_wood_window_style2",
            ()-> new WindowBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.ACACIA_PLANKS).noOcclusion(),BlockSetType.ACACIA));
    public static final Supplier<Block> Window_WOOD_MANGROVE_STYLE2 = registerBlock("mangrove_wood_window_style2",
            ()-> new WindowBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.MANGROVE_PLANKS).noOcclusion(), BlockSetType.MANGROVE));
    public static final Supplier<Block> Window_WOOD_CHERRY_STYLE2 = registerBlock("cherry_wood_window_style2",
            ()-> new WindowBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_PLANKS).noOcclusion(), BlockSetType.CHERRY));
    public static final Supplier<Block> Window_WOOD_BAMBOO_STYLE2 = registerBlock("bamboo_wood_window_style2",
            ()-> new WindowBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BAMBOO_PLANKS).noOcclusion(), BlockSetType.BAMBOO));
    public static final Supplier<Block> Window_WOOD_CRIMSON_STYLE2 = registerBlock("crimson_wood_window_style2",
            ()-> new WindowBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CRIMSON_PLANKS).noOcclusion(), BlockSetType.CRIMSON));
    public static final Supplier<Block> Window_WOOD_WARPED_STYLE2 = registerBlock("warped_wood_window_style2",
            ()-> new WindowBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WARPED_PLANKS).noOcclusion(), BlockSetType.WARPED));
    public static final Supplier<Block> Window_PLANK_OAK_STYLE2 = registerBlock("oak_plank_window_style2",
            ()-> new WindowBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).noOcclusion(),BlockSetType.OAK));
    public static final Supplier<Block> Window_PLANK_BIRCH_STYLE2 = registerBlock("birch_plank_window_style2",
            ()-> new WindowBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BIRCH_PLANKS).noOcclusion(), BlockSetType.BIRCH));
    public static final Supplier<Block> Window_PLANK_SPRUCE_STYLE2 = registerBlock("spruce_plank_window_style2",
            ()-> new WindowBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SPRUCE_PLANKS).noOcclusion(), BlockSetType.SPRUCE));
    public static final Supplier<Block> Window_PLANK_JUNGLE_STYLE2 = registerBlock("jungle_plank_window_style2",
            ()-> new WindowBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.JUNGLE_PLANKS).noOcclusion(), BlockSetType.JUNGLE));
    public static final Supplier<Block> Window_PLANK_DARK_OAK_STYLE2 = registerBlock("dark_oak_plank_window_style2",
            ()-> new WindowBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DARK_OAK_PLANKS).noOcclusion(), BlockSetType.DARK_OAK));
    public static final Supplier<Block> Window_PLANK_ACACIA_STYLE2 = registerBlock("acacia_plank_window_style2",
            ()-> new WindowBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.ACACIA_PLANKS).noOcclusion(),BlockSetType.ACACIA));
    public static final Supplier<Block> Window_PLANK_MANGROVE_STYLE2 = registerBlock("mangrove_plank_window_style2",
            ()-> new WindowBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.MANGROVE_PLANKS).noOcclusion(), BlockSetType.MANGROVE));
    public static final Supplier<Block> Window_PLANK_CHERRY_STYLE2 = registerBlock("cherry_plank_window_style2",
            ()-> new WindowBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_PLANKS).noOcclusion(), BlockSetType.CHERRY));
    public static final Supplier<Block> Window_PLANK_BAMBOO_STYLE2 = registerBlock("bamboo_plank_window_style2",
            ()-> new WindowBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BAMBOO_PLANKS).noOcclusion(), BlockSetType.BAMBOO));
    public static final Supplier<Block> Window_PLANK_CRIMSON_STYLE2 = registerBlock("crimson_plank_window_style2",
            ()-> new WindowBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CRIMSON_PLANKS).noOcclusion(), BlockSetType.CRIMSON));
    public static final Supplier<Block> Window_PLANK_WARPED_STYLE2 = registerBlock("warped_plank_window_style2",
            ()-> new WindowBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WARPED_PLANKS).noOcclusion(), BlockSetType.WARPED));

    // Coffee Table Blocks
    public static final Supplier<Block> Coffee_Table_WOOD_OAK = registerBlock("oak_wood_coffee_table",
            ()-> new TableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).noOcclusion()));
    public static final Supplier<Block> Coffee_Table_WOOD_BIRCH = registerBlock("birch_wood_coffee_table",
            ()-> new TableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BIRCH_PLANKS).noOcclusion()));
    public static final Supplier<Block> Coffee_Table_WOOD_SPRUCE = registerBlock("spruce_wood_coffee_table",
            ()-> new TableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SPRUCE_PLANKS).noOcclusion()));
    public static final Supplier<Block> Coffee_Table_WOOD_JUNGLE = registerBlock("jungle_wood_coffee_table",
            ()-> new TableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.JUNGLE_PLANKS).noOcclusion()));
    public static final Supplier<Block> Coffee_Table_WOOD_DARK_OAK = registerBlock("dark_oak_wood_coffee_table",
            ()-> new TableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DARK_OAK_PLANKS).noOcclusion()));
    public static final Supplier<Block> Coffee_Table_WOOD_ACACIA = registerBlock("acacia_wood_coffee_table",
            ()-> new TableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.ACACIA_PLANKS).noOcclusion()));
    public static final Supplier<Block> Coffee_Table_WOOD_MANGROVE = registerBlock("mangrove_wood_coffee_table",
            ()-> new TableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.MANGROVE_PLANKS).noOcclusion()));
    public static final Supplier<Block> Coffee_Table_WOOD_BAMBOO = registerBlock("bamboo_wood_coffee_table",
            ()-> new TableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.MANGROVE_PLANKS).noOcclusion()));
    public static final Supplier<Block> Coffee_Table_WOOD_CHERRY = registerBlock("cherry_wood_coffee_table",
            ()-> new TableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_PLANKS).noOcclusion()));
    public static final Supplier<Block> Coffee_Table_WOOD_CRIMSON = registerBlock("crimson_wood_coffee_table",
            ()-> new TableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CRIMSON_PLANKS).noOcclusion()));
    public static final Supplier<Block> Coffee_Table_WOOD_WARPED = registerBlock("warped_wood_coffee_table",
            ()-> new TableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WARPED_PLANKS).noOcclusion()));
    public static final Supplier<Block> Coffee_Table_PLANK_OAK = registerBlock("oak_plank_coffee_table",
            ()-> new TableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).noOcclusion()));
    public static final Supplier<Block> Coffee_Table_PLANK_BIRCH = registerBlock("birch_plank_coffee_table",
            ()-> new TableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BIRCH_PLANKS).noOcclusion()));
    public static final Supplier<Block> Coffee_Table_PLANK_SPRUCE = registerBlock("spruce_plank_coffee_table",
            ()-> new TableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SPRUCE_PLANKS).noOcclusion()));
    public static final Supplier<Block> Coffee_Table_PLANK_JUNGLE = registerBlock("jungle_plank_coffee_table",
            ()-> new TableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.JUNGLE_PLANKS).noOcclusion()));
    public static final Supplier<Block> Coffee_Table_PLANK_DARK_OAK = registerBlock("dark_oak_plank_coffee_table",
            ()-> new TableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DARK_OAK_PLANKS).noOcclusion()));
    public static final Supplier<Block> Coffee_Table_PLANK_ACACIA = registerBlock("acacia_plank_coffee_table",
            ()-> new TableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.ACACIA_PLANKS).noOcclusion()));
    public static final Supplier<Block> Coffee_Table_PLANK_MANGROVE = registerBlock("mangrove_plank_coffee_table",
            ()-> new TableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.MANGROVE_PLANKS).noOcclusion()));
    public static final Supplier<Block> Coffee_Table_PLANK_BAMBOO = registerBlock("bamboo_plank_coffee_table",
            ()-> new TableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.MANGROVE_PLANKS).noOcclusion()));
    public static final Supplier<Block> Coffee_Table_PLANK_CHERRY = registerBlock("cherry_plank_coffee_table",
            ()-> new TableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_PLANKS).noOcclusion()));
    public static final Supplier<Block> Coffee_Table_PLANK_CRIMSON = registerBlock("crimson_plank_coffee_table",
            ()-> new TableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CRIMSON_PLANKS).noOcclusion()));
    public static final Supplier<Block> Coffee_Table_PLANK_WARPED = registerBlock("warped_plank_coffee_table",
            ()-> new TableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WARPED_PLANKS).noOcclusion()));

    //Chair
    public static final Supplier<Block> Chair_WOOD_OAK = registerBlock("oak_wood_chair",
            ()-> new ChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).noOcclusion()));
    public static final Supplier<Block> Chair_WOOD_BIRCH = registerBlock("birch_wood_chair",
            ()-> new ChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BIRCH_PLANKS).noOcclusion()));
    public static final Supplier<Block> Chair_WOOD_SPRUCE = registerBlock("spruce_wood_chair",
            ()-> new ChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SPRUCE_PLANKS).noOcclusion()));
    public static final Supplier<Block> Chair_WOOD_JUNGLE = registerBlock("jungle_wood_chair",
            ()-> new ChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.JUNGLE_PLANKS).noOcclusion()));
    public static final Supplier<Block> Chair_WOOD_DARK_OAK = registerBlock("dark_oak_wood_chair",
            ()-> new ChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DARK_OAK_PLANKS).noOcclusion()));
    public static final Supplier<Block> Chair_WOOD_ACACIA = registerBlock("acacia_wood_chair",
            ()-> new ChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.ACACIA_PLANKS).noOcclusion()));
    public static final Supplier<Block> Chair_WOOD_MANGROVE = registerBlock("mangrove_wood_chair",
            ()-> new ChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.MANGROVE_PLANKS).noOcclusion()));
    public static final Supplier<Block> Chair_WOOD_BAMBOO = registerBlock("bamboo_wood_chair",
            ()-> new ChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.MANGROVE_PLANKS).noOcclusion()));
    public static final Supplier<Block> Chair_WOOD_CHERRY = registerBlock("cherry_wood_chair",
            ()-> new ChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_PLANKS).noOcclusion()));
    public static final Supplier<Block> Chair_WOOD_CRIMSON = registerBlock("crimson_wood_chair",
            ()-> new ChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CRIMSON_PLANKS).noOcclusion()));
    public static final Supplier<Block> Chair_WOOD_WARPED = registerBlock("warped_wood_chair",
            ()-> new ChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WARPED_PLANKS).noOcclusion()));
    public static final Supplier<Block> Chair_PLANK_OAK = registerBlock("oak_plank_chair",
            ()-> new ChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).noOcclusion()));
    public static final Supplier<Block> Chair_PLANK_BIRCH = registerBlock("birch_plank_chair",
            ()-> new ChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BIRCH_PLANKS).noOcclusion()));
    public static final Supplier<Block> Chair_PLANK_SPRUCE = registerBlock("spruce_plank_chair",
            ()-> new ChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SPRUCE_PLANKS).noOcclusion()));
    public static final Supplier<Block> Chair_PLANK_JUNGLE = registerBlock("jungle_plank_chair",
            ()-> new ChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.JUNGLE_PLANKS).noOcclusion()));
    public static final Supplier<Block> Chair_PLANK_DARK_OAK = registerBlock("dark_oak_plank_chair",
            ()-> new ChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DARK_OAK_PLANKS).noOcclusion()));
    public static final Supplier<Block> Chair_PLANK_ACACIA = registerBlock("acacia_plank_chair",
            ()-> new ChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.ACACIA_PLANKS).noOcclusion()));
    public static final Supplier<Block> Chair_PLANK_MANGROVE = registerBlock("mangrove_plank_chair",
            ()-> new ChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.MANGROVE_PLANKS).noOcclusion()));
    public static final Supplier<Block> Chair_PLANK_BAMBOO = registerBlock("bamboo_plank_chair",
            ()-> new ChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.MANGROVE_PLANKS).noOcclusion()));
    public static final Supplier<Block> Chair_PLANK_CHERRY = registerBlock("cherry_plank_chair",
            ()-> new ChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_PLANKS).noOcclusion()));
    public static final Supplier<Block> Chair_PLANK_CRIMSON = registerBlock("crimson_plank_chair",
            ()-> new ChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CRIMSON_PLANKS).noOcclusion()));
    public static final Supplier<Block> Chair_PLANK_WARPED = registerBlock("warped_plank_chair",
            ()-> new ChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WARPED_PLANKS).noOcclusion()));

    //End Table
    public static final Supplier<Block> END_TABLE_OAK = registerBlock("oak_end_table",
            ()-> new EndTableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).noOcclusion()));
    public static final Supplier<Block> END_TABLE_SPRUCE = registerBlock("spruce_end_table",
            ()-> new EndTableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SPRUCE_PLANKS).noOcclusion()));
    public static final Supplier<Block> END_TABLE_BIRCH = registerBlock("birch_end_table",
            ()-> new EndTableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BIRCH_PLANKS).noOcclusion()));
    public static final Supplier<Block> END_TABLE_JUNGLE = registerBlock("jungle_end_table",
            ()-> new EndTableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.JUNGLE_PLANKS).noOcclusion()));
    public static final Supplier<Block> END_TABLE_ACACIA = registerBlock("acacia_end_table",
            ()-> new EndTableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.ACACIA_PLANKS).noOcclusion()));
    public static final Supplier<Block> END_TABLE_DARK_OAK = registerBlock("dark_oak_end_table",
            ()-> new EndTableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DARK_OAK_PLANKS).noOcclusion()));
    public static final Supplier<Block> END_TABLE_CRIMSON = registerBlock("crimson_end_table",
            ()-> new EndTableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CRIMSON_PLANKS).noOcclusion()));
    public static final Supplier<Block> END_TABLE_WARPED = registerBlock("warped_end_table",
            ()-> new EndTableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WARPED_PLANKS).noOcclusion()));
    public static final Supplier<Block> END_TABLE_MANGROVE = registerBlock("mangrove_end_table",
            ()-> new EndTableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.MANGROVE_PLANKS).noOcclusion()));
    public static final Supplier<Block> END_TABLE_BAMBOO = registerBlock("bamboo_end_table",
            ()-> new EndTableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BAMBOO_PLANKS).noOcclusion()));
    public static final Supplier<Block> END_TABLE_CHERRY = registerBlock("cherry_end_table",
            ()-> new EndTableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_PLANKS).noOcclusion()));



    public static final Supplier<Block> OAK_PLANK_COFFEE_CHAIR_WHITE = registerBlock("oak_plank_coffee_chair_white",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).noOcclusion()));
    public static final Supplier<Block> OAK_PLANK_COFFEE_CHAIR_ORANGE = registerBlock("oak_plank_coffee_chair_orange",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).noOcclusion()));
    public static final Supplier<Block> OAK_PLANK_COFFEE_CHAIR_MAGENTA = registerBlock("oak_plank_coffee_chair_magenta",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).noOcclusion()));
    public static final Supplier<Block> OAK_PLANK_COFFEE_CHAIR_LIGHT_BLUE = registerBlock("oak_plank_coffee_chair_light_blue",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).noOcclusion()));
    public static final Supplier<Block> OAK_PLANK_COFFEE_CHAIR_YELLOW = registerBlock("oak_plank_coffee_chair_yellow",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).noOcclusion()));
    public static final Supplier<Block> OAK_PLANK_COFFEE_CHAIR_LIME = registerBlock("oak_plank_coffee_chair_lime",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).noOcclusion()));
    public static final Supplier<Block> OAK_PLANK_COFFEE_CHAIR_PINK = registerBlock("oak_plank_coffee_chair_pink",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).noOcclusion()));
    public static final Supplier<Block> OAK_PLANK_COFFEE_CHAIR_GRAY = registerBlock("oak_plank_coffee_chair_gray",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).noOcclusion()));
    public static final Supplier<Block> OAK_PLANK_COFFEE_CHAIR_LIGHT_GRAY = registerBlock("oak_plank_coffee_chair_light_gray",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).noOcclusion()));
    public static final Supplier<Block> OAK_PLANK_COFFEE_CHAIR_CYAN = registerBlock("oak_plank_coffee_chair_cyan",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).noOcclusion()));
    public static final Supplier<Block> OAK_PLANK_COFFEE_CHAIR_PURPLE = registerBlock("oak_plank_coffee_chair_purple",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).noOcclusion()));
    public static final Supplier<Block> OAK_PLANK_COFFEE_CHAIR_BLUE = registerBlock("oak_plank_coffee_chair_blue",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).noOcclusion()));
    public static final Supplier<Block> OAK_PLANK_COFFEE_CHAIR_BROWN = registerBlock("oak_plank_coffee_chair_brown",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).noOcclusion()));
    public static final Supplier<Block> OAK_PLANK_COFFEE_CHAIR_GREEN = registerBlock("oak_plank_coffee_chair_green",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).noOcclusion()));
    public static final Supplier<Block> OAK_PLANK_COFFEE_CHAIR_RED = registerBlock("oak_plank_coffee_chair_red",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).noOcclusion()));
    public static final Supplier<Block> OAK_PLANK_COFFEE_CHAIR_BLACK = registerBlock("oak_plank_coffee_chair_black",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).noOcclusion()));
    public static final Supplier<Block> SPRUCE_PLANK_COFFEE_CHAIR_WHITE = registerBlock("spruce_plank_coffee_chair_white",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SPRUCE_PLANKS).noOcclusion()));
    public static final Supplier<Block> SPRUCE_PLANK_COFFEE_CHAIR_ORANGE = registerBlock("spruce_plank_coffee_chair_orange",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SPRUCE_PLANKS).noOcclusion()));
    public static final Supplier<Block> SPRUCE_PLANK_COFFEE_CHAIR_MAGENTA = registerBlock("spruce_plank_coffee_chair_magenta",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SPRUCE_PLANKS).noOcclusion()));
    public static final Supplier<Block> SPRUCE_PLANK_COFFEE_CHAIR_LIGHT_BLUE = registerBlock("spruce_plank_coffee_chair_light_blue",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SPRUCE_PLANKS).noOcclusion()));
    public static final Supplier<Block> SPRUCE_PLANK_COFFEE_CHAIR_YELLOW = registerBlock("spruce_plank_coffee_chair_yellow",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SPRUCE_PLANKS).noOcclusion()));
    public static final Supplier<Block> SPRUCE_PLANK_COFFEE_CHAIR_LIME = registerBlock("spruce_plank_coffee_chair_lime",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SPRUCE_PLANKS).noOcclusion()));
    public static final Supplier<Block> SPRUCE_PLANK_COFFEE_CHAIR_PINK = registerBlock("spruce_plank_coffee_chair_pink",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SPRUCE_PLANKS).noOcclusion()));
    public static final Supplier<Block> SPRUCE_PLANK_COFFEE_CHAIR_GRAY = registerBlock("spruce_plank_coffee_chair_gray",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SPRUCE_PLANKS).noOcclusion()));
    public static final Supplier<Block> SPRUCE_PLANK_COFFEE_CHAIR_LIGHT_GRAY = registerBlock("spruce_plank_coffee_chair_light_gray",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SPRUCE_PLANKS).noOcclusion()));
    public static final Supplier<Block> SPRUCE_PLANK_COFFEE_CHAIR_CYAN = registerBlock("spruce_plank_coffee_chair_cyan",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SPRUCE_PLANKS).noOcclusion()));
    public static final Supplier<Block> SPRUCE_PLANK_COFFEE_CHAIR_PURPLE = registerBlock("spruce_plank_coffee_chair_purple",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SPRUCE_PLANKS).noOcclusion()));
    public static final Supplier<Block> SPRUCE_PLANK_COFFEE_CHAIR_BLUE = registerBlock("spruce_plank_coffee_chair_blue",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SPRUCE_PLANKS).noOcclusion()));
    public static final Supplier<Block> SPRUCE_PLANK_COFFEE_CHAIR_BROWN = registerBlock("spruce_plank_coffee_chair_brown",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SPRUCE_PLANKS).noOcclusion()));
    public static final Supplier<Block> SPRUCE_PLANK_COFFEE_CHAIR_GREEN = registerBlock("spruce_plank_coffee_chair_green",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SPRUCE_PLANKS).noOcclusion()));
    public static final Supplier<Block> SPRUCE_PLANK_COFFEE_CHAIR_RED = registerBlock("spruce_plank_coffee_chair_red",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SPRUCE_PLANKS).noOcclusion()));
    public static final Supplier<Block> SPRUCE_PLANK_COFFEE_CHAIR_BLACK = registerBlock("spruce_plank_coffee_chair_black",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SPRUCE_PLANKS).noOcclusion()));
    public static final Supplier<Block> BIRCH_PLANK_COFFEE_CHAIR_WHITE = registerBlock("birch_plank_coffee_chair_white",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BIRCH_PLANKS).noOcclusion()));
    public static final Supplier<Block> BIRCH_PLANK_COFFEE_CHAIR_ORANGE = registerBlock("birch_plank_coffee_chair_orange",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BIRCH_PLANKS).noOcclusion()));
    public static final Supplier<Block> BIRCH_PLANK_COFFEE_CHAIR_MAGENTA = registerBlock("birch_plank_coffee_chair_magenta",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BIRCH_PLANKS).noOcclusion()));
    public static final Supplier<Block> BIRCH_PLANK_COFFEE_CHAIR_LIGHT_BLUE = registerBlock("birch_plank_coffee_chair_light_blue",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BIRCH_PLANKS).noOcclusion()));
    public static final Supplier<Block> BIRCH_PLANK_COFFEE_CHAIR_YELLOW = registerBlock("birch_plank_coffee_chair_yellow",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BIRCH_PLANKS).noOcclusion()));
    public static final Supplier<Block> BIRCH_PLANK_COFFEE_CHAIR_LIME = registerBlock("birch_plank_coffee_chair_lime",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BIRCH_PLANKS).noOcclusion()));
    public static final Supplier<Block> BIRCH_PLANK_COFFEE_CHAIR_PINK = registerBlock("birch_plank_coffee_chair_pink",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BIRCH_PLANKS).noOcclusion()));
    public static final Supplier<Block> BIRCH_PLANK_COFFEE_CHAIR_GRAY = registerBlock("birch_plank_coffee_chair_gray",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BIRCH_PLANKS).noOcclusion()));
    public static final Supplier<Block> BIRCH_PLANK_COFFEE_CHAIR_LIGHT_GRAY = registerBlock("birch_plank_coffee_chair_light_gray",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BIRCH_PLANKS).noOcclusion()));
    public static final Supplier<Block> BIRCH_PLANK_COFFEE_CHAIR_CYAN = registerBlock("birch_plank_coffee_chair_cyan",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BIRCH_PLANKS).noOcclusion()));
    public static final Supplier<Block> BIRCH_PLANK_COFFEE_CHAIR_PURPLE = registerBlock("birch_plank_coffee_chair_purple",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BIRCH_PLANKS).noOcclusion()));
    public static final Supplier<Block> BIRCH_PLANK_COFFEE_CHAIR_BLUE = registerBlock("birch_plank_coffee_chair_blue",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BIRCH_PLANKS).noOcclusion()));
    public static final Supplier<Block> BIRCH_PLANK_COFFEE_CHAIR_BROWN = registerBlock("birch_plank_coffee_chair_brown",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BIRCH_PLANKS).noOcclusion()));
    public static final Supplier<Block> BIRCH_PLANK_COFFEE_CHAIR_GREEN = registerBlock("birch_plank_coffee_chair_green",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BIRCH_PLANKS).noOcclusion()));
    public static final Supplier<Block> BIRCH_PLANK_COFFEE_CHAIR_RED = registerBlock("birch_plank_coffee_chair_red",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BIRCH_PLANKS).noOcclusion()));
    public static final Supplier<Block> BIRCH_PLANK_COFFEE_CHAIR_BLACK = registerBlock("birch_plank_coffee_chair_black",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BIRCH_PLANKS).noOcclusion()));
    public static final Supplier<Block> JUNGLE_PLANK_COFFEE_CHAIR_WHITE = registerBlock("jungle_plank_coffee_chair_white",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.JUNGLE_PLANKS).noOcclusion()));
    public static final Supplier<Block> JUNGLE_PLANK_COFFEE_CHAIR_ORANGE = registerBlock("jungle_plank_coffee_chair_orange",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.JUNGLE_PLANKS).noOcclusion()));
    public static final Supplier<Block> JUNGLE_PLANK_COFFEE_CHAIR_MAGENTA = registerBlock("jungle_plank_coffee_chair_magenta",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.JUNGLE_PLANKS).noOcclusion()));
    public static final Supplier<Block> JUNGLE_PLANK_COFFEE_CHAIR_LIGHT_BLUE = registerBlock("jungle_plank_coffee_chair_light_blue",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.JUNGLE_PLANKS).noOcclusion()));
    public static final Supplier<Block> JUNGLE_PLANK_COFFEE_CHAIR_YELLOW = registerBlock("jungle_plank_coffee_chair_yellow",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.JUNGLE_PLANKS).noOcclusion()));
    public static final Supplier<Block> JUNGLE_PLANK_COFFEE_CHAIR_LIME = registerBlock("jungle_plank_coffee_chair_lime",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.JUNGLE_PLANKS).noOcclusion()));
    public static final Supplier<Block> JUNGLE_PLANK_COFFEE_CHAIR_PINK = registerBlock("jungle_plank_coffee_chair_pink",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.JUNGLE_PLANKS).noOcclusion()));
    public static final Supplier<Block> JUNGLE_PLANK_COFFEE_CHAIR_GRAY = registerBlock("jungle_plank_coffee_chair_gray",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.JUNGLE_PLANKS).noOcclusion()));
    public static final Supplier<Block> JUNGLE_PLANK_COFFEE_CHAIR_LIGHT_GRAY = registerBlock("jungle_plank_coffee_chair_light_gray",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.JUNGLE_PLANKS).noOcclusion()));
    public static final Supplier<Block> JUNGLE_PLANK_COFFEE_CHAIR_CYAN = registerBlock("jungle_plank_coffee_chair_cyan",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.JUNGLE_PLANKS).noOcclusion()));
    public static final Supplier<Block> JUNGLE_PLANK_COFFEE_CHAIR_PURPLE = registerBlock("jungle_plank_coffee_chair_purple",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.JUNGLE_PLANKS).noOcclusion()));
    public static final Supplier<Block> JUNGLE_PLANK_COFFEE_CHAIR_BLUE = registerBlock("jungle_plank_coffee_chair_blue",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.JUNGLE_PLANKS).noOcclusion()));
    public static final Supplier<Block> JUNGLE_PLANK_COFFEE_CHAIR_BROWN = registerBlock("jungle_plank_coffee_chair_brown",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.JUNGLE_PLANKS).noOcclusion()));
    public static final Supplier<Block> JUNGLE_PLANK_COFFEE_CHAIR_GREEN = registerBlock("jungle_plank_coffee_chair_green",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.JUNGLE_PLANKS).noOcclusion()));
    public static final Supplier<Block> JUNGLE_PLANK_COFFEE_CHAIR_RED = registerBlock("jungle_plank_coffee_chair_red",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.JUNGLE_PLANKS).noOcclusion()));
    public static final Supplier<Block> JUNGLE_PLANK_COFFEE_CHAIR_BLACK = registerBlock("jungle_plank_coffee_chair_black",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.JUNGLE_PLANKS).noOcclusion()));
    public static final Supplier<Block> ACACIA_PLANK_COFFEE_CHAIR_WHITE = registerBlock("acacia_plank_coffee_chair_white",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.ACACIA_PLANKS).noOcclusion()));
    public static final Supplier<Block> ACACIA_PLANK_COFFEE_CHAIR_ORANGE = registerBlock("acacia_plank_coffee_chair_orange",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.ACACIA_PLANKS).noOcclusion()));
    public static final Supplier<Block> ACACIA_PLANK_COFFEE_CHAIR_MAGENTA = registerBlock("acacia_plank_coffee_chair_magenta",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.ACACIA_PLANKS).noOcclusion()));
    public static final Supplier<Block> ACACIA_PLANK_COFFEE_CHAIR_LIGHT_BLUE = registerBlock("acacia_plank_coffee_chair_light_blue",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.ACACIA_PLANKS).noOcclusion()));
    public static final Supplier<Block> ACACIA_PLANK_COFFEE_CHAIR_YELLOW = registerBlock("acacia_plank_coffee_chair_yellow",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.ACACIA_PLANKS).noOcclusion()));
    public static final Supplier<Block> ACACIA_PLANK_COFFEE_CHAIR_LIME = registerBlock("acacia_plank_coffee_chair_lime",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.ACACIA_PLANKS).noOcclusion()));
    public static final Supplier<Block> ACACIA_PLANK_COFFEE_CHAIR_PINK = registerBlock("acacia_plank_coffee_chair_pink",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.ACACIA_PLANKS).noOcclusion()));
    public static final Supplier<Block> ACACIA_PLANK_COFFEE_CHAIR_GRAY = registerBlock("acacia_plank_coffee_chair_gray",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.ACACIA_PLANKS).noOcclusion()));
    public static final Supplier<Block> ACACIA_PLANK_COFFEE_CHAIR_LIGHT_GRAY = registerBlock("acacia_plank_coffee_chair_light_gray",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.ACACIA_PLANKS).noOcclusion()));
    public static final Supplier<Block> ACACIA_PLANK_COFFEE_CHAIR_CYAN = registerBlock("acacia_plank_coffee_chair_cyan",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.ACACIA_PLANKS).noOcclusion()));
    public static final Supplier<Block> ACACIA_PLANK_COFFEE_CHAIR_PURPLE = registerBlock("acacia_plank_coffee_chair_purple",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.ACACIA_PLANKS).noOcclusion()));
    public static final Supplier<Block> ACACIA_PLANK_COFFEE_CHAIR_BLUE = registerBlock("acacia_plank_coffee_chair_blue",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.ACACIA_PLANKS).noOcclusion()));
    public static final Supplier<Block> ACACIA_PLANK_COFFEE_CHAIR_BROWN = registerBlock("acacia_plank_coffee_chair_brown",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.ACACIA_PLANKS).noOcclusion()));
    public static final Supplier<Block> ACACIA_PLANK_COFFEE_CHAIR_GREEN = registerBlock("acacia_plank_coffee_chair_green",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.ACACIA_PLANKS).noOcclusion()));
    public static final Supplier<Block> ACACIA_PLANK_COFFEE_CHAIR_RED = registerBlock("acacia_plank_coffee_chair_red",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.ACACIA_PLANKS).noOcclusion()));
    public static final Supplier<Block> ACACIA_PLANK_COFFEE_CHAIR_BLACK = registerBlock("acacia_plank_coffee_chair_black",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.ACACIA_PLANKS).noOcclusion()));
    public static final Supplier<Block> DARK_OAK_PLANK_COFFEE_CHAIR_WHITE = registerBlock("dark_oak_plank_coffee_chair_white",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DARK_OAK_PLANKS).noOcclusion()));
    public static final Supplier<Block> DARK_OAK_PLANK_COFFEE_CHAIR_ORANGE = registerBlock("dark_oak_plank_coffee_chair_orange",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DARK_OAK_PLANKS).noOcclusion()));
    public static final Supplier<Block> DARK_OAK_PLANK_COFFEE_CHAIR_MAGENTA = registerBlock("dark_oak_plank_coffee_chair_magenta",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DARK_OAK_PLANKS).noOcclusion()));
    public static final Supplier<Block> DARK_OAK_PLANK_COFFEE_CHAIR_LIGHT_BLUE = registerBlock("dark_oak_plank_coffee_chair_light_blue",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DARK_OAK_PLANKS).noOcclusion()));
    public static final Supplier<Block> DARK_OAK_PLANK_COFFEE_CHAIR_YELLOW = registerBlock("dark_oak_plank_coffee_chair_yellow",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DARK_OAK_PLANKS).noOcclusion()));
    public static final Supplier<Block> DARK_OAK_PLANK_COFFEE_CHAIR_LIME = registerBlock("dark_oak_plank_coffee_chair_lime",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DARK_OAK_PLANKS).noOcclusion()));
    public static final Supplier<Block> DARK_OAK_PLANK_COFFEE_CHAIR_PINK = registerBlock("dark_oak_plank_coffee_chair_pink",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DARK_OAK_PLANKS).noOcclusion()));
    public static final Supplier<Block> DARK_OAK_PLANK_COFFEE_CHAIR_GRAY = registerBlock("dark_oak_plank_coffee_chair_gray",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DARK_OAK_PLANKS).noOcclusion()));
    public static final Supplier<Block> DARK_OAK_PLANK_COFFEE_CHAIR_LIGHT_GRAY = registerBlock("dark_oak_plank_coffee_chair_light_gray",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DARK_OAK_PLANKS).noOcclusion()));
    public static final Supplier<Block> DARK_OAK_PLANK_COFFEE_CHAIR_CYAN = registerBlock("dark_oak_plank_coffee_chair_cyan",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DARK_OAK_PLANKS).noOcclusion()));
    public static final Supplier<Block> DARK_OAK_PLANK_COFFEE_CHAIR_PURPLE = registerBlock("dark_oak_plank_coffee_chair_purple",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DARK_OAK_PLANKS).noOcclusion()));
    public static final Supplier<Block> DARK_OAK_PLANK_COFFEE_CHAIR_BLUE = registerBlock("dark_oak_plank_coffee_chair_blue",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DARK_OAK_PLANKS).noOcclusion()));
    public static final Supplier<Block> DARK_OAK_PLANK_COFFEE_CHAIR_BROWN = registerBlock("dark_oak_plank_coffee_chair_brown",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DARK_OAK_PLANKS).noOcclusion()));
    public static final Supplier<Block> DARK_OAK_PLANK_COFFEE_CHAIR_GREEN = registerBlock("dark_oak_plank_coffee_chair_green",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DARK_OAK_PLANKS).noOcclusion()));
    public static final Supplier<Block> DARK_OAK_PLANK_COFFEE_CHAIR_RED = registerBlock("dark_oak_plank_coffee_chair_red",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DARK_OAK_PLANKS).noOcclusion()));
    public static final Supplier<Block> DARK_OAK_PLANK_COFFEE_CHAIR_BLACK = registerBlock("dark_oak_plank_coffee_chair_black",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DARK_OAK_PLANKS).noOcclusion()));
    public static final Supplier<Block> MANGROVE_PLANK_COFFEE_CHAIR_WHITE = registerBlock("mangrove_plank_coffee_chair_white",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.MANGROVE_PLANKS).noOcclusion()));
    public static final Supplier<Block> MANGROVE_PLANK_COFFEE_CHAIR_ORANGE = registerBlock("mangrove_plank_coffee_chair_orange",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.MANGROVE_PLANKS).noOcclusion()));
    public static final Supplier<Block> MANGROVE_PLANK_COFFEE_CHAIR_MAGENTA = registerBlock("mangrove_plank_coffee_chair_magenta",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.MANGROVE_PLANKS).noOcclusion()));
    public static final Supplier<Block> MANGROVE_PLANK_COFFEE_CHAIR_LIGHT_BLUE = registerBlock("mangrove_plank_coffee_chair_light_blue",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.MANGROVE_PLANKS).noOcclusion()));
    public static final Supplier<Block> MANGROVE_PLANK_COFFEE_CHAIR_YELLOW = registerBlock("mangrove_plank_coffee_chair_yellow",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.MANGROVE_PLANKS).noOcclusion()));
    public static final Supplier<Block> MANGROVE_PLANK_COFFEE_CHAIR_LIME = registerBlock("mangrove_plank_coffee_chair_lime",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.MANGROVE_PLANKS).noOcclusion()));
    public static final Supplier<Block> MANGROVE_PLANK_COFFEE_CHAIR_PINK = registerBlock("mangrove_plank_coffee_chair_pink",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.MANGROVE_PLANKS).noOcclusion()));
    public static final Supplier<Block> MANGROVE_PLANK_COFFEE_CHAIR_GRAY = registerBlock("mangrove_plank_coffee_chair_gray",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.MANGROVE_PLANKS).noOcclusion()));
    public static final Supplier<Block> MANGROVE_PLANK_COFFEE_CHAIR_LIGHT_GRAY = registerBlock("mangrove_plank_coffee_chair_light_gray",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.MANGROVE_PLANKS).noOcclusion()));
    public static final Supplier<Block> MANGROVE_PLANK_COFFEE_CHAIR_CYAN = registerBlock("mangrove_plank_coffee_chair_cyan",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.MANGROVE_PLANKS).noOcclusion()));
    public static final Supplier<Block> MANGROVE_PLANK_COFFEE_CHAIR_PURPLE = registerBlock("mangrove_plank_coffee_chair_purple",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.MANGROVE_PLANKS).noOcclusion()));
    public static final Supplier<Block> MANGROVE_PLANK_COFFEE_CHAIR_BLUE = registerBlock("mangrove_plank_coffee_chair_blue",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.MANGROVE_PLANKS).noOcclusion()));
    public static final Supplier<Block> MANGROVE_PLANK_COFFEE_CHAIR_BROWN = registerBlock("mangrove_plank_coffee_chair_brown",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.MANGROVE_PLANKS).noOcclusion()));
    public static final Supplier<Block> MANGROVE_PLANK_COFFEE_CHAIR_GREEN = registerBlock("mangrove_plank_coffee_chair_green",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.MANGROVE_PLANKS).noOcclusion()));
    public static final Supplier<Block> MANGROVE_PLANK_COFFEE_CHAIR_RED = registerBlock("mangrove_plank_coffee_chair_red",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.MANGROVE_PLANKS).noOcclusion()));
    public static final Supplier<Block> MANGROVE_PLANK_COFFEE_CHAIR_BLACK = registerBlock("mangrove_plank_coffee_chair_black",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.MANGROVE_PLANKS).noOcclusion()));
    public static final Supplier<Block> CHERRY_PLANK_COFFEE_CHAIR_WHITE = registerBlock("cherry_plank_coffee_chair_white",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_PLANKS).noOcclusion()));
    public static final Supplier<Block> CHERRY_PLANK_COFFEE_CHAIR_ORANGE = registerBlock("cherry_plank_coffee_chair_orange",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_PLANKS).noOcclusion()));
    public static final Supplier<Block> CHERRY_PLANK_COFFEE_CHAIR_MAGENTA = registerBlock("cherry_plank_coffee_chair_magenta",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_PLANKS).noOcclusion()));
    public static final Supplier<Block> CHERRY_PLANK_COFFEE_CHAIR_LIGHT_BLUE = registerBlock("cherry_plank_coffee_chair_light_blue",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_PLANKS).noOcclusion()));
    public static final Supplier<Block> CHERRY_PLANK_COFFEE_CHAIR_YELLOW = registerBlock("cherry_plank_coffee_chair_yellow",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_PLANKS).noOcclusion()));
    public static final Supplier<Block> CHERRY_PLANK_COFFEE_CHAIR_LIME = registerBlock("cherry_plank_coffee_chair_lime",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_PLANKS).noOcclusion()));
    public static final Supplier<Block> CHERRY_PLANK_COFFEE_CHAIR_PINK = registerBlock("cherry_plank_coffee_chair_pink",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_PLANKS).noOcclusion()));
    public static final Supplier<Block> CHERRY_PLANK_COFFEE_CHAIR_GRAY = registerBlock("cherry_plank_coffee_chair_gray",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_PLANKS).noOcclusion()));
    public static final Supplier<Block> CHERRY_PLANK_COFFEE_CHAIR_LIGHT_GRAY = registerBlock("cherry_plank_coffee_chair_light_gray",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_PLANKS).noOcclusion()));
    public static final Supplier<Block> CHERRY_PLANK_COFFEE_CHAIR_CYAN = registerBlock("cherry_plank_coffee_chair_cyan",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_PLANKS).noOcclusion()));
    public static final Supplier<Block> CHERRY_PLANK_COFFEE_CHAIR_PURPLE = registerBlock("cherry_plank_coffee_chair_purple",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_PLANKS).noOcclusion()));
    public static final Supplier<Block> CHERRY_PLANK_COFFEE_CHAIR_BLUE = registerBlock("cherry_plank_coffee_chair_blue",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_PLANKS).noOcclusion()));
    public static final Supplier<Block> CHERRY_PLANK_COFFEE_CHAIR_BROWN = registerBlock("cherry_plank_coffee_chair_brown",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_PLANKS).noOcclusion()));
    public static final Supplier<Block> CHERRY_PLANK_COFFEE_CHAIR_GREEN = registerBlock("cherry_plank_coffee_chair_green",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_PLANKS).noOcclusion()));
    public static final Supplier<Block> CHERRY_PLANK_COFFEE_CHAIR_RED = registerBlock("cherry_plank_coffee_chair_red",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_PLANKS).noOcclusion()));
    public static final Supplier<Block> CHERRY_PLANK_COFFEE_CHAIR_BLACK = registerBlock("cherry_plank_coffee_chair_black",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_PLANKS).noOcclusion()));
    public static final Supplier<Block> BAMBOO_PLANK_COFFEE_CHAIR_WHITE = registerBlock("bamboo_plank_coffee_chair_white",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BAMBOO_PLANKS).noOcclusion()));
    public static final Supplier<Block> BAMBOO_PLANK_COFFEE_CHAIR_ORANGE = registerBlock("bamboo_plank_coffee_chair_orange",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BAMBOO_PLANKS).noOcclusion()));
    public static final Supplier<Block> BAMBOO_PLANK_COFFEE_CHAIR_MAGENTA = registerBlock("bamboo_plank_coffee_chair_magenta",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BAMBOO_PLANKS).noOcclusion()));
    public static final Supplier<Block> BAMBOO_PLANK_COFFEE_CHAIR_LIGHT_BLUE = registerBlock("bamboo_plank_coffee_chair_light_blue",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BAMBOO_PLANKS).noOcclusion()));
    public static final Supplier<Block> BAMBOO_PLANK_COFFEE_CHAIR_YELLOW = registerBlock("bamboo_plank_coffee_chair_yellow",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BAMBOO_PLANKS).noOcclusion()));
    public static final Supplier<Block> BAMBOO_PLANK_COFFEE_CHAIR_LIME = registerBlock("bamboo_plank_coffee_chair_lime",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BAMBOO_PLANKS).noOcclusion()));
    public static final Supplier<Block> BAMBOO_PLANK_COFFEE_CHAIR_PINK = registerBlock("bamboo_plank_coffee_chair_pink",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BAMBOO_PLANKS).noOcclusion()));
    public static final Supplier<Block> BAMBOO_PLANK_COFFEE_CHAIR_GRAY = registerBlock("bamboo_plank_coffee_chair_gray",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BAMBOO_PLANKS).noOcclusion()));
    public static final Supplier<Block> BAMBOO_PLANK_COFFEE_CHAIR_LIGHT_GRAY = registerBlock("bamboo_plank_coffee_chair_light_gray",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BAMBOO_PLANKS).noOcclusion()));
    public static final Supplier<Block> BAMBOO_PLANK_COFFEE_CHAIR_CYAN = registerBlock("bamboo_plank_coffee_chair_cyan",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BAMBOO_PLANKS).noOcclusion()));
    public static final Supplier<Block> BAMBOO_PLANK_COFFEE_CHAIR_PURPLE = registerBlock("bamboo_plank_coffee_chair_purple",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BAMBOO_PLANKS).noOcclusion()));
    public static final Supplier<Block> BAMBOO_PLANK_COFFEE_CHAIR_BLUE = registerBlock("bamboo_plank_coffee_chair_blue",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BAMBOO_PLANKS).noOcclusion()));
    public static final Supplier<Block> BAMBOO_PLANK_COFFEE_CHAIR_BROWN = registerBlock("bamboo_plank_coffee_chair_brown",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BAMBOO_PLANKS).noOcclusion()));
    public static final Supplier<Block> BAMBOO_PLANK_COFFEE_CHAIR_GREEN = registerBlock("bamboo_plank_coffee_chair_green",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BAMBOO_PLANKS).noOcclusion()));
    public static final Supplier<Block> BAMBOO_PLANK_COFFEE_CHAIR_RED = registerBlock("bamboo_plank_coffee_chair_red",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BAMBOO_PLANKS).noOcclusion()));
    public static final Supplier<Block> BAMBOO_PLANK_COFFEE_CHAIR_BLACK = registerBlock("bamboo_plank_coffee_chair_black",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BAMBOO_PLANKS).noOcclusion()));
    public static final Supplier<Block> CRIMSON_PLANK_COFFEE_CHAIR_WHITE = registerBlock("crimson_plank_coffee_chair_white",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CRIMSON_PLANKS).noOcclusion()));
    public static final Supplier<Block> CRIMSON_PLANK_COFFEE_CHAIR_ORANGE = registerBlock("crimson_plank_coffee_chair_orange",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CRIMSON_PLANKS).noOcclusion()));
    public static final Supplier<Block> CRIMSON_PLANK_COFFEE_CHAIR_MAGENTA = registerBlock("crimson_plank_coffee_chair_magenta",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CRIMSON_PLANKS).noOcclusion()));
    public static final Supplier<Block> CRIMSON_PLANK_COFFEE_CHAIR_LIGHT_BLUE = registerBlock("crimson_plank_coffee_chair_light_blue",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CRIMSON_PLANKS).noOcclusion()));
    public static final Supplier<Block> CRIMSON_PLANK_COFFEE_CHAIR_YELLOW = registerBlock("crimson_plank_coffee_chair_yellow",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CRIMSON_PLANKS).noOcclusion()));
    public static final Supplier<Block> CRIMSON_PLANK_COFFEE_CHAIR_LIME = registerBlock("crimson_plank_coffee_chair_lime",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CRIMSON_PLANKS).noOcclusion()));
    public static final Supplier<Block> CRIMSON_PLANK_COFFEE_CHAIR_PINK = registerBlock("crimson_plank_coffee_chair_pink",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CRIMSON_PLANKS).noOcclusion()));
    public static final Supplier<Block> CRIMSON_PLANK_COFFEE_CHAIR_GRAY = registerBlock("crimson_plank_coffee_chair_gray",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CRIMSON_PLANKS).noOcclusion()));
    public static final Supplier<Block> CRIMSON_PLANK_COFFEE_CHAIR_LIGHT_GRAY = registerBlock("crimson_plank_coffee_chair_light_gray",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CRIMSON_PLANKS).noOcclusion()));
    public static final Supplier<Block> CRIMSON_PLANK_COFFEE_CHAIR_CYAN = registerBlock("crimson_plank_coffee_chair_cyan",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CRIMSON_PLANKS).noOcclusion()));
    public static final Supplier<Block> CRIMSON_PLANK_COFFEE_CHAIR_PURPLE = registerBlock("crimson_plank_coffee_chair_purple",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CRIMSON_PLANKS).noOcclusion()));
    public static final Supplier<Block> CRIMSON_PLANK_COFFEE_CHAIR_BLUE = registerBlock("crimson_plank_coffee_chair_blue",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CRIMSON_PLANKS).noOcclusion()));
    public static final Supplier<Block> CRIMSON_PLANK_COFFEE_CHAIR_BROWN = registerBlock("crimson_plank_coffee_chair_brown",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CRIMSON_PLANKS).noOcclusion()));
    public static final Supplier<Block> CRIMSON_PLANK_COFFEE_CHAIR_GREEN = registerBlock("crimson_plank_coffee_chair_green",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CRIMSON_PLANKS).noOcclusion()));
    public static final Supplier<Block> CRIMSON_PLANK_COFFEE_CHAIR_RED = registerBlock("crimson_plank_coffee_chair_red",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CRIMSON_PLANKS).noOcclusion()));
    public static final Supplier<Block> CRIMSON_PLANK_COFFEE_CHAIR_BLACK = registerBlock("crimson_plank_coffee_chair_black",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CRIMSON_PLANKS).noOcclusion()));
    public static final Supplier<Block> WARPED_PLANK_COFFEE_CHAIR_WHITE = registerBlock("warped_plank_coffee_chair_white",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WARPED_PLANKS).noOcclusion()));
    public static final Supplier<Block> WARPED_PLANK_COFFEE_CHAIR_ORANGE = registerBlock("warped_plank_coffee_chair_orange",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WARPED_PLANKS).noOcclusion()));
    public static final Supplier<Block> WARPED_PLANK_COFFEE_CHAIR_MAGENTA = registerBlock("warped_plank_coffee_chair_magenta",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WARPED_PLANKS).noOcclusion()));
    public static final Supplier<Block> WARPED_PLANK_COFFEE_CHAIR_LIGHT_BLUE = registerBlock("warped_plank_coffee_chair_light_blue",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WARPED_PLANKS).noOcclusion()));
    public static final Supplier<Block> WARPED_PLANK_COFFEE_CHAIR_YELLOW = registerBlock("warped_plank_coffee_chair_yellow",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WARPED_PLANKS).noOcclusion()));
    public static final Supplier<Block> WARPED_PLANK_COFFEE_CHAIR_LIME = registerBlock("warped_plank_coffee_chair_lime",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WARPED_PLANKS).noOcclusion()));
    public static final Supplier<Block> WARPED_PLANK_COFFEE_CHAIR_PINK = registerBlock("warped_plank_coffee_chair_pink",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WARPED_PLANKS).noOcclusion()));
    public static final Supplier<Block> WARPED_PLANK_COFFEE_CHAIR_GRAY = registerBlock("warped_plank_coffee_chair_gray",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WARPED_PLANKS).noOcclusion()));
    public static final Supplier<Block> WARPED_PLANK_COFFEE_CHAIR_LIGHT_GRAY = registerBlock("warped_plank_coffee_chair_light_gray",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WARPED_PLANKS).noOcclusion()));
    public static final Supplier<Block> WARPED_PLANK_COFFEE_CHAIR_CYAN = registerBlock("warped_plank_coffee_chair_cyan",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WARPED_PLANKS).noOcclusion()));
    public static final Supplier<Block> WARPED_PLANK_COFFEE_CHAIR_PURPLE = registerBlock("warped_plank_coffee_chair_purple",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WARPED_PLANKS).noOcclusion()));
    public static final Supplier<Block> WARPED_PLANK_COFFEE_CHAIR_BLUE = registerBlock("warped_plank_coffee_chair_blue",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WARPED_PLANKS).noOcclusion()));
    public static final Supplier<Block> WARPED_PLANK_COFFEE_CHAIR_BROWN = registerBlock("warped_plank_coffee_chair_brown",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WARPED_PLANKS).noOcclusion()));
    public static final Supplier<Block> WARPED_PLANK_COFFEE_CHAIR_GREEN = registerBlock("warped_plank_coffee_chair_green",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WARPED_PLANKS).noOcclusion()));
    public static final Supplier<Block> WARPED_PLANK_COFFEE_CHAIR_RED = registerBlock("warped_plank_coffee_chair_red",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WARPED_PLANKS).noOcclusion()));
    public static final Supplier<Block> WARPED_PLANK_COFFEE_CHAIR_BLACK = registerBlock("warped_plank_coffee_chair_black",
            ()-> new CoffeeChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WARPED_PLANKS).noOcclusion()));


    //triple cabinet
    public static final Supplier<Block> OAK_PLANK_TRIPLE_CABINET = registerBlock("oak_plank_triple_cabinet",
            ()-> new TripleCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).noOcclusion()));
    public static final Supplier<Block> OAK_WOOD_TRIPLE_CABINET = registerBlock("oak_wood_triple_cabinet",
            ()-> new TripleCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).noOcclusion()));
    public static final Supplier<Block> SPRUCE_PLANK_TRIPLE_CABINET = registerBlock("spruce_plank_triple_cabinet",
            ()-> new TripleCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SPRUCE_PLANKS).noOcclusion()));
    public static final Supplier<Block> SPRUCE_WOOD_TRIPLE_CABINET = registerBlock("spruce_wood_triple_cabinet",
            ()-> new TripleCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SPRUCE_PLANKS).noOcclusion()));
    public static final Supplier<Block> BIRCH_PLANK_TRIPLE_CABINET = registerBlock("birch_plank_triple_cabinet",
            ()-> new TripleCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BIRCH_PLANKS).noOcclusion()));
    public static final Supplier<Block> BIRCH_WOOD_TRIPLE_CABINET = registerBlock("birch_wood_triple_cabinet",
            ()-> new TripleCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BIRCH_PLANKS).noOcclusion()));
    public static final Supplier<Block> JUNGLE_PLANK_TRIPLE_CABINET = registerBlock("jungle_plank_triple_cabinet",
            ()-> new TripleCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.JUNGLE_PLANKS).noOcclusion()));
    public static final Supplier<Block> JUNGLE_WOOD_TRIPLE_CABINET = registerBlock("jungle_wood_triple_cabinet",
            ()-> new TripleCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.JUNGLE_PLANKS).noOcclusion()));
    public static final Supplier<Block> ACACIA_PLANK_TRIPLE_CABINET = registerBlock("acacia_plank_triple_cabinet",
            ()-> new TripleCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.ACACIA_PLANKS).noOcclusion()));
    public static final Supplier<Block> ACACIA_WOOD_TRIPLE_CABINET = registerBlock("acacia_wood_triple_cabinet",
            ()-> new TripleCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.ACACIA_PLANKS).noOcclusion()));
    public static final Supplier<Block> DARK_OAK_PLANK_TRIPLE_CABINET = registerBlock("dark_oak_plank_triple_cabinet",
            ()-> new TripleCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DARK_OAK_PLANKS).noOcclusion()));
    public static final Supplier<Block> DARK_OAK_WOOD_TRIPLE_CABINET = registerBlock("dark_oak_wood_triple_cabinet",
            ()-> new TripleCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DARK_OAK_PLANKS).noOcclusion()));
    public static final Supplier<Block> MANGROVE_PLANK_TRIPLE_CABINET = registerBlock("mangrove_plank_triple_cabinet",
            ()-> new TripleCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.MANGROVE_PLANKS).noOcclusion()));
    public static final Supplier<Block> MANGROVE_WOOD_TRIPLE_CABINET = registerBlock("mangrove_wood_triple_cabinet",
            ()-> new TripleCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.MANGROVE_PLANKS).noOcclusion()));
    public static final Supplier<Block> CHERRY_PLANK_TRIPLE_CABINET = registerBlock("cherry_plank_triple_cabinet",
            ()-> new TripleCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_PLANKS).noOcclusion()));
    public static final Supplier<Block> CHERRY_WOOD_TRIPLE_CABINET = registerBlock("cherry_wood_triple_cabinet",
            ()-> new TripleCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_PLANKS).noOcclusion()));
    public static final Supplier<Block> BAMBOO_PLANK_TRIPLE_CABINET = registerBlock("bamboo_plank_triple_cabinet",
            ()-> new TripleCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BAMBOO_PLANKS).noOcclusion()));
    public static final Supplier<Block> BAMBOO_WOOD_TRIPLE_CABINET = registerBlock("bamboo_wood_triple_cabinet",
            ()-> new TripleCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BAMBOO_PLANKS).noOcclusion()));
    public static final Supplier<Block> CRIMSON_PLANK_TRIPLE_CABINET = registerBlock("crimson_plank_triple_cabinet",
            ()-> new TripleCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CRIMSON_PLANKS).noOcclusion()));
    public static final Supplier<Block> CRIMSON_WOOD_TRIPLE_CABINET = registerBlock("crimson_wood_triple_cabinet",
            ()-> new TripleCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CRIMSON_PLANKS).noOcclusion()));
    public static final Supplier<Block> WARPED_PLANK_TRIPLE_CABINET = registerBlock("warped_plank_triple_cabinet",
            ()-> new TripleCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WARPED_PLANKS).noOcclusion()));
    public static final Supplier<Block> WARPED_WOOD_TRIPLE_CABINET = registerBlock("warped_wood_triple_cabinet",
            ()-> new TripleCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WARPED_PLANKS).noOcclusion()));

    public static final Supplier<Block> OAK_WOOD_Four_Grid_Cabinet = registerBlock("oak_wood_four_grid_cabinet",
            ()-> new FourGridCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).noOcclusion()));
    public static final Supplier<Block> OAK_PLANKS_Four_Grid_Cabinet = registerBlock("oak_plank_four_grid_cabinet",
            ()-> new FourGridCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).noOcclusion()));
    public static final Supplier<Block> SPRUCE_WOOD_Four_Grid_Cabinet = registerBlock("spruce_wood_four_grid_cabinet",
            ()-> new FourGridCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SPRUCE_PLANKS).noOcclusion()));
    public static final Supplier<Block> SPRUCE_PLANKS_Four_Grid_Cabinet = registerBlock("spruce_plank_four_grid_cabinet",
            ()-> new FourGridCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SPRUCE_PLANKS).noOcclusion()));
    public static final Supplier<Block> BIRCH_WOOD_Four_Grid_Cabinet = registerBlock("birch_wood_four_grid_cabinet",
            ()-> new FourGridCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BIRCH_PLANKS).noOcclusion()));
    public static final Supplier<Block> BIRCH_PLANKS_Four_Grid_Cabinet = registerBlock("birch_plank_four_grid_cabinet",
            ()-> new FourGridCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BIRCH_PLANKS).noOcclusion()));
    public static final Supplier<Block> JUNGLE_WOOD_Four_Grid_Cabinet = registerBlock("jungle_wood_four_grid_cabinet",
            ()-> new FourGridCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.JUNGLE_PLANKS).noOcclusion()));
    public static final Supplier<Block> JUNGLE_PLANKS_Four_Grid_Cabinet = registerBlock("jungle_plank_four_grid_cabinet",
            ()-> new FourGridCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.JUNGLE_PLANKS).noOcclusion()));
    public static final Supplier<Block> ACACIA_WOOD_Four_Grid_Cabinet = registerBlock("acacia_wood_four_grid_cabinet",
            ()-> new FourGridCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.ACACIA_PLANKS).noOcclusion()));
    public static final Supplier<Block> ACACIA_PLANKS_Four_Grid_Cabinet = registerBlock("acacia_plank_four_grid_cabinet",
            ()-> new FourGridCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.ACACIA_PLANKS).noOcclusion()));
    public static final Supplier<Block> DARK_OAK_WOOD_Four_Grid_Cabinet = registerBlock("dark_oak_wood_four_grid_cabinet",
            ()-> new FourGridCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DARK_OAK_PLANKS).noOcclusion()));
    public static final Supplier<Block> DARK_OAK_PLANKS_Four_Grid_Cabinet = registerBlock("dark_oak_plank_four_grid_cabinet",
            ()-> new FourGridCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DARK_OAK_PLANKS).noOcclusion()));
    public static final Supplier<Block> MANGROVE_WOOD_Four_Grid_Cabinet = registerBlock("mangrove_wood_four_grid_cabinet",
            ()-> new FourGridCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.MANGROVE_PLANKS).noOcclusion()));
    public static final Supplier<Block> MANGROVE_PLANKS_Four_Grid_Cabinet = registerBlock("mangrove_plank_four_grid_cabinet",
            ()-> new FourGridCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.MANGROVE_PLANKS).noOcclusion()));
    public static final Supplier<Block> CHERRY_WOOD_Four_Grid_Cabinet = registerBlock("cherry_wood_four_grid_cabinet",
            ()-> new FourGridCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_PLANKS).noOcclusion()));
    public static final Supplier<Block> CHERRY_PLANKS_Four_Grid_Cabinet = registerBlock("cherry_plank_four_grid_cabinet",
            ()-> new FourGridCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_PLANKS).noOcclusion()));
    public static final Supplier<Block> CRIMSON_HYPHAE_Four_Grid_Cabinet = registerBlock("crimson_wood_four_grid_cabinet",
            ()-> new FourGridCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CRIMSON_PLANKS).noOcclusion()));
    public static final Supplier<Block> CRIMSON_PLANKS_Four_Grid_Cabinet = registerBlock("crimson_plank_four_grid_cabinet",
            ()-> new FourGridCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CRIMSON_PLANKS).noOcclusion()));
    public static final Supplier<Block> WARPED_HYPHAE_Four_Grid_Cabinet = registerBlock("warped_wood_four_grid_cabinet",
            ()-> new FourGridCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WARPED_PLANKS).noOcclusion()));
    public static final Supplier<Block> WARPED_PLANKS_Four_Grid_Cabinet = registerBlock("warped_plank_four_grid_cabinet",
            ()-> new FourGridCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WARPED_PLANKS).noOcclusion()));
    public static final Supplier<Block> BAMBOO_BLOCK_Four_Grid_Cabinet = registerBlock("bamboo_wood_four_grid_cabinet",
            ()-> new FourGridCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BAMBOO_PLANKS).noOcclusion()));
    public static final Supplier<Block> BAMBOO_PLANKS_Four_Grid_Cabinet = registerBlock("bamboo_plank_four_grid_cabinet",
            ()-> new FourGridCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BAMBOO_PLANKS).noOcclusion()));

    //Glass triple cabinet
    public static final Supplier<Block> OAK_PLANK_Glass_TRIPLE_CABINET = registerBlock("oak_plank_double_glass_doors_triple_cabinet",
            ()-> new TripleCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).noOcclusion()));
    public static final Supplier<Block> OAK_WOOD_Glass_TRIPLE_CABINET = registerBlock("oak_wood_double_glass_doors_triple_cabinet",
            ()-> new TripleCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).noOcclusion()));
    public static final Supplier<Block> SPRUCE_PLANK_Glass_TRIPLE_CABINET = registerBlock("spruce_plank_double_glass_doors_triple_cabinet",
            ()-> new TripleCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SPRUCE_PLANKS).noOcclusion()));
    public static final Supplier<Block> SPRUCE_WOOD_Glass_TRIPLE_CABINET = registerBlock("spruce_wood_double_glass_doors_triple_cabinet",
            ()-> new TripleCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SPRUCE_PLANKS).noOcclusion()));
    public static final Supplier<Block> BIRCH_PLANK_Glass_TRIPLE_CABINET = registerBlock("birch_plank_double_glass_doors_triple_cabinet",
            ()-> new TripleCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BIRCH_PLANKS).noOcclusion()));
    public static final Supplier<Block> BIRCH_WOOD_Glass_TRIPLE_CABINET = registerBlock("birch_wood_double_glass_doors_triple_cabinet",
            ()-> new TripleCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BIRCH_PLANKS).noOcclusion()));
    public static final Supplier<Block> JUNGLE_PLANK_Glass_TRIPLE_CABINET = registerBlock("jungle_plank_double_glass_doors_triple_cabinet",
            ()-> new TripleCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.JUNGLE_PLANKS).noOcclusion()));
    public static final Supplier<Block> JUNGLE_WOOD_Glass_TRIPLE_CABINET = registerBlock("jungle_wood_double_glass_doors_triple_cabinet",
            ()-> new TripleCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.JUNGLE_PLANKS).noOcclusion()));
    public static final Supplier<Block> ACACIA_PLANK_Glass_TRIPLE_CABINET = registerBlock("acacia_plank_double_glass_doors_triple_cabinet",
            ()-> new TripleCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.ACACIA_PLANKS).noOcclusion()));
    public static final Supplier<Block> ACACIA_WOOD_Glass_TRIPLE_CABINET = registerBlock("acacia_wood_double_glass_doors_triple_cabinet",
            ()-> new TripleCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.ACACIA_PLANKS).noOcclusion()));
    public static final Supplier<Block> DARK_OAK_PLANK_Glass_TRIPLE_CABINET = registerBlock("dark_oak_plank_double_glass_doors_triple_cabinet",
            ()-> new TripleCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DARK_OAK_PLANKS).noOcclusion()));
    public static final Supplier<Block> DARK_OAK_WOOD_Glass_TRIPLE_CABINET = registerBlock("dark_oak_wood_double_glass_doors_triple_cabinet",
            ()-> new TripleCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DARK_OAK_PLANKS).noOcclusion()));
    public static final Supplier<Block> MANGROVE_PLANK_Glass_TRIPLE_CABINET = registerBlock("mangrove_plank_double_glass_doors_triple_cabinet",
            ()-> new TripleCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.MANGROVE_PLANKS).noOcclusion()));
    public static final Supplier<Block> MANGROVE_WOOD_Glass_TRIPLE_CABINET = registerBlock("mangrove_wood_double_glass_doors_triple_cabinet",
            ()-> new TripleCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.MANGROVE_PLANKS).noOcclusion()));
    public static final Supplier<Block> CHERRY_PLANK_Glass_TRIPLE_CABINET = registerBlock("cherry_plank_double_glass_doors_triple_cabinet",
            ()-> new TripleCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_PLANKS).noOcclusion()));
    public static final Supplier<Block> CHERRY_WOOD_Glass_TRIPLE_CABINET = registerBlock("cherry_wood_double_glass_doors_triple_cabinet",
            ()-> new TripleCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_PLANKS).noOcclusion()));
    public static final Supplier<Block> BAMBOO_PLANK_Glass_TRIPLE_CABINET = registerBlock("bamboo_plank_double_glass_doors_triple_cabinet",
            ()-> new TripleCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BAMBOO_PLANKS).noOcclusion()));
    public static final Supplier<Block> BAMBOO_WOOD_Glass_TRIPLE_CABINET = registerBlock("bamboo_wood_double_glass_doors_triple_cabinet",
            ()-> new TripleCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BAMBOO_PLANKS).noOcclusion()));
    public static final Supplier<Block> CRIMSON_PLANK_Glass_TRIPLE_CABINET = registerBlock("crimson_plank_double_glass_doors_triple_cabinet",
            ()-> new TripleCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CRIMSON_PLANKS).noOcclusion()));
    public static final Supplier<Block> CRIMSON_WOOD_Glass_TRIPLE_CABINET = registerBlock("crimson_wood_double_glass_doors_triple_cabinet",
            ()-> new TripleCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CRIMSON_PLANKS).noOcclusion()));
    public static final Supplier<Block> WARPED_PLANK_Glass_TRIPLE_CABINET = registerBlock("warped_plank_double_glass_doors_triple_cabinet",
            ()-> new TripleCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WARPED_PLANKS).noOcclusion()));
    public static final Supplier<Block> WARPED_WOOD_Glass_TRIPLE_CABINET = registerBlock("warped_wood_double_glass_doors_triple_cabinet",
            ()-> new TripleCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WARPED_PLANKS).noOcclusion()));

    //Glass four grid cabinet
    public static final Supplier<Block> OAK_WOOD_Glass_Four_Grid_Cabinet = registerBlock("oak_wood_double_glass_doors_four_grid_cabinet",
            ()-> new FourGridCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).noOcclusion()));
    public static final Supplier<Block> OAK_PLANKS_Glass_Four_Grid_Cabinet = registerBlock("oak_plank_double_glass_doors_four_grid_cabinet",
            ()-> new FourGridCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).noOcclusion()));
    public static final Supplier<Block> SPRUCE_WOOD_Glass_Four_Grid_Cabinet = registerBlock("spruce_wood_double_glass_doors_four_grid_cabinet",
            ()-> new FourGridCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SPRUCE_PLANKS).noOcclusion()));
    public static final Supplier<Block> SPRUCE_PLANKS_Glass_Four_Grid_Cabinet = registerBlock("spruce_plank_double_glass_doors_four_grid_cabinet",
            ()-> new FourGridCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SPRUCE_PLANKS).noOcclusion()));
    public static final Supplier<Block> BIRCH_WOOD_Glass_Four_Grid_Cabinet = registerBlock("birch_wood_double_glass_doors_four_grid_cabinet",
            ()-> new FourGridCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BIRCH_PLANKS).noOcclusion()));
    public static final Supplier<Block> BIRCH_PLANKS_Glass_Four_Grid_Cabinet = registerBlock("birch_plank_double_glass_doors_four_grid_cabinet",
            ()-> new FourGridCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BIRCH_PLANKS).noOcclusion()));
    public static final Supplier<Block> JUNGLE_WOOD_Glass_Four_Grid_Cabinet = registerBlock("jungle_wood_double_glass_doors_four_grid_cabinet",
            ()-> new FourGridCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.JUNGLE_PLANKS).noOcclusion()));
    public static final Supplier<Block> JUNGLE_PLANKS_Glass_Four_Grid_Cabinet = registerBlock("jungle_plank_double_glass_doors_four_grid_cabinet",
            ()-> new FourGridCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.JUNGLE_PLANKS).noOcclusion()));
    public static final Supplier<Block> ACACIA_WOOD_Glass_Four_Grid_Cabinet = registerBlock("acacia_wood_double_glass_doors_four_grid_cabinet",
            ()-> new FourGridCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.ACACIA_PLANKS).noOcclusion()));
    public static final Supplier<Block> ACACIA_PLANKS_Glass_Four_Grid_Cabinet = registerBlock("acacia_plank_double_glass_doors_four_grid_cabinet",
            ()-> new FourGridCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.ACACIA_PLANKS).noOcclusion()));
    public static final Supplier<Block> DARK_OAK_WOOD_Glass_Four_Grid_Cabinet = registerBlock("dark_oak_wood_double_glass_doors_four_grid_cabinet",
            ()-> new FourGridCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DARK_OAK_PLANKS).noOcclusion()));
    public static final Supplier<Block> DARK_OAK_PLANKS_Glass_Four_Grid_Cabinet = registerBlock("dark_oak_plank_double_glass_doors_four_grid_cabinet",
            ()-> new FourGridCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DARK_OAK_PLANKS).noOcclusion()));
    public static final Supplier<Block> MANGROVE_WOOD_Glass_Four_Grid_Cabinet = registerBlock("mangrove_wood_double_glass_doors_four_grid_cabinet",
            ()-> new FourGridCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.MANGROVE_PLANKS).noOcclusion()));
    public static final Supplier<Block> MANGROVE_PLANKS_Glass_Four_Grid_Cabinet = registerBlock("mangrove_plank_double_glass_doors_four_grid_cabinet",
            ()-> new FourGridCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.MANGROVE_PLANKS).noOcclusion()));
    public static final Supplier<Block> CHERRY_WOOD_Glass_Four_Grid_Cabinet = registerBlock("cherry_wood_double_glass_doors_four_grid_cabinet",
            ()-> new FourGridCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_PLANKS).noOcclusion()));
    public static final Supplier<Block> CHERRY_PLANKS_Glass_Four_Grid_Cabinet = registerBlock("cherry_plank_double_glass_doors_four_grid_cabinet",
            ()-> new FourGridCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_PLANKS).noOcclusion()));
    public static final Supplier<Block> CRIMSON_HYPHAE_Glass_Four_Grid_Cabinet = registerBlock("crimson_wood_double_glass_doors_four_grid_cabinet",
            ()-> new FourGridCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CRIMSON_PLANKS).noOcclusion()));
    public static final Supplier<Block> CRIMSON_PLANKS_Glass_Four_Grid_Cabinet = registerBlock("crimson_plank_double_glass_doors_four_grid_cabinet",
            ()-> new FourGridCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CRIMSON_PLANKS).noOcclusion()));
    public static final Supplier<Block> WARPED_HYPHAE_Glass_Four_Grid_Cabinet = registerBlock("warped_wood_double_glass_doors_four_grid_cabinet",
            ()-> new FourGridCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WARPED_PLANKS).noOcclusion()));
    public static final Supplier<Block> WARPED_PLANKS_Glass_Four_Grid_Cabinet = registerBlock("warped_plank_double_glass_doors_four_grid_cabinet",
            ()-> new FourGridCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WARPED_PLANKS).noOcclusion()));
    public static final Supplier<Block> BAMBOO_BLOCK_Glass_Four_Grid_Cabinet = registerBlock("bamboo_wood_double_glass_doors_four_grid_cabinet",
            ()-> new FourGridCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BAMBOO_PLANKS).noOcclusion()));
    public static final Supplier<Block> BAMBOO_PLANKS_Glass_Four_Grid_Cabinet = registerBlock("bamboo_plank_double_glass_doors_four_grid_cabinet",
            ()-> new FourGridCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BAMBOO_PLANKS).noOcclusion()));

    //wall cabinet
    public static final Supplier<Block> OAK_WOOD_Wall_Cabinet = registerBlock("oak_wood_wall_cabinet",
            ()-> new WallCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).noOcclusion()));
    public static final Supplier<Block> OAK_PLANKS_Wall_Cabinet = registerBlock("oak_plank_wall_cabinet",
            ()-> new WallCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).noOcclusion()));
    public static final Supplier<Block> SPRUCE_WOOD_Wall_Cabinet = registerBlock("spruce_wood_wall_cabinet",
            ()-> new WallCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SPRUCE_PLANKS).noOcclusion()));
    public static final Supplier<Block> SPRUCE_PLANKS_Wall_Cabinet = registerBlock("spruce_plank_wall_cabinet",
            ()-> new WallCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SPRUCE_PLANKS).noOcclusion()));
    public static final Supplier<Block> BIRCH_WOOD_Wall_Cabinet = registerBlock("birch_wood_wall_cabinet",
            ()-> new WallCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BIRCH_PLANKS).noOcclusion()));
    public static final Supplier<Block> BIRCH_PLANKS_Wall_Cabinet = registerBlock("birch_plank_wall_cabinet",
            ()-> new WallCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BIRCH_PLANKS).noOcclusion()));
    public static final Supplier<Block> JUNGLE_WOOD_Wall_Cabinet = registerBlock("jungle_wood_wall_cabinet",
            ()-> new WallCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.JUNGLE_PLANKS).noOcclusion()));
    public static final Supplier<Block> JUNGLE_PLANKS_Wall_Cabinet = registerBlock("jungle_plank_wall_cabinet",
            ()-> new WallCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.JUNGLE_PLANKS).noOcclusion()));
    public static final Supplier<Block> ACACIA_WOOD_Wall_Cabinet = registerBlock("acacia_wood_wall_cabinet",
            ()-> new WallCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.ACACIA_PLANKS).noOcclusion()));
    public static final Supplier<Block> ACACIA_PLANKS_Wall_Cabinet = registerBlock("acacia_plank_wall_cabinet",
            ()-> new WallCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.ACACIA_PLANKS).noOcclusion()));
    public static final Supplier<Block> DARK_OAK_WOOD_Wall_Cabinet = registerBlock("dark_oak_wood_wall_cabinet",
            ()-> new WallCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DARK_OAK_PLANKS).noOcclusion()));
    public static final Supplier<Block> DARK_OAK_PLANKS_Wall_Cabinet = registerBlock("dark_oak_plank_wall_cabinet",
            ()-> new WallCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DARK_OAK_PLANKS).noOcclusion()));
    public static final Supplier<Block> MANGROVE_WOOD_Wall_Cabinet = registerBlock("mangrove_wood_wall_cabinet",
            ()-> new WallCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.MANGROVE_PLANKS).noOcclusion()));
    public static final Supplier<Block> MANGROVE_PLANKS_Wall_Cabinet = registerBlock("mangrove_plank_wall_cabinet",
            ()-> new WallCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.MANGROVE_PLANKS).noOcclusion()));
    public static final Supplier<Block> CHERRY_WOOD_Wall_Cabinet = registerBlock("cherry_wood_wall_cabinet",
            ()-> new WallCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_PLANKS).noOcclusion()));
    public static final Supplier<Block> CHERRY_PLANKS_Wall_Cabinet = registerBlock("cherry_plank_wall_cabinet",
            ()-> new WallCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_PLANKS).noOcclusion()));
    public static final Supplier<Block> CRIMSON_HYPHAE_Wall_Cabinet = registerBlock("crimson_wood_wall_cabinet",
            ()-> new WallCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CRIMSON_PLANKS).noOcclusion()));
    public static final Supplier<Block> CRIMSON_PLANKS_Wall_Cabinet = registerBlock("crimson_plank_wall_cabinet",
            ()-> new WallCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CRIMSON_PLANKS).noOcclusion()));
    public static final Supplier<Block> WARPED_HYPHAE_Wall_Cabinet = registerBlock("warped_wood_wall_cabinet",
            ()-> new WallCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WARPED_PLANKS).noOcclusion()));
    public static final Supplier<Block> WARPED_PLANKS_Wall_Cabinet = registerBlock("warped_plank_wall_cabinet",
            ()-> new WallCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WARPED_PLANKS).noOcclusion()));
    public static final Supplier<Block> BAMBOO_BLOCK_Wall_Cabinet = registerBlock("bamboo_wood_wall_cabinet",
            ()-> new WallCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BAMBOO_PLANKS).noOcclusion()));
    public static final Supplier<Block> BAMBOO_PLANKS_Wall_Cabinet = registerBlock("bamboo_plank_wall_cabinet",
            ()-> new WallCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BAMBOO_PLANKS).noOcclusion()));

    public static final Supplier<Block> WHITE_Wall_CABINET = registerBlock("white_wall_cabinet",
            ()-> new WallCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK).noOcclusion()));
    public static final Supplier<Block> ORANGE_Wall_CABINET = registerBlock("orange_wall_cabinet",
            ()-> new WallCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK).noOcclusion()));
    public static final Supplier<Block> MAGENTA_Wall_CABINET = registerBlock("magenta_wall_cabinet",
            ()-> new WallCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK).noOcclusion()));
    public static final Supplier<Block> LIGHT_BLUE_Wall_CABINET = registerBlock("light_blue_wall_cabinet",
            ()-> new WallCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK).noOcclusion()));
    public static final Supplier<Block> YELLOW_Wall_CABINET = registerBlock("yellow_wall_cabinet",
            ()-> new WallCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK).noOcclusion()));
    public static final Supplier<Block> LIME_Wall_CABINET = registerBlock("lime_wall_cabinet",
            ()-> new WallCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK).noOcclusion()));
    public static final Supplier<Block> PINK_Wall_CABINET = registerBlock("pink_wall_cabinet",
            ()-> new WallCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK).noOcclusion()));
    public static final Supplier<Block> GRAY_Wall_CABINET = registerBlock("gray_wall_cabinet",
            ()-> new WallCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK).noOcclusion()));
    public static final Supplier<Block> LIGHT_GRAY_Wall_CABINET = registerBlock("light_gray_wall_cabinet",
            ()-> new WallCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK).noOcclusion()));
    public static final Supplier<Block> CYAN_Wall_CABINET = registerBlock("cyan_wall_cabinet",
            ()-> new WallCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK).noOcclusion()));
    public static final Supplier<Block> PURPLE_Wall_CABINET = registerBlock("purple_wall_cabinet",
            ()-> new WallCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK).noOcclusion()));
    public static final Supplier<Block> BLUE_Wall_CABINET = registerBlock("blue_wall_cabinet",
            ()-> new WallCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK).noOcclusion()));
    public static final Supplier<Block> BROWN_Wall_CABINET = registerBlock("brown_wall_cabinet",
            ()-> new WallCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK).noOcclusion()));
    public static final Supplier<Block> GREEN_Wall_CABINET = registerBlock("green_wall_cabinet",
            ()-> new WallCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK).noOcclusion()));
    public static final Supplier<Block> RED_Wall_CABINET = registerBlock("red_wall_cabinet",
            ()-> new WallCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK).noOcclusion()));
    public static final Supplier<Block> BLACK_Wall_CABINET = registerBlock("black_wall_cabinet",
            ()-> new WallCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK).noOcclusion()));

    public static final Supplier<Block> SPRUCE_BOOKSHELF = registerBlock("spruce_bookshelf",
            ()-> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.PODZOL).instrument(NoteBlockInstrument.BASS).strength(1.5F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Supplier<Block> BIRCH_BOOKSHELF = registerBlock("birch_bookshelf",
            ()-> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.SAND).instrument(NoteBlockInstrument.BASS).strength(1.5F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Supplier<Block> JUNGLE_BOOKSHELF = registerBlock("jungle_bookshelf",
            ()-> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.DIRT).instrument(NoteBlockInstrument.BASS).strength(1.5F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Supplier<Block> ACACIA_BOOKSHELF = registerBlock("acacia_bookshelf",
            ()-> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_ORANGE).instrument(NoteBlockInstrument.BASS).strength(1.5F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Supplier<Block> DARK_OAK_BOOKSHELF = registerBlock("dark_oak_bookshelf",
            ()-> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BROWN).instrument(NoteBlockInstrument.BASS).strength(1.5F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Supplier<Block> MANGROVE_BOOKSHELF = registerBlock("mangrove_bookshelf",
            ()-> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_RED).instrument(NoteBlockInstrument.BASS).strength(1.5F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Supplier<Block> CHERRY_BOOKSHELF = registerBlock("cherry_bookshelf",
            ()-> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_PINK).instrument(NoteBlockInstrument.BASS).strength(1.5F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Supplier<Block> BAMBOO_BOOKSHELF = registerBlock("bamboo_bookshelf",
            ()-> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_YELLOW).instrument(NoteBlockInstrument.BASS).strength(1.5F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Supplier<Block> CRIMSON_BOOKSHELF = registerBlock("crimson_bookshelf",
            ()-> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.CRIMSON_HYPHAE).instrument(NoteBlockInstrument.BASS).strength(1.5F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Supplier<Block> WARPED_BOOKSHELF = registerBlock("warped_bookshelf",
            ()-> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.WARPED_STEM).instrument(NoteBlockInstrument.BASS).strength(1.5F).sound(SoundType.WOOD).ignitedByLava()));

    public static final Supplier<Block> WHITE_Ceiling_Lamp = registerBlock("white_ceiling_lamp",
            ()-> new LampBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK).lightLevel(litBlockEmission(15)).strength(0.3F).sound(SoundType.GLASS).noOcclusion()));
    public static final Supplier<Block> ORANGE_Ceiling_Lamp = registerBlock("orange_ceiling_lamp",
            ()-> new LampBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK).lightLevel(litBlockEmission(15)).strength(0.3F).sound(SoundType.GLASS).noOcclusion()));
    public static final Supplier<Block> MAGENTA_Ceiling_Lamp = registerBlock("magenta_ceiling_lamp",
            ()-> new LampBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK).lightLevel(litBlockEmission(15)).strength(0.3F).sound(SoundType.GLASS).noOcclusion()));
    public static final Supplier<Block> LIGHT_BLUE_Ceiling_Lamp = registerBlock("light_blue_ceiling_lamp",
            ()-> new LampBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK).lightLevel(litBlockEmission(15)).strength(0.3F).sound(SoundType.GLASS).noOcclusion()));
    public static final Supplier<Block> YELLOW_Ceiling_Lamp = registerBlock("yellow_ceiling_lamp",
            ()-> new LampBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK).lightLevel(litBlockEmission(15)).strength(0.3F).sound(SoundType.GLASS).noOcclusion()));
    public static final Supplier<Block> LIME_Ceiling_Lamp = registerBlock("lime_ceiling_lamp",
            ()-> new LampBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK).lightLevel(litBlockEmission(15)).strength(0.3F).sound(SoundType.GLASS).noOcclusion()));
    public static final Supplier<Block> PINK_Ceiling_Lamp = registerBlock("pink_ceiling_lamp",
            ()-> new LampBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK).lightLevel(litBlockEmission(15)).strength(0.3F).sound(SoundType.GLASS).noOcclusion()));
    public static final Supplier<Block> GRAY_Ceiling_Lamp = registerBlock("gray_ceiling_lamp",
            ()-> new LampBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK).lightLevel(litBlockEmission(15)).strength(0.3F).sound(SoundType.GLASS).noOcclusion()));
    public static final Supplier<Block> LIGHT_GRAY_Ceiling_Lamp = registerBlock("light_gray_ceiling_lamp",
            ()-> new LampBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK).lightLevel(litBlockEmission(15)).strength(0.3F).sound(SoundType.GLASS).noOcclusion()));
    public static final Supplier<Block> CYAN_Ceiling_Lamp = registerBlock("cyan_ceiling_lamp",
            ()-> new LampBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK).lightLevel(litBlockEmission(15)).strength(0.3F).sound(SoundType.GLASS).noOcclusion()));
    public static final Supplier<Block> PURPLE_Ceiling_Lamp = registerBlock("purple_ceiling_lamp",
            ()-> new LampBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK).lightLevel(litBlockEmission(15)).strength(0.3F).sound(SoundType.GLASS).noOcclusion()));
    public static final Supplier<Block> BLUE_Ceiling_Lamp = registerBlock("blue_ceiling_lamp",
            ()-> new LampBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK).lightLevel(litBlockEmission(15)).strength(0.3F).sound(SoundType.GLASS).noOcclusion()));
    public static final Supplier<Block> BROWN_Ceiling_Lamp = registerBlock("brown_ceiling_lamp",
            ()-> new LampBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK).lightLevel(litBlockEmission(15)).strength(0.3F).sound(SoundType.GLASS).noOcclusion()));
    public static final Supplier<Block> GREEN_Ceiling_Lamp = registerBlock("green_ceiling_lamp",
            ()-> new LampBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK).lightLevel(litBlockEmission(15)).strength(0.3F).sound(SoundType.GLASS).noOcclusion()));
    public static final Supplier<Block> RED_Ceiling_Lamp = registerBlock("red_ceiling_lamp",
            ()-> new LampBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK).lightLevel(litBlockEmission(15)).strength(0.3F).sound(SoundType.GLASS).noOcclusion()));
    public static final Supplier<Block> BLACK_Ceiling_Lamp = registerBlock("black_ceiling_lamp",
            ()-> new LampBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK).lightLevel(litBlockEmission(15)).strength(0.3F).sound(SoundType.GLASS).noOcclusion()));


    //Oak
    public static final Supplier<Block> Oak_White_Paper_Sliding_Door = registerBlock("oak_white_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.OAK, BlockBehaviour.Properties.of().mapColor(Blocks.OAK_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Oak_Orange_Paper_Sliding_Door = registerBlock("oak_orange_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.OAK, BlockBehaviour.Properties.of().mapColor(Blocks.OAK_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Oak_Magenta_Paper_Sliding_Door = registerBlock("oak_magenta_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.OAK, BlockBehaviour.Properties.of().mapColor(Blocks.OAK_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Oak_LightBlue_Paper_Sliding_Door = registerBlock("oak_light_blue_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.OAK, BlockBehaviour.Properties.of().mapColor(Blocks.OAK_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Oak_Yellow_Paper_Sliding_Door = registerBlock("oak_yellow_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.OAK, BlockBehaviour.Properties.of().mapColor(Blocks.OAK_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Oak_Lime_Paper_Sliding_Door = registerBlock("oak_lime_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.OAK, BlockBehaviour.Properties.of().mapColor(Blocks.OAK_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Oak_Pink_Paper_Sliding_Door = registerBlock("oak_pink_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.OAK, BlockBehaviour.Properties.of().mapColor(Blocks.OAK_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Oak_Gray_Paper_Sliding_Door = registerBlock("oak_gray_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.OAK, BlockBehaviour.Properties.of().mapColor(Blocks.OAK_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Oak_LightGray_Paper_Sliding_Door = registerBlock("oak_light_gray_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.OAK, BlockBehaviour.Properties.of().mapColor(Blocks.OAK_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Oak_Cyan_Paper_Sliding_Door = registerBlock("oak_cyan_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.OAK, BlockBehaviour.Properties.of().mapColor(Blocks.OAK_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Oak_Purple_Paper_Sliding_Door = registerBlock("oak_purple_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.OAK, BlockBehaviour.Properties.of().mapColor(Blocks.OAK_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Oak_Blue_Paper_Sliding_Door = registerBlock("oak_blue_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.OAK, BlockBehaviour.Properties.of().mapColor(Blocks.OAK_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Oak_Brown_Paper_Sliding_Door = registerBlock("oak_brown_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.OAK, BlockBehaviour.Properties.of().mapColor(Blocks.OAK_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Oak_Green_Paper_Sliding_Door = registerBlock("oak_green_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.OAK, BlockBehaviour.Properties.of().mapColor(Blocks.OAK_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Oak_Red_Paper_Sliding_Door = registerBlock("oak_red_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.OAK, BlockBehaviour.Properties.of().mapColor(Blocks.OAK_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Oak_Black_Paper_Sliding_Door = registerBlock("oak_black_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.OAK, BlockBehaviour.Properties.of().mapColor(Blocks.OAK_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));

    //Spruce
    public static final Supplier<Block> Spruce_White_Paper_Sliding_Door = registerBlock("spruce_white_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.SPRUCE, BlockBehaviour.Properties.of().mapColor(Blocks.SPRUCE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Spruce_Orange_Paper_Sliding_Door = registerBlock("spruce_orange_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.SPRUCE, BlockBehaviour.Properties.of().mapColor(Blocks.SPRUCE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Spruce_Magenta_Paper_Sliding_Door = registerBlock("spruce_magenta_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.SPRUCE, BlockBehaviour.Properties.of().mapColor(Blocks.SPRUCE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Spruce_LightBlue_Paper_Sliding_Door = registerBlock("spruce_light_blue_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.SPRUCE, BlockBehaviour.Properties.of().mapColor(Blocks.SPRUCE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Spruce_Yellow_Paper_Sliding_Door = registerBlock("spruce_yellow_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.SPRUCE, BlockBehaviour.Properties.of().mapColor(Blocks.SPRUCE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Spruce_Lime_Paper_Sliding_Door = registerBlock("spruce_lime_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.SPRUCE, BlockBehaviour.Properties.of().mapColor(Blocks.SPRUCE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Spruce_Pink_Paper_Sliding_Door = registerBlock("spruce_pink_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.SPRUCE, BlockBehaviour.Properties.of().mapColor(Blocks.SPRUCE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Spruce_Gray_Paper_Sliding_Door = registerBlock("spruce_gray_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.SPRUCE, BlockBehaviour.Properties.of().mapColor(Blocks.SPRUCE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Spruce_LightGray_Paper_Sliding_Door = registerBlock("spruce_light_gray_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.SPRUCE, BlockBehaviour.Properties.of().mapColor(Blocks.SPRUCE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Spruce_Cyan_Paper_Sliding_Door = registerBlock("spruce_cyan_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.SPRUCE, BlockBehaviour.Properties.of().mapColor(Blocks.SPRUCE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Spruce_Purple_Paper_Sliding_Door = registerBlock("spruce_purple_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.SPRUCE, BlockBehaviour.Properties.of().mapColor(Blocks.SPRUCE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Spruce_Blue_Paper_Sliding_Door = registerBlock("spruce_blue_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.SPRUCE, BlockBehaviour.Properties.of().mapColor(Blocks.SPRUCE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Spruce_Brown_Paper_Sliding_Door = registerBlock("spruce_brown_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.SPRUCE, BlockBehaviour.Properties.of().mapColor(Blocks.SPRUCE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Spruce_Green_Paper_Sliding_Door = registerBlock("spruce_green_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.SPRUCE, BlockBehaviour.Properties.of().mapColor(Blocks.SPRUCE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Spruce_Red_Paper_Sliding_Door = registerBlock("spruce_red_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.SPRUCE, BlockBehaviour.Properties.of().mapColor(Blocks.SPRUCE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Spruce_Black_Paper_Sliding_Door = registerBlock("spruce_black_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.SPRUCE, BlockBehaviour.Properties.of().mapColor(Blocks.SPRUCE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));

    //Birch
    public static final Supplier<Block> Birch_White_Paper_Sliding_Door = registerBlock("birch_white_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.BIRCH, BlockBehaviour.Properties.of().mapColor(Blocks.BIRCH_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Birch_Orange_Paper_Sliding_Door = registerBlock("birch_orange_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.BIRCH, BlockBehaviour.Properties.of().mapColor(Blocks.BIRCH_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Birch_Magenta_Paper_Sliding_Door = registerBlock("birch_magenta_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.BIRCH, BlockBehaviour.Properties.of().mapColor(Blocks.BIRCH_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Birch_LightBlue_Paper_Sliding_Door = registerBlock("birch_light_blue_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.BIRCH, BlockBehaviour.Properties.of().mapColor(Blocks.BIRCH_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Birch_Yellow_Paper_Sliding_Door = registerBlock("birch_yellow_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.BIRCH, BlockBehaviour.Properties.of().mapColor(Blocks.BIRCH_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Birch_Lime_Paper_Sliding_Door = registerBlock("birch_lime_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.BIRCH, BlockBehaviour.Properties.of().mapColor(Blocks.BIRCH_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Birch_Pink_Paper_Sliding_Door = registerBlock("birch_pink_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.BIRCH, BlockBehaviour.Properties.of().mapColor(Blocks.BIRCH_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Birch_Gray_Paper_Sliding_Door = registerBlock("birch_gray_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.BIRCH, BlockBehaviour.Properties.of().mapColor(Blocks.BIRCH_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Birch_LightGray_Paper_Sliding_Door = registerBlock("birch_light_gray_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.BIRCH, BlockBehaviour.Properties.of().mapColor(Blocks.BIRCH_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Birch_Cyan_Paper_Sliding_Door = registerBlock("birch_cyan_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.BIRCH, BlockBehaviour.Properties.of().mapColor(Blocks.BIRCH_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Birch_Purple_Paper_Sliding_Door = registerBlock("birch_purple_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.BIRCH, BlockBehaviour.Properties.of().mapColor(Blocks.BIRCH_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Birch_Blue_Paper_Sliding_Door = registerBlock("birch_blue_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.BIRCH, BlockBehaviour.Properties.of().mapColor(Blocks.BIRCH_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Birch_Brown_Paper_Sliding_Door = registerBlock("birch_brown_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.BIRCH, BlockBehaviour.Properties.of().mapColor(Blocks.BIRCH_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Birch_Green_Paper_Sliding_Door = registerBlock("birch_green_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.BIRCH, BlockBehaviour.Properties.of().mapColor(Blocks.BIRCH_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Birch_Red_Paper_Sliding_Door = registerBlock("birch_red_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.BIRCH, BlockBehaviour.Properties.of().mapColor(Blocks.BIRCH_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Birch_Black_Paper_Sliding_Door = registerBlock("birch_black_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.BIRCH, BlockBehaviour.Properties.of().mapColor(Blocks.BIRCH_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));

    //Jungle
    public static final Supplier<Block> Jungle_White_Paper_Sliding_Door = registerBlock("jungle_white_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.JUNGLE, BlockBehaviour.Properties.of().mapColor(Blocks.JUNGLE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Jungle_Orange_Paper_Sliding_Door = registerBlock("jungle_orange_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.JUNGLE, BlockBehaviour.Properties.of().mapColor(Blocks.JUNGLE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Jungle_Magenta_Paper_Sliding_Door = registerBlock("jungle_magenta_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.JUNGLE, BlockBehaviour.Properties.of().mapColor(Blocks.JUNGLE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Jungle_LightBlue_Paper_Sliding_Door = registerBlock("jungle_light_blue_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.JUNGLE, BlockBehaviour.Properties.of().mapColor(Blocks.JUNGLE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Jungle_Yellow_Paper_Sliding_Door = registerBlock("jungle_yellow_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.JUNGLE, BlockBehaviour.Properties.of().mapColor(Blocks.JUNGLE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Jungle_Lime_Paper_Sliding_Door = registerBlock("jungle_lime_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.JUNGLE, BlockBehaviour.Properties.of().mapColor(Blocks.JUNGLE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Jungle_Pink_Paper_Sliding_Door = registerBlock("jungle_pink_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.JUNGLE, BlockBehaviour.Properties.of().mapColor(Blocks.JUNGLE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Jungle_Gray_Paper_Sliding_Door = registerBlock("jungle_gray_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.JUNGLE, BlockBehaviour.Properties.of().mapColor(Blocks.JUNGLE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Jungle_LightGray_Paper_Sliding_Door = registerBlock("jungle_light_gray_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.JUNGLE, BlockBehaviour.Properties.of().mapColor(Blocks.JUNGLE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Jungle_Cyan_Paper_Sliding_Door = registerBlock("jungle_cyan_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.JUNGLE, BlockBehaviour.Properties.of().mapColor(Blocks.JUNGLE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Jungle_Purple_Paper_Sliding_Door = registerBlock("jungle_purple_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.JUNGLE, BlockBehaviour.Properties.of().mapColor(Blocks.JUNGLE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Jungle_Blue_Paper_Sliding_Door = registerBlock("jungle_blue_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.JUNGLE, BlockBehaviour.Properties.of().mapColor(Blocks.JUNGLE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Jungle_Brown_Paper_Sliding_Door = registerBlock("jungle_brown_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.JUNGLE, BlockBehaviour.Properties.of().mapColor(Blocks.JUNGLE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Jungle_Green_Paper_Sliding_Door = registerBlock("jungle_green_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.JUNGLE, BlockBehaviour.Properties.of().mapColor(Blocks.JUNGLE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Jungle_Red_Paper_Sliding_Door = registerBlock("jungle_red_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.JUNGLE, BlockBehaviour.Properties.of().mapColor(Blocks.JUNGLE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Jungle_Black_Paper_Sliding_Door = registerBlock("jungle_black_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.JUNGLE, BlockBehaviour.Properties.of().mapColor(Blocks.JUNGLE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));

    //Acacia
    public static final Supplier<Block> Acacia_White_Paper_Sliding_Door = registerBlock("acacia_white_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.ACACIA, BlockBehaviour.Properties.of().mapColor(Blocks.ACACIA_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Acacia_Orange_Paper_Sliding_Door = registerBlock("acacia_orange_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.ACACIA, BlockBehaviour.Properties.of().mapColor(Blocks.ACACIA_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Acacia_Magenta_Paper_Sliding_Door = registerBlock("acacia_magenta_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.ACACIA, BlockBehaviour.Properties.of().mapColor(Blocks.ACACIA_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Acacia_LightBlue_Paper_Sliding_Door = registerBlock("acacia_light_blue_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.ACACIA, BlockBehaviour.Properties.of().mapColor(Blocks.ACACIA_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Acacia_Yellow_Paper_Sliding_Door = registerBlock("acacia_yellow_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.ACACIA, BlockBehaviour.Properties.of().mapColor(Blocks.ACACIA_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Acacia_Lime_Paper_Sliding_Door = registerBlock("acacia_lime_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.ACACIA, BlockBehaviour.Properties.of().mapColor(Blocks.ACACIA_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Acacia_Pink_Paper_Sliding_Door = registerBlock("acacia_pink_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.ACACIA, BlockBehaviour.Properties.of().mapColor(Blocks.ACACIA_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Acacia_Gray_Paper_Sliding_Door = registerBlock("acacia_gray_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.ACACIA, BlockBehaviour.Properties.of().mapColor(Blocks.ACACIA_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Acacia_LightGray_Paper_Sliding_Door = registerBlock("acacia_light_gray_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.ACACIA, BlockBehaviour.Properties.of().mapColor(Blocks.ACACIA_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Acacia_Cyan_Paper_Sliding_Door = registerBlock("acacia_cyan_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.ACACIA, BlockBehaviour.Properties.of().mapColor(Blocks.ACACIA_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Acacia_Purple_Paper_Sliding_Door = registerBlock("acacia_purple_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.ACACIA, BlockBehaviour.Properties.of().mapColor(Blocks.ACACIA_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Acacia_Blue_Paper_Sliding_Door = registerBlock("acacia_blue_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.ACACIA, BlockBehaviour.Properties.of().mapColor(Blocks.ACACIA_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Acacia_Brown_Paper_Sliding_Door = registerBlock("acacia_brown_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.ACACIA, BlockBehaviour.Properties.of().mapColor(Blocks.ACACIA_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Acacia_Green_Paper_Sliding_Door = registerBlock("acacia_green_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.ACACIA, BlockBehaviour.Properties.of().mapColor(Blocks.ACACIA_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Acacia_Red_Paper_Sliding_Door = registerBlock("acacia_red_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.ACACIA, BlockBehaviour.Properties.of().mapColor(Blocks.ACACIA_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Acacia_Black_Paper_Sliding_Door = registerBlock("acacia_black_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.ACACIA, BlockBehaviour.Properties.of().mapColor(Blocks.ACACIA_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));

    //Dark Oak
    public static final Supplier<Block> Dark_Oak_White_Paper_Sliding_Door = registerBlock("dark_oak_white_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.DARK_OAK, BlockBehaviour.Properties.of().mapColor(Blocks.DARK_OAK_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Dark_Oak_Orange_Paper_Sliding_Door = registerBlock("dark_oak_orange_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.DARK_OAK, BlockBehaviour.Properties.of().mapColor(Blocks.DARK_OAK_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Dark_Oak_Magenta_Paper_Sliding_Door = registerBlock("dark_oak_magenta_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.DARK_OAK, BlockBehaviour.Properties.of().mapColor(Blocks.DARK_OAK_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Dark_Oak_LightBlue_Paper_Sliding_Door = registerBlock("dark_oak_light_blue_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.DARK_OAK, BlockBehaviour.Properties.of().mapColor(Blocks.DARK_OAK_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Dark_Oak_Yellow_Paper_Sliding_Door = registerBlock("dark_oak_yellow_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.DARK_OAK, BlockBehaviour.Properties.of().mapColor(Blocks.DARK_OAK_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Dark_Oak_Lime_Paper_Sliding_Door = registerBlock("dark_oak_lime_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.DARK_OAK, BlockBehaviour.Properties.of().mapColor(Blocks.DARK_OAK_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Dark_Oak_Pink_Paper_Sliding_Door = registerBlock("dark_oak_pink_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.DARK_OAK, BlockBehaviour.Properties.of().mapColor(Blocks.DARK_OAK_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Dark_Oak_Gray_Paper_Sliding_Door = registerBlock("dark_oak_gray_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.DARK_OAK, BlockBehaviour.Properties.of().mapColor(Blocks.DARK_OAK_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Dark_Oak_LightGray_Paper_Sliding_Door = registerBlock("dark_oak_light_gray_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.DARK_OAK, BlockBehaviour.Properties.of().mapColor(Blocks.DARK_OAK_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Dark_Oak_Cyan_Paper_Sliding_Door = registerBlock("dark_oak_cyan_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.DARK_OAK, BlockBehaviour.Properties.of().mapColor(Blocks.DARK_OAK_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Dark_Oak_Purple_Paper_Sliding_Door = registerBlock("dark_oak_purple_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.DARK_OAK, BlockBehaviour.Properties.of().mapColor(Blocks.DARK_OAK_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Dark_Oak_Blue_Paper_Sliding_Door = registerBlock("dark_oak_blue_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.DARK_OAK, BlockBehaviour.Properties.of().mapColor(Blocks.DARK_OAK_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Dark_Oak_Brown_Paper_Sliding_Door = registerBlock("dark_oak_brown_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.DARK_OAK, BlockBehaviour.Properties.of().mapColor(Blocks.DARK_OAK_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Dark_Oak_Green_Paper_Sliding_Door = registerBlock("dark_oak_green_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.DARK_OAK, BlockBehaviour.Properties.of().mapColor(Blocks.DARK_OAK_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Dark_Oak_Red_Paper_Sliding_Door = registerBlock("dark_oak_red_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.DARK_OAK, BlockBehaviour.Properties.of().mapColor(Blocks.DARK_OAK_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Dark_Oak_Black_Paper_Sliding_Door = registerBlock("dark_oak_black_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.DARK_OAK, BlockBehaviour.Properties.of().mapColor(Blocks.DARK_OAK_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));

    //Mangrove
    public static final Supplier<Block> Mangrove_White_Paper_Sliding_Door = registerBlock("mangrove_white_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.MANGROVE, BlockBehaviour.Properties.of().mapColor(Blocks.MANGROVE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Mangrove_Orange_Paper_Sliding_Door = registerBlock("mangrove_orange_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.MANGROVE, BlockBehaviour.Properties.of().mapColor(Blocks.MANGROVE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Mangrove_Magenta_Paper_Sliding_Door = registerBlock("mangrove_magenta_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.MANGROVE, BlockBehaviour.Properties.of().mapColor(Blocks.MANGROVE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Mangrove_LightBlue_Paper_Sliding_Door = registerBlock("mangrove_light_blue_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.MANGROVE, BlockBehaviour.Properties.of().mapColor(Blocks.MANGROVE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Mangrove_Yellow_Paper_Sliding_Door = registerBlock("mangrove_yellow_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.MANGROVE, BlockBehaviour.Properties.of().mapColor(Blocks.MANGROVE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Mangrove_Lime_Paper_Sliding_Door = registerBlock("mangrove_lime_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.MANGROVE, BlockBehaviour.Properties.of().mapColor(Blocks.MANGROVE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Mangrove_Pink_Paper_Sliding_Door = registerBlock("mangrove_pink_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.MANGROVE, BlockBehaviour.Properties.of().mapColor(Blocks.MANGROVE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Mangrove_Gray_Paper_Sliding_Door = registerBlock("mangrove_gray_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.MANGROVE, BlockBehaviour.Properties.of().mapColor(Blocks.MANGROVE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Mangrove_LightGray_Paper_Sliding_Door = registerBlock("mangrove_light_gray_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.MANGROVE, BlockBehaviour.Properties.of().mapColor(Blocks.MANGROVE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Mangrove_Cyan_Paper_Sliding_Door = registerBlock("mangrove_cyan_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.MANGROVE, BlockBehaviour.Properties.of().mapColor(Blocks.MANGROVE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Mangrove_Purple_Paper_Sliding_Door = registerBlock("mangrove_purple_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.MANGROVE, BlockBehaviour.Properties.of().mapColor(Blocks.MANGROVE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Mangrove_Blue_Paper_Sliding_Door = registerBlock("mangrove_blue_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.MANGROVE, BlockBehaviour.Properties.of().mapColor(Blocks.MANGROVE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Mangrove_Brown_Paper_Sliding_Door = registerBlock("mangrove_brown_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.MANGROVE, BlockBehaviour.Properties.of().mapColor(Blocks.MANGROVE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Mangrove_Green_Paper_Sliding_Door = registerBlock("mangrove_green_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.MANGROVE, BlockBehaviour.Properties.of().mapColor(Blocks.MANGROVE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Mangrove_Red_Paper_Sliding_Door = registerBlock("mangrove_red_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.MANGROVE, BlockBehaviour.Properties.of().mapColor(Blocks.MANGROVE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Mangrove_Black_Paper_Sliding_Door = registerBlock("mangrove_black_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.MANGROVE, BlockBehaviour.Properties.of().mapColor(Blocks.MANGROVE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));

    //Bamboo
    public static final Supplier<Block> Bamboo_White_Paper_Sliding_Door = registerBlock("bamboo_white_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.BAMBOO, BlockBehaviour.Properties.of().mapColor(Blocks.BAMBOO_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Bamboo_Orange_Paper_Sliding_Door = registerBlock("bamboo_orange_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.BAMBOO, BlockBehaviour.Properties.of().mapColor(Blocks.BAMBOO_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Bamboo_Magenta_Paper_Sliding_Door = registerBlock("bamboo_magenta_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.BAMBOO, BlockBehaviour.Properties.of().mapColor(Blocks.BAMBOO_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Bamboo_LightBlue_Paper_Sliding_Door = registerBlock("bamboo_light_blue_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.BAMBOO, BlockBehaviour.Properties.of().mapColor(Blocks.BAMBOO_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Bamboo_Yellow_Paper_Sliding_Door = registerBlock("bamboo_yellow_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.BAMBOO, BlockBehaviour.Properties.of().mapColor(Blocks.BAMBOO_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Bamboo_Lime_Paper_Sliding_Door = registerBlock("bamboo_lime_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.BAMBOO, BlockBehaviour.Properties.of().mapColor(Blocks.BAMBOO_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Bamboo_Pink_Paper_Sliding_Door = registerBlock("bamboo_pink_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.BAMBOO, BlockBehaviour.Properties.of().mapColor(Blocks.BAMBOO_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Bamboo_Gray_Paper_Sliding_Door = registerBlock("bamboo_gray_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.BAMBOO, BlockBehaviour.Properties.of().mapColor(Blocks.BAMBOO_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Bamboo_LightGray_Paper_Sliding_Door = registerBlock("bamboo_light_gray_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.BAMBOO, BlockBehaviour.Properties.of().mapColor(Blocks.BAMBOO_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Bamboo_Cyan_Paper_Sliding_Door = registerBlock("bamboo_cyan_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.BAMBOO, BlockBehaviour.Properties.of().mapColor(Blocks.BAMBOO_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Bamboo_Purple_Paper_Sliding_Door = registerBlock("bamboo_purple_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.BAMBOO, BlockBehaviour.Properties.of().mapColor(Blocks.BAMBOO_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Bamboo_Blue_Paper_Sliding_Door = registerBlock("bamboo_blue_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.BAMBOO, BlockBehaviour.Properties.of().mapColor(Blocks.BAMBOO_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Bamboo_Brown_Paper_Sliding_Door = registerBlock("bamboo_brown_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.BAMBOO, BlockBehaviour.Properties.of().mapColor(Blocks.BAMBOO_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Bamboo_Green_Paper_Sliding_Door = registerBlock("bamboo_green_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.BAMBOO, BlockBehaviour.Properties.of().mapColor(Blocks.BAMBOO_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Bamboo_Red_Paper_Sliding_Door = registerBlock("bamboo_red_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.BAMBOO, BlockBehaviour.Properties.of().mapColor(Blocks.BAMBOO_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Bamboo_Black_Paper_Sliding_Door = registerBlock("bamboo_black_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.BAMBOO, BlockBehaviour.Properties.of().mapColor(Blocks.BAMBOO_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Cherry_White_Paper_Sliding_Door = registerBlock("cherry_white_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.CHERRY, BlockBehaviour.Properties.of().mapColor(Blocks.CHERRY_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));

    //Cherry
    public static final Supplier<Block> Cherry_Orange_Paper_Sliding_Door = registerBlock("cherry_orange_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.CHERRY, BlockBehaviour.Properties.of().mapColor(Blocks.CHERRY_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Cherry_Magenta_Paper_Sliding_Door = registerBlock("cherry_magenta_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.CHERRY, BlockBehaviour.Properties.of().mapColor(Blocks.CHERRY_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Cherry_LightBlue_Paper_Sliding_Door = registerBlock("cherry_light_blue_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.CHERRY, BlockBehaviour.Properties.of().mapColor(Blocks.CHERRY_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Cherry_Yellow_Paper_Sliding_Door = registerBlock("cherry_yellow_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.CHERRY, BlockBehaviour.Properties.of().mapColor(Blocks.CHERRY_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Cherry_Lime_Paper_Sliding_Door = registerBlock("cherry_lime_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.CHERRY, BlockBehaviour.Properties.of().mapColor(Blocks.CHERRY_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Cherry_Pink_Paper_Sliding_Door = registerBlock("cherry_pink_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.CHERRY, BlockBehaviour.Properties.of().mapColor(Blocks.CHERRY_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Cherry_Gray_Paper_Sliding_Door = registerBlock("cherry_gray_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.CHERRY, BlockBehaviour.Properties.of().mapColor(Blocks.CHERRY_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Cherry_LightGray_Paper_Sliding_Door = registerBlock("cherry_light_gray_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.CHERRY, BlockBehaviour.Properties.of().mapColor(Blocks.CHERRY_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Cherry_Cyan_Paper_Sliding_Door = registerBlock("cherry_cyan_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.CHERRY, BlockBehaviour.Properties.of().mapColor(Blocks.CHERRY_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Cherry_Purple_Paper_Sliding_Door = registerBlock("cherry_purple_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.CHERRY, BlockBehaviour.Properties.of().mapColor(Blocks.CHERRY_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Cherry_Blue_Paper_Sliding_Door = registerBlock("cherry_blue_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.CHERRY, BlockBehaviour.Properties.of().mapColor(Blocks.CHERRY_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Cherry_Brown_Paper_Sliding_Door = registerBlock("cherry_brown_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.CHERRY, BlockBehaviour.Properties.of().mapColor(Blocks.CHERRY_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Cherry_Green_Paper_Sliding_Door = registerBlock("cherry_green_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.CHERRY, BlockBehaviour.Properties.of().mapColor(Blocks.CHERRY_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Cherry_Red_Paper_Sliding_Door = registerBlock("cherry_red_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.CHERRY, BlockBehaviour.Properties.of().mapColor(Blocks.CHERRY_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Cherry_Black_Paper_Sliding_Door = registerBlock("cherry_black_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.CHERRY, BlockBehaviour.Properties.of().mapColor(Blocks.CHERRY_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));

    //Crimson
    public static final Supplier<Block> Crimson_White_Paper_Sliding_Door = registerBlock("crimson_white_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.CRIMSON, BlockBehaviour.Properties.of().mapColor(Blocks.CRIMSON_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Crimson_Orange_Paper_Sliding_Door = registerBlock("crimson_orange_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.CRIMSON, BlockBehaviour.Properties.of().mapColor(Blocks.CRIMSON_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Crimson_Magenta_Paper_Sliding_Door = registerBlock("crimson_magenta_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.CRIMSON, BlockBehaviour.Properties.of().mapColor(Blocks.CRIMSON_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Crimson_LightBlue_Paper_Sliding_Door = registerBlock("crimson_light_blue_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.CRIMSON, BlockBehaviour.Properties.of().mapColor(Blocks.CRIMSON_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Crimson_Yellow_Paper_Sliding_Door = registerBlock("crimson_yellow_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.CRIMSON, BlockBehaviour.Properties.of().mapColor(Blocks.CRIMSON_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Crimson_Lime_Paper_Sliding_Door = registerBlock("crimson_lime_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.CRIMSON, BlockBehaviour.Properties.of().mapColor(Blocks.CRIMSON_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Crimson_Pink_Paper_Sliding_Door = registerBlock("crimson_pink_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.CRIMSON, BlockBehaviour.Properties.of().mapColor(Blocks.CRIMSON_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Crimson_Gray_Paper_Sliding_Door = registerBlock("crimson_gray_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.CRIMSON, BlockBehaviour.Properties.of().mapColor(Blocks.CRIMSON_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Crimson_LightGray_Paper_Sliding_Door = registerBlock("crimson_light_gray_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.CRIMSON, BlockBehaviour.Properties.of().mapColor(Blocks.CRIMSON_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Crimson_Cyan_Paper_Sliding_Door = registerBlock("crimson_cyan_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.CRIMSON, BlockBehaviour.Properties.of().mapColor(Blocks.CRIMSON_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Crimson_Purple_Paper_Sliding_Door = registerBlock("crimson_purple_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.CRIMSON, BlockBehaviour.Properties.of().mapColor(Blocks.CRIMSON_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Crimson_Blue_Paper_Sliding_Door = registerBlock("crimson_blue_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.CRIMSON, BlockBehaviour.Properties.of().mapColor(Blocks.CRIMSON_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Crimson_Brown_Paper_Sliding_Door = registerBlock("crimson_brown_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.CRIMSON, BlockBehaviour.Properties.of().mapColor(Blocks.CRIMSON_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Crimson_Green_Paper_Sliding_Door = registerBlock("crimson_green_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.CRIMSON, BlockBehaviour.Properties.of().mapColor(Blocks.CRIMSON_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Crimson_Red_Paper_Sliding_Door = registerBlock("crimson_red_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.CRIMSON, BlockBehaviour.Properties.of().mapColor(Blocks.CRIMSON_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Crimson_Black_Paper_Sliding_Door = registerBlock("crimson_black_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.CRIMSON, BlockBehaviour.Properties.of().mapColor(Blocks.CRIMSON_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));

    //Warped
    public static final Supplier<Block> Warped_White_Paper_Sliding_Door = registerBlock("warped_white_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.WARPED, BlockBehaviour.Properties.of().mapColor(Blocks.WARPED_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Warped_Orange_Paper_Sliding_Door = registerBlock("warped_orange_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.WARPED, BlockBehaviour.Properties.of().mapColor(Blocks.WARPED_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Warped_Magenta_Paper_Sliding_Door = registerBlock("warped_magenta_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.WARPED, BlockBehaviour.Properties.of().mapColor(Blocks.WARPED_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Warped_LightBlue_Paper_Sliding_Door = registerBlock("warped_light_blue_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.WARPED, BlockBehaviour.Properties.of().mapColor(Blocks.WARPED_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Warped_Yellow_Paper_Sliding_Door = registerBlock("warped_yellow_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.WARPED, BlockBehaviour.Properties.of().mapColor(Blocks.WARPED_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Warped_Lime_Paper_Sliding_Door = registerBlock("warped_lime_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.WARPED, BlockBehaviour.Properties.of().mapColor(Blocks.WARPED_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Warped_Pink_Paper_Sliding_Door = registerBlock("warped_pink_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.WARPED, BlockBehaviour.Properties.of().mapColor(Blocks.WARPED_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Warped_Gray_Paper_Sliding_Door = registerBlock("warped_gray_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.WARPED, BlockBehaviour.Properties.of().mapColor(Blocks.WARPED_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Warped_LightGray_Paper_Sliding_Door = registerBlock("warped_light_gray_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.WARPED, BlockBehaviour.Properties.of().mapColor(Blocks.WARPED_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Warped_Cyan_Paper_Sliding_Door = registerBlock("warped_cyan_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.WARPED, BlockBehaviour.Properties.of().mapColor(Blocks.WARPED_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Warped_Purple_Paper_Sliding_Door = registerBlock("warped_purple_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.WARPED, BlockBehaviour.Properties.of().mapColor(Blocks.WARPED_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Warped_Blue_Paper_Sliding_Door = registerBlock("warped_blue_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.WARPED, BlockBehaviour.Properties.of().mapColor(Blocks.WARPED_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Warped_Brown_Paper_Sliding_Door = registerBlock("warped_brown_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.WARPED, BlockBehaviour.Properties.of().mapColor(Blocks.WARPED_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Warped_Green_Paper_Sliding_Door = registerBlock("warped_green_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.WARPED, BlockBehaviour.Properties.of().mapColor(Blocks.WARPED_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Warped_Red_Paper_Sliding_Door = registerBlock("warped_red_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.WARPED, BlockBehaviour.Properties.of().mapColor(Blocks.WARPED_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Warped_Black_Paper_Sliding_Door = registerBlock("warped_black_paper_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.WARPED, BlockBehaviour.Properties.of().mapColor(Blocks.WARPED_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));

    public static final Supplier<Block> Oak_White_Grid_Glass_Sliding_Door = registerBlock("oak_white_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.OAK, BlockBehaviour.Properties.of().mapColor(Blocks.OAK_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Oak_Orange_Grid_Glass_Sliding_Door = registerBlock("oak_orange_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.OAK, BlockBehaviour.Properties.of().mapColor(Blocks.OAK_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Oak_Magenta_Grid_Glass_Sliding_Door = registerBlock("oak_magenta_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.OAK, BlockBehaviour.Properties.of().mapColor(Blocks.OAK_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Oak_LightBlue_Grid_Glass_Sliding_Door = registerBlock("oak_light_blue_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.OAK, BlockBehaviour.Properties.of().mapColor(Blocks.OAK_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Oak_Yellow_Grid_Glass_Sliding_Door = registerBlock("oak_yellow_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.OAK, BlockBehaviour.Properties.of().mapColor(Blocks.OAK_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Oak_Lime_Grid_Glass_Sliding_Door = registerBlock("oak_lime_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.OAK, BlockBehaviour.Properties.of().mapColor(Blocks.OAK_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Oak_Pink_Grid_Glass_Sliding_Door = registerBlock("oak_pink_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.OAK, BlockBehaviour.Properties.of().mapColor(Blocks.OAK_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Oak_Gray_Grid_Glass_Sliding_Door = registerBlock("oak_gray_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.OAK, BlockBehaviour.Properties.of().mapColor(Blocks.OAK_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Oak_LightGray_Grid_Glass_Sliding_Door = registerBlock("oak_light_gray_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.OAK, BlockBehaviour.Properties.of().mapColor(Blocks.OAK_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Oak_Cyan_Grid_Glass_Sliding_Door = registerBlock("oak_cyan_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.OAK, BlockBehaviour.Properties.of().mapColor(Blocks.OAK_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Oak_Purple_Grid_Glass_Sliding_Door = registerBlock("oak_purple_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.OAK, BlockBehaviour.Properties.of().mapColor(Blocks.OAK_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Oak_Blue_Grid_Glass_Sliding_Door = registerBlock("oak_blue_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.OAK, BlockBehaviour.Properties.of().mapColor(Blocks.OAK_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Oak_Brown_Grid_Glass_Sliding_Door = registerBlock("oak_brown_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.OAK, BlockBehaviour.Properties.of().mapColor(Blocks.OAK_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Oak_Green_Grid_Glass_Sliding_Door = registerBlock("oak_green_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.OAK, BlockBehaviour.Properties.of().mapColor(Blocks.OAK_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Oak_Red_Grid_Glass_Sliding_Door = registerBlock("oak_red_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.OAK, BlockBehaviour.Properties.of().mapColor(Blocks.OAK_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Oak_Black_Grid_Glass_Sliding_Door = registerBlock("oak_black_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.OAK, BlockBehaviour.Properties.of().mapColor(Blocks.OAK_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Spruce_White_Grid_Glass_Sliding_Door = registerBlock("spruce_white_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.SPRUCE, BlockBehaviour.Properties.of().mapColor(Blocks.SPRUCE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Spruce_Orange_Grid_Glass_Sliding_Door = registerBlock("spruce_orange_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.SPRUCE, BlockBehaviour.Properties.of().mapColor(Blocks.SPRUCE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Spruce_Magenta_Grid_Glass_Sliding_Door = registerBlock("spruce_magenta_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.SPRUCE, BlockBehaviour.Properties.of().mapColor(Blocks.SPRUCE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Spruce_LightBlue_Grid_Glass_Sliding_Door = registerBlock("spruce_light_blue_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.SPRUCE, BlockBehaviour.Properties.of().mapColor(Blocks.SPRUCE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Spruce_Yellow_Grid_Glass_Sliding_Door = registerBlock("spruce_yellow_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.SPRUCE, BlockBehaviour.Properties.of().mapColor(Blocks.SPRUCE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Spruce_Lime_Grid_Glass_Sliding_Door = registerBlock("spruce_lime_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.SPRUCE, BlockBehaviour.Properties.of().mapColor(Blocks.SPRUCE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Spruce_Pink_Grid_Glass_Sliding_Door = registerBlock("spruce_pink_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.SPRUCE, BlockBehaviour.Properties.of().mapColor(Blocks.SPRUCE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Spruce_Gray_Grid_Glass_Sliding_Door = registerBlock("spruce_gray_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.SPRUCE, BlockBehaviour.Properties.of().mapColor(Blocks.SPRUCE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Spruce_LightGray_Grid_Glass_Sliding_Door = registerBlock("spruce_light_gray_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.SPRUCE, BlockBehaviour.Properties.of().mapColor(Blocks.SPRUCE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Spruce_Cyan_Grid_Glass_Sliding_Door = registerBlock("spruce_cyan_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.SPRUCE, BlockBehaviour.Properties.of().mapColor(Blocks.SPRUCE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Spruce_Purple_Grid_Glass_Sliding_Door = registerBlock("spruce_purple_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.SPRUCE, BlockBehaviour.Properties.of().mapColor(Blocks.SPRUCE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Spruce_Blue_Grid_Glass_Sliding_Door = registerBlock("spruce_blue_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.SPRUCE, BlockBehaviour.Properties.of().mapColor(Blocks.SPRUCE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Spruce_Brown_Grid_Glass_Sliding_Door = registerBlock("spruce_brown_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.SPRUCE, BlockBehaviour.Properties.of().mapColor(Blocks.SPRUCE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Spruce_Green_Grid_Glass_Sliding_Door = registerBlock("spruce_green_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.SPRUCE, BlockBehaviour.Properties.of().mapColor(Blocks.SPRUCE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Spruce_Red_Grid_Glass_Sliding_Door = registerBlock("spruce_red_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.SPRUCE, BlockBehaviour.Properties.of().mapColor(Blocks.SPRUCE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Spruce_Black_Grid_Glass_Sliding_Door = registerBlock("spruce_black_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.SPRUCE, BlockBehaviour.Properties.of().mapColor(Blocks.SPRUCE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Birch_White_Grid_Glass_Sliding_Door = registerBlock("birch_white_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.BIRCH, BlockBehaviour.Properties.of().mapColor(Blocks.BIRCH_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Birch_Orange_Grid_Glass_Sliding_Door = registerBlock("birch_orange_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.BIRCH, BlockBehaviour.Properties.of().mapColor(Blocks.BIRCH_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Birch_Magenta_Grid_Glass_Sliding_Door = registerBlock("birch_magenta_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.BIRCH, BlockBehaviour.Properties.of().mapColor(Blocks.BIRCH_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Birch_LightBlue_Grid_Glass_Sliding_Door = registerBlock("birch_light_blue_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.BIRCH, BlockBehaviour.Properties.of().mapColor(Blocks.BIRCH_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Birch_Yellow_Grid_Glass_Sliding_Door = registerBlock("birch_yellow_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.BIRCH, BlockBehaviour.Properties.of().mapColor(Blocks.BIRCH_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Birch_Lime_Grid_Glass_Sliding_Door = registerBlock("birch_lime_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.BIRCH, BlockBehaviour.Properties.of().mapColor(Blocks.BIRCH_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Birch_Pink_Grid_Glass_Sliding_Door = registerBlock("birch_pink_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.BIRCH, BlockBehaviour.Properties.of().mapColor(Blocks.BIRCH_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Birch_Gray_Grid_Glass_Sliding_Door = registerBlock("birch_gray_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.BIRCH, BlockBehaviour.Properties.of().mapColor(Blocks.BIRCH_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Birch_LightGray_Grid_Glass_Sliding_Door = registerBlock("birch_light_gray_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.BIRCH, BlockBehaviour.Properties.of().mapColor(Blocks.BIRCH_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Birch_Cyan_Grid_Glass_Sliding_Door = registerBlock("birch_cyan_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.BIRCH, BlockBehaviour.Properties.of().mapColor(Blocks.BIRCH_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Birch_Purple_Grid_Glass_Sliding_Door = registerBlock("birch_purple_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.BIRCH, BlockBehaviour.Properties.of().mapColor(Blocks.BIRCH_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Birch_Blue_Grid_Glass_Sliding_Door = registerBlock("birch_blue_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.BIRCH, BlockBehaviour.Properties.of().mapColor(Blocks.BIRCH_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Birch_Brown_Grid_Glass_Sliding_Door = registerBlock("birch_brown_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.BIRCH, BlockBehaviour.Properties.of().mapColor(Blocks.BIRCH_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Birch_Green_Grid_Glass_Sliding_Door = registerBlock("birch_green_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.BIRCH, BlockBehaviour.Properties.of().mapColor(Blocks.BIRCH_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Birch_Red_Grid_Glass_Sliding_Door = registerBlock("birch_red_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.BIRCH, BlockBehaviour.Properties.of().mapColor(Blocks.BIRCH_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Birch_Black_Grid_Glass_Sliding_Door = registerBlock("birch_black_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.BIRCH, BlockBehaviour.Properties.of().mapColor(Blocks.BIRCH_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Jungle_White_Grid_Glass_Sliding_Door = registerBlock("jungle_white_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.JUNGLE, BlockBehaviour.Properties.of().mapColor(Blocks.JUNGLE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Jungle_Orange_Grid_Glass_Sliding_Door = registerBlock("jungle_orange_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.JUNGLE, BlockBehaviour.Properties.of().mapColor(Blocks.JUNGLE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Jungle_Magenta_Grid_Glass_Sliding_Door = registerBlock("jungle_magenta_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.JUNGLE, BlockBehaviour.Properties.of().mapColor(Blocks.JUNGLE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Jungle_LightBlue_Grid_Glass_Sliding_Door = registerBlock("jungle_light_blue_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.JUNGLE, BlockBehaviour.Properties.of().mapColor(Blocks.JUNGLE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Jungle_Yellow_Grid_Glass_Sliding_Door = registerBlock("jungle_yellow_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.JUNGLE, BlockBehaviour.Properties.of().mapColor(Blocks.JUNGLE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Jungle_Lime_Grid_Glass_Sliding_Door = registerBlock("jungle_lime_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.JUNGLE, BlockBehaviour.Properties.of().mapColor(Blocks.JUNGLE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Jungle_Pink_Grid_Glass_Sliding_Door = registerBlock("jungle_pink_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.JUNGLE, BlockBehaviour.Properties.of().mapColor(Blocks.JUNGLE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Jungle_Gray_Grid_Glass_Sliding_Door = registerBlock("jungle_gray_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.JUNGLE, BlockBehaviour.Properties.of().mapColor(Blocks.JUNGLE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Jungle_LightGray_Grid_Glass_Sliding_Door = registerBlock("jungle_light_gray_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.JUNGLE, BlockBehaviour.Properties.of().mapColor(Blocks.JUNGLE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Jungle_Cyan_Grid_Glass_Sliding_Door = registerBlock("jungle_cyan_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.JUNGLE, BlockBehaviour.Properties.of().mapColor(Blocks.JUNGLE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Jungle_Purple_Grid_Glass_Sliding_Door = registerBlock("jungle_purple_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.JUNGLE, BlockBehaviour.Properties.of().mapColor(Blocks.JUNGLE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Jungle_Blue_Grid_Glass_Sliding_Door = registerBlock("jungle_blue_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.JUNGLE, BlockBehaviour.Properties.of().mapColor(Blocks.JUNGLE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Jungle_Brown_Grid_Glass_Sliding_Door = registerBlock("jungle_brown_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.JUNGLE, BlockBehaviour.Properties.of().mapColor(Blocks.JUNGLE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Jungle_Green_Grid_Glass_Sliding_Door = registerBlock("jungle_green_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.JUNGLE, BlockBehaviour.Properties.of().mapColor(Blocks.JUNGLE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Jungle_Red_Grid_Glass_Sliding_Door = registerBlock("jungle_red_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.JUNGLE, BlockBehaviour.Properties.of().mapColor(Blocks.JUNGLE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Jungle_Black_Grid_Glass_Sliding_Door = registerBlock("jungle_black_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.JUNGLE, BlockBehaviour.Properties.of().mapColor(Blocks.JUNGLE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Acacia_White_Grid_Glass_Sliding_Door = registerBlock("acacia_white_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.ACACIA, BlockBehaviour.Properties.of().mapColor(Blocks.ACACIA_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Acacia_Orange_Grid_Glass_Sliding_Door = registerBlock("acacia_orange_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.ACACIA, BlockBehaviour.Properties.of().mapColor(Blocks.ACACIA_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Acacia_Magenta_Grid_Glass_Sliding_Door = registerBlock("acacia_magenta_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.ACACIA, BlockBehaviour.Properties.of().mapColor(Blocks.ACACIA_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Acacia_LightBlue_Grid_Glass_Sliding_Door = registerBlock("acacia_light_blue_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.ACACIA, BlockBehaviour.Properties.of().mapColor(Blocks.ACACIA_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Acacia_Yellow_Grid_Glass_Sliding_Door = registerBlock("acacia_yellow_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.ACACIA, BlockBehaviour.Properties.of().mapColor(Blocks.ACACIA_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Acacia_Lime_Grid_Glass_Sliding_Door = registerBlock("acacia_lime_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.ACACIA, BlockBehaviour.Properties.of().mapColor(Blocks.ACACIA_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Acacia_Pink_Grid_Glass_Sliding_Door = registerBlock("acacia_pink_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.ACACIA, BlockBehaviour.Properties.of().mapColor(Blocks.ACACIA_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Acacia_Gray_Grid_Glass_Sliding_Door = registerBlock("acacia_gray_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.ACACIA, BlockBehaviour.Properties.of().mapColor(Blocks.ACACIA_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Acacia_LightGray_Grid_Glass_Sliding_Door = registerBlock("acacia_light_gray_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.ACACIA, BlockBehaviour.Properties.of().mapColor(Blocks.ACACIA_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Acacia_Cyan_Grid_Glass_Sliding_Door = registerBlock("acacia_cyan_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.ACACIA, BlockBehaviour.Properties.of().mapColor(Blocks.ACACIA_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Acacia_Purple_Grid_Glass_Sliding_Door = registerBlock("acacia_purple_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.ACACIA, BlockBehaviour.Properties.of().mapColor(Blocks.ACACIA_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Acacia_Blue_Grid_Glass_Sliding_Door = registerBlock("acacia_blue_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.ACACIA, BlockBehaviour.Properties.of().mapColor(Blocks.ACACIA_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Acacia_Brown_Grid_Glass_Sliding_Door = registerBlock("acacia_brown_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.ACACIA, BlockBehaviour.Properties.of().mapColor(Blocks.ACACIA_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Acacia_Green_Grid_Glass_Sliding_Door = registerBlock("acacia_green_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.ACACIA, BlockBehaviour.Properties.of().mapColor(Blocks.ACACIA_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Acacia_Red_Grid_Glass_Sliding_Door = registerBlock("acacia_red_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.ACACIA, BlockBehaviour.Properties.of().mapColor(Blocks.ACACIA_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Acacia_Black_Grid_Glass_Sliding_Door = registerBlock("acacia_black_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.ACACIA, BlockBehaviour.Properties.of().mapColor(Blocks.ACACIA_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> DarkOak_White_Grid_Glass_Sliding_Door = registerBlock("dark_oak_white_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.DARK_OAK, BlockBehaviour.Properties.of().mapColor(Blocks.DARK_OAK_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> DarkOak_Orange_Grid_Glass_Sliding_Door = registerBlock("dark_oak_orange_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.DARK_OAK, BlockBehaviour.Properties.of().mapColor(Blocks.DARK_OAK_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> DarkOak_Magenta_Grid_Glass_Sliding_Door = registerBlock("dark_oak_magenta_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.DARK_OAK, BlockBehaviour.Properties.of().mapColor(Blocks.DARK_OAK_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> DarkOak_LightBlue_Grid_Glass_Sliding_Door = registerBlock("dark_oak_light_blue_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.DARK_OAK, BlockBehaviour.Properties.of().mapColor(Blocks.DARK_OAK_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> DarkOak_Yellow_Grid_Glass_Sliding_Door = registerBlock("dark_oak_yellow_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.DARK_OAK, BlockBehaviour.Properties.of().mapColor(Blocks.DARK_OAK_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> DarkOak_Lime_Grid_Glass_Sliding_Door = registerBlock("dark_oak_lime_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.DARK_OAK, BlockBehaviour.Properties.of().mapColor(Blocks.DARK_OAK_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> DarkOak_Pink_Grid_Glass_Sliding_Door = registerBlock("dark_oak_pink_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.DARK_OAK, BlockBehaviour.Properties.of().mapColor(Blocks.DARK_OAK_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> DarkOak_Gray_Grid_Glass_Sliding_Door = registerBlock("dark_oak_gray_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.DARK_OAK, BlockBehaviour.Properties.of().mapColor(Blocks.DARK_OAK_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> DarkOak_LightGray_Grid_Glass_Sliding_Door = registerBlock("dark_oak_light_gray_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.DARK_OAK, BlockBehaviour.Properties.of().mapColor(Blocks.DARK_OAK_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> DarkOak_Cyan_Grid_Glass_Sliding_Door = registerBlock("dark_oak_cyan_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.DARK_OAK, BlockBehaviour.Properties.of().mapColor(Blocks.DARK_OAK_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> DarkOak_Purple_Grid_Glass_Sliding_Door = registerBlock("dark_oak_purple_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.DARK_OAK, BlockBehaviour.Properties.of().mapColor(Blocks.DARK_OAK_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> DarkOak_Blue_Grid_Glass_Sliding_Door = registerBlock("dark_oak_blue_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.DARK_OAK, BlockBehaviour.Properties.of().mapColor(Blocks.DARK_OAK_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> DarkOak_Brown_Grid_Glass_Sliding_Door = registerBlock("dark_oak_brown_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.DARK_OAK, BlockBehaviour.Properties.of().mapColor(Blocks.DARK_OAK_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> DarkOak_Green_Grid_Glass_Sliding_Door = registerBlock("dark_oak_green_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.DARK_OAK, BlockBehaviour.Properties.of().mapColor(Blocks.DARK_OAK_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> DarkOak_Red_Grid_Glass_Sliding_Door = registerBlock("dark_oak_red_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.DARK_OAK, BlockBehaviour.Properties.of().mapColor(Blocks.DARK_OAK_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> DarkOak_Black_Grid_Glass_Sliding_Door = registerBlock("dark_oak_black_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.DARK_OAK, BlockBehaviour.Properties.of().mapColor(Blocks.DARK_OAK_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Mangrove_White_Grid_Glass_Sliding_Door = registerBlock("mangrove_white_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.MANGROVE, BlockBehaviour.Properties.of().mapColor(Blocks.MANGROVE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Mangrove_Orange_Grid_Glass_Sliding_Door = registerBlock("mangrove_orange_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.MANGROVE, BlockBehaviour.Properties.of().mapColor(Blocks.MANGROVE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Mangrove_Magenta_Grid_Glass_Sliding_Door = registerBlock("mangrove_magenta_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.MANGROVE, BlockBehaviour.Properties.of().mapColor(Blocks.MANGROVE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Mangrove_LightBlue_Grid_Glass_Sliding_Door = registerBlock("mangrove_light_blue_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.MANGROVE, BlockBehaviour.Properties.of().mapColor(Blocks.MANGROVE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Mangrove_Yellow_Grid_Glass_Sliding_Door = registerBlock("mangrove_yellow_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.MANGROVE, BlockBehaviour.Properties.of().mapColor(Blocks.MANGROVE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Mangrove_Lime_Grid_Glass_Sliding_Door = registerBlock("mangrove_lime_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.MANGROVE, BlockBehaviour.Properties.of().mapColor(Blocks.MANGROVE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Mangrove_Pink_Grid_Glass_Sliding_Door = registerBlock("mangrove_pink_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.MANGROVE, BlockBehaviour.Properties.of().mapColor(Blocks.MANGROVE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Mangrove_Gray_Grid_Glass_Sliding_Door = registerBlock("mangrove_gray_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.MANGROVE, BlockBehaviour.Properties.of().mapColor(Blocks.MANGROVE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Mangrove_LightGray_Grid_Glass_Sliding_Door = registerBlock("mangrove_light_gray_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.MANGROVE, BlockBehaviour.Properties.of().mapColor(Blocks.MANGROVE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Mangrove_Cyan_Grid_Glass_Sliding_Door = registerBlock("mangrove_cyan_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.MANGROVE, BlockBehaviour.Properties.of().mapColor(Blocks.MANGROVE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Mangrove_Purple_Grid_Glass_Sliding_Door = registerBlock("mangrove_purple_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.MANGROVE, BlockBehaviour.Properties.of().mapColor(Blocks.MANGROVE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Mangrove_Blue_Grid_Glass_Sliding_Door = registerBlock("mangrove_blue_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.MANGROVE, BlockBehaviour.Properties.of().mapColor(Blocks.MANGROVE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Mangrove_Brown_Grid_Glass_Sliding_Door = registerBlock("mangrove_brown_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.MANGROVE, BlockBehaviour.Properties.of().mapColor(Blocks.MANGROVE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Mangrove_Green_Grid_Glass_Sliding_Door = registerBlock("mangrove_green_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.MANGROVE, BlockBehaviour.Properties.of().mapColor(Blocks.MANGROVE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Mangrove_Red_Grid_Glass_Sliding_Door = registerBlock("mangrove_red_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.MANGROVE, BlockBehaviour.Properties.of().mapColor(Blocks.MANGROVE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Mangrove_Black_Grid_Glass_Sliding_Door = registerBlock("mangrove_black_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.MANGROVE, BlockBehaviour.Properties.of().mapColor(Blocks.MANGROVE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Bamboo_White_Grid_Glass_Sliding_Door = registerBlock("bamboo_white_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.BAMBOO, BlockBehaviour.Properties.of().mapColor(Blocks.BAMBOO_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Bamboo_Orange_Grid_Glass_Sliding_Door = registerBlock("bamboo_orange_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.BAMBOO, BlockBehaviour.Properties.of().mapColor(Blocks.BAMBOO_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Bamboo_Magenta_Grid_Glass_Sliding_Door = registerBlock("bamboo_magenta_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.BAMBOO, BlockBehaviour.Properties.of().mapColor(Blocks.BAMBOO_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Bamboo_LightBlue_Grid_Glass_Sliding_Door = registerBlock("bamboo_light_blue_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.BAMBOO, BlockBehaviour.Properties.of().mapColor(Blocks.BAMBOO_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Bamboo_Yellow_Grid_Glass_Sliding_Door = registerBlock("bamboo_yellow_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.BAMBOO, BlockBehaviour.Properties.of().mapColor(Blocks.BAMBOO_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Bamboo_Lime_Grid_Glass_Sliding_Door = registerBlock("bamboo_lime_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.BAMBOO, BlockBehaviour.Properties.of().mapColor(Blocks.BAMBOO_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Bamboo_Pink_Grid_Glass_Sliding_Door = registerBlock("bamboo_pink_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.BAMBOO, BlockBehaviour.Properties.of().mapColor(Blocks.BAMBOO_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Bamboo_Gray_Grid_Glass_Sliding_Door = registerBlock("bamboo_gray_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.BAMBOO, BlockBehaviour.Properties.of().mapColor(Blocks.BAMBOO_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Bamboo_LightGray_Grid_Glass_Sliding_Door = registerBlock("bamboo_light_gray_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.BAMBOO, BlockBehaviour.Properties.of().mapColor(Blocks.BAMBOO_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Bamboo_Cyan_Grid_Glass_Sliding_Door = registerBlock("bamboo_cyan_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.BAMBOO, BlockBehaviour.Properties.of().mapColor(Blocks.BAMBOO_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Bamboo_Purple_Grid_Glass_Sliding_Door = registerBlock("bamboo_purple_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.BAMBOO, BlockBehaviour.Properties.of().mapColor(Blocks.BAMBOO_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Bamboo_Blue_Grid_Glass_Sliding_Door = registerBlock("bamboo_blue_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.BAMBOO, BlockBehaviour.Properties.of().mapColor(Blocks.BAMBOO_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Bamboo_Brown_Grid_Glass_Sliding_Door = registerBlock("bamboo_brown_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.BAMBOO, BlockBehaviour.Properties.of().mapColor(Blocks.BAMBOO_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Bamboo_Green_Grid_Glass_Sliding_Door = registerBlock("bamboo_green_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.BAMBOO, BlockBehaviour.Properties.of().mapColor(Blocks.BAMBOO_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Bamboo_Red_Grid_Glass_Sliding_Door = registerBlock("bamboo_red_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.BAMBOO, BlockBehaviour.Properties.of().mapColor(Blocks.BAMBOO_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Bamboo_Black_Grid_Glass_Sliding_Door = registerBlock("bamboo_black_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.BAMBOO, BlockBehaviour.Properties.of().mapColor(Blocks.BAMBOO_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Cherry_White_Grid_Glass_Sliding_Door = registerBlock("cherry_white_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.CHERRY, BlockBehaviour.Properties.of().mapColor(Blocks.CHERRY_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Cherry_Orange_Grid_Glass_Sliding_Door = registerBlock("cherry_orange_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.CHERRY, BlockBehaviour.Properties.of().mapColor(Blocks.CHERRY_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Cherry_Magenta_Grid_Glass_Sliding_Door = registerBlock("cherry_magenta_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.CHERRY, BlockBehaviour.Properties.of().mapColor(Blocks.CHERRY_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Cherry_LightBlue_Grid_Glass_Sliding_Door = registerBlock("cherry_light_blue_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.CHERRY, BlockBehaviour.Properties.of().mapColor(Blocks.CHERRY_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Cherry_Yellow_Grid_Glass_Sliding_Door = registerBlock("cherry_yellow_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.CHERRY, BlockBehaviour.Properties.of().mapColor(Blocks.CHERRY_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Cherry_Lime_Grid_Glass_Sliding_Door = registerBlock("cherry_lime_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.CHERRY, BlockBehaviour.Properties.of().mapColor(Blocks.CHERRY_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Cherry_Pink_Grid_Glass_Sliding_Door = registerBlock("cherry_pink_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.CHERRY, BlockBehaviour.Properties.of().mapColor(Blocks.CHERRY_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Cherry_Gray_Grid_Glass_Sliding_Door = registerBlock("cherry_gray_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.CHERRY, BlockBehaviour.Properties.of().mapColor(Blocks.CHERRY_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Cherry_LightGray_Grid_Glass_Sliding_Door = registerBlock("cherry_light_gray_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.CHERRY, BlockBehaviour.Properties.of().mapColor(Blocks.CHERRY_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Cherry_Cyan_Grid_Glass_Sliding_Door = registerBlock("cherry_cyan_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.CHERRY, BlockBehaviour.Properties.of().mapColor(Blocks.CHERRY_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Cherry_Purple_Grid_Glass_Sliding_Door = registerBlock("cherry_purple_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.CHERRY, BlockBehaviour.Properties.of().mapColor(Blocks.CHERRY_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Cherry_Blue_Grid_Glass_Sliding_Door = registerBlock("cherry_blue_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.CHERRY, BlockBehaviour.Properties.of().mapColor(Blocks.CHERRY_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Cherry_Brown_Grid_Glass_Sliding_Door = registerBlock("cherry_brown_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.CHERRY, BlockBehaviour.Properties.of().mapColor(Blocks.CHERRY_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Cherry_Green_Grid_Glass_Sliding_Door = registerBlock("cherry_green_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.CHERRY, BlockBehaviour.Properties.of().mapColor(Blocks.CHERRY_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Cherry_Red_Grid_Glass_Sliding_Door = registerBlock("cherry_red_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.CHERRY, BlockBehaviour.Properties.of().mapColor(Blocks.CHERRY_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Cherry_Black_Grid_Glass_Sliding_Door = registerBlock("cherry_black_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.CHERRY, BlockBehaviour.Properties.of().mapColor(Blocks.CHERRY_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Crimson_White_Grid_Glass_Sliding_Door = registerBlock("crimson_white_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.CRIMSON, BlockBehaviour.Properties.of().mapColor(Blocks.CRIMSON_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Crimson_Orange_Grid_Glass_Sliding_Door = registerBlock("crimson_orange_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.CRIMSON, BlockBehaviour.Properties.of().mapColor(Blocks.CRIMSON_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Crimson_Magenta_Grid_Glass_Sliding_Door = registerBlock("crimson_magenta_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.CRIMSON, BlockBehaviour.Properties.of().mapColor(Blocks.CRIMSON_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Crimson_LightBlue_Grid_Glass_Sliding_Door = registerBlock("crimson_light_blue_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.CRIMSON, BlockBehaviour.Properties.of().mapColor(Blocks.CRIMSON_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Crimson_Yellow_Grid_Glass_Sliding_Door = registerBlock("crimson_yellow_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.CRIMSON, BlockBehaviour.Properties.of().mapColor(Blocks.CRIMSON_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Crimson_Lime_Grid_Glass_Sliding_Door = registerBlock("crimson_lime_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.CRIMSON, BlockBehaviour.Properties.of().mapColor(Blocks.CRIMSON_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Crimson_Pink_Grid_Glass_Sliding_Door = registerBlock("crimson_pink_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.CRIMSON, BlockBehaviour.Properties.of().mapColor(Blocks.CRIMSON_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Crimson_Gray_Grid_Glass_Sliding_Door = registerBlock("crimson_gray_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.CRIMSON, BlockBehaviour.Properties.of().mapColor(Blocks.CRIMSON_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Crimson_LightGray_Grid_Glass_Sliding_Door = registerBlock("crimson_light_gray_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.CRIMSON, BlockBehaviour.Properties.of().mapColor(Blocks.CRIMSON_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Crimson_Cyan_Grid_Glass_Sliding_Door = registerBlock("crimson_cyan_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.CRIMSON, BlockBehaviour.Properties.of().mapColor(Blocks.CRIMSON_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Crimson_Purple_Grid_Glass_Sliding_Door = registerBlock("crimson_purple_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.CRIMSON, BlockBehaviour.Properties.of().mapColor(Blocks.CRIMSON_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Crimson_Blue_Grid_Glass_Sliding_Door = registerBlock("crimson_blue_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.CRIMSON, BlockBehaviour.Properties.of().mapColor(Blocks.CRIMSON_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Crimson_Brown_Grid_Glass_Sliding_Door = registerBlock("crimson_brown_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.CRIMSON, BlockBehaviour.Properties.of().mapColor(Blocks.CRIMSON_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Crimson_Green_Grid_Glass_Sliding_Door = registerBlock("crimson_green_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.CRIMSON, BlockBehaviour.Properties.of().mapColor(Blocks.CRIMSON_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Crimson_Red_Grid_Glass_Sliding_Door = registerBlock("crimson_red_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.CRIMSON, BlockBehaviour.Properties.of().mapColor(Blocks.CRIMSON_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Crimson_Black_Grid_Glass_Sliding_Door = registerBlock("crimson_black_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.CRIMSON, BlockBehaviour.Properties.of().mapColor(Blocks.CRIMSON_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Warped_White_Grid_Glass_Sliding_Door = registerBlock("warped_white_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.WARPED, BlockBehaviour.Properties.of().mapColor(Blocks.WARPED_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Warped_Orange_Grid_Glass_Sliding_Door = registerBlock("warped_orange_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.WARPED, BlockBehaviour.Properties.of().mapColor(Blocks.WARPED_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Warped_Magenta_Grid_Glass_Sliding_Door = registerBlock("warped_magenta_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.WARPED, BlockBehaviour.Properties.of().mapColor(Blocks.WARPED_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Warped_LightBlue_Grid_Glass_Sliding_Door = registerBlock("warped_light_blue_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.WARPED, BlockBehaviour.Properties.of().mapColor(Blocks.WARPED_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Warped_Yellow_Grid_Glass_Sliding_Door = registerBlock("warped_yellow_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.WARPED, BlockBehaviour.Properties.of().mapColor(Blocks.WARPED_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Warped_Lime_Grid_Glass_Sliding_Door = registerBlock("warped_lime_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.WARPED, BlockBehaviour.Properties.of().mapColor(Blocks.WARPED_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Warped_Pink_Grid_Glass_Sliding_Door = registerBlock("warped_pink_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.WARPED, BlockBehaviour.Properties.of().mapColor(Blocks.WARPED_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Warped_Gray_Grid_Glass_Sliding_Door = registerBlock("warped_gray_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.WARPED, BlockBehaviour.Properties.of().mapColor(Blocks.WARPED_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Warped_LightGray_Grid_Glass_Sliding_Door = registerBlock("warped_light_gray_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.WARPED, BlockBehaviour.Properties.of().mapColor(Blocks.WARPED_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Warped_Cyan_Grid_Glass_Sliding_Door = registerBlock("warped_cyan_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.WARPED, BlockBehaviour.Properties.of().mapColor(Blocks.WARPED_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Warped_Purple_Grid_Glass_Sliding_Door = registerBlock("warped_purple_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.WARPED, BlockBehaviour.Properties.of().mapColor(Blocks.WARPED_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Warped_Blue_Grid_Glass_Sliding_Door = registerBlock("warped_blue_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.WARPED, BlockBehaviour.Properties.of().mapColor(Blocks.WARPED_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Warped_Brown_Grid_Glass_Sliding_Door = registerBlock("warped_brown_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.WARPED, BlockBehaviour.Properties.of().mapColor(Blocks.WARPED_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Warped_Green_Grid_Glass_Sliding_Door = registerBlock("warped_green_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.WARPED, BlockBehaviour.Properties.of().mapColor(Blocks.WARPED_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Warped_Red_Grid_Glass_Sliding_Door = registerBlock("warped_red_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.WARPED, BlockBehaviour.Properties.of().mapColor(Blocks.WARPED_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Warped_Black_Grid_Glass_Sliding_Door = registerBlock("warped_black_grid_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.WARPED, BlockBehaviour.Properties.of().mapColor(Blocks.WARPED_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Oak_White_Glass_Sliding_Door = registerBlock("oak_white_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.OAK, BlockBehaviour.Properties.of().mapColor(Blocks.OAK_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Oak_Orange_Glass_Sliding_Door = registerBlock("oak_orange_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.OAK, BlockBehaviour.Properties.of().mapColor(Blocks.OAK_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Oak_Magenta_Glass_Sliding_Door = registerBlock("oak_magenta_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.OAK, BlockBehaviour.Properties.of().mapColor(Blocks.OAK_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Oak_LightBlue_Glass_Sliding_Door = registerBlock("oak_light_blue_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.OAK, BlockBehaviour.Properties.of().mapColor(Blocks.OAK_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Oak_Yellow_Glass_Sliding_Door = registerBlock("oak_yellow_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.OAK, BlockBehaviour.Properties.of().mapColor(Blocks.OAK_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Oak_Lime_Glass_Sliding_Door = registerBlock("oak_lime_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.OAK, BlockBehaviour.Properties.of().mapColor(Blocks.OAK_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Oak_Pink_Glass_Sliding_Door = registerBlock("oak_pink_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.OAK, BlockBehaviour.Properties.of().mapColor(Blocks.OAK_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Oak_Gray_Glass_Sliding_Door = registerBlock("oak_gray_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.OAK, BlockBehaviour.Properties.of().mapColor(Blocks.OAK_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Oak_LightGray_Glass_Sliding_Door = registerBlock("oak_light_gray_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.OAK, BlockBehaviour.Properties.of().mapColor(Blocks.OAK_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Oak_Cyan_Glass_Sliding_Door = registerBlock("oak_cyan_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.OAK, BlockBehaviour.Properties.of().mapColor(Blocks.OAK_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Oak_Purple_Glass_Sliding_Door = registerBlock("oak_purple_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.OAK, BlockBehaviour.Properties.of().mapColor(Blocks.OAK_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Oak_Blue_Glass_Sliding_Door = registerBlock("oak_blue_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.OAK, BlockBehaviour.Properties.of().mapColor(Blocks.OAK_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Oak_Brown_Glass_Sliding_Door = registerBlock("oak_brown_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.OAK, BlockBehaviour.Properties.of().mapColor(Blocks.OAK_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Oak_Green_Glass_Sliding_Door = registerBlock("oak_green_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.OAK, BlockBehaviour.Properties.of().mapColor(Blocks.OAK_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Oak_Red_Glass_Sliding_Door = registerBlock("oak_red_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.OAK, BlockBehaviour.Properties.of().mapColor(Blocks.OAK_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Oak_Black_Glass_Sliding_Door = registerBlock("oak_black_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.OAK, BlockBehaviour.Properties.of().mapColor(Blocks.OAK_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Spruce_White_Glass_Sliding_Door = registerBlock("spruce_white_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.SPRUCE, BlockBehaviour.Properties.of().mapColor(Blocks.SPRUCE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Spruce_Orange_Glass_Sliding_Door = registerBlock("spruce_orange_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.SPRUCE, BlockBehaviour.Properties.of().mapColor(Blocks.SPRUCE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Spruce_Magenta_Glass_Sliding_Door = registerBlock("spruce_magenta_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.SPRUCE, BlockBehaviour.Properties.of().mapColor(Blocks.SPRUCE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Spruce_LightBlue_Glass_Sliding_Door = registerBlock("spruce_light_blue_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.SPRUCE, BlockBehaviour.Properties.of().mapColor(Blocks.SPRUCE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Spruce_Yellow_Glass_Sliding_Door = registerBlock("spruce_yellow_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.SPRUCE, BlockBehaviour.Properties.of().mapColor(Blocks.SPRUCE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Spruce_Lime_Glass_Sliding_Door = registerBlock("spruce_lime_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.SPRUCE, BlockBehaviour.Properties.of().mapColor(Blocks.SPRUCE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Spruce_Pink_Glass_Sliding_Door = registerBlock("spruce_pink_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.SPRUCE, BlockBehaviour.Properties.of().mapColor(Blocks.SPRUCE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Spruce_Gray_Glass_Sliding_Door = registerBlock("spruce_gray_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.SPRUCE, BlockBehaviour.Properties.of().mapColor(Blocks.SPRUCE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Spruce_LightGray_Glass_Sliding_Door = registerBlock("spruce_light_gray_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.SPRUCE, BlockBehaviour.Properties.of().mapColor(Blocks.SPRUCE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Spruce_Cyan_Glass_Sliding_Door = registerBlock("spruce_cyan_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.SPRUCE, BlockBehaviour.Properties.of().mapColor(Blocks.SPRUCE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Spruce_Purple_Glass_Sliding_Door = registerBlock("spruce_purple_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.SPRUCE, BlockBehaviour.Properties.of().mapColor(Blocks.SPRUCE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Spruce_Blue_Glass_Sliding_Door = registerBlock("spruce_blue_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.SPRUCE, BlockBehaviour.Properties.of().mapColor(Blocks.SPRUCE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Spruce_Brown_Glass_Sliding_Door = registerBlock("spruce_brown_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.SPRUCE, BlockBehaviour.Properties.of().mapColor(Blocks.SPRUCE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Spruce_Green_Glass_Sliding_Door = registerBlock("spruce_green_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.SPRUCE, BlockBehaviour.Properties.of().mapColor(Blocks.SPRUCE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Spruce_Red_Glass_Sliding_Door = registerBlock("spruce_red_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.SPRUCE, BlockBehaviour.Properties.of().mapColor(Blocks.SPRUCE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Spruce_Black_Glass_Sliding_Door = registerBlock("spruce_black_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.SPRUCE, BlockBehaviour.Properties.of().mapColor(Blocks.SPRUCE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Birch_White_Glass_Sliding_Door = registerBlock("birch_white_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.BIRCH, BlockBehaviour.Properties.of().mapColor(Blocks.BIRCH_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Birch_Orange_Glass_Sliding_Door = registerBlock("birch_orange_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.BIRCH, BlockBehaviour.Properties.of().mapColor(Blocks.BIRCH_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Birch_Magenta_Glass_Sliding_Door = registerBlock("birch_magenta_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.BIRCH, BlockBehaviour.Properties.of().mapColor(Blocks.BIRCH_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Birch_LightBlue_Glass_Sliding_Door = registerBlock("birch_light_blue_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.BIRCH, BlockBehaviour.Properties.of().mapColor(Blocks.BIRCH_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Birch_Yellow_Glass_Sliding_Door = registerBlock("birch_yellow_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.BIRCH, BlockBehaviour.Properties.of().mapColor(Blocks.BIRCH_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Birch_Lime_Glass_Sliding_Door = registerBlock("birch_lime_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.BIRCH, BlockBehaviour.Properties.of().mapColor(Blocks.BIRCH_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Birch_Pink_Glass_Sliding_Door = registerBlock("birch_pink_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.BIRCH, BlockBehaviour.Properties.of().mapColor(Blocks.BIRCH_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Birch_Gray_Glass_Sliding_Door = registerBlock("birch_gray_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.BIRCH, BlockBehaviour.Properties.of().mapColor(Blocks.BIRCH_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Birch_LightGray_Glass_Sliding_Door = registerBlock("birch_light_gray_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.BIRCH, BlockBehaviour.Properties.of().mapColor(Blocks.BIRCH_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Birch_Cyan_Glass_Sliding_Door = registerBlock("birch_cyan_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.BIRCH, BlockBehaviour.Properties.of().mapColor(Blocks.BIRCH_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Birch_Purple_Glass_Sliding_Door = registerBlock("birch_purple_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.BIRCH, BlockBehaviour.Properties.of().mapColor(Blocks.BIRCH_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Birch_Blue_Glass_Sliding_Door = registerBlock("birch_blue_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.BIRCH, BlockBehaviour.Properties.of().mapColor(Blocks.BIRCH_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Birch_Brown_Glass_Sliding_Door = registerBlock("birch_brown_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.BIRCH, BlockBehaviour.Properties.of().mapColor(Blocks.BIRCH_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Birch_Green_Glass_Sliding_Door = registerBlock("birch_green_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.BIRCH, BlockBehaviour.Properties.of().mapColor(Blocks.BIRCH_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Birch_Red_Glass_Sliding_Door = registerBlock("birch_red_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.BIRCH, BlockBehaviour.Properties.of().mapColor(Blocks.BIRCH_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Birch_Black_Glass_Sliding_Door = registerBlock("birch_black_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.BIRCH, BlockBehaviour.Properties.of().mapColor(Blocks.BIRCH_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Jungle_White_Glass_Sliding_Door = registerBlock("jungle_white_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.JUNGLE, BlockBehaviour.Properties.of().mapColor(Blocks.JUNGLE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Jungle_Orange_Glass_Sliding_Door = registerBlock("jungle_orange_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.JUNGLE, BlockBehaviour.Properties.of().mapColor(Blocks.JUNGLE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Jungle_Magenta_Glass_Sliding_Door = registerBlock("jungle_magenta_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.JUNGLE, BlockBehaviour.Properties.of().mapColor(Blocks.JUNGLE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Jungle_LightBlue_Glass_Sliding_Door = registerBlock("jungle_light_blue_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.JUNGLE, BlockBehaviour.Properties.of().mapColor(Blocks.JUNGLE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Jungle_Yellow_Glass_Sliding_Door = registerBlock("jungle_yellow_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.JUNGLE, BlockBehaviour.Properties.of().mapColor(Blocks.JUNGLE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Jungle_Lime_Glass_Sliding_Door = registerBlock("jungle_lime_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.JUNGLE, BlockBehaviour.Properties.of().mapColor(Blocks.JUNGLE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Jungle_Pink_Glass_Sliding_Door = registerBlock("jungle_pink_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.JUNGLE, BlockBehaviour.Properties.of().mapColor(Blocks.JUNGLE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Jungle_Gray_Glass_Sliding_Door = registerBlock("jungle_gray_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.JUNGLE, BlockBehaviour.Properties.of().mapColor(Blocks.JUNGLE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Jungle_LightGray_Glass_Sliding_Door = registerBlock("jungle_light_gray_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.JUNGLE, BlockBehaviour.Properties.of().mapColor(Blocks.JUNGLE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Jungle_Cyan_Glass_Sliding_Door = registerBlock("jungle_cyan_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.JUNGLE, BlockBehaviour.Properties.of().mapColor(Blocks.JUNGLE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Jungle_Purple_Glass_Sliding_Door = registerBlock("jungle_purple_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.JUNGLE, BlockBehaviour.Properties.of().mapColor(Blocks.JUNGLE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Jungle_Blue_Glass_Sliding_Door = registerBlock("jungle_blue_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.JUNGLE, BlockBehaviour.Properties.of().mapColor(Blocks.JUNGLE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Jungle_Brown_Glass_Sliding_Door = registerBlock("jungle_brown_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.JUNGLE, BlockBehaviour.Properties.of().mapColor(Blocks.JUNGLE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Jungle_Green_Glass_Sliding_Door = registerBlock("jungle_green_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.JUNGLE, BlockBehaviour.Properties.of().mapColor(Blocks.JUNGLE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Jungle_Red_Glass_Sliding_Door = registerBlock("jungle_red_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.JUNGLE, BlockBehaviour.Properties.of().mapColor(Blocks.JUNGLE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Jungle_Black_Glass_Sliding_Door = registerBlock("jungle_black_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.JUNGLE, BlockBehaviour.Properties.of().mapColor(Blocks.JUNGLE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Acacia_White_Glass_Sliding_Door = registerBlock("acacia_white_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.ACACIA, BlockBehaviour.Properties.of().mapColor(Blocks.ACACIA_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Acacia_Orange_Glass_Sliding_Door = registerBlock("acacia_orange_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.ACACIA, BlockBehaviour.Properties.of().mapColor(Blocks.ACACIA_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Acacia_Magenta_Glass_Sliding_Door = registerBlock("acacia_magenta_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.ACACIA, BlockBehaviour.Properties.of().mapColor(Blocks.ACACIA_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Acacia_LightBlue_Glass_Sliding_Door = registerBlock("acacia_light_blue_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.ACACIA, BlockBehaviour.Properties.of().mapColor(Blocks.ACACIA_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Acacia_Yellow_Glass_Sliding_Door = registerBlock("acacia_yellow_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.ACACIA, BlockBehaviour.Properties.of().mapColor(Blocks.ACACIA_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Acacia_Lime_Glass_Sliding_Door = registerBlock("acacia_lime_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.ACACIA, BlockBehaviour.Properties.of().mapColor(Blocks.ACACIA_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Acacia_Pink_Glass_Sliding_Door = registerBlock("acacia_pink_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.ACACIA, BlockBehaviour.Properties.of().mapColor(Blocks.ACACIA_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Acacia_Gray_Glass_Sliding_Door = registerBlock("acacia_gray_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.ACACIA, BlockBehaviour.Properties.of().mapColor(Blocks.ACACIA_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Acacia_LightGray_Glass_Sliding_Door = registerBlock("acacia_light_gray_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.ACACIA, BlockBehaviour.Properties.of().mapColor(Blocks.ACACIA_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Acacia_Cyan_Glass_Sliding_Door = registerBlock("acacia_cyan_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.ACACIA, BlockBehaviour.Properties.of().mapColor(Blocks.ACACIA_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Acacia_Purple_Glass_Sliding_Door = registerBlock("acacia_purple_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.ACACIA, BlockBehaviour.Properties.of().mapColor(Blocks.ACACIA_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Acacia_Blue_Glass_Sliding_Door = registerBlock("acacia_blue_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.ACACIA, BlockBehaviour.Properties.of().mapColor(Blocks.ACACIA_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Acacia_Brown_Glass_Sliding_Door = registerBlock("acacia_brown_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.ACACIA, BlockBehaviour.Properties.of().mapColor(Blocks.ACACIA_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Acacia_Green_Glass_Sliding_Door = registerBlock("acacia_green_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.ACACIA, BlockBehaviour.Properties.of().mapColor(Blocks.ACACIA_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Acacia_Red_Glass_Sliding_Door = registerBlock("acacia_red_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.ACACIA, BlockBehaviour.Properties.of().mapColor(Blocks.ACACIA_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Acacia_Black_Glass_Sliding_Door = registerBlock("acacia_black_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.ACACIA, BlockBehaviour.Properties.of().mapColor(Blocks.ACACIA_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> DarkOak_White_Glass_Sliding_Door = registerBlock("dark_oak_white_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.DARK_OAK, BlockBehaviour.Properties.of().mapColor(Blocks.DARK_OAK_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> DarkOak_Orange_Glass_Sliding_Door = registerBlock("dark_oak_orange_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.DARK_OAK, BlockBehaviour.Properties.of().mapColor(Blocks.DARK_OAK_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> DarkOak_Magenta_Glass_Sliding_Door = registerBlock("dark_oak_magenta_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.DARK_OAK, BlockBehaviour.Properties.of().mapColor(Blocks.DARK_OAK_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> DarkOak_LightBlue_Glass_Sliding_Door = registerBlock("dark_oak_light_blue_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.DARK_OAK, BlockBehaviour.Properties.of().mapColor(Blocks.DARK_OAK_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> DarkOak_Yellow_Glass_Sliding_Door = registerBlock("dark_oak_yellow_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.DARK_OAK, BlockBehaviour.Properties.of().mapColor(Blocks.DARK_OAK_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> DarkOak_Lime_Glass_Sliding_Door = registerBlock("dark_oak_lime_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.DARK_OAK, BlockBehaviour.Properties.of().mapColor(Blocks.DARK_OAK_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> DarkOak_Pink_Glass_Sliding_Door = registerBlock("dark_oak_pink_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.DARK_OAK, BlockBehaviour.Properties.of().mapColor(Blocks.DARK_OAK_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> DarkOak_Gray_Glass_Sliding_Door = registerBlock("dark_oak_gray_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.DARK_OAK, BlockBehaviour.Properties.of().mapColor(Blocks.DARK_OAK_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> DarkOak_LightGray_Glass_Sliding_Door = registerBlock("dark_oak_light_gray_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.DARK_OAK, BlockBehaviour.Properties.of().mapColor(Blocks.DARK_OAK_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> DarkOak_Cyan_Glass_Sliding_Door = registerBlock("dark_oak_cyan_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.DARK_OAK, BlockBehaviour.Properties.of().mapColor(Blocks.DARK_OAK_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> DarkOak_Purple_Glass_Sliding_Door = registerBlock("dark_oak_purple_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.DARK_OAK, BlockBehaviour.Properties.of().mapColor(Blocks.DARK_OAK_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> DarkOak_Blue_Glass_Sliding_Door = registerBlock("dark_oak_blue_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.DARK_OAK, BlockBehaviour.Properties.of().mapColor(Blocks.DARK_OAK_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> DarkOak_Brown_Glass_Sliding_Door = registerBlock("dark_oak_brown_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.DARK_OAK, BlockBehaviour.Properties.of().mapColor(Blocks.DARK_OAK_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> DarkOak_Green_Glass_Sliding_Door = registerBlock("dark_oak_green_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.DARK_OAK, BlockBehaviour.Properties.of().mapColor(Blocks.DARK_OAK_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> DarkOak_Red_Glass_Sliding_Door = registerBlock("dark_oak_red_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.DARK_OAK, BlockBehaviour.Properties.of().mapColor(Blocks.DARK_OAK_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> DarkOak_Black_Glass_Sliding_Door = registerBlock("dark_oak_black_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.DARK_OAK, BlockBehaviour.Properties.of().mapColor(Blocks.DARK_OAK_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Mangrove_White_Glass_Sliding_Door = registerBlock("mangrove_white_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.MANGROVE, BlockBehaviour.Properties.of().mapColor(Blocks.MANGROVE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Mangrove_Orange_Glass_Sliding_Door = registerBlock("mangrove_orange_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.MANGROVE, BlockBehaviour.Properties.of().mapColor(Blocks.MANGROVE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Mangrove_Magenta_Glass_Sliding_Door = registerBlock("mangrove_magenta_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.MANGROVE, BlockBehaviour.Properties.of().mapColor(Blocks.MANGROVE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Mangrove_LightBlue_Glass_Sliding_Door = registerBlock("mangrove_light_blue_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.MANGROVE, BlockBehaviour.Properties.of().mapColor(Blocks.MANGROVE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Mangrove_Yellow_Glass_Sliding_Door = registerBlock("mangrove_yellow_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.MANGROVE, BlockBehaviour.Properties.of().mapColor(Blocks.MANGROVE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Mangrove_Lime_Glass_Sliding_Door = registerBlock("mangrove_lime_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.MANGROVE, BlockBehaviour.Properties.of().mapColor(Blocks.MANGROVE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Mangrove_Pink_Glass_Sliding_Door = registerBlock("mangrove_pink_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.MANGROVE, BlockBehaviour.Properties.of().mapColor(Blocks.MANGROVE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Mangrove_Gray_Glass_Sliding_Door = registerBlock("mangrove_gray_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.MANGROVE, BlockBehaviour.Properties.of().mapColor(Blocks.MANGROVE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Mangrove_LightGray_Glass_Sliding_Door = registerBlock("mangrove_light_gray_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.MANGROVE, BlockBehaviour.Properties.of().mapColor(Blocks.MANGROVE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Mangrove_Cyan_Glass_Sliding_Door = registerBlock("mangrove_cyan_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.MANGROVE, BlockBehaviour.Properties.of().mapColor(Blocks.MANGROVE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Mangrove_Purple_Glass_Sliding_Door = registerBlock("mangrove_purple_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.MANGROVE, BlockBehaviour.Properties.of().mapColor(Blocks.MANGROVE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Mangrove_Blue_Glass_Sliding_Door = registerBlock("mangrove_blue_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.MANGROVE, BlockBehaviour.Properties.of().mapColor(Blocks.MANGROVE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Mangrove_Brown_Glass_Sliding_Door = registerBlock("mangrove_brown_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.MANGROVE, BlockBehaviour.Properties.of().mapColor(Blocks.MANGROVE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Mangrove_Green_Glass_Sliding_Door = registerBlock("mangrove_green_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.MANGROVE, BlockBehaviour.Properties.of().mapColor(Blocks.MANGROVE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Mangrove_Red_Glass_Sliding_Door = registerBlock("mangrove_red_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.MANGROVE, BlockBehaviour.Properties.of().mapColor(Blocks.MANGROVE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Mangrove_Black_Glass_Sliding_Door = registerBlock("mangrove_black_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.MANGROVE, BlockBehaviour.Properties.of().mapColor(Blocks.MANGROVE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Bamboo_White_Glass_Sliding_Door = registerBlock("bamboo_white_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.BAMBOO, BlockBehaviour.Properties.of().mapColor(Blocks.BAMBOO_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Bamboo_Orange_Glass_Sliding_Door = registerBlock("bamboo_orange_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.BAMBOO, BlockBehaviour.Properties.of().mapColor(Blocks.BAMBOO_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Bamboo_Magenta_Glass_Sliding_Door = registerBlock("bamboo_magenta_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.BAMBOO, BlockBehaviour.Properties.of().mapColor(Blocks.BAMBOO_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Bamboo_LightBlue_Glass_Sliding_Door = registerBlock("bamboo_light_blue_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.BAMBOO, BlockBehaviour.Properties.of().mapColor(Blocks.BAMBOO_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Bamboo_Yellow_Glass_Sliding_Door = registerBlock("bamboo_yellow_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.BAMBOO, BlockBehaviour.Properties.of().mapColor(Blocks.BAMBOO_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Bamboo_Lime_Glass_Sliding_Door = registerBlock("bamboo_lime_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.BAMBOO, BlockBehaviour.Properties.of().mapColor(Blocks.BAMBOO_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Bamboo_Pink_Glass_Sliding_Door = registerBlock("bamboo_pink_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.BAMBOO, BlockBehaviour.Properties.of().mapColor(Blocks.BAMBOO_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Bamboo_Gray_Glass_Sliding_Door = registerBlock("bamboo_gray_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.BAMBOO, BlockBehaviour.Properties.of().mapColor(Blocks.BAMBOO_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Bamboo_LightGray_Glass_Sliding_Door = registerBlock("bamboo_light_gray_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.BAMBOO, BlockBehaviour.Properties.of().mapColor(Blocks.BAMBOO_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Bamboo_Cyan_Glass_Sliding_Door = registerBlock("bamboo_cyan_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.BAMBOO, BlockBehaviour.Properties.of().mapColor(Blocks.BAMBOO_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Bamboo_Purple_Glass_Sliding_Door = registerBlock("bamboo_purple_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.BAMBOO, BlockBehaviour.Properties.of().mapColor(Blocks.BAMBOO_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Bamboo_Blue_Glass_Sliding_Door = registerBlock("bamboo_blue_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.BAMBOO, BlockBehaviour.Properties.of().mapColor(Blocks.BAMBOO_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Bamboo_Brown_Glass_Sliding_Door = registerBlock("bamboo_brown_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.BAMBOO, BlockBehaviour.Properties.of().mapColor(Blocks.BAMBOO_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Bamboo_Green_Glass_Sliding_Door = registerBlock("bamboo_green_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.BAMBOO, BlockBehaviour.Properties.of().mapColor(Blocks.BAMBOO_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Bamboo_Red_Glass_Sliding_Door = registerBlock("bamboo_red_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.BAMBOO, BlockBehaviour.Properties.of().mapColor(Blocks.BAMBOO_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Bamboo_Black_Glass_Sliding_Door = registerBlock("bamboo_black_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.BAMBOO, BlockBehaviour.Properties.of().mapColor(Blocks.BAMBOO_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Cherry_White_Glass_Sliding_Door = registerBlock("cherry_white_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.CHERRY, BlockBehaviour.Properties.of().mapColor(Blocks.CHERRY_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Cherry_Orange_Glass_Sliding_Door = registerBlock("cherry_orange_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.CHERRY, BlockBehaviour.Properties.of().mapColor(Blocks.CHERRY_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Cherry_Magenta_Glass_Sliding_Door = registerBlock("cherry_magenta_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.CHERRY, BlockBehaviour.Properties.of().mapColor(Blocks.CHERRY_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Cherry_LightBlue_Glass_Sliding_Door = registerBlock("cherry_light_blue_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.CHERRY, BlockBehaviour.Properties.of().mapColor(Blocks.CHERRY_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Cherry_Yellow_Glass_Sliding_Door = registerBlock("cherry_yellow_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.CHERRY, BlockBehaviour.Properties.of().mapColor(Blocks.CHERRY_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Cherry_Lime_Glass_Sliding_Door = registerBlock("cherry_lime_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.CHERRY, BlockBehaviour.Properties.of().mapColor(Blocks.CHERRY_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Cherry_Pink_Glass_Sliding_Door = registerBlock("cherry_pink_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.CHERRY, BlockBehaviour.Properties.of().mapColor(Blocks.CHERRY_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Cherry_Gray_Glass_Sliding_Door = registerBlock("cherry_gray_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.CHERRY, BlockBehaviour.Properties.of().mapColor(Blocks.CHERRY_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Cherry_LightGray_Glass_Sliding_Door = registerBlock("cherry_light_gray_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.CHERRY, BlockBehaviour.Properties.of().mapColor(Blocks.CHERRY_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Cherry_Cyan_Glass_Sliding_Door = registerBlock("cherry_cyan_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.CHERRY, BlockBehaviour.Properties.of().mapColor(Blocks.CHERRY_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Cherry_Purple_Glass_Sliding_Door = registerBlock("cherry_purple_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.CHERRY, BlockBehaviour.Properties.of().mapColor(Blocks.CHERRY_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Cherry_Blue_Glass_Sliding_Door = registerBlock("cherry_blue_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.CHERRY, BlockBehaviour.Properties.of().mapColor(Blocks.CHERRY_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Cherry_Brown_Glass_Sliding_Door = registerBlock("cherry_brown_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.CHERRY, BlockBehaviour.Properties.of().mapColor(Blocks.CHERRY_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Cherry_Green_Glass_Sliding_Door = registerBlock("cherry_green_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.CHERRY, BlockBehaviour.Properties.of().mapColor(Blocks.CHERRY_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Cherry_Red_Glass_Sliding_Door = registerBlock("cherry_red_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.CHERRY, BlockBehaviour.Properties.of().mapColor(Blocks.CHERRY_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Cherry_Black_Glass_Sliding_Door = registerBlock("cherry_black_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.CHERRY, BlockBehaviour.Properties.of().mapColor(Blocks.CHERRY_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Crimson_White_Glass_Sliding_Door = registerBlock("crimson_white_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.CRIMSON, BlockBehaviour.Properties.of().mapColor(Blocks.CRIMSON_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Crimson_Orange_Glass_Sliding_Door = registerBlock("crimson_orange_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.CRIMSON, BlockBehaviour.Properties.of().mapColor(Blocks.CRIMSON_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Crimson_Magenta_Glass_Sliding_Door = registerBlock("crimson_magenta_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.CRIMSON, BlockBehaviour.Properties.of().mapColor(Blocks.CRIMSON_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Crimson_LightBlue_Glass_Sliding_Door = registerBlock("crimson_light_blue_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.CRIMSON, BlockBehaviour.Properties.of().mapColor(Blocks.CRIMSON_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Crimson_Yellow_Glass_Sliding_Door = registerBlock("crimson_yellow_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.CRIMSON, BlockBehaviour.Properties.of().mapColor(Blocks.CRIMSON_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Crimson_Lime_Glass_Sliding_Door = registerBlock("crimson_lime_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.CRIMSON, BlockBehaviour.Properties.of().mapColor(Blocks.CRIMSON_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Crimson_Pink_Glass_Sliding_Door = registerBlock("crimson_pink_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.CRIMSON, BlockBehaviour.Properties.of().mapColor(Blocks.CRIMSON_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Crimson_Gray_Glass_Sliding_Door = registerBlock("crimson_gray_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.CRIMSON, BlockBehaviour.Properties.of().mapColor(Blocks.CRIMSON_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Crimson_LightGray_Glass_Sliding_Door = registerBlock("crimson_light_gray_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.CRIMSON, BlockBehaviour.Properties.of().mapColor(Blocks.CRIMSON_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Crimson_Cyan_Glass_Sliding_Door = registerBlock("crimson_cyan_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.CRIMSON, BlockBehaviour.Properties.of().mapColor(Blocks.CRIMSON_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Crimson_Purple_Glass_Sliding_Door = registerBlock("crimson_purple_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.CRIMSON, BlockBehaviour.Properties.of().mapColor(Blocks.CRIMSON_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Crimson_Blue_Glass_Sliding_Door = registerBlock("crimson_blue_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.CRIMSON, BlockBehaviour.Properties.of().mapColor(Blocks.CRIMSON_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Crimson_Brown_Glass_Sliding_Door = registerBlock("crimson_brown_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.CRIMSON, BlockBehaviour.Properties.of().mapColor(Blocks.CRIMSON_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Crimson_Green_Glass_Sliding_Door = registerBlock("crimson_green_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.CRIMSON, BlockBehaviour.Properties.of().mapColor(Blocks.CRIMSON_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Crimson_Red_Glass_Sliding_Door = registerBlock("crimson_red_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.CRIMSON, BlockBehaviour.Properties.of().mapColor(Blocks.CRIMSON_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Crimson_Black_Glass_Sliding_Door = registerBlock("crimson_black_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.CRIMSON, BlockBehaviour.Properties.of().mapColor(Blocks.CRIMSON_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Warped_White_Glass_Sliding_Door = registerBlock("warped_white_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.WARPED, BlockBehaviour.Properties.of().mapColor(Blocks.WARPED_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Warped_Orange_Glass_Sliding_Door = registerBlock("warped_orange_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.WARPED, BlockBehaviour.Properties.of().mapColor(Blocks.WARPED_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Warped_Magenta_Glass_Sliding_Door = registerBlock("warped_magenta_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.WARPED, BlockBehaviour.Properties.of().mapColor(Blocks.WARPED_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Warped_LightBlue_Glass_Sliding_Door = registerBlock("warped_light_blue_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.WARPED, BlockBehaviour.Properties.of().mapColor(Blocks.WARPED_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Warped_Yellow_Glass_Sliding_Door = registerBlock("warped_yellow_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.WARPED, BlockBehaviour.Properties.of().mapColor(Blocks.WARPED_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Warped_Lime_Glass_Sliding_Door = registerBlock("warped_lime_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.WARPED, BlockBehaviour.Properties.of().mapColor(Blocks.WARPED_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Warped_Pink_Glass_Sliding_Door = registerBlock("warped_pink_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.WARPED, BlockBehaviour.Properties.of().mapColor(Blocks.WARPED_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Warped_Gray_Glass_Sliding_Door = registerBlock("warped_gray_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.WARPED, BlockBehaviour.Properties.of().mapColor(Blocks.WARPED_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Warped_LightGray_Glass_Sliding_Door = registerBlock("warped_light_gray_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.WARPED, BlockBehaviour.Properties.of().mapColor(Blocks.WARPED_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Warped_Cyan_Glass_Sliding_Door = registerBlock("warped_cyan_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.WARPED, BlockBehaviour.Properties.of().mapColor(Blocks.WARPED_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Warped_Purple_Glass_Sliding_Door = registerBlock("warped_purple_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.WARPED, BlockBehaviour.Properties.of().mapColor(Blocks.WARPED_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Warped_Blue_Glass_Sliding_Door = registerBlock("warped_blue_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.WARPED, BlockBehaviour.Properties.of().mapColor(Blocks.WARPED_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Warped_Brown_Glass_Sliding_Door = registerBlock("warped_brown_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.WARPED, BlockBehaviour.Properties.of().mapColor(Blocks.WARPED_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Warped_Green_Glass_Sliding_Door = registerBlock("warped_green_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.WARPED, BlockBehaviour.Properties.of().mapColor(Blocks.WARPED_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Warped_Red_Glass_Sliding_Door = registerBlock("warped_red_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.WARPED, BlockBehaviour.Properties.of().mapColor(Blocks.WARPED_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Warped_Black_Glass_Sliding_Door = registerBlock("warped_black_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.WARPED, BlockBehaviour.Properties.of().mapColor(Blocks.WARPED_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Oak_Glass_Sliding_Door = registerBlock("oak_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.OAK, BlockBehaviour.Properties.of().mapColor(Blocks.OAK_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Spruce_Glass_Sliding_Door = registerBlock("spruce_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.SPRUCE, BlockBehaviour.Properties.of().mapColor(Blocks.SPRUCE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Birch_Glass_Sliding_Door = registerBlock("birch_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.BIRCH, BlockBehaviour.Properties.of().mapColor(Blocks.BIRCH_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Jungle_Glass_Sliding_Door = registerBlock("jungle_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.JUNGLE, BlockBehaviour.Properties.of().mapColor(Blocks.JUNGLE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Acacia_Glass_Sliding_Door = registerBlock("acacia_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.ACACIA, BlockBehaviour.Properties.of().mapColor(Blocks.ACACIA_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> DarkOak_Glass_Sliding_Door = registerBlock("dark_oak_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.DARK_OAK, BlockBehaviour.Properties.of().mapColor(Blocks.DARK_OAK_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Mangrove_Glass_Sliding_Door = registerBlock("mangrove_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.MANGROVE, BlockBehaviour.Properties.of().mapColor(Blocks.MANGROVE_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Bamboo_Glass_Sliding_Door = registerBlock("bamboo_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.BAMBOO, BlockBehaviour.Properties.of().mapColor(Blocks.BAMBOO_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Cherry_Glass_Sliding_Door = registerBlock("cherry_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.CHERRY, BlockBehaviour.Properties.of().mapColor(Blocks.CHERRY_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Crimson_Glass_Sliding_Door = registerBlock("crimson_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.CRIMSON, BlockBehaviour.Properties.of().mapColor(Blocks.CRIMSON_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> Warped_Glass_Sliding_Door = registerBlock("warped_glass_sliding_door",
            () -> new SlidingDoorBlock(BlockSetType.WARPED, BlockBehaviour.Properties.of().mapColor(Blocks.WARPED_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY)));

    public static final Supplier<Block> Oak_Wood_Glass_Table = registerBlock("oak_wood_glass_table", ()-> new GlassTableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).noOcclusion()));
    public static final Supplier<Block> Oak_Plank_Glass_Table = registerBlock("oak_plank_glass_table", ()-> new GlassTableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).noOcclusion()));
    public static final Supplier<Block> Spruce_Wood_Glass_Table = registerBlock("spruce_wood_glass_table", ()-> new GlassTableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).noOcclusion()));
    public static final Supplier<Block> Spruce_Plank_Glass_Table = registerBlock("spruce_plank_glass_table", ()-> new GlassTableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).noOcclusion()));
    public static final Supplier<Block> Birch_Wood_Glass_Table = registerBlock("birch_wood_glass_table", ()-> new GlassTableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).noOcclusion()));
    public static final Supplier<Block> Birch_Plank_Glass_Table = registerBlock("birch_plank_glass_table", ()-> new GlassTableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).noOcclusion()));
    public static final Supplier<Block> Jungle_Wood_Glass_Table = registerBlock("jungle_wood_glass_table", ()-> new GlassTableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).noOcclusion()));
    public static final Supplier<Block> Jungle_Plank_Glass_Table = registerBlock("jungle_plank_glass_table", ()-> new GlassTableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).noOcclusion()));
    public static final Supplier<Block> Acacia_Wood_Glass_Table = registerBlock("acacia_wood_glass_table", ()-> new GlassTableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).noOcclusion()));
    public static final Supplier<Block> Acacia_Plank_Glass_Table = registerBlock("acacia_plank_glass_table", ()-> new GlassTableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).noOcclusion()));
    public static final Supplier<Block> DarkOak_Wood_Glass_Table = registerBlock("dark_oak_wood_glass_table", ()-> new GlassTableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).noOcclusion()));
    public static final Supplier<Block> DarkOak_Plank_Glass_Table = registerBlock("dark_oak_plank_glass_table", ()-> new GlassTableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).noOcclusion()));
    public static final Supplier<Block> Mangrove_Wood_Glass_Table = registerBlock("mangrove_wood_glass_table", ()-> new GlassTableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).noOcclusion()));
    public static final Supplier<Block> Mangrove_Plank_Glass_Table = registerBlock("mangrove_plank_glass_table", ()-> new GlassTableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).noOcclusion()));
    public static final Supplier<Block> Bamboo_Wood_Glass_Table = registerBlock("bamboo_wood_glass_table", ()-> new GlassTableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).noOcclusion()));
    public static final Supplier<Block> Bamboo_Plank_Glass_Table = registerBlock("bamboo_plank_glass_table", ()-> new GlassTableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).noOcclusion()));
    public static final Supplier<Block> Cherry_Wood_Glass_Table = registerBlock("cherry_wood_glass_table", ()-> new GlassTableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).noOcclusion()));
    public static final Supplier<Block> Cherry_Plank_Glass_Table = registerBlock("cherry_plank_glass_table", ()-> new GlassTableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).noOcclusion()));
    public static final Supplier<Block> Crimson_Wood_Glass_Table = registerBlock("crimson_wood_glass_table", ()-> new GlassTableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).noOcclusion()));
    public static final Supplier<Block> Crimson_Plank_Glass_Table = registerBlock("crimson_plank_glass_table", ()-> new GlassTableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).noOcclusion()));
    public static final Supplier<Block> Warped_Wood_Glass_Table = registerBlock("warped_wood_glass_table", ()-> new GlassTableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).noOcclusion()));
    public static final Supplier<Block> Warped_Plank_Glass_Table = registerBlock("warped_plank_glass_table", ()-> new GlassTableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).noOcclusion()));

    public static final Supplier<Block> TABLE_WOOD_OAK = registerBlock("oak_wood_table", ()-> new TableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).noOcclusion()));
    public static final Supplier<Block> TABLE_WOOD_SPRUCE = registerBlock("spruce_wood_table", ()-> new TableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SPRUCE_PLANKS).noOcclusion()));
    public static final Supplier<Block> TABLE_WOOD_BIRCH = registerBlock("birch_wood_table", ()-> new TableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BIRCH_PLANKS).noOcclusion()));
    public static final Supplier<Block> TABLE_WOOD_JUNGLE = registerBlock("jungle_wood_table", ()-> new TableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.JUNGLE_PLANKS).noOcclusion()));
    public static final Supplier<Block> TABLE_WOOD_ACACIA = registerBlock("acacia_wood_table", ()-> new TableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.ACACIA_PLANKS).noOcclusion()));
    public static final Supplier<Block> TABLE_WOOD_DARK_OAK = registerBlock("dark_oak_wood_table", ()-> new TableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DARK_OAK_PLANKS).noOcclusion()));
    public static final Supplier<Block> TABLE_WOOD_CRIMSON = registerBlock("crimson_wood_table", ()-> new TableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CRIMSON_PLANKS).noOcclusion()));
    public static final Supplier<Block> TABLE_WOOD_WARPED = registerBlock("warped_wood_table", ()-> new TableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WARPED_PLANKS).noOcclusion()));
    public static final Supplier<Block> TABLE_WOOD_MANGROVE = registerBlock("mangrove_wood_table", ()-> new TableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.MANGROVE_PLANKS).noOcclusion()));
    public static final Supplier<Block> TABLE_WOOD_BAMBOO = registerBlock("bamboo_wood_table", ()-> new TableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BAMBOO_PLANKS).noOcclusion()));
    public static final Supplier<Block> TABLE_WOOD_CHERRY = registerBlock("cherry_wood_table", ()-> new TableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_PLANKS).noOcclusion()));

    public static final Supplier<Block> END_TABLE_WOOD_OAK = registerBlock("oak_wood_end_table", ()-> new EndTableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).noOcclusion()));
    public static final Supplier<Block> END_TABLE_WOOD_SPRUCE = registerBlock("spruce_wood_end_table", ()-> new EndTableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SPRUCE_PLANKS).noOcclusion()));
    public static final Supplier<Block> END_TABLE_WOOD_BIRCH = registerBlock("birch_wood_end_table", ()-> new EndTableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BIRCH_PLANKS).noOcclusion()));
    public static final Supplier<Block> END_TABLE_WOOD_JUNGLE = registerBlock("jungle_wood_end_table", ()-> new EndTableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.JUNGLE_PLANKS).noOcclusion()));
    public static final Supplier<Block> END_TABLE_WOOD_ACACIA = registerBlock("acacia_wood_end_table", ()-> new EndTableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.ACACIA_PLANKS).noOcclusion()));
    public static final Supplier<Block> END_TABLE_WOOD_DARK_OAK = registerBlock("dark_oak_wood_end_table", ()-> new EndTableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DARK_OAK_PLANKS).noOcclusion()));
    public static final Supplier<Block> END_TABLE_WOOD_CRIMSON = registerBlock("crimson_wood_end_table", ()-> new EndTableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CRIMSON_PLANKS).noOcclusion()));
    public static final Supplier<Block> END_TABLE_WOOD_WARPED = registerBlock("warped_wood_end_table", ()-> new EndTableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WARPED_PLANKS).noOcclusion()));
    public static final Supplier<Block> END_TABLE_WOOD_MANGROVE = registerBlock("mangrove_wood_end_table", ()-> new EndTableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.MANGROVE_PLANKS).noOcclusion()));
    public static final Supplier<Block> END_TABLE_WOOD_BAMBOO = registerBlock("bamboo_wood_end_table", ()-> new EndTableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BAMBOO_PLANKS).noOcclusion()));
    public static final Supplier<Block> END_TABLE_WOOD_CHERRY = registerBlock("cherry_wood_end_table", ()-> new EndTableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_PLANKS).noOcclusion()));

    public static final Supplier<Block> WHITE_WOOD_DIVIDER = registerDividerBlock("white_wood_divider", ()-> new DividerBlock(DyeColor.WHITE, BlockBehaviour.Properties.ofFullCopy(Blocks.WHITE_BANNER).noOcclusion().noCollission().strength(1.0F).ignitedByLava()));
    public static final Supplier<Block> ORANGE_WOOD_DIVIDER = registerDividerBlock("orange_wood_divider", ()-> new DividerBlock(DyeColor.ORANGE, BlockBehaviour.Properties.ofFullCopy(Blocks.ORANGE_BANNER).noOcclusion().noCollission().strength(1.0F).ignitedByLava()));
    public static final Supplier<Block> MAGENTA_WOOD_DIVIDER = registerDividerBlock("magenta_wood_divider", ()-> new DividerBlock(DyeColor.MAGENTA, BlockBehaviour.Properties.ofFullCopy(Blocks.MAGENTA_BANNER).noOcclusion().noCollission().strength(1.0F).ignitedByLava()));
    public static final Supplier<Block> LIGHT_BLUE_WOOD_DIVIDER = registerDividerBlock("light_blue_wood_divider", ()-> new DividerBlock(DyeColor.LIGHT_BLUE, BlockBehaviour.Properties.ofFullCopy(Blocks.LIGHT_BLUE_BANNER).noOcclusion().noCollission().strength(1.0F).ignitedByLava()));
    public static final Supplier<Block> YELLOW_WOOD_DIVIDER = registerDividerBlock("yellow_wood_divider", ()-> new DividerBlock(DyeColor.YELLOW, BlockBehaviour.Properties.ofFullCopy(Blocks.YELLOW_BANNER).noOcclusion().noCollission().strength(1.0F).ignitedByLava()));
    public static final Supplier<Block> LIME_WOOD_DIVIDER = registerDividerBlock("lime_wood_divider", ()-> new DividerBlock(DyeColor.LIME, BlockBehaviour.Properties.ofFullCopy(Blocks.LIME_BANNER).noOcclusion().noCollission().strength(1.0F).ignitedByLava()));
    public static final Supplier<Block> PINK_WOOD_DIVIDER = registerDividerBlock("pink_wood_divider", ()-> new DividerBlock(DyeColor.PINK, BlockBehaviour.Properties.ofFullCopy(Blocks.PINK_BANNER).noOcclusion().noCollission().strength(1.0F).ignitedByLava()));
    public static final Supplier<Block> GRAY_WOOD_DIVIDER = registerDividerBlock("gray_wood_divider", ()-> new DividerBlock(DyeColor.GRAY, BlockBehaviour.Properties.ofFullCopy(Blocks.GRAY_BANNER).noOcclusion().noCollission().strength(1.0F).ignitedByLava()));
    public static final Supplier<Block> LIGHT_GRAY_WOOD_DIVIDER = registerDividerBlock("light_gray_wood_divider", ()-> new DividerBlock(DyeColor.LIGHT_GRAY, BlockBehaviour.Properties.ofFullCopy(Blocks.LIGHT_GRAY_BANNER).noOcclusion().noCollission().strength(1.0F).ignitedByLava()));
    public static final Supplier<Block> CYAN_WOOD_DIVIDER = registerDividerBlock("cyan_wood_divider", ()-> new DividerBlock(DyeColor.CYAN, BlockBehaviour.Properties.ofFullCopy(Blocks.CYAN_BANNER).noOcclusion().noCollission().strength(1.0F).ignitedByLava()));
    public static final Supplier<Block> PURPLE_WOOD_DIVIDER = registerDividerBlock("purple_wood_divider", ()-> new DividerBlock(DyeColor.PURPLE, BlockBehaviour.Properties.ofFullCopy(Blocks.PURPLE_BANNER).noOcclusion().noCollission().strength(1.0F).ignitedByLava()));
    public static final Supplier<Block> BLUE_WOOD_DIVIDER = registerDividerBlock("blue_wood_divider", ()-> new DividerBlock(DyeColor.BLUE, BlockBehaviour.Properties.ofFullCopy(Blocks.BLUE_BANNER).noOcclusion().noCollission().strength(1.0F).ignitedByLava()));
    public static final Supplier<Block> BROWN_WOOD_DIVIDER = registerDividerBlock("brown_wood_divider", ()-> new DividerBlock(DyeColor.BROWN, BlockBehaviour.Properties.ofFullCopy(Blocks.BROWN_BANNER).noOcclusion().noCollission().strength(1.0F).ignitedByLava()));
    public static final Supplier<Block> GREEN_WOOD_DIVIDER = registerDividerBlock("green_wood_divider", ()-> new DividerBlock(DyeColor.GREEN, BlockBehaviour.Properties.ofFullCopy(Blocks.GREEN_BANNER).noOcclusion().noCollission().strength(1.0F).ignitedByLava()));
    public static final Supplier<Block> RED_WOOD_DIVIDER = registerDividerBlock("red_wood_divider", ()-> new DividerBlock(DyeColor.RED, BlockBehaviour.Properties.ofFullCopy(Blocks.RED_BANNER).noOcclusion().noCollission().strength(1.0F).ignitedByLava()));
    public static final Supplier<Block> BLACK_WOOD_DIVIDER = registerDividerBlock("black_wood_divider", ()-> new DividerBlock(DyeColor.BLACK, BlockBehaviour.Properties.ofFullCopy(Blocks.BLACK_BANNER).noOcclusion().noCollission().strength(1.0F).ignitedByLava()));

    public static final Supplier<Block> TEDDY_BEAR_NORMAL = registerBlock("teddy_bear_normal", ()-> new BaseTeddyBearBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BROWN_WOOL).noOcclusion().noCollission().strength(1.0F).ignitedByLava()));

    private static ToIntFunction<BlockState> litBlockEmission(int p_50760_) {
        return (p_50763_) -> {
            return (Boolean)p_50763_.getValue(BlockStateProperties.LIT) ? p_50760_ : 0;
        };
    }

    private static <T extends Block> Supplier<T> registerDividerBlock(String name, Supplier<T> block) {
        Supplier<T> toReturn = BLOCKS.register(name, block);
        FurnitureItems.ITEMS.register(name, () -> new BannerItem(toReturn.get(), toReturn.get(), new Item.Properties()));
        return toReturn;
    }

    private static <T extends Block> Supplier<T> registerBlockWithoutItem(String name, Supplier<T> block) {
        Supplier<T> toReturn = BLOCKS.register(name, block);
        return toReturn;
    }

    private static <T extends Block> Supplier<T> registerBlock(String name, Supplier<T> block) {
        Supplier<T> toReturn = BLOCKS.register(name, block);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends Block> Supplier<Item> registerBlockItem(String name, Supplier<T> block) {
        return FurnitureItems.ITEMS.register(name, () -> {
            Block actual = block.get();
            Item.Properties properties = new Item.Properties();
            return actual instanceof CushionBlock || actual instanceof CoffeeChairBlock
                    ? new FurnitureBannerItem(actual, properties)
                    : new BlockItem(actual, properties);
        });
    }

    public static void registerCushionBlocks(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}
