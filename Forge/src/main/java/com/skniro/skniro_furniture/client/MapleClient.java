package com.skniro.skniro_furniture.client;

import com.skniro.skniro_furniture.Furniture;
import com.skniro.skniro_furniture.block.FurnitureKitchenBlocks;
import com.skniro.skniro_furniture.block.MapleFurnitureBlocks;
import com.skniro.skniro_furniture.block.entity.FurnitureBlockEntityType;
import com.skniro.skniro_furniture.block.renderer.*;
import com.skniro.skniro_furniture.client.gui.screen.KitchenSinkBlockScreen;
import com.skniro.skniro_furniture.client.renderer.*;
import com.skniro.skniro_furniture.entity.MapleEntityType;
import com.skniro.skniro_furniture.screen.FurnitureScreenHandlerType;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.MenuAccess;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.ParticleResources;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.chunk.ChunkSectionLayer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.core.Registry;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.eventbus.api.listener.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.registries.RegisterEvent;

import java.util.Objects;

@Mod.EventBusSubscriber(modid = Furniture.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class MapleClient {

    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {

        ChunkSectionLayer renderLayer2 = ChunkSectionLayer.SOLID;

        ChunkSectionLayer renderLayer3 = ChunkSectionLayer.CUTOUT;
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.TABLE_OAK.get(),renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.TABLE_SPRUCE.get(),renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.TABLE_BIRCH.get(),renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.TABLE_JUNGLE.get(),renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.TABLE_ACACIA.get(),renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.TABLE_DARK_OAK.get(),renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.TABLE_CRIMSON.get(),renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.TABLE_WARPED.get(),renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.TABLE_MANGROVE.get(),renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.TABLE_BAMBOO.get(),renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.TABLE_CHERRY.get(),renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.TABLE_PALE_OAK.get(),renderLayer3);

        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Window_WOOD_OAK.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Window_WOOD_BIRCH.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Window_WOOD_SPRUCE.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Window_WOOD_JUNGLE.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Window_WOOD_DARK_OAK.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Window_WOOD_ACACIA.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Window_WOOD_MANGROVE.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Window_WOOD_CHERRY.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Window_WOOD_CRIMSON.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Window_WOOD_WARPED.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Window_WOOD_PALE_OAK.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Window_WOOD_BAMBOO.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Window_PLANK_OAK.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Window_PLANK_BIRCH.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Window_PLANK_SPRUCE.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Window_PLANK_JUNGLE.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Window_PLANK_DARK_OAK.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Window_PLANK_ACACIA.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Window_PLANK_MANGROVE.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Window_PLANK_CHERRY.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Window_PLANK_CRIMSON.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Window_PLANK_WARPED.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Window_PLANK_PALE_OAK.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Window_PLANK_BAMBOO.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Window_WOOD_OAK_STYLE2.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Window_WOOD_BIRCH_STYLE2.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Window_WOOD_SPRUCE_STYLE2.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Window_WOOD_JUNGLE_STYLE2.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Window_WOOD_DARK_OAK_STYLE2.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Window_WOOD_ACACIA_STYLE2.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Window_WOOD_MANGROVE_STYLE2.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Window_WOOD_CHERRY_STYLE2.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Window_WOOD_CRIMSON_STYLE2.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Window_WOOD_WARPED_STYLE2.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Window_WOOD_PALE_OAK_STYLE2.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Window_WOOD_BAMBOO_STYLE2.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Window_PLANK_OAK_STYLE2.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Window_PLANK_BIRCH_STYLE2.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Window_PLANK_SPRUCE_STYLE2.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Window_PLANK_JUNGLE_STYLE2.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Window_PLANK_DARK_OAK_STYLE2.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Window_PLANK_ACACIA_STYLE2.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Window_PLANK_MANGROVE_STYLE2.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Window_PLANK_CHERRY_STYLE2.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Window_PLANK_CRIMSON_STYLE2.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Window_PLANK_WARPED_STYLE2.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Window_PLANK_PALE_OAK_STYLE2.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Window_PLANK_BAMBOO_STYLE2.get(), renderLayer3);

        ModItemBlockRenderTypes.setRenderLayer(FurnitureKitchenBlocks.WHITE_OVEN.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(FurnitureKitchenBlocks.ORANGE_OVEN.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(FurnitureKitchenBlocks.MAGENTA_OVEN.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(FurnitureKitchenBlocks.LIGHT_BLUE_OVEN.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(FurnitureKitchenBlocks.YELLOW_OVEN.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(FurnitureKitchenBlocks.LIME_OVEN.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(FurnitureKitchenBlocks.PINK_OVEN.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(FurnitureKitchenBlocks.GRAY_OVEN.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(FurnitureKitchenBlocks.LIGHT_GRAY_OVEN.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(FurnitureKitchenBlocks.CYAN_OVEN.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(FurnitureKitchenBlocks.PURPLE_OVEN.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(FurnitureKitchenBlocks.BLUE_OVEN.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(FurnitureKitchenBlocks.BROWN_OVEN.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(FurnitureKitchenBlocks.GREEN_OVEN.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(FurnitureKitchenBlocks.RED_OVEN.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(FurnitureKitchenBlocks.BLACK_OVEN.get(), renderLayer3);

        ModItemBlockRenderTypes.setRenderLayer(FurnitureKitchenBlocks.OAK_PLANKS_OVEN.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(FurnitureKitchenBlocks.OAK_WOOD_OVEN.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(FurnitureKitchenBlocks.SPRUCE_PLANKS_OVEN.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(FurnitureKitchenBlocks.SPRUCE_WOOD_OVEN.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(FurnitureKitchenBlocks.BIRCH_PLANKS_OVEN.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(FurnitureKitchenBlocks.BIRCH_WOOD_OVEN.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(FurnitureKitchenBlocks.JUNGLE_PLANKS_OVEN.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(FurnitureKitchenBlocks.JUNGLE_WOOD_OVEN.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(FurnitureKitchenBlocks.ACACIA_PLANKS_OVEN.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(FurnitureKitchenBlocks.ACACIA_WOOD_OVEN.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(FurnitureKitchenBlocks.DARK_OAK_PLANKS_OVEN.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(FurnitureKitchenBlocks.DARK_OAK_WOOD_OVEN.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(FurnitureKitchenBlocks.MANGROVE_PLANKS_OVEN.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(FurnitureKitchenBlocks.MANGROVE_WOOD_OVEN.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(FurnitureKitchenBlocks.CHERRY_PLANKS_OVEN.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(FurnitureKitchenBlocks.CHERRY_WOOD_OVEN.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(FurnitureKitchenBlocks.CRIMSON_PLANKS_OVEN.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(FurnitureKitchenBlocks.CRIMSON_HYPHAE_OVEN.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(FurnitureKitchenBlocks.WARPED_PLANKS_OVEN.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(FurnitureKitchenBlocks.WARPED_HYPHAE_OVEN.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(FurnitureKitchenBlocks.BAMBOO_PLANKS_OVEN.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(FurnitureKitchenBlocks.BAMBOO_BLOCK_OVEN.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(FurnitureKitchenBlocks.PALE_OAK_PLANKS_OVEN.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(FurnitureKitchenBlocks.PALE_OAK_WOOD_OVEN.get(), renderLayer3);

        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.OAK_PLANK_Glass_TRIPLE_CABINET.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.OAK_WOOD_Glass_TRIPLE_CABINET.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.SPRUCE_PLANK_Glass_TRIPLE_CABINET.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.SPRUCE_WOOD_Glass_TRIPLE_CABINET.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.BIRCH_PLANK_Glass_TRIPLE_CABINET.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.BIRCH_WOOD_Glass_TRIPLE_CABINET.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.JUNGLE_PLANK_Glass_TRIPLE_CABINET.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.JUNGLE_WOOD_Glass_TRIPLE_CABINET.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.ACACIA_PLANK_Glass_TRIPLE_CABINET.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.ACACIA_WOOD_Glass_TRIPLE_CABINET.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.DARK_OAK_PLANK_Glass_TRIPLE_CABINET.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.DARK_OAK_WOOD_Glass_TRIPLE_CABINET.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.MANGROVE_PLANK_Glass_TRIPLE_CABINET.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.MANGROVE_WOOD_Glass_TRIPLE_CABINET.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.CHERRY_PLANK_Glass_TRIPLE_CABINET.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.CHERRY_WOOD_Glass_TRIPLE_CABINET.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.BAMBOO_PLANK_Glass_TRIPLE_CABINET.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.BAMBOO_WOOD_Glass_TRIPLE_CABINET.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.CRIMSON_PLANK_Glass_TRIPLE_CABINET.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.CRIMSON_WOOD_Glass_TRIPLE_CABINET.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.WARPED_PLANK_Glass_TRIPLE_CABINET.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.WARPED_WOOD_Glass_TRIPLE_CABINET.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.PALE_OAK_PLANK_Glass_TRIPLE_CABINET.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.PALE_OAK_WOOD_Glass_TRIPLE_CABINET.get(), renderLayer3);

        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.OAK_WOOD_Glass_Four_Grid_Cabinet.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.OAK_PLANKS_Glass_Four_Grid_Cabinet.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.SPRUCE_WOOD_Glass_Four_Grid_Cabinet.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.SPRUCE_PLANKS_Glass_Four_Grid_Cabinet.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.BIRCH_WOOD_Glass_Four_Grid_Cabinet.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.BIRCH_PLANKS_Glass_Four_Grid_Cabinet.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.JUNGLE_WOOD_Glass_Four_Grid_Cabinet.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.JUNGLE_PLANKS_Glass_Four_Grid_Cabinet.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.ACACIA_WOOD_Glass_Four_Grid_Cabinet.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.ACACIA_PLANKS_Glass_Four_Grid_Cabinet.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.DARK_OAK_WOOD_Glass_Four_Grid_Cabinet.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.DARK_OAK_PLANKS_Glass_Four_Grid_Cabinet.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.MANGROVE_WOOD_Glass_Four_Grid_Cabinet.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.MANGROVE_PLANKS_Glass_Four_Grid_Cabinet.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.CHERRY_WOOD_Glass_Four_Grid_Cabinet.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.CHERRY_PLANKS_Glass_Four_Grid_Cabinet.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.CRIMSON_HYPHAE_Glass_Four_Grid_Cabinet.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.CRIMSON_PLANKS_Glass_Four_Grid_Cabinet.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.WARPED_HYPHAE_Glass_Four_Grid_Cabinet.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.WARPED_PLANKS_Glass_Four_Grid_Cabinet.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.BAMBOO_BLOCK_Glass_Four_Grid_Cabinet.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.BAMBOO_PLANKS_Glass_Four_Grid_Cabinet.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.PALE_OAK_WOOD_Glass_Four_Grid_Cabinet.get(), renderLayer3);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.PALE_OAK_PLANKS_Glass_Four_Grid_Cabinet.get(), renderLayer3);



        ChunkSectionLayer renderLayer4 = ChunkSectionLayer.TRANSLUCENT;
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Oak_White_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Oak_Orange_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Oak_Magenta_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Oak_LightBlue_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Oak_Yellow_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Oak_Lime_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Oak_Pink_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Oak_Gray_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Oak_LightGray_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Oak_Cyan_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Oak_Purple_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Oak_Blue_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Oak_Brown_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Oak_Green_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Oak_Red_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Oak_Black_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Spruce_White_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Spruce_Orange_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Spruce_Magenta_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Spruce_LightBlue_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Spruce_Yellow_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Spruce_Lime_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Spruce_Pink_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Spruce_Gray_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Spruce_LightGray_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Spruce_Cyan_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Spruce_Purple_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Spruce_Blue_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Spruce_Brown_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Spruce_Green_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Spruce_Red_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Spruce_Black_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Birch_White_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Birch_Orange_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Birch_Magenta_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Birch_LightBlue_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Birch_Yellow_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Birch_Lime_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Birch_Pink_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Birch_Gray_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Birch_LightGray_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Birch_Cyan_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Birch_Purple_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Birch_Blue_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Birch_Brown_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Birch_Green_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Birch_Red_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Birch_Black_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Jungle_White_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Jungle_Orange_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Jungle_Magenta_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Jungle_LightBlue_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Jungle_Yellow_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Jungle_Lime_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Jungle_Pink_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Jungle_Gray_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Jungle_LightGray_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Jungle_Cyan_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Jungle_Purple_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Jungle_Blue_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Jungle_Brown_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Jungle_Green_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Jungle_Red_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Jungle_Black_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Acacia_White_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Acacia_Orange_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Acacia_Magenta_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Acacia_LightBlue_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Acacia_Yellow_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Acacia_Lime_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Acacia_Pink_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Acacia_Gray_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Acacia_LightGray_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Acacia_Cyan_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Acacia_Purple_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Acacia_Blue_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Acacia_Brown_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Acacia_Green_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Acacia_Red_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Acacia_Black_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.DarkOak_White_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.DarkOak_Orange_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.DarkOak_Magenta_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.DarkOak_LightBlue_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.DarkOak_Yellow_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.DarkOak_Lime_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.DarkOak_Pink_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.DarkOak_Gray_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.DarkOak_LightGray_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.DarkOak_Cyan_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.DarkOak_Purple_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.DarkOak_Blue_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.DarkOak_Brown_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.DarkOak_Green_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.DarkOak_Red_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.DarkOak_Black_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Mangrove_White_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Mangrove_Orange_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Mangrove_Magenta_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Mangrove_LightBlue_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Mangrove_Yellow_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Mangrove_Lime_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Mangrove_Pink_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Mangrove_Gray_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Mangrove_LightGray_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Mangrove_Cyan_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Mangrove_Purple_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Mangrove_Blue_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Mangrove_Brown_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Mangrove_Green_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Mangrove_Red_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Mangrove_Black_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Bamboo_White_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Bamboo_Orange_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Bamboo_Magenta_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Bamboo_LightBlue_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Bamboo_Yellow_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Bamboo_Lime_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Bamboo_Pink_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Bamboo_Gray_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Bamboo_LightGray_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Bamboo_Cyan_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Bamboo_Purple_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Bamboo_Blue_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Bamboo_Brown_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Bamboo_Green_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Bamboo_Red_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Bamboo_Black_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Cherry_White_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Cherry_Orange_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Cherry_Magenta_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Cherry_LightBlue_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Cherry_Yellow_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Cherry_Lime_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Cherry_Pink_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Cherry_Gray_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Cherry_LightGray_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Cherry_Cyan_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Cherry_Purple_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Cherry_Blue_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Cherry_Brown_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Cherry_Green_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Cherry_Red_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Cherry_Black_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Crimson_White_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Crimson_Orange_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Crimson_Magenta_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Crimson_LightBlue_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Crimson_Yellow_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Crimson_Lime_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Crimson_Pink_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Crimson_Gray_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Crimson_LightGray_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Crimson_Cyan_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Crimson_Purple_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Crimson_Blue_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Crimson_Brown_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Crimson_Green_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Crimson_Red_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Crimson_Black_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Warped_White_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Warped_Orange_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Warped_Magenta_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Warped_LightBlue_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Warped_Yellow_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Warped_Lime_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Warped_Pink_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Warped_Gray_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Warped_LightGray_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Warped_Cyan_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Warped_Purple_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Warped_Blue_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Warped_Brown_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Warped_Green_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Warped_Red_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Warped_Black_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.PaleOak_White_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.PaleOak_Orange_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.PaleOak_Magenta_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.PaleOak_LightBlue_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.PaleOak_Yellow_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.PaleOak_Lime_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.PaleOak_Pink_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.PaleOak_Gray_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.PaleOak_LightGray_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.PaleOak_Cyan_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.PaleOak_Purple_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.PaleOak_Blue_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.PaleOak_Brown_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.PaleOak_Green_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.PaleOak_Red_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.PaleOak_Black_Glass_Sliding_Door.get(), renderLayer4);

        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Oak_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Spruce_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Birch_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Jungle_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Acacia_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.DarkOak_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Mangrove_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Bamboo_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Cherry_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Crimson_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Warped_Glass_Sliding_Door.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.PaleOak_Glass_Sliding_Door.get(), renderLayer4);

        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Oak_Wood_Glass_Table.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Oak_Plank_Glass_Table.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Spruce_Wood_Glass_Table.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Spruce_Plank_Glass_Table.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Birch_Wood_Glass_Table.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Birch_Plank_Glass_Table.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Jungle_Wood_Glass_Table.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Jungle_Plank_Glass_Table.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Acacia_Wood_Glass_Table.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Acacia_Plank_Glass_Table.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.DarkOak_Wood_Glass_Table.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.DarkOak_Plank_Glass_Table.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Mangrove_Wood_Glass_Table.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Mangrove_Plank_Glass_Table.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Bamboo_Wood_Glass_Table.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Bamboo_Plank_Glass_Table.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Cherry_Wood_Glass_Table.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Cherry_Plank_Glass_Table.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Crimson_Wood_Glass_Table.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Crimson_Plank_Glass_Table.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Warped_Wood_Glass_Table.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.Warped_Plank_Glass_Table.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.PaleOak_Wood_Glass_Table.get(), renderLayer4);
        ModItemBlockRenderTypes.setRenderLayer(MapleFurnitureBlocks.PaleOak_Plank_Glass_Table.get(), renderLayer4);

        registerClientParticle();
    }

    @SubscribeEvent
    public static void registerClientEntityRenderer(RegisterEvent event) {
        event.register(ClientRegistries.ENTITY_RENDERER, helper -> {
            registerEntity(helper, MapleEntityType.CHAIR_ENTITY.get(), ChairRenderer::new);
            registerEntity(helper, MapleEntityType.Cushion_ENTITY.get(), CushinoRenderer::new);
            registerEntity(helper, MapleEntityType.SOFA_ENTITY.get(), SofaRenderer::new);
        });

        event.register(ClientRegistries.BLOCK_ENTITY_RENDERER, helper -> {
            registerBlockEntity(helper, FurnitureBlockEntityType.Cabinet_BLOCK_ENTITY.get(), CabinetBlockEntityRenderer::new);
            registerBlockEntity(helper, FurnitureBlockEntityType.OVEN_BLOCK_ENTITY.get(), OvenBlockEntityRenderer::new);
            registerBlockEntity(helper, FurnitureBlockEntityType.Kitchen_Sink_BLOCK_ENTITY.get(), KitchenSinkBlockEntityRenderer::new);
            registerBlockEntity(helper, FurnitureBlockEntityType.Plate_BLOCK_ENTITY.get(), PlateBlockEntityRenderer::new);
            registerBlockEntity(helper, FurnitureBlockEntityType.GLASS_TABLE_BLOCK_ENTITY.get(), GlassTableBlockEntityRenderer::new);
            registerBlockEntity(helper, FurnitureBlockEntityType.BOOK_DESK_BLOCK_ENTITY.get(), BookDeskBlockEntityRenderer::new);
            registerBlockEntity(helper, FurnitureBlockEntityType.Bed_BLOCK_ENTITY.get(), FurnitureBedBlockEntityRenderer::new);
            registerBlockEntity(helper, FurnitureBlockEntityType.Mirror_BLOCK_ENTITY.get(), MirrorBlockEntityRenderer::new);
            registerBlockEntity(helper, FurnitureBlockEntityType.Divider_BLOCK_ENTITY.get(), DividerBlockEntityRenderer::new);
            registerBlockEntity(helper, FurnitureBlockEntityType.Cushion_BLOCK_ENTITY.get(), CushionBlockEntityRenderer::new);
            registerBlockEntity(helper, FurnitureBlockEntityType.CoffeeChair_BLOCK_ENTITY.get(), CoffeeChairBlockEntityRenderer::new);
        });

        event.register(ClientRegistries.SPECIAL_MODEL_RENDERER_TYPE, helper -> {
            helper.register(Identifier.fromNamespaceAndPath(Furniture.MOD_ID, "divider_banner"),
                    DividerBannerSpecialRenderer.Unbaked.MAP_CODEC);
            helper.register(Identifier.fromNamespaceAndPath(Furniture.MOD_ID, "bed_sheet"),
                    BedSheetSpecialRenderer.Unbaked.MAP_CODEC);
            helper.register(Identifier.fromNamespaceAndPath(Furniture.MOD_ID, "cushion_surface"),
                    CushionSurfaceSpecialRenderer.Unbaked.MAP_CODEC);
            helper.register(Identifier.fromNamespaceAndPath(Furniture.MOD_ID, "coffee_chair_surface"),
                    CoffeeChairSurfaceSpecialRenderer.Unbaked.MAP_CODEC);
        });

        event.register(ClientRegistries.MENU_SCREEN, helper -> {
            registerMenuScreen(helper, FurnitureScreenHandlerType.Kitchen_Sink_Block_Screen_Handler.get(), KitchenSinkBlockScreen::new);
        });
    }


    private static <T extends Entity> void registerEntity(RegisterEvent.RegisterHelper<EntityRendererProvider<?>> helper, EntityType<T> type, EntityRendererProvider<T> provider) {
        helper.register(Objects.requireNonNull(BuiltInRegistries.ENTITY_TYPE.getKey(type)), provider);
    }

    private static <T extends BlockEntity, S extends BlockEntityRenderState> void registerBlockEntity(RegisterEvent.RegisterHelper<BlockEntityRendererProvider<?, ?>> helper, BlockEntityType<T> type, BlockEntityRendererProvider<T, S> provider) {
        helper.register(Objects.requireNonNull(BuiltInRegistries.BLOCK_ENTITY_TYPE.getKey(type)), provider);
    }

    public static void registerClientParticle() {
    }

    private static <M extends AbstractContainerMenu, U extends Screen & MenuAccess<M>> void registerMenuScreen(RegisterEvent.RegisterHelper<MenuScreens.ScreenConstructor<?, ?>> helper, MenuType<M> type, MenuScreens.ScreenConstructor<M, U> constructor) {
        helper.register(Objects.requireNonNull(BuiltInRegistries.MENU.getKey(type)), constructor);
    }

}
