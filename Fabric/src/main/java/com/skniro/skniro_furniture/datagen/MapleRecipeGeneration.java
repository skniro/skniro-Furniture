package com.skniro.skniro_furniture.datagen;

import com.skniro.skniro_furniture.Furniture;
import com.skniro.skniro_furniture.block.FurnitureBedroomBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.advancements.Advancement;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;

import java.util.concurrent.CompletableFuture;

public class MapleRecipeGeneration extends FabricRecipeProvider {
    public MapleRecipeGeneration(FabricPackOutput generator, CompletableFuture<HolderLookup.Provider> registryLookup) {
        super(generator, registryLookup);
    }

    @Override
    protected RecipeProvider createRecipeProvider(HolderLookup.Provider registries, BootstrapContext<Recipe<?>> recipes, BootstrapContext<Advancement> advancements) {
        return new RecipeProvider(recipes, advancements) {
            @Override
            public void buildRecipes() {
                mirrorRecipe(FurnitureBedroomBlocks.OAK_PLANKS_MIRROR, Items.OAK_PLANKS);
                mirrorRecipe(FurnitureBedroomBlocks.OAK_WOOD_MIRROR, Items.STRIPPED_OAK_LOG);
                mirrorRecipe(FurnitureBedroomBlocks.PALE_OAK_PLANKS_MIRROR, Items.PALE_OAK_PLANKS);
                mirrorRecipe(FurnitureBedroomBlocks.PALE_OAK_WOOD_MIRROR, Items.STRIPPED_PALE_OAK_LOG);
                mirrorRecipe(FurnitureBedroomBlocks.SPRUCE_PLANKS_MIRROR, Items.SPRUCE_PLANKS);
                mirrorRecipe(FurnitureBedroomBlocks.SPRUCE_WOOD_MIRROR, Items.STRIPPED_SPRUCE_LOG);
                mirrorRecipe(FurnitureBedroomBlocks.BIRCH_PLANKS_MIRROR, Items.BIRCH_PLANKS);
                mirrorRecipe(FurnitureBedroomBlocks.BIRCH_WOOD_MIRROR, Items.STRIPPED_BIRCH_LOG);
                mirrorRecipe(FurnitureBedroomBlocks.JUNGLE_PLANKS_MIRROR, Items.JUNGLE_PLANKS);
                mirrorRecipe(FurnitureBedroomBlocks.JUNGLE_WOOD_MIRROR, Items.STRIPPED_JUNGLE_LOG);
                mirrorRecipe(FurnitureBedroomBlocks.ACACIA_PLANKS_MIRROR, Items.ACACIA_PLANKS);
                mirrorRecipe(FurnitureBedroomBlocks.ACACIA_WOOD_MIRROR, Items.STRIPPED_ACACIA_LOG);
                mirrorRecipe(FurnitureBedroomBlocks.DARK_OAK_PLANKS_MIRROR, Items.DARK_OAK_PLANKS);
                mirrorRecipe(FurnitureBedroomBlocks.DARK_OAK_WOOD_MIRROR, Items.STRIPPED_DARK_OAK_LOG);
                mirrorRecipe(FurnitureBedroomBlocks.MANGROVE_PLANKS_MIRROR, Items.MANGROVE_PLANKS);
                mirrorRecipe(FurnitureBedroomBlocks.MANGROVE_WOOD_MIRROR, Items.STRIPPED_MANGROVE_LOG);
                mirrorRecipe(FurnitureBedroomBlocks.CHERRY_PLANKS_MIRROR, Items.CHERRY_PLANKS);
                mirrorRecipe(FurnitureBedroomBlocks.CHERRY_WOOD_MIRROR, Items.STRIPPED_CHERRY_LOG);
                mirrorRecipe(FurnitureBedroomBlocks.CRIMSON_PLANKS_MIRROR, Items.CRIMSON_PLANKS);
                mirrorRecipe(FurnitureBedroomBlocks.CRIMSON_HYPHAE_MIRROR, Items.STRIPPED_CRIMSON_STEM);
                mirrorRecipe(FurnitureBedroomBlocks.WARPED_PLANKS_MIRROR, Items.WARPED_PLANKS);
                mirrorRecipe(FurnitureBedroomBlocks.WARPED_HYPHAE_MIRROR, Items.STRIPPED_WARPED_STEM);
                mirrorRecipe(FurnitureBedroomBlocks.BAMBOO_PLANKS_MIRROR, Items.BAMBOO_PLANKS);
                mirrorRecipe(FurnitureBedroomBlocks.BAMBOO_BLOCK_MIRROR, Items.STRIPPED_BAMBOO_BLOCK);
            }

            private void mirrorRecipe(Block mirror, ItemLike frameMaterial) {
                String path = BuiltInRegistries.BLOCK.getKey(mirror).getPath();
                ResourceKey<Recipe<?>> recipeKey = ResourceKey.create(
                        Registries.RECIPE,
                        Identifier.fromNamespaceAndPath(Furniture.MOD_ID, "mirror/" + path));
                shaped(RecipeCategory.DECORATIONS, mirror)
                        .pattern("PGP")
                        .pattern("PGP")
                        .pattern("PIP")
                        .define('P', frameMaterial)
                        .define('G', Items.GLASS)
                        .define('I', Items.IRON_INGOT)
                        .group("mirror")
                        .unlockedBy("has_glass", has(Items.GLASS))
                        .unlockedBy(getHasName(frameMaterial), has(frameMaterial))
                        .save(this.output, recipeKey);
            }
        };
    }

    @Override
    public String getName() {
        return "Skniro Furniture Recipes";
    }
}
