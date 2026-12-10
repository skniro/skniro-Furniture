package com.skniro.skniro_furniture;

import com.mojang.logging.LogUtils;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.server.ServerStartingEvent;
import net.neoforged.neoforge.registries.RegisterEvent;
import org.slf4j.Logger;

// The value here should match an entry in the META-INF/mods.toml file
@Mod(Furniture.MOD_ID)
public class Furniture {
    // Define mod id in a common place for everything to reference
    public static final String MOD_ID = "skniro_furniture";
    // Directly reference a slf4j logger
    public static final Logger LOGGER = LogUtils.getLogger();

    public Furniture(IEventBus modEventBus) {
        FurnitureContent.registerItem(modEventBus);
        FurnitureContent.registerBlock(modEventBus);
        FurnitureContent.registerFluid(modEventBus);
        FurnitureContent.CreativeTab(modEventBus);
        FurnitureContent.generateWorldGen(modEventBus);
        FurnitureContent.registerOthers(modEventBus);
        FurnitureContent.registerCommand(modEventBus);
        FurnitureContent.registerMapleLootTable(modEventBus);
        FurnitureContent.registerMapleCompostableItems(modEventBus);
        FurnitureContent.registerScreenType(modEventBus);
        FurnitureContent.registerRecipeType(modEventBus);

        // Register ourselves for server and other game events we are interested in
        NeoForge.EVENT_BUS.register(this);
    }

    // You can use SubscribeEvent and let the Event Bus discover methods to call
    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {

    }

    // You can use EventBusSubscriber to automatically register all static methods in the class annotated with @SubscribeEvent
    @EventBusSubscriber(modid = MOD_ID, value = Dist.CLIENT)
    public static class ClientModEvents {

        @SubscribeEvent
        public static void onClientSetup(FMLClientSetupEvent event) {

        }
    }

    @EventBusSubscriber(modid = MOD_ID, value = Dist.CLIENT)
    public static class ParticleFactoryRegistry {
        @SubscribeEvent
        public static void onParticleFactoryRegistration(RegisterEvent event) {
        }

        @SubscribeEvent
        public static void registerLayer(EntityRenderersEvent.RegisterLayerDefinitions event) {
        }
    }
}
