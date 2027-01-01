package net.alphaxe.supplementaries.datagen;


import net.alphaxe.supplementaries.block.ModBlocks;
import net.alphaxe.supplementaries.item.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.block.Blocks;
import net.minecraft.data.recipe.RecipeExporter;
import net.minecraft.data.recipe.RecipeGenerator;
import net.minecraft.data.recipe.StonecuttingRecipeJsonBuilder;
import net.minecraft.item.Items;
import net.minecraft.recipe.Ingredient;
import net.minecraft.recipe.book.RecipeCategory;
import net.minecraft.registry.RegistryWrapper;

import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends FabricRecipeProvider {
    public ModRecipeProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected RecipeGenerator getRecipeGenerator(RegistryWrapper.WrapperLookup wrapperLookup, RecipeExporter recipeExporter) {
        return new RecipeGenerator(wrapperLookup, recipeExporter) {
            @Override
            public void generate() {
                createShaped(RecipeCategory.MISC, ModItems.VOID_TOTEM, 1)
                        .pattern("ATA")
                        .pattern("EME")
                        .pattern(" T ")
                        .input('T', Items.ENDER_EYE)
                        .input('A', Items.CHORUS_FRUIT)
                        .input('M', Items.TOTEM_OF_UNDYING)
                        .input('E', Items.EMERALD)
                        .criterion(hasItem(Items.ENDER_EYE), conditionsFromItem(Items.ENDER_EYE))
                        .offerTo(exporter);

                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FIRESHELF, 1)
                        .pattern("BBB")
                        .pattern("ASC")
                        .pattern("BBB")
                        .input('B', Blocks.NETHER_BRICKS)
                        .input('S', Blocks.BOOKSHELF)
                        .input('C', Items.GHAST_TEAR)
                        .input('A', Items.BLAZE_ROD)
                        .criterion(hasItem(Blocks.BOOKSHELF), conditionsFromItem(Blocks.BOOKSHELF))
                        .offerTo(exporter);

                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GLOWING_INFUSED_FIRESHELF, 1)
                        .pattern(" B ")
                        .pattern("BSB")
                        .pattern(" B ")
                        .input('B', Blocks.GLOWSTONE)
                        .input('S', ModBlocks.INFUSED_FIRESHELF)
                        .criterion(hasItem(ModBlocks.INFUSED_FIRESHELF), conditionsFromItem(ModBlocks.INFUSED_FIRESHELF))
                        .offerTo(exporter);

                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MARINESHELF, 1)
                        .pattern("BBB")
                        .pattern("ASC")
                        .pattern("BBB")
                        .input('B', Blocks.PRISMARINE_BRICKS)
                        .input('S', Blocks.BOOKSHELF)
                        .input('C', Items.NAUTILUS_SHELL)
                        .input('A', Items.PRISMARINE_CRYSTALS)
                        .criterion(hasItem(Blocks.BOOKSHELF), conditionsFromItem(Blocks.BOOKSHELF))
                        .offerTo(exporter);

                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GLOWING_INFUSED_MARINESHELF, 1)
                        .pattern(" B ")
                        .pattern("BSB")
                        .pattern(" B ")
                        .input('B', Blocks.SEA_LANTERN)
                        .input('S', ModBlocks.INFUSED_MARINESHELF)
                        .criterion(hasItem(ModBlocks.INFUSED_MARINESHELF), conditionsFromItem(ModBlocks.INFUSED_MARINESHELF))
                        .offerTo(exporter);

                createShaped(RecipeCategory.DECORATIONS, ModItems.GLASS_ITEM_FRAME, 1)
                        .pattern(" T ")
                        .pattern("T T")
                        .pattern(" T ")
                        .input('T', Items.GLASS_PANE)
                        .criterion(hasItem(Items.GLASS_PANE), conditionsFromItem(Items.GLASS_PANE))
                        .offerTo(exporter);

                createShaped(RecipeCategory.DECORATIONS, ModItems.GLOW_GLASS_ITEM_FRAME, 1)
                        .pattern(" T ")
                        .pattern("TGT")
                        .pattern(" T ")
                        .input('G', Items.GLOW_INK_SAC)
                        .input('T', Items.GLASS_PANE)
                        .criterion(hasItem(Items.GLOW_INK_SAC), conditionsFromItem(Items.GLOW_INK_SAC))
                        .criterion(hasItem(Items.GLASS_PANE), conditionsFromItem(Items.GLASS_PANE))
                        .offerTo(exporter);

                createShapeless(RecipeCategory.MISC, ModItems.GLOW_GLASS_ITEM_FRAME, 1)
                        .input(Items.GLOW_INK_SAC)
                        .input(ModItems.GLASS_ITEM_FRAME)
                        .criterion(hasItem(ModItems.GLASS_ITEM_FRAME), conditionsFromItem(ModItems.GLASS_ITEM_FRAME))
                        .criterion(hasItem(Items.GLOW_INK_SAC), conditionsFromItem(Items.GLOW_INK_SAC))
                        .offerTo(exporter, "glow_glass_item_frame_from_glow_ink_sac");

                createShaped(RecipeCategory.DECORATIONS, ModBlocks.CHANDELIER, 1)
                        .pattern("ATA")
                        .pattern("TAT")
                        .pattern("ATA")
                        .input('A', Items.STICK)
                        .input('T', Items.TORCH)
                        .criterion(hasItem(Items.TORCH), conditionsFromItem(Items.TORCH))
                        .offerTo(exporter);

                createShaped(RecipeCategory.DECORATIONS, ModBlocks.SOUL_CHANDELIER, 1)
                        .pattern("ATA")
                        .pattern("TAT")
                        .pattern("ATA")
                        .input('A', Items.STICK)
                        .input('T', Items.SOUL_TORCH)
                        .criterion(hasItem(Items.SOUL_TORCH), conditionsFromItem(Items.SOUL_TORCH))
                        .offerTo(exporter);

                createShaped(RecipeCategory.DECORATIONS, ModBlocks.COPPER_CHANDELIER, 1)
                        .pattern("ATA")
                        .pattern("TAT")
                        .pattern("ATA")
                        .input('A', Items.STICK)
                        .input('T', Items.COPPER_TORCH)
                        .criterion(hasItem(Items.COPPER_TORCH), conditionsFromItem(Items.COPPER_TORCH))
                        .offerTo(exporter);



// ==================== WHITE ====================

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(Blocks.WHITE_TERRACOTTA), RecipeCategory.BUILDING_BLOCKS, ModBlocks.WHITE_TERRACOTTA_BRICKS)
                        .criterion(hasItem(Blocks.WHITE_TERRACOTTA), conditionsFromItem(Blocks.WHITE_TERRACOTTA))
                        .offerTo(exporter, "white_terracotta_bricks_from_stonecutting_terracotta");

// ==================== LIGHT GRAY ====================

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(Blocks.LIGHT_GRAY_TERRACOTTA), RecipeCategory.BUILDING_BLOCKS, ModBlocks.LIGHT_GRAY_TERRACOTTA_BRICKS)
                        .criterion(hasItem(Blocks.LIGHT_GRAY_TERRACOTTA), conditionsFromItem(Blocks.LIGHT_GRAY_TERRACOTTA))
                        .offerTo(exporter, "light_gray_terracotta_bricks_from_stonecutting_terracotta");

// ==================== GRAY ====================

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(Blocks.GRAY_TERRACOTTA), RecipeCategory.BUILDING_BLOCKS, ModBlocks.GRAY_TERRACOTTA_BRICKS)
                        .criterion(hasItem(Blocks.GRAY_TERRACOTTA), conditionsFromItem(Blocks.GRAY_TERRACOTTA))
                        .offerTo(exporter, "gray_terracotta_bricks_from_stonecutting_terracotta");

// ==================== BLACK ====================

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(Blocks.BLACK_TERRACOTTA), RecipeCategory.BUILDING_BLOCKS, ModBlocks.BLACK_TERRACOTTA_BRICKS)
                        .criterion(hasItem(Blocks.BLACK_TERRACOTTA), conditionsFromItem(Blocks.BLACK_TERRACOTTA))
                        .offerTo(exporter, "black_terracotta_bricks_from_stonecutting_terracotta");

// ==================== BROWN ====================

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(Blocks.BROWN_TERRACOTTA), RecipeCategory.BUILDING_BLOCKS, ModBlocks.BROWN_TERRACOTTA_BRICKS)
                        .criterion(hasItem(Blocks.BROWN_TERRACOTTA), conditionsFromItem(Blocks.BROWN_TERRACOTTA))
                        .offerTo(exporter, "brown_terracotta_bricks_from_stonecutting_terracotta");

// ==================== RED ====================

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(Blocks.RED_TERRACOTTA), RecipeCategory.BUILDING_BLOCKS, ModBlocks.RED_TERRACOTTA_BRICKS)
                        .criterion(hasItem(Blocks.RED_TERRACOTTA), conditionsFromItem(Blocks.RED_TERRACOTTA))
                        .offerTo(exporter, "red_terracotta_bricks_from_stonecutting_terracotta");

// ==================== ORANGE ====================

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(Blocks.ORANGE_TERRACOTTA), RecipeCategory.BUILDING_BLOCKS, ModBlocks.ORANGE_TERRACOTTA_BRICKS)
                        .criterion(hasItem(Blocks.ORANGE_TERRACOTTA), conditionsFromItem(Blocks.ORANGE_TERRACOTTA))
                        .offerTo(exporter, "orange_terracotta_bricks_from_stonecutting_terracotta");

// ==================== YELLOW ====================

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(Blocks.YELLOW_TERRACOTTA), RecipeCategory.BUILDING_BLOCKS, ModBlocks.YELLOW_TERRACOTTA_BRICKS)
                        .criterion(hasItem(Blocks.YELLOW_TERRACOTTA), conditionsFromItem(Blocks.YELLOW_TERRACOTTA))
                        .offerTo(exporter, "yellow_terracotta_bricks_from_stonecutting_terracotta");

// ==================== LIME ====================

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(Blocks.LIME_TERRACOTTA), RecipeCategory.BUILDING_BLOCKS, ModBlocks.LIME_TERRACOTTA_BRICKS)
                        .criterion(hasItem(Blocks.LIME_TERRACOTTA), conditionsFromItem(Blocks.LIME_TERRACOTTA))
                        .offerTo(exporter, "lime_terracotta_bricks_from_stonecutting_terracotta");

// ==================== GREEN ====================

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(Blocks.GREEN_TERRACOTTA), RecipeCategory.BUILDING_BLOCKS, ModBlocks.GREEN_TERRACOTTA_BRICKS)
                        .criterion(hasItem(Blocks.GREEN_TERRACOTTA), conditionsFromItem(Blocks.GREEN_TERRACOTTA))
                        .offerTo(exporter, "green_terracotta_bricks_from_stonecutting_terracotta");

// ==================== CYAN ====================

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(Blocks.CYAN_TERRACOTTA), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CYAN_TERRACOTTA_BRICKS)
                        .criterion(hasItem(Blocks.CYAN_TERRACOTTA), conditionsFromItem(Blocks.CYAN_TERRACOTTA))
                        .offerTo(exporter, "cyan_terracotta_bricks_from_stonecutting_terracotta");

// ==================== LIGHT BLUE ====================

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(Blocks.LIGHT_BLUE_TERRACOTTA), RecipeCategory.BUILDING_BLOCKS, ModBlocks.LIGHT_BLUE_TERRACOTTA_BRICKS)
                        .criterion(hasItem(Blocks.LIGHT_BLUE_TERRACOTTA), conditionsFromItem(Blocks.LIGHT_BLUE_TERRACOTTA))
                        .offerTo(exporter, "light_blue_terracotta_bricks_from_stonecutting_terracotta");

// ==================== BLUE ====================

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(Blocks.BLUE_TERRACOTTA), RecipeCategory.BUILDING_BLOCKS, ModBlocks.BLUE_TERRACOTTA_BRICKS)
                        .criterion(hasItem(Blocks.BLUE_TERRACOTTA), conditionsFromItem(Blocks.BLUE_TERRACOTTA))
                        .offerTo(exporter, "blue_terracotta_bricks_from_stonecutting_terracotta");

// ==================== PURPLE ====================

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(Blocks.PURPLE_TERRACOTTA), RecipeCategory.BUILDING_BLOCKS, ModBlocks.PURPLE_TERRACOTTA_BRICKS)
                        .criterion(hasItem(Blocks.PURPLE_TERRACOTTA), conditionsFromItem(Blocks.PURPLE_TERRACOTTA))
                        .offerTo(exporter, "purple_terracotta_bricks_from_stonecutting_terracotta");

// ==================== PINK ====================

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(Blocks.PINK_TERRACOTTA), RecipeCategory.BUILDING_BLOCKS, ModBlocks.PINK_TERRACOTTA_BRICKS)
                        .criterion(hasItem(Blocks.PINK_TERRACOTTA), conditionsFromItem(Blocks.PINK_TERRACOTTA))
                        .offerTo(exporter, "pink_terracotta_bricks_from_stonecutting_terracotta");

// ==================== MAGENTA ====================

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(Blocks.MAGENTA_TERRACOTTA), RecipeCategory.BUILDING_BLOCKS, ModBlocks.MAGENTA_TERRACOTTA_BRICKS)
                        .criterion(hasItem(Blocks.MAGENTA_TERRACOTTA), conditionsFromItem(Blocks.MAGENTA_TERRACOTTA))
                        .offerTo(exporter, "magenta_terracotta_bricks_from_stonecutting_terracotta");



                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.TERRACOTTA_BRICKS, 4)
                        .pattern("AA")
                        .pattern("AA")
                        .input('A', Blocks.TERRACOTTA)
                        .criterion(hasItem(Blocks.TERRACOTTA), conditionsFromItem(Blocks.TERRACOTTA))
                        .offerTo(exporter);

                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_TERRACOTTA_BRICKS)
                        .pattern("A")
                        .pattern("A")
                        .input('A', ModBlocks.TERRACOTTA_BRICK_SLAB)
                        .criterion(hasItem(ModBlocks.TERRACOTTA_BRICK_SLAB), conditionsFromItem(ModBlocks.TERRACOTTA_BRICK_SLAB))
                        .offerTo(exporter);

                createStairsRecipe(ModBlocks.TERRACOTTA_BRICK_STAIR, Ingredient.ofItems(ModBlocks.TERRACOTTA_BRICKS))
                        .criterion(hasItem(ModBlocks.TERRACOTTA_BRICKS), conditionsFromItem(ModBlocks.TERRACOTTA_BRICKS))
                        .offerTo(exporter);

                createSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.TERRACOTTA_BRICK_SLAB, Ingredient.ofItems(ModBlocks.TERRACOTTA_BRICKS))
                        .criterion(hasItem(ModBlocks.TERRACOTTA_BRICKS), conditionsFromItem(ModBlocks.TERRACOTTA_BRICKS))
                        .offerTo(exporter);

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(Blocks.TERRACOTTA), RecipeCategory.BUILDING_BLOCKS, ModBlocks.TERRACOTTA_BRICKS)
                        .criterion(hasItem(Blocks.TERRACOTTA), conditionsFromItem(Blocks.TERRACOTTA))
                        .offerTo(exporter, "terracotta_bricks_from_stonecutting_terracotta");


                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(ModBlocks.TERRACOTTA_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_TERRACOTTA_BRICKS)
                        .criterion(hasItem(ModBlocks.TERRACOTTA_BRICKS), conditionsFromItem(ModBlocks.TERRACOTTA_BRICKS))
                        .offerTo(exporter, "chiseled_terracotta_bricks_from_stonecutting_bricks");

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(Blocks.TERRACOTTA), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_TERRACOTTA_BRICKS)
                        .criterion(hasItem(Blocks.TERRACOTTA), conditionsFromItem(Blocks.TERRACOTTA))
                        .offerTo(exporter, "chiseled_terracotta_bricks_from_stonecutting_terracotta");


                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(ModBlocks.TERRACOTTA_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.TERRACOTTA_BRICK_STAIR)
                        .criterion(hasItem(ModBlocks.TERRACOTTA_BRICKS), conditionsFromItem(ModBlocks.TERRACOTTA_BRICKS))
                        .offerTo(exporter, "terracotta_brick_stair_from_stonecutting_bricks");

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(Blocks.TERRACOTTA), RecipeCategory.BUILDING_BLOCKS, ModBlocks.TERRACOTTA_BRICK_STAIR)
                        .criterion(hasItem(Blocks.TERRACOTTA), conditionsFromItem(Blocks.TERRACOTTA))
                        .offerTo(exporter, "terracotta_brick_stair_from_stonecutting_terracotta");

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(ModBlocks.TERRACOTTA_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.TERRACOTTA_BRICK_SLAB, 2)
                        .criterion(hasItem(ModBlocks.TERRACOTTA_BRICKS), conditionsFromItem(ModBlocks.TERRACOTTA_BRICKS))
                        .offerTo(exporter, "terracotta_brick_slab_from_stonecutting_bricks");

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(Blocks.TERRACOTTA), RecipeCategory.BUILDING_BLOCKS, ModBlocks.TERRACOTTA_BRICK_SLAB, 2)
                        .criterion(hasItem(Blocks.TERRACOTTA), conditionsFromItem(Blocks.TERRACOTTA))
                        .offerTo(exporter, "terracotta_brick_slab_from_stonecutting_terracotta");




                // ==================== WHITE ====================

                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.WHITE_TERRACOTTA_BRICKS, 4)
                        .pattern("AA").pattern("AA")
                        .input('A', Blocks.WHITE_TERRACOTTA)
                        .criterion(hasItem(Blocks.WHITE_TERRACOTTA), conditionsFromItem(Blocks.WHITE_TERRACOTTA))
                        .offerTo(exporter);

                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.WHITE_TERRACOTTA_BRICKS, 8)
                        .pattern("AAA").pattern("ARA").pattern("AAA")
                        .input('A', ModBlocks.TERRACOTTA_BRICKS).input('R', Items.WHITE_DYE)
                        .criterion(hasItem(ModBlocks.TERRACOTTA_BRICKS), conditionsFromItem(ModBlocks.TERRACOTTA_BRICKS))
                        .criterion(hasItem(Items.WHITE_DYE), conditionsFromItem(Items.WHITE_DYE))
                        .offerTo(exporter, "white_terracotta_bricks_from_dye");

                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_WHITE_TERRACOTTA_BRICKS)
                        .pattern("A").pattern("A")
                        .input('A', ModBlocks.WHITE_TERRACOTTA_BRICK_SLAB)
                        .criterion(hasItem(ModBlocks.WHITE_TERRACOTTA_BRICK_SLAB), conditionsFromItem(ModBlocks.WHITE_TERRACOTTA_BRICK_SLAB))
                        .offerTo(exporter);

                createStairsRecipe(ModBlocks.WHITE_TERRACOTTA_BRICK_STAIR, Ingredient.ofItems(ModBlocks.WHITE_TERRACOTTA_BRICKS))
                        .criterion(hasItem(ModBlocks.WHITE_TERRACOTTA_BRICKS), conditionsFromItem(ModBlocks.WHITE_TERRACOTTA_BRICKS))
                        .offerTo(exporter);

                createSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.WHITE_TERRACOTTA_BRICK_SLAB, Ingredient.ofItems(ModBlocks.WHITE_TERRACOTTA_BRICKS))
                        .criterion(hasItem(ModBlocks.WHITE_TERRACOTTA_BRICKS), conditionsFromItem(ModBlocks.WHITE_TERRACOTTA_BRICKS))
                        .offerTo(exporter);

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(ModBlocks.WHITE_TERRACOTTA_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_WHITE_TERRACOTTA_BRICKS)
                        .criterion(hasItem(ModBlocks.WHITE_TERRACOTTA_BRICKS), conditionsFromItem(ModBlocks.WHITE_TERRACOTTA_BRICKS))
                        .offerTo(exporter, "white_chiseled_terracotta_bricks_from_stonecutting_bricks");

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(Blocks.WHITE_TERRACOTTA), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_WHITE_TERRACOTTA_BRICKS)
                        .criterion(hasItem(Blocks.WHITE_TERRACOTTA), conditionsFromItem(Blocks.WHITE_TERRACOTTA))
                        .offerTo(exporter, "white_chiseled_terracotta_bricks_from_stonecutting_terracotta");

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(ModBlocks.WHITE_TERRACOTTA_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.WHITE_TERRACOTTA_BRICK_STAIR)
                        .criterion(hasItem(ModBlocks.WHITE_TERRACOTTA_BRICKS), conditionsFromItem(ModBlocks.WHITE_TERRACOTTA_BRICKS))
                        .offerTo(exporter, "white_terracotta_brick_stair_from_stonecutting_bricks");

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(Blocks.WHITE_TERRACOTTA), RecipeCategory.BUILDING_BLOCKS, ModBlocks.WHITE_TERRACOTTA_BRICK_STAIR)
                        .criterion(hasItem(Blocks.WHITE_TERRACOTTA), conditionsFromItem(Blocks.WHITE_TERRACOTTA))
                        .offerTo(exporter, "white_terracotta_brick_stair_from_stonecutting_terracotta");

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(ModBlocks.WHITE_TERRACOTTA_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.WHITE_TERRACOTTA_BRICK_SLAB, 2)
                        .criterion(hasItem(ModBlocks.WHITE_TERRACOTTA_BRICKS), conditionsFromItem(ModBlocks.WHITE_TERRACOTTA_BRICKS))
                        .offerTo(exporter, "white_terracotta_brick_slab_from_stonecutting_bricks");

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(Blocks.WHITE_TERRACOTTA), RecipeCategory.BUILDING_BLOCKS, ModBlocks.WHITE_TERRACOTTA_BRICK_SLAB, 2)
                        .criterion(hasItem(Blocks.WHITE_TERRACOTTA), conditionsFromItem(Blocks.WHITE_TERRACOTTA))
                        .offerTo(exporter, "white_terracotta_brick_slab_from_stonecutting_terracotta");


                // ==================== LIGHT GRAY ====================

                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.LIGHT_GRAY_TERRACOTTA_BRICKS, 4)
                        .pattern("AA").pattern("AA")
                        .input('A', Blocks.LIGHT_GRAY_TERRACOTTA)
                        .criterion(hasItem(Blocks.LIGHT_GRAY_TERRACOTTA), conditionsFromItem(Blocks.LIGHT_GRAY_TERRACOTTA))
                        .offerTo(exporter);

                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.LIGHT_GRAY_TERRACOTTA_BRICKS, 8)
                        .pattern("AAA").pattern("ARA").pattern("AAA")
                        .input('A', ModBlocks.TERRACOTTA_BRICKS).input('R', Items.LIGHT_GRAY_DYE)
                        .criterion(hasItem(ModBlocks.TERRACOTTA_BRICKS), conditionsFromItem(ModBlocks.TERRACOTTA_BRICKS))
                        .criterion(hasItem(Items.LIGHT_GRAY_DYE), conditionsFromItem(Items.LIGHT_GRAY_DYE))
                        .offerTo(exporter, "light_gray_terracotta_bricks_from_dye");

                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_LIGHT_GRAY_TERRACOTTA_BRICKS)
                        .pattern("A").pattern("A")
                        .input('A', ModBlocks.LIGHT_GRAY_TERRACOTTA_BRICK_SLAB)
                        .criterion(hasItem(ModBlocks.LIGHT_GRAY_TERRACOTTA_BRICK_SLAB), conditionsFromItem(ModBlocks.LIGHT_GRAY_TERRACOTTA_BRICK_SLAB))
                        .offerTo(exporter);

                createStairsRecipe(ModBlocks.LIGHT_GRAY_TERRACOTTA_BRICK_STAIR, Ingredient.ofItems(ModBlocks.LIGHT_GRAY_TERRACOTTA_BRICKS))
                        .criterion(hasItem(ModBlocks.LIGHT_GRAY_TERRACOTTA_BRICKS), conditionsFromItem(ModBlocks.LIGHT_GRAY_TERRACOTTA_BRICKS))
                        .offerTo(exporter);

                createSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.LIGHT_GRAY_TERRACOTTA_BRICK_SLAB, Ingredient.ofItems(ModBlocks.LIGHT_GRAY_TERRACOTTA_BRICKS))
                        .criterion(hasItem(ModBlocks.LIGHT_GRAY_TERRACOTTA_BRICKS), conditionsFromItem(ModBlocks.LIGHT_GRAY_TERRACOTTA_BRICKS))
                        .offerTo(exporter);

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(ModBlocks.LIGHT_GRAY_TERRACOTTA_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_LIGHT_GRAY_TERRACOTTA_BRICKS)
                        .criterion(hasItem(ModBlocks.LIGHT_GRAY_TERRACOTTA_BRICKS), conditionsFromItem(ModBlocks.LIGHT_GRAY_TERRACOTTA_BRICKS))
                        .offerTo(exporter, "light_gray_chiseled_terracotta_bricks_from_stonecutting_bricks");

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(Blocks.LIGHT_GRAY_TERRACOTTA), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_LIGHT_GRAY_TERRACOTTA_BRICKS)
                        .criterion(hasItem(Blocks.LIGHT_GRAY_TERRACOTTA), conditionsFromItem(Blocks.LIGHT_GRAY_TERRACOTTA))
                        .offerTo(exporter, "light_gray_chiseled_terracotta_bricks_from_stonecutting_terracotta");

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(ModBlocks.LIGHT_GRAY_TERRACOTTA_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.LIGHT_GRAY_TERRACOTTA_BRICK_STAIR)
                        .criterion(hasItem(ModBlocks.LIGHT_GRAY_TERRACOTTA_BRICKS), conditionsFromItem(ModBlocks.LIGHT_GRAY_TERRACOTTA_BRICKS))
                        .offerTo(exporter, "light_gray_terracotta_brick_stair_from_stonecutting_bricks");

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(Blocks.LIGHT_GRAY_TERRACOTTA), RecipeCategory.BUILDING_BLOCKS, ModBlocks.LIGHT_GRAY_TERRACOTTA_BRICK_STAIR)
                        .criterion(hasItem(Blocks.LIGHT_GRAY_TERRACOTTA), conditionsFromItem(Blocks.LIGHT_GRAY_TERRACOTTA))
                        .offerTo(exporter, "light_gray_terracotta_brick_stair_from_stonecutting_terracotta");

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(ModBlocks.LIGHT_GRAY_TERRACOTTA_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.LIGHT_GRAY_TERRACOTTA_BRICK_SLAB, 2)
                        .criterion(hasItem(ModBlocks.LIGHT_GRAY_TERRACOTTA_BRICKS), conditionsFromItem(ModBlocks.LIGHT_GRAY_TERRACOTTA_BRICKS))
                        .offerTo(exporter, "light_gray_terracotta_brick_slab_from_stonecutting_bricks");

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(Blocks.LIGHT_GRAY_TERRACOTTA), RecipeCategory.BUILDING_BLOCKS, ModBlocks.LIGHT_GRAY_TERRACOTTA_BRICK_SLAB, 2)
                        .criterion(hasItem(Blocks.LIGHT_GRAY_TERRACOTTA), conditionsFromItem(Blocks.LIGHT_GRAY_TERRACOTTA))
                        .offerTo(exporter, "light_gray_terracotta_brick_slab_from_stonecutting_terracotta");


                // ==================== GRAY ====================

                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GRAY_TERRACOTTA_BRICKS, 4)
                        .pattern("AA").pattern("AA")
                        .input('A', Blocks.GRAY_TERRACOTTA)
                        .criterion(hasItem(Blocks.GRAY_TERRACOTTA), conditionsFromItem(Blocks.GRAY_TERRACOTTA))
                        .offerTo(exporter);

                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GRAY_TERRACOTTA_BRICKS, 8)
                        .pattern("AAA").pattern("ARA").pattern("AAA")
                        .input('A', ModBlocks.TERRACOTTA_BRICKS).input('R', Items.GRAY_DYE)
                        .criterion(hasItem(ModBlocks.TERRACOTTA_BRICKS), conditionsFromItem(ModBlocks.TERRACOTTA_BRICKS))
                        .criterion(hasItem(Items.GRAY_DYE), conditionsFromItem(Items.GRAY_DYE))
                        .offerTo(exporter, "gray_terracotta_bricks_from_dye");

                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_GRAY_TERRACOTTA_BRICKS)
                        .pattern("A").pattern("A")
                        .input('A', ModBlocks.GRAY_TERRACOTTA_BRICK_SLAB)
                        .criterion(hasItem(ModBlocks.GRAY_TERRACOTTA_BRICK_SLAB), conditionsFromItem(ModBlocks.GRAY_TERRACOTTA_BRICK_SLAB))
                        .offerTo(exporter);

                createStairsRecipe(ModBlocks.GRAY_TERRACOTTA_BRICK_STAIR, Ingredient.ofItems(ModBlocks.GRAY_TERRACOTTA_BRICKS))
                        .criterion(hasItem(ModBlocks.GRAY_TERRACOTTA_BRICKS), conditionsFromItem(ModBlocks.GRAY_TERRACOTTA_BRICKS))
                        .offerTo(exporter);

                createSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GRAY_TERRACOTTA_BRICK_SLAB, Ingredient.ofItems(ModBlocks.GRAY_TERRACOTTA_BRICKS))
                        .criterion(hasItem(ModBlocks.GRAY_TERRACOTTA_BRICKS), conditionsFromItem(ModBlocks.GRAY_TERRACOTTA_BRICKS))
                        .offerTo(exporter);

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(ModBlocks.GRAY_TERRACOTTA_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_GRAY_TERRACOTTA_BRICKS)
                        .criterion(hasItem(ModBlocks.GRAY_TERRACOTTA_BRICKS), conditionsFromItem(ModBlocks.GRAY_TERRACOTTA_BRICKS))
                        .offerTo(exporter, "gray_chiseled_terracotta_bricks_from_stonecutting_bricks");

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(Blocks.GRAY_TERRACOTTA), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_GRAY_TERRACOTTA_BRICKS)
                        .criterion(hasItem(Blocks.GRAY_TERRACOTTA), conditionsFromItem(Blocks.GRAY_TERRACOTTA))
                        .offerTo(exporter, "gray_chiseled_terracotta_bricks_from_stonecutting_terracotta");

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(ModBlocks.GRAY_TERRACOTTA_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.GRAY_TERRACOTTA_BRICK_STAIR)
                        .criterion(hasItem(ModBlocks.GRAY_TERRACOTTA_BRICKS), conditionsFromItem(ModBlocks.GRAY_TERRACOTTA_BRICKS))
                        .offerTo(exporter, "gray_terracotta_brick_stair_from_stonecutting_bricks");

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(Blocks.GRAY_TERRACOTTA), RecipeCategory.BUILDING_BLOCKS, ModBlocks.GRAY_TERRACOTTA_BRICK_STAIR)
                        .criterion(hasItem(Blocks.GRAY_TERRACOTTA), conditionsFromItem(Blocks.GRAY_TERRACOTTA))
                        .offerTo(exporter, "gray_terracotta_brick_stair_from_stonecutting_terracotta");

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(ModBlocks.GRAY_TERRACOTTA_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.GRAY_TERRACOTTA_BRICK_SLAB, 2)
                        .criterion(hasItem(ModBlocks.GRAY_TERRACOTTA_BRICKS), conditionsFromItem(ModBlocks.GRAY_TERRACOTTA_BRICKS))
                        .offerTo(exporter, "gray_terracotta_brick_slab_from_stonecutting_bricks");

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(Blocks.GRAY_TERRACOTTA), RecipeCategory.BUILDING_BLOCKS, ModBlocks.GRAY_TERRACOTTA_BRICK_SLAB, 2)
                        .criterion(hasItem(Blocks.GRAY_TERRACOTTA), conditionsFromItem(Blocks.GRAY_TERRACOTTA))
                        .offerTo(exporter, "gray_terracotta_brick_slab_from_stonecutting_terracotta");


                // ==================== BLACK ====================

                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.BLACK_TERRACOTTA_BRICKS, 4)
                        .pattern("AA").pattern("AA")
                        .input('A', Blocks.BLACK_TERRACOTTA)
                        .criterion(hasItem(Blocks.BLACK_TERRACOTTA), conditionsFromItem(Blocks.BLACK_TERRACOTTA))
                        .offerTo(exporter);

                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.BLACK_TERRACOTTA_BRICKS, 8)
                        .pattern("AAA").pattern("ARA").pattern("AAA")
                        .input('A', ModBlocks.TERRACOTTA_BRICKS).input('R', Items.BLACK_DYE)
                        .criterion(hasItem(ModBlocks.TERRACOTTA_BRICKS), conditionsFromItem(ModBlocks.TERRACOTTA_BRICKS))
                        .criterion(hasItem(Items.BLACK_DYE), conditionsFromItem(Items.BLACK_DYE))
                        .offerTo(exporter, "black_terracotta_bricks_from_dye");

                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_BLACK_TERRACOTTA_BRICKS)
                        .pattern("A").pattern("A")
                        .input('A', ModBlocks.BLACK_TERRACOTTA_BRICK_SLAB)
                        .criterion(hasItem(ModBlocks.BLACK_TERRACOTTA_BRICK_SLAB), conditionsFromItem(ModBlocks.BLACK_TERRACOTTA_BRICK_SLAB))
                        .offerTo(exporter);

                createStairsRecipe(ModBlocks.BLACK_TERRACOTTA_BRICK_STAIR, Ingredient.ofItems(ModBlocks.BLACK_TERRACOTTA_BRICKS))
                        .criterion(hasItem(ModBlocks.BLACK_TERRACOTTA_BRICKS), conditionsFromItem(ModBlocks.BLACK_TERRACOTTA_BRICKS))
                        .offerTo(exporter);

                createSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.BLACK_TERRACOTTA_BRICK_SLAB, Ingredient.ofItems(ModBlocks.BLACK_TERRACOTTA_BRICKS))
                        .criterion(hasItem(ModBlocks.BLACK_TERRACOTTA_BRICKS), conditionsFromItem(ModBlocks.BLACK_TERRACOTTA_BRICKS))
                        .offerTo(exporter);

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(ModBlocks.BLACK_TERRACOTTA_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_BLACK_TERRACOTTA_BRICKS)
                        .criterion(hasItem(ModBlocks.BLACK_TERRACOTTA_BRICKS), conditionsFromItem(ModBlocks.BLACK_TERRACOTTA_BRICKS))
                        .offerTo(exporter, "black_chiseled_terracotta_bricks_from_stonecutting_bricks");

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(Blocks.BLACK_TERRACOTTA), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_BLACK_TERRACOTTA_BRICKS)
                        .criterion(hasItem(Blocks.BLACK_TERRACOTTA), conditionsFromItem(Blocks.BLACK_TERRACOTTA))
                        .offerTo(exporter, "black_chiseled_terracotta_bricks_from_stonecutting_terracotta");

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(ModBlocks.BLACK_TERRACOTTA_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.BLACK_TERRACOTTA_BRICK_STAIR)
                        .criterion(hasItem(ModBlocks.BLACK_TERRACOTTA_BRICKS), conditionsFromItem(ModBlocks.BLACK_TERRACOTTA_BRICKS))
                        .offerTo(exporter, "black_terracotta_brick_stair_from_stonecutting_bricks");

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(Blocks.BLACK_TERRACOTTA), RecipeCategory.BUILDING_BLOCKS, ModBlocks.BLACK_TERRACOTTA_BRICK_STAIR)
                        .criterion(hasItem(Blocks.BLACK_TERRACOTTA), conditionsFromItem(Blocks.BLACK_TERRACOTTA))
                        .offerTo(exporter, "black_terracotta_brick_stair_from_stonecutting_terracotta");

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(ModBlocks.BLACK_TERRACOTTA_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.BLACK_TERRACOTTA_BRICK_SLAB, 2)
                        .criterion(hasItem(ModBlocks.BLACK_TERRACOTTA_BRICKS), conditionsFromItem(ModBlocks.BLACK_TERRACOTTA_BRICKS))
                        .offerTo(exporter, "black_terracotta_brick_slab_from_stonecutting_bricks");

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(Blocks.BLACK_TERRACOTTA), RecipeCategory.BUILDING_BLOCKS, ModBlocks.BLACK_TERRACOTTA_BRICK_SLAB, 2)
                        .criterion(hasItem(Blocks.BLACK_TERRACOTTA), conditionsFromItem(Blocks.BLACK_TERRACOTTA))
                        .offerTo(exporter, "black_terracotta_brick_slab_from_stonecutting_terracotta");


                // ==================== BROWN ====================

                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.BROWN_TERRACOTTA_BRICKS, 4)
                        .pattern("AA").pattern("AA")
                        .input('A', Blocks.BROWN_TERRACOTTA)
                        .criterion(hasItem(Blocks.BROWN_TERRACOTTA), conditionsFromItem(Blocks.BROWN_TERRACOTTA))
                        .offerTo(exporter);

                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.BROWN_TERRACOTTA_BRICKS, 8)
                        .pattern("AAA").pattern("ARA").pattern("AAA")
                        .input('A', ModBlocks.TERRACOTTA_BRICKS).input('R', Items.BROWN_DYE)
                        .criterion(hasItem(ModBlocks.TERRACOTTA_BRICKS), conditionsFromItem(ModBlocks.TERRACOTTA_BRICKS))
                        .criterion(hasItem(Items.BROWN_DYE), conditionsFromItem(Items.BROWN_DYE))
                        .offerTo(exporter, "brown_terracotta_bricks_from_dye");

                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_BROWN_TERRACOTTA_BRICKS)
                        .pattern("A").pattern("A")
                        .input('A', ModBlocks.BROWN_TERRACOTTA_BRICK_SLAB)
                        .criterion(hasItem(ModBlocks.BROWN_TERRACOTTA_BRICK_SLAB), conditionsFromItem(ModBlocks.BROWN_TERRACOTTA_BRICK_SLAB))
                        .offerTo(exporter);

                createStairsRecipe(ModBlocks.BROWN_TERRACOTTA_BRICK_STAIR, Ingredient.ofItems(ModBlocks.BROWN_TERRACOTTA_BRICKS))
                        .criterion(hasItem(ModBlocks.BROWN_TERRACOTTA_BRICKS), conditionsFromItem(ModBlocks.BROWN_TERRACOTTA_BRICKS))
                        .offerTo(exporter);

                createSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.BROWN_TERRACOTTA_BRICK_SLAB, Ingredient.ofItems(ModBlocks.BROWN_TERRACOTTA_BRICKS))
                        .criterion(hasItem(ModBlocks.BROWN_TERRACOTTA_BRICKS), conditionsFromItem(ModBlocks.BROWN_TERRACOTTA_BRICKS))
                        .offerTo(exporter);

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(ModBlocks.BROWN_TERRACOTTA_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_BROWN_TERRACOTTA_BRICKS)
                        .criterion(hasItem(ModBlocks.BROWN_TERRACOTTA_BRICKS), conditionsFromItem(ModBlocks.BROWN_TERRACOTTA_BRICKS))
                        .offerTo(exporter, "brown_chiseled_terracotta_bricks_from_stonecutting_bricks");

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(Blocks.BROWN_TERRACOTTA), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_BROWN_TERRACOTTA_BRICKS)
                        .criterion(hasItem(Blocks.BROWN_TERRACOTTA), conditionsFromItem(Blocks.BROWN_TERRACOTTA))
                        .offerTo(exporter, "brown_chiseled_terracotta_bricks_from_stonecutting_terracotta");

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(ModBlocks.BROWN_TERRACOTTA_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.BROWN_TERRACOTTA_BRICK_STAIR)
                        .criterion(hasItem(ModBlocks.BROWN_TERRACOTTA_BRICKS), conditionsFromItem(ModBlocks.BROWN_TERRACOTTA_BRICKS))
                        .offerTo(exporter, "brown_terracotta_brick_stair_from_stonecutting_bricks");

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(Blocks.BROWN_TERRACOTTA), RecipeCategory.BUILDING_BLOCKS, ModBlocks.BROWN_TERRACOTTA_BRICK_STAIR)
                        .criterion(hasItem(Blocks.BROWN_TERRACOTTA), conditionsFromItem(Blocks.BROWN_TERRACOTTA))
                        .offerTo(exporter, "brown_terracotta_brick_stair_from_stonecutting_terracotta");

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(ModBlocks.BROWN_TERRACOTTA_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.BROWN_TERRACOTTA_BRICK_SLAB, 2)
                        .criterion(hasItem(ModBlocks.BROWN_TERRACOTTA_BRICKS), conditionsFromItem(ModBlocks.BROWN_TERRACOTTA_BRICKS))
                        .offerTo(exporter, "brown_terracotta_brick_slab_from_stonecutting_bricks");

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(Blocks.BROWN_TERRACOTTA), RecipeCategory.BUILDING_BLOCKS, ModBlocks.BROWN_TERRACOTTA_BRICK_SLAB, 2)
                        .criterion(hasItem(Blocks.BROWN_TERRACOTTA), conditionsFromItem(Blocks.BROWN_TERRACOTTA))
                        .offerTo(exporter, "brown_terracotta_brick_slab_from_stonecutting_terracotta");


                // ==================== RED ====================

                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.RED_TERRACOTTA_BRICKS, 4)
                        .pattern("AA").pattern("AA")
                        .input('A', Blocks.RED_TERRACOTTA)
                        .criterion(hasItem(Blocks.RED_TERRACOTTA), conditionsFromItem(Blocks.RED_TERRACOTTA))
                        .offerTo(exporter);

                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.RED_TERRACOTTA_BRICKS, 8)
                        .pattern("AAA").pattern("ARA").pattern("AAA")
                        .input('A', ModBlocks.TERRACOTTA_BRICKS).input('R', Items.RED_DYE)
                        .criterion(hasItem(ModBlocks.TERRACOTTA_BRICKS), conditionsFromItem(ModBlocks.TERRACOTTA_BRICKS))
                        .criterion(hasItem(Items.RED_DYE), conditionsFromItem(Items.RED_DYE))
                        .offerTo(exporter, "red_terracotta_bricks_from_dye");

                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_RED_TERRACOTTA_BRICKS)
                        .pattern("A").pattern("A")
                        .input('A', ModBlocks.RED_TERRACOTTA_BRICK_SLAB)
                        .criterion(hasItem(ModBlocks.RED_TERRACOTTA_BRICK_SLAB), conditionsFromItem(ModBlocks.RED_TERRACOTTA_BRICK_SLAB))
                        .offerTo(exporter);

                createStairsRecipe(ModBlocks.RED_TERRACOTTA_BRICK_STAIR, Ingredient.ofItems(ModBlocks.RED_TERRACOTTA_BRICKS))
                        .criterion(hasItem(ModBlocks.RED_TERRACOTTA_BRICKS), conditionsFromItem(ModBlocks.RED_TERRACOTTA_BRICKS))
                        .offerTo(exporter);

                createSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.RED_TERRACOTTA_BRICK_SLAB, Ingredient.ofItems(ModBlocks.RED_TERRACOTTA_BRICKS))
                        .criterion(hasItem(ModBlocks.RED_TERRACOTTA_BRICKS), conditionsFromItem(ModBlocks.RED_TERRACOTTA_BRICKS))
                        .offerTo(exporter);

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(ModBlocks.RED_TERRACOTTA_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_RED_TERRACOTTA_BRICKS)
                        .criterion(hasItem(ModBlocks.RED_TERRACOTTA_BRICKS), conditionsFromItem(ModBlocks.RED_TERRACOTTA_BRICKS))
                        .offerTo(exporter, "red_chiseled_terracotta_bricks_from_stonecutting_bricks");

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(Blocks.RED_TERRACOTTA), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_RED_TERRACOTTA_BRICKS)
                        .criterion(hasItem(Blocks.RED_TERRACOTTA), conditionsFromItem(Blocks.RED_TERRACOTTA))
                        .offerTo(exporter, "red_chiseled_terracotta_bricks_from_stonecutting_terracotta");

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(ModBlocks.RED_TERRACOTTA_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.RED_TERRACOTTA_BRICK_STAIR)
                        .criterion(hasItem(ModBlocks.RED_TERRACOTTA_BRICKS), conditionsFromItem(ModBlocks.RED_TERRACOTTA_BRICKS))
                        .offerTo(exporter, "red_terracotta_brick_stair_from_stonecutting_bricks");

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(Blocks.RED_TERRACOTTA), RecipeCategory.BUILDING_BLOCKS, ModBlocks.RED_TERRACOTTA_BRICK_STAIR)
                        .criterion(hasItem(Blocks.RED_TERRACOTTA), conditionsFromItem(Blocks.RED_TERRACOTTA))
                        .offerTo(exporter, "red_terracotta_brick_stair_from_stonecutting_terracotta");

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(ModBlocks.RED_TERRACOTTA_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.RED_TERRACOTTA_BRICK_SLAB, 2)
                        .criterion(hasItem(ModBlocks.RED_TERRACOTTA_BRICKS), conditionsFromItem(ModBlocks.RED_TERRACOTTA_BRICKS))
                        .offerTo(exporter, "red_terracotta_brick_slab_from_stonecutting_bricks");

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(Blocks.RED_TERRACOTTA), RecipeCategory.BUILDING_BLOCKS, ModBlocks.RED_TERRACOTTA_BRICK_SLAB, 2)
                        .criterion(hasItem(Blocks.RED_TERRACOTTA), conditionsFromItem(Blocks.RED_TERRACOTTA))
                        .offerTo(exporter, "red_terracotta_brick_slab_from_stonecutting_terracotta");


                // ==================== ORANGE ====================

                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.ORANGE_TERRACOTTA_BRICKS, 4)
                        .pattern("AA").pattern("AA")
                        .input('A', Blocks.ORANGE_TERRACOTTA)
                        .criterion(hasItem(Blocks.ORANGE_TERRACOTTA), conditionsFromItem(Blocks.ORANGE_TERRACOTTA))
                        .offerTo(exporter);

                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.ORANGE_TERRACOTTA_BRICKS, 8)
                        .pattern("AAA").pattern("ARA").pattern("AAA")
                        .input('A', ModBlocks.TERRACOTTA_BRICKS).input('R', Items.ORANGE_DYE)
                        .criterion(hasItem(ModBlocks.TERRACOTTA_BRICKS), conditionsFromItem(ModBlocks.TERRACOTTA_BRICKS))
                        .criterion(hasItem(Items.ORANGE_DYE), conditionsFromItem(Items.ORANGE_DYE))
                        .offerTo(exporter, "orange_terracotta_bricks_from_dye");

                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_ORANGE_TERRACOTTA_BRICKS)
                        .pattern("A").pattern("A")
                        .input('A', ModBlocks.ORANGE_TERRACOTTA_BRICK_SLAB)
                        .criterion(hasItem(ModBlocks.ORANGE_TERRACOTTA_BRICK_SLAB), conditionsFromItem(ModBlocks.ORANGE_TERRACOTTA_BRICK_SLAB))
                        .offerTo(exporter);

                createStairsRecipe(ModBlocks.ORANGE_TERRACOTTA_BRICK_STAIR, Ingredient.ofItems(ModBlocks.ORANGE_TERRACOTTA_BRICKS))
                        .criterion(hasItem(ModBlocks.ORANGE_TERRACOTTA_BRICKS), conditionsFromItem(ModBlocks.ORANGE_TERRACOTTA_BRICKS))
                        .offerTo(exporter);

                createSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.ORANGE_TERRACOTTA_BRICK_SLAB, Ingredient.ofItems(ModBlocks.ORANGE_TERRACOTTA_BRICKS))
                        .criterion(hasItem(ModBlocks.ORANGE_TERRACOTTA_BRICKS), conditionsFromItem(ModBlocks.ORANGE_TERRACOTTA_BRICKS))
                        .offerTo(exporter);

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(ModBlocks.ORANGE_TERRACOTTA_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_ORANGE_TERRACOTTA_BRICKS)
                        .criterion(hasItem(ModBlocks.ORANGE_TERRACOTTA_BRICKS), conditionsFromItem(ModBlocks.ORANGE_TERRACOTTA_BRICKS))
                        .offerTo(exporter, "orange_chiseled_terracotta_bricks_from_stonecutting_bricks");

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(Blocks.ORANGE_TERRACOTTA), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_ORANGE_TERRACOTTA_BRICKS)
                        .criterion(hasItem(Blocks.ORANGE_TERRACOTTA), conditionsFromItem(Blocks.ORANGE_TERRACOTTA))
                        .offerTo(exporter, "orange_chiseled_terracotta_bricks_from_stonecutting_terracotta");

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(ModBlocks.ORANGE_TERRACOTTA_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.ORANGE_TERRACOTTA_BRICK_STAIR)
                        .criterion(hasItem(ModBlocks.ORANGE_TERRACOTTA_BRICKS), conditionsFromItem(ModBlocks.ORANGE_TERRACOTTA_BRICKS))
                        .offerTo(exporter, "orange_terracotta_brick_stair_from_stonecutting_bricks");

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(Blocks.ORANGE_TERRACOTTA), RecipeCategory.BUILDING_BLOCKS, ModBlocks.ORANGE_TERRACOTTA_BRICK_STAIR)
                        .criterion(hasItem(Blocks.ORANGE_TERRACOTTA), conditionsFromItem(Blocks.ORANGE_TERRACOTTA))
                        .offerTo(exporter, "orange_terracotta_brick_stair_from_stonecutting_terracotta");

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(ModBlocks.ORANGE_TERRACOTTA_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.ORANGE_TERRACOTTA_BRICK_SLAB, 2)
                        .criterion(hasItem(ModBlocks.ORANGE_TERRACOTTA_BRICKS), conditionsFromItem(ModBlocks.ORANGE_TERRACOTTA_BRICKS))
                        .offerTo(exporter, "orange_terracotta_brick_slab_from_stonecutting_bricks");

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(Blocks.ORANGE_TERRACOTTA), RecipeCategory.BUILDING_BLOCKS, ModBlocks.ORANGE_TERRACOTTA_BRICK_SLAB, 2)
                        .criterion(hasItem(Blocks.ORANGE_TERRACOTTA), conditionsFromItem(Blocks.ORANGE_TERRACOTTA))
                        .offerTo(exporter, "orange_terracotta_brick_slab_from_stonecutting_terracotta");


                // ==================== YELLOW ====================

                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.YELLOW_TERRACOTTA_BRICKS, 4)
                        .pattern("AA").pattern("AA")
                        .input('A', Blocks.YELLOW_TERRACOTTA)
                        .criterion(hasItem(Blocks.YELLOW_TERRACOTTA), conditionsFromItem(Blocks.YELLOW_TERRACOTTA))
                        .offerTo(exporter);

                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.YELLOW_TERRACOTTA_BRICKS, 8)
                        .pattern("AAA").pattern("ARA").pattern("AAA")
                        .input('A', ModBlocks.TERRACOTTA_BRICKS).input('R', Items.YELLOW_DYE)
                        .criterion(hasItem(ModBlocks.TERRACOTTA_BRICKS), conditionsFromItem(ModBlocks.TERRACOTTA_BRICKS))
                        .criterion(hasItem(Items.YELLOW_DYE), conditionsFromItem(Items.YELLOW_DYE))
                        .offerTo(exporter, "yellow_terracotta_bricks_from_dye");

                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_YELLOW_TERRACOTTA_BRICKS)
                        .pattern("A").pattern("A")
                        .input('A', ModBlocks.YELLOW_TERRACOTTA_BRICK_SLAB)
                        .criterion(hasItem(ModBlocks.YELLOW_TERRACOTTA_BRICK_SLAB), conditionsFromItem(ModBlocks.YELLOW_TERRACOTTA_BRICK_SLAB))
                        .offerTo(exporter);

                createStairsRecipe(ModBlocks.YELLOW_TERRACOTTA_BRICK_STAIR, Ingredient.ofItems(ModBlocks.YELLOW_TERRACOTTA_BRICKS))
                        .criterion(hasItem(ModBlocks.YELLOW_TERRACOTTA_BRICKS), conditionsFromItem(ModBlocks.YELLOW_TERRACOTTA_BRICKS))
                        .offerTo(exporter);

                createSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.YELLOW_TERRACOTTA_BRICK_SLAB, Ingredient.ofItems(ModBlocks.YELLOW_TERRACOTTA_BRICKS))
                        .criterion(hasItem(ModBlocks.YELLOW_TERRACOTTA_BRICKS), conditionsFromItem(ModBlocks.YELLOW_TERRACOTTA_BRICKS))
                        .offerTo(exporter);

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(ModBlocks.YELLOW_TERRACOTTA_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_YELLOW_TERRACOTTA_BRICKS)
                        .criterion(hasItem(ModBlocks.YELLOW_TERRACOTTA_BRICKS), conditionsFromItem(ModBlocks.YELLOW_TERRACOTTA_BRICKS))
                        .offerTo(exporter, "yellow_chiseled_terracotta_bricks_from_stonecutting_bricks");

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(Blocks.YELLOW_TERRACOTTA), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_YELLOW_TERRACOTTA_BRICKS)
                        .criterion(hasItem(Blocks.YELLOW_TERRACOTTA), conditionsFromItem(Blocks.YELLOW_TERRACOTTA))
                        .offerTo(exporter, "yellow_chiseled_terracotta_bricks_from_stonecutting_terracotta");

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(ModBlocks.YELLOW_TERRACOTTA_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.YELLOW_TERRACOTTA_BRICK_STAIR)
                        .criterion(hasItem(ModBlocks.YELLOW_TERRACOTTA_BRICKS), conditionsFromItem(ModBlocks.YELLOW_TERRACOTTA_BRICKS))
                        .offerTo(exporter, "yellow_terracotta_brick_stair_from_stonecutting_bricks");

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(Blocks.YELLOW_TERRACOTTA), RecipeCategory.BUILDING_BLOCKS, ModBlocks.YELLOW_TERRACOTTA_BRICK_STAIR)
                        .criterion(hasItem(Blocks.YELLOW_TERRACOTTA), conditionsFromItem(Blocks.YELLOW_TERRACOTTA))
                        .offerTo(exporter, "yellow_terracotta_brick_stair_from_stonecutting_terracotta");

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(ModBlocks.YELLOW_TERRACOTTA_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.YELLOW_TERRACOTTA_BRICK_SLAB, 2)
                        .criterion(hasItem(ModBlocks.YELLOW_TERRACOTTA_BRICKS), conditionsFromItem(ModBlocks.YELLOW_TERRACOTTA_BRICKS))
                        .offerTo(exporter, "yellow_terracotta_brick_slab_from_stonecutting_bricks");

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(Blocks.YELLOW_TERRACOTTA), RecipeCategory.BUILDING_BLOCKS, ModBlocks.YELLOW_TERRACOTTA_BRICK_SLAB, 2)
                        .criterion(hasItem(Blocks.YELLOW_TERRACOTTA), conditionsFromItem(Blocks.YELLOW_TERRACOTTA))
                        .offerTo(exporter, "yellow_terracotta_brick_slab_from_stonecutting_terracotta");


                // ==================== LIME ====================

                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.LIME_TERRACOTTA_BRICKS, 4)
                        .pattern("AA").pattern("AA")
                        .input('A', Blocks.LIME_TERRACOTTA)
                        .criterion(hasItem(Blocks.LIME_TERRACOTTA), conditionsFromItem(Blocks.LIME_TERRACOTTA))
                        .offerTo(exporter);

                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.LIME_TERRACOTTA_BRICKS, 8)
                        .pattern("AAA").pattern("ARA").pattern("AAA")
                        .input('A', ModBlocks.TERRACOTTA_BRICKS).input('R', Items.LIME_DYE)
                        .criterion(hasItem(ModBlocks.TERRACOTTA_BRICKS), conditionsFromItem(ModBlocks.TERRACOTTA_BRICKS))
                        .criterion(hasItem(Items.LIME_DYE), conditionsFromItem(Items.LIME_DYE))
                        .offerTo(exporter, "lime_terracotta_bricks_from_dye");

                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_LIME_TERRACOTTA_BRICKS)
                        .pattern("A").pattern("A")
                        .input('A', ModBlocks.LIME_TERRACOTTA_BRICK_SLAB)
                        .criterion(hasItem(ModBlocks.LIME_TERRACOTTA_BRICK_SLAB), conditionsFromItem(ModBlocks.LIME_TERRACOTTA_BRICK_SLAB))
                        .offerTo(exporter);

                createStairsRecipe(ModBlocks.LIME_TERRACOTTA_BRICK_STAIR, Ingredient.ofItems(ModBlocks.LIME_TERRACOTTA_BRICKS))
                        .criterion(hasItem(ModBlocks.LIME_TERRACOTTA_BRICKS), conditionsFromItem(ModBlocks.LIME_TERRACOTTA_BRICKS))
                        .offerTo(exporter);

                createSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.LIME_TERRACOTTA_BRICK_SLAB, Ingredient.ofItems(ModBlocks.LIME_TERRACOTTA_BRICKS))
                        .criterion(hasItem(ModBlocks.LIME_TERRACOTTA_BRICKS), conditionsFromItem(ModBlocks.LIME_TERRACOTTA_BRICKS))
                        .offerTo(exporter);

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(ModBlocks.LIME_TERRACOTTA_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_LIME_TERRACOTTA_BRICKS)
                        .criterion(hasItem(ModBlocks.LIME_TERRACOTTA_BRICKS), conditionsFromItem(ModBlocks.LIME_TERRACOTTA_BRICKS))
                        .offerTo(exporter, "lime_chiseled_terracotta_bricks_from_stonecutting_bricks");

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(Blocks.LIME_TERRACOTTA), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_LIME_TERRACOTTA_BRICKS)
                        .criterion(hasItem(Blocks.LIME_TERRACOTTA), conditionsFromItem(Blocks.LIME_TERRACOTTA))
                        .offerTo(exporter, "lime_chiseled_terracotta_bricks_from_stonecutting_terracotta");

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(ModBlocks.LIME_TERRACOTTA_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.LIME_TERRACOTTA_BRICK_STAIR)
                        .criterion(hasItem(ModBlocks.LIME_TERRACOTTA_BRICKS), conditionsFromItem(ModBlocks.LIME_TERRACOTTA_BRICKS))
                        .offerTo(exporter, "lime_terracotta_brick_stair_from_stonecutting_bricks");

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(Blocks.LIME_TERRACOTTA), RecipeCategory.BUILDING_BLOCKS, ModBlocks.LIME_TERRACOTTA_BRICK_STAIR)
                        .criterion(hasItem(Blocks.LIME_TERRACOTTA), conditionsFromItem(Blocks.LIME_TERRACOTTA))
                        .offerTo(exporter, "lime_terracotta_brick_stair_from_stonecutting_terracotta");

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(ModBlocks.LIME_TERRACOTTA_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.LIME_TERRACOTTA_BRICK_SLAB, 2)
                        .criterion(hasItem(ModBlocks.LIME_TERRACOTTA_BRICKS), conditionsFromItem(ModBlocks.LIME_TERRACOTTA_BRICKS))
                        .offerTo(exporter, "lime_terracotta_brick_slab_from_stonecutting_bricks");

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(Blocks.LIME_TERRACOTTA), RecipeCategory.BUILDING_BLOCKS, ModBlocks.LIME_TERRACOTTA_BRICK_SLAB, 2)
                        .criterion(hasItem(Blocks.LIME_TERRACOTTA), conditionsFromItem(Blocks.LIME_TERRACOTTA))
                        .offerTo(exporter, "lime_terracotta_brick_slab_from_stonecutting_terracotta");


                // ==================== GREEN ====================

                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GREEN_TERRACOTTA_BRICKS, 4)
                        .pattern("AA").pattern("AA")
                        .input('A', Blocks.GREEN_TERRACOTTA)
                        .criterion(hasItem(Blocks.GREEN_TERRACOTTA), conditionsFromItem(Blocks.GREEN_TERRACOTTA))
                        .offerTo(exporter);

                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GREEN_TERRACOTTA_BRICKS, 8)
                        .pattern("AAA").pattern("ARA").pattern("AAA")
                        .input('A', ModBlocks.TERRACOTTA_BRICKS).input('R', Items.GREEN_DYE)
                        .criterion(hasItem(ModBlocks.TERRACOTTA_BRICKS), conditionsFromItem(ModBlocks.TERRACOTTA_BRICKS))
                        .criterion(hasItem(Items.GREEN_DYE), conditionsFromItem(Items.GREEN_DYE))
                        .offerTo(exporter, "green_terracotta_bricks_from_dye");

                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_GREEN_TERRACOTTA_BRICKS)
                        .pattern("A").pattern("A")
                        .input('A', ModBlocks.GREEN_TERRACOTTA_BRICK_SLAB)
                        .criterion(hasItem(ModBlocks.GREEN_TERRACOTTA_BRICK_SLAB), conditionsFromItem(ModBlocks.GREEN_TERRACOTTA_BRICK_SLAB))
                        .offerTo(exporter);

                createStairsRecipe(ModBlocks.GREEN_TERRACOTTA_BRICK_STAIR, Ingredient.ofItems(ModBlocks.GREEN_TERRACOTTA_BRICKS))
                        .criterion(hasItem(ModBlocks.GREEN_TERRACOTTA_BRICKS), conditionsFromItem(ModBlocks.GREEN_TERRACOTTA_BRICKS))
                        .offerTo(exporter);

                createSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GREEN_TERRACOTTA_BRICK_SLAB, Ingredient.ofItems(ModBlocks.GREEN_TERRACOTTA_BRICKS))
                        .criterion(hasItem(ModBlocks.GREEN_TERRACOTTA_BRICKS), conditionsFromItem(ModBlocks.GREEN_TERRACOTTA_BRICKS))
                        .offerTo(exporter);

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(ModBlocks.GREEN_TERRACOTTA_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_GREEN_TERRACOTTA_BRICKS)
                        .criterion(hasItem(ModBlocks.GREEN_TERRACOTTA_BRICKS), conditionsFromItem(ModBlocks.GREEN_TERRACOTTA_BRICKS))
                        .offerTo(exporter, "green_chiseled_terracotta_bricks_from_stonecutting_bricks");

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(Blocks.GREEN_TERRACOTTA), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_GREEN_TERRACOTTA_BRICKS)
                        .criterion(hasItem(Blocks.GREEN_TERRACOTTA), conditionsFromItem(Blocks.GREEN_TERRACOTTA))
                        .offerTo(exporter, "green_chiseled_terracotta_bricks_from_stonecutting_terracotta");

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(ModBlocks.GREEN_TERRACOTTA_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.GREEN_TERRACOTTA_BRICK_STAIR)
                        .criterion(hasItem(ModBlocks.GREEN_TERRACOTTA_BRICKS), conditionsFromItem(ModBlocks.GREEN_TERRACOTTA_BRICKS))
                        .offerTo(exporter, "green_terracotta_brick_stair_from_stonecutting_bricks");

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(Blocks.GREEN_TERRACOTTA), RecipeCategory.BUILDING_BLOCKS, ModBlocks.GREEN_TERRACOTTA_BRICK_STAIR)
                        .criterion(hasItem(Blocks.GREEN_TERRACOTTA), conditionsFromItem(Blocks.GREEN_TERRACOTTA))
                        .offerTo(exporter, "green_terracotta_brick_stair_from_stonecutting_terracotta");

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(ModBlocks.GREEN_TERRACOTTA_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.GREEN_TERRACOTTA_BRICK_SLAB, 2)
                        .criterion(hasItem(ModBlocks.GREEN_TERRACOTTA_BRICKS), conditionsFromItem(ModBlocks.GREEN_TERRACOTTA_BRICKS))
                        .offerTo(exporter, "green_terracotta_brick_slab_from_stonecutting_bricks");

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(Blocks.GREEN_TERRACOTTA), RecipeCategory.BUILDING_BLOCKS, ModBlocks.GREEN_TERRACOTTA_BRICK_SLAB, 2)
                        .criterion(hasItem(Blocks.GREEN_TERRACOTTA), conditionsFromItem(Blocks.GREEN_TERRACOTTA))
                        .offerTo(exporter, "green_terracotta_brick_slab_from_stonecutting_terracotta");


                // ==================== CYAN ====================

                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CYAN_TERRACOTTA_BRICKS, 4)
                        .pattern("AA").pattern("AA")
                        .input('A', Blocks.CYAN_TERRACOTTA)
                        .criterion(hasItem(Blocks.CYAN_TERRACOTTA), conditionsFromItem(Blocks.CYAN_TERRACOTTA))
                        .offerTo(exporter);

                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CYAN_TERRACOTTA_BRICKS, 8)
                        .pattern("AAA").pattern("ARA").pattern("AAA")
                        .input('A', ModBlocks.TERRACOTTA_BRICKS).input('R', Items.CYAN_DYE)
                        .criterion(hasItem(ModBlocks.TERRACOTTA_BRICKS), conditionsFromItem(ModBlocks.TERRACOTTA_BRICKS))
                        .criterion(hasItem(Items.CYAN_DYE), conditionsFromItem(Items.CYAN_DYE))
                        .offerTo(exporter, "cyan_terracotta_bricks_from_dye");

                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_CYAN_TERRACOTTA_BRICKS)
                        .pattern("A").pattern("A")
                        .input('A', ModBlocks.CYAN_TERRACOTTA_BRICK_SLAB)
                        .criterion(hasItem(ModBlocks.CYAN_TERRACOTTA_BRICK_SLAB), conditionsFromItem(ModBlocks.CYAN_TERRACOTTA_BRICK_SLAB))
                        .offerTo(exporter);

                createStairsRecipe(ModBlocks.CYAN_TERRACOTTA_BRICK_STAIR, Ingredient.ofItems(ModBlocks.CYAN_TERRACOTTA_BRICKS))
                        .criterion(hasItem(ModBlocks.CYAN_TERRACOTTA_BRICKS), conditionsFromItem(ModBlocks.CYAN_TERRACOTTA_BRICKS))
                        .offerTo(exporter);

                createSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CYAN_TERRACOTTA_BRICK_SLAB, Ingredient.ofItems(ModBlocks.CYAN_TERRACOTTA_BRICKS))
                        .criterion(hasItem(ModBlocks.CYAN_TERRACOTTA_BRICKS), conditionsFromItem(ModBlocks.CYAN_TERRACOTTA_BRICKS))
                        .offerTo(exporter);

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(ModBlocks.CYAN_TERRACOTTA_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_CYAN_TERRACOTTA_BRICKS)
                        .criterion(hasItem(ModBlocks.CYAN_TERRACOTTA_BRICKS), conditionsFromItem(ModBlocks.CYAN_TERRACOTTA_BRICKS))
                        .offerTo(exporter, "cyan_chiseled_terracotta_bricks_from_stonecutting_bricks");

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(Blocks.CYAN_TERRACOTTA), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_CYAN_TERRACOTTA_BRICKS)
                        .criterion(hasItem(Blocks.CYAN_TERRACOTTA), conditionsFromItem(Blocks.CYAN_TERRACOTTA))
                        .offerTo(exporter, "cyan_chiseled_terracotta_bricks_from_stonecutting_terracotta");

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(ModBlocks.CYAN_TERRACOTTA_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CYAN_TERRACOTTA_BRICK_STAIR)
                        .criterion(hasItem(ModBlocks.CYAN_TERRACOTTA_BRICKS), conditionsFromItem(ModBlocks.CYAN_TERRACOTTA_BRICKS))
                        .offerTo(exporter, "cyan_terracotta_brick_stair_from_stonecutting_bricks");

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(Blocks.CYAN_TERRACOTTA), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CYAN_TERRACOTTA_BRICK_STAIR)
                        .criterion(hasItem(Blocks.CYAN_TERRACOTTA), conditionsFromItem(Blocks.CYAN_TERRACOTTA))
                        .offerTo(exporter, "cyan_terracotta_brick_stair_from_stonecutting_terracotta");

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(ModBlocks.CYAN_TERRACOTTA_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CYAN_TERRACOTTA_BRICK_SLAB, 2)
                        .criterion(hasItem(ModBlocks.CYAN_TERRACOTTA_BRICKS), conditionsFromItem(ModBlocks.CYAN_TERRACOTTA_BRICKS))
                        .offerTo(exporter, "cyan_terracotta_brick_slab_from_stonecutting_bricks");

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(Blocks.CYAN_TERRACOTTA), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CYAN_TERRACOTTA_BRICK_SLAB, 2)
                        .criterion(hasItem(Blocks.CYAN_TERRACOTTA), conditionsFromItem(Blocks.CYAN_TERRACOTTA))
                        .offerTo(exporter, "cyan_terracotta_brick_slab_from_stonecutting_terracotta");


                // ==================== LIGHT BLUE ====================

                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.LIGHT_BLUE_TERRACOTTA_BRICKS, 4)
                        .pattern("AA").pattern("AA")
                        .input('A', Blocks.LIGHT_BLUE_TERRACOTTA)
                        .criterion(hasItem(Blocks.LIGHT_BLUE_TERRACOTTA), conditionsFromItem(Blocks.LIGHT_BLUE_TERRACOTTA))
                        .offerTo(exporter);

                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.LIGHT_BLUE_TERRACOTTA_BRICKS, 8)
                        .pattern("AAA").pattern("ARA").pattern("AAA")
                        .input('A', ModBlocks.TERRACOTTA_BRICKS).input('R', Items.LIGHT_BLUE_DYE)
                        .criterion(hasItem(ModBlocks.TERRACOTTA_BRICKS), conditionsFromItem(ModBlocks.TERRACOTTA_BRICKS))
                        .criterion(hasItem(Items.LIGHT_BLUE_DYE), conditionsFromItem(Items.LIGHT_BLUE_DYE))
                        .offerTo(exporter, "light_blue_terracotta_bricks_from_dye");

                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_LIGHT_BLUE_TERRACOTTA_BRICKS)
                        .pattern("A").pattern("A")
                        .input('A', ModBlocks.LIGHT_BLUE_TERRACOTTA_BRICK_SLAB)
                        .criterion(hasItem(ModBlocks.LIGHT_BLUE_TERRACOTTA_BRICK_SLAB), conditionsFromItem(ModBlocks.LIGHT_BLUE_TERRACOTTA_BRICK_SLAB))
                        .offerTo(exporter);

                createStairsRecipe(ModBlocks.LIGHT_BLUE_TERRACOTTA_BRICK_STAIR, Ingredient.ofItems(ModBlocks.LIGHT_BLUE_TERRACOTTA_BRICKS))
                        .criterion(hasItem(ModBlocks.LIGHT_BLUE_TERRACOTTA_BRICKS), conditionsFromItem(ModBlocks.LIGHT_BLUE_TERRACOTTA_BRICKS))
                        .offerTo(exporter);

                createSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.LIGHT_BLUE_TERRACOTTA_BRICK_SLAB, Ingredient.ofItems(ModBlocks.LIGHT_BLUE_TERRACOTTA_BRICKS))
                        .criterion(hasItem(ModBlocks.LIGHT_BLUE_TERRACOTTA_BRICKS), conditionsFromItem(ModBlocks.LIGHT_BLUE_TERRACOTTA_BRICKS))
                        .offerTo(exporter);

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(ModBlocks.LIGHT_BLUE_TERRACOTTA_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_LIGHT_BLUE_TERRACOTTA_BRICKS)
                        .criterion(hasItem(ModBlocks.LIGHT_BLUE_TERRACOTTA_BRICKS), conditionsFromItem(ModBlocks.LIGHT_BLUE_TERRACOTTA_BRICKS))
                        .offerTo(exporter, "light_blue_chiseled_terracotta_bricks_from_stonecutting_bricks");

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(Blocks.LIGHT_BLUE_TERRACOTTA), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_LIGHT_BLUE_TERRACOTTA_BRICKS)
                        .criterion(hasItem(Blocks.LIGHT_BLUE_TERRACOTTA), conditionsFromItem(Blocks.LIGHT_BLUE_TERRACOTTA))
                        .offerTo(exporter, "light_blue_chiseled_terracotta_bricks_from_stonecutting_terracotta");

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(ModBlocks.LIGHT_BLUE_TERRACOTTA_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.LIGHT_BLUE_TERRACOTTA_BRICK_STAIR)
                        .criterion(hasItem(ModBlocks.LIGHT_BLUE_TERRACOTTA_BRICKS), conditionsFromItem(ModBlocks.LIGHT_BLUE_TERRACOTTA_BRICKS))
                        .offerTo(exporter, "light_blue_terracotta_brick_stair_from_stonecutting_bricks");

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(Blocks.LIGHT_BLUE_TERRACOTTA), RecipeCategory.BUILDING_BLOCKS, ModBlocks.LIGHT_BLUE_TERRACOTTA_BRICK_STAIR)
                        .criterion(hasItem(Blocks.LIGHT_BLUE_TERRACOTTA), conditionsFromItem(Blocks.LIGHT_BLUE_TERRACOTTA))
                        .offerTo(exporter, "light_blue_terracotta_brick_stair_from_stonecutting_terracotta");

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(ModBlocks.LIGHT_BLUE_TERRACOTTA_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.LIGHT_BLUE_TERRACOTTA_BRICK_SLAB, 2)
                        .criterion(hasItem(ModBlocks.LIGHT_BLUE_TERRACOTTA_BRICKS), conditionsFromItem(ModBlocks.LIGHT_BLUE_TERRACOTTA_BRICKS))
                        .offerTo(exporter, "light_blue_terracotta_brick_slab_from_stonecutting_bricks");

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(Blocks.LIGHT_BLUE_TERRACOTTA), RecipeCategory.BUILDING_BLOCKS, ModBlocks.LIGHT_BLUE_TERRACOTTA_BRICK_SLAB, 2)
                        .criterion(hasItem(Blocks.LIGHT_BLUE_TERRACOTTA), conditionsFromItem(Blocks.LIGHT_BLUE_TERRACOTTA))
                        .offerTo(exporter, "light_blue_terracotta_brick_slab_from_stonecutting_terracotta");


                // ==================== BLUE ====================

                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.BLUE_TERRACOTTA_BRICKS, 4)
                        .pattern("AA").pattern("AA")
                        .input('A', Blocks.BLUE_TERRACOTTA)
                        .criterion(hasItem(Blocks.BLUE_TERRACOTTA), conditionsFromItem(Blocks.BLUE_TERRACOTTA))
                        .offerTo(exporter);

                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.BLUE_TERRACOTTA_BRICKS, 8)
                        .pattern("AAA").pattern("ARA").pattern("AAA")
                        .input('A', ModBlocks.TERRACOTTA_BRICKS).input('R', Items.BLUE_DYE)
                        .criterion(hasItem(ModBlocks.TERRACOTTA_BRICKS), conditionsFromItem(ModBlocks.TERRACOTTA_BRICKS))
                        .criterion(hasItem(Items.BLUE_DYE), conditionsFromItem(Items.BLUE_DYE))
                        .offerTo(exporter, "blue_terracotta_bricks_from_dye");

                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_BLUE_TERRACOTTA_BRICKS)
                        .pattern("A").pattern("A")
                        .input('A', ModBlocks.BLUE_TERRACOTTA_BRICK_SLAB)
                        .criterion(hasItem(ModBlocks.BLUE_TERRACOTTA_BRICK_SLAB), conditionsFromItem(ModBlocks.BLUE_TERRACOTTA_BRICK_SLAB))
                        .offerTo(exporter);

                createStairsRecipe(ModBlocks.BLUE_TERRACOTTA_BRICK_STAIR, Ingredient.ofItems(ModBlocks.BLUE_TERRACOTTA_BRICKS))
                        .criterion(hasItem(ModBlocks.BLUE_TERRACOTTA_BRICKS), conditionsFromItem(ModBlocks.BLUE_TERRACOTTA_BRICKS))
                        .offerTo(exporter);

                createSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.BLUE_TERRACOTTA_BRICK_SLAB, Ingredient.ofItems(ModBlocks.BLUE_TERRACOTTA_BRICKS))
                        .criterion(hasItem(ModBlocks.BLUE_TERRACOTTA_BRICKS), conditionsFromItem(ModBlocks.BLUE_TERRACOTTA_BRICKS))
                        .offerTo(exporter);

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(ModBlocks.BLUE_TERRACOTTA_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_BLUE_TERRACOTTA_BRICKS)
                        .criterion(hasItem(ModBlocks.BLUE_TERRACOTTA_BRICKS), conditionsFromItem(ModBlocks.BLUE_TERRACOTTA_BRICKS))
                        .offerTo(exporter, "blue_chiseled_terracotta_bricks_from_stonecutting_bricks");

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(Blocks.BLUE_TERRACOTTA), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_BLUE_TERRACOTTA_BRICKS)
                        .criterion(hasItem(Blocks.BLUE_TERRACOTTA), conditionsFromItem(Blocks.BLUE_TERRACOTTA))
                        .offerTo(exporter, "blue_chiseled_terracotta_bricks_from_stonecutting_terracotta");

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(ModBlocks.BLUE_TERRACOTTA_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.BLUE_TERRACOTTA_BRICK_STAIR)
                        .criterion(hasItem(ModBlocks.BLUE_TERRACOTTA_BRICKS), conditionsFromItem(ModBlocks.BLUE_TERRACOTTA_BRICKS))
                        .offerTo(exporter, "blue_terracotta_brick_stair_from_stonecutting_bricks");

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(Blocks.BLUE_TERRACOTTA), RecipeCategory.BUILDING_BLOCKS, ModBlocks.BLUE_TERRACOTTA_BRICK_STAIR)
                        .criterion(hasItem(Blocks.BLUE_TERRACOTTA), conditionsFromItem(Blocks.BLUE_TERRACOTTA))
                        .offerTo(exporter, "blue_terracotta_brick_stair_from_stonecutting_terracotta");

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(ModBlocks.BLUE_TERRACOTTA_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.BLUE_TERRACOTTA_BRICK_SLAB, 2)
                        .criterion(hasItem(ModBlocks.BLUE_TERRACOTTA_BRICKS), conditionsFromItem(ModBlocks.BLUE_TERRACOTTA_BRICKS))
                        .offerTo(exporter, "blue_terracotta_brick_slab_from_stonecutting_bricks");

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(Blocks.BLUE_TERRACOTTA), RecipeCategory.BUILDING_BLOCKS, ModBlocks.BLUE_TERRACOTTA_BRICK_SLAB, 2)
                        .criterion(hasItem(Blocks.BLUE_TERRACOTTA), conditionsFromItem(Blocks.BLUE_TERRACOTTA))
                        .offerTo(exporter, "blue_terracotta_brick_slab_from_stonecutting_terracotta");


                // ==================== PURPLE ====================

                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PURPLE_TERRACOTTA_BRICKS, 4)
                        .pattern("AA").pattern("AA")
                        .input('A', Blocks.PURPLE_TERRACOTTA)
                        .criterion(hasItem(Blocks.PURPLE_TERRACOTTA), conditionsFromItem(Blocks.PURPLE_TERRACOTTA))
                        .offerTo(exporter);

                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PURPLE_TERRACOTTA_BRICKS, 8)
                        .pattern("AAA").pattern("ARA").pattern("AAA")
                        .input('A', ModBlocks.TERRACOTTA_BRICKS).input('R', Items.PURPLE_DYE)
                        .criterion(hasItem(ModBlocks.TERRACOTTA_BRICKS), conditionsFromItem(ModBlocks.TERRACOTTA_BRICKS))
                        .criterion(hasItem(Items.PURPLE_DYE), conditionsFromItem(Items.PURPLE_DYE))
                        .offerTo(exporter, "purple_terracotta_bricks_from_dye");

                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_PURPLE_TERRACOTTA_BRICKS)
                        .pattern("A").pattern("A")
                        .input('A', ModBlocks.PURPLE_TERRACOTTA_BRICK_SLAB)
                        .criterion(hasItem(ModBlocks.PURPLE_TERRACOTTA_BRICK_SLAB), conditionsFromItem(ModBlocks.PURPLE_TERRACOTTA_BRICK_SLAB))
                        .offerTo(exporter);

                createStairsRecipe(ModBlocks.PURPLE_TERRACOTTA_BRICK_STAIR, Ingredient.ofItems(ModBlocks.PURPLE_TERRACOTTA_BRICKS))
                        .criterion(hasItem(ModBlocks.PURPLE_TERRACOTTA_BRICKS), conditionsFromItem(ModBlocks.PURPLE_TERRACOTTA_BRICKS))
                        .offerTo(exporter);

                createSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PURPLE_TERRACOTTA_BRICK_SLAB, Ingredient.ofItems(ModBlocks.PURPLE_TERRACOTTA_BRICKS))
                        .criterion(hasItem(ModBlocks.PURPLE_TERRACOTTA_BRICKS), conditionsFromItem(ModBlocks.PURPLE_TERRACOTTA_BRICKS))
                        .offerTo(exporter);

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(ModBlocks.PURPLE_TERRACOTTA_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_PURPLE_TERRACOTTA_BRICKS)
                        .criterion(hasItem(ModBlocks.PURPLE_TERRACOTTA_BRICKS), conditionsFromItem(ModBlocks.PURPLE_TERRACOTTA_BRICKS))
                        .offerTo(exporter, "purple_chiseled_terracotta_bricks_from_stonecutting_bricks");

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(Blocks.PURPLE_TERRACOTTA), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_PURPLE_TERRACOTTA_BRICKS)
                        .criterion(hasItem(Blocks.PURPLE_TERRACOTTA), conditionsFromItem(Blocks.PURPLE_TERRACOTTA))
                        .offerTo(exporter, "purple_chiseled_terracotta_bricks_from_stonecutting_terracotta");

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(ModBlocks.PURPLE_TERRACOTTA_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.PURPLE_TERRACOTTA_BRICK_STAIR)
                        .criterion(hasItem(ModBlocks.PURPLE_TERRACOTTA_BRICKS), conditionsFromItem(ModBlocks.PURPLE_TERRACOTTA_BRICKS))
                        .offerTo(exporter, "purple_terracotta_brick_stair_from_stonecutting_bricks");

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(Blocks.PURPLE_TERRACOTTA), RecipeCategory.BUILDING_BLOCKS, ModBlocks.PURPLE_TERRACOTTA_BRICK_STAIR)
                        .criterion(hasItem(Blocks.PURPLE_TERRACOTTA), conditionsFromItem(Blocks.PURPLE_TERRACOTTA))
                        .offerTo(exporter, "purple_terracotta_brick_stair_from_stonecutting_terracotta");

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(ModBlocks.PURPLE_TERRACOTTA_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.PURPLE_TERRACOTTA_BRICK_SLAB, 2)
                        .criterion(hasItem(ModBlocks.PURPLE_TERRACOTTA_BRICKS), conditionsFromItem(ModBlocks.PURPLE_TERRACOTTA_BRICKS))
                        .offerTo(exporter, "purple_terracotta_brick_slab_from_stonecutting_bricks");

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(Blocks.PURPLE_TERRACOTTA), RecipeCategory.BUILDING_BLOCKS, ModBlocks.PURPLE_TERRACOTTA_BRICK_SLAB, 2)
                        .criterion(hasItem(Blocks.PURPLE_TERRACOTTA), conditionsFromItem(Blocks.PURPLE_TERRACOTTA))
                        .offerTo(exporter, "purple_terracotta_brick_slab_from_stonecutting_terracotta");


                // ==================== PINK ====================

                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PINK_TERRACOTTA_BRICKS, 4)
                        .pattern("AA").pattern("AA")
                        .input('A', Blocks.PINK_TERRACOTTA)
                        .criterion(hasItem(Blocks.PINK_TERRACOTTA), conditionsFromItem(Blocks.PINK_TERRACOTTA))
                        .offerTo(exporter);

                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PINK_TERRACOTTA_BRICKS, 8)
                        .pattern("AAA").pattern("ARA").pattern("AAA")
                        .input('A', ModBlocks.TERRACOTTA_BRICKS).input('R', Items.PINK_DYE)
                        .criterion(hasItem(ModBlocks.TERRACOTTA_BRICKS), conditionsFromItem(ModBlocks.TERRACOTTA_BRICKS))
                        .criterion(hasItem(Items.PINK_DYE), conditionsFromItem(Items.PINK_DYE))
                        .offerTo(exporter, "pink_terracotta_bricks_from_dye");

                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_PINK_TERRACOTTA_BRICKS)
                        .pattern("A").pattern("A")
                        .input('A', ModBlocks.PINK_TERRACOTTA_BRICK_SLAB)
                        .criterion(hasItem(ModBlocks.PINK_TERRACOTTA_BRICK_SLAB), conditionsFromItem(ModBlocks.PINK_TERRACOTTA_BRICK_SLAB))
                        .offerTo(exporter);

                createStairsRecipe(ModBlocks.PINK_TERRACOTTA_BRICK_STAIR, Ingredient.ofItems(ModBlocks.PINK_TERRACOTTA_BRICKS))
                        .criterion(hasItem(ModBlocks.PINK_TERRACOTTA_BRICKS), conditionsFromItem(ModBlocks.PINK_TERRACOTTA_BRICKS))
                        .offerTo(exporter);

                createSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PINK_TERRACOTTA_BRICK_SLAB, Ingredient.ofItems(ModBlocks.PINK_TERRACOTTA_BRICKS))
                        .criterion(hasItem(ModBlocks.PINK_TERRACOTTA_BRICKS), conditionsFromItem(ModBlocks.PINK_TERRACOTTA_BRICKS))
                        .offerTo(exporter);

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(ModBlocks.PINK_TERRACOTTA_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_PINK_TERRACOTTA_BRICKS)
                        .criterion(hasItem(ModBlocks.PINK_TERRACOTTA_BRICKS), conditionsFromItem(ModBlocks.PINK_TERRACOTTA_BRICKS))
                        .offerTo(exporter, "pink_chiseled_terracotta_bricks_from_stonecutting_bricks");

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(Blocks.PINK_TERRACOTTA), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_PINK_TERRACOTTA_BRICKS)
                        .criterion(hasItem(Blocks.PINK_TERRACOTTA), conditionsFromItem(Blocks.PINK_TERRACOTTA))
                        .offerTo(exporter, "pink_chiseled_terracotta_bricks_from_stonecutting_terracotta");

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(ModBlocks.PINK_TERRACOTTA_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.PINK_TERRACOTTA_BRICK_STAIR)
                        .criterion(hasItem(ModBlocks.PINK_TERRACOTTA_BRICKS), conditionsFromItem(ModBlocks.PINK_TERRACOTTA_BRICKS))
                        .offerTo(exporter, "pink_terracotta_brick_stair_from_stonecutting_bricks");

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(Blocks.PINK_TERRACOTTA), RecipeCategory.BUILDING_BLOCKS, ModBlocks.PINK_TERRACOTTA_BRICK_STAIR)
                        .criterion(hasItem(Blocks.PINK_TERRACOTTA), conditionsFromItem(Blocks.PINK_TERRACOTTA))
                        .offerTo(exporter, "pink_terracotta_brick_stair_from_stonecutting_terracotta");

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(ModBlocks.PINK_TERRACOTTA_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.PINK_TERRACOTTA_BRICK_SLAB, 2)
                        .criterion(hasItem(ModBlocks.PINK_TERRACOTTA_BRICKS), conditionsFromItem(ModBlocks.PINK_TERRACOTTA_BRICKS))
                        .offerTo(exporter, "pink_terracotta_brick_slab_from_stonecutting_bricks");

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(Blocks.PINK_TERRACOTTA), RecipeCategory.BUILDING_BLOCKS, ModBlocks.PINK_TERRACOTTA_BRICK_SLAB, 2)
                        .criterion(hasItem(Blocks.PINK_TERRACOTTA), conditionsFromItem(Blocks.PINK_TERRACOTTA))
                        .offerTo(exporter, "pink_terracotta_brick_slab_from_stonecutting_terracotta");


                // ==================== MAGENTA ====================

                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MAGENTA_TERRACOTTA_BRICKS, 4)
                        .pattern("AA").pattern("AA")
                        .input('A', Blocks.MAGENTA_TERRACOTTA)
                        .criterion(hasItem(Blocks.MAGENTA_TERRACOTTA), conditionsFromItem(Blocks.MAGENTA_TERRACOTTA))
                        .offerTo(exporter);

                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MAGENTA_TERRACOTTA_BRICKS, 8)
                        .pattern("AAA").pattern("ARA").pattern("AAA")
                        .input('A', ModBlocks.TERRACOTTA_BRICKS).input('R', Items.MAGENTA_DYE)
                        .criterion(hasItem(ModBlocks.TERRACOTTA_BRICKS), conditionsFromItem(ModBlocks.TERRACOTTA_BRICKS))
                        .criterion(hasItem(Items.MAGENTA_DYE), conditionsFromItem(Items.MAGENTA_DYE))
                        .offerTo(exporter, "magenta_terracotta_bricks_from_dye");

                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_MAGENTA_TERRACOTTA_BRICKS)
                        .pattern("A").pattern("A")
                        .input('A', ModBlocks.MAGENTA_TERRACOTTA_BRICK_SLAB)
                        .criterion(hasItem(ModBlocks.MAGENTA_TERRACOTTA_BRICK_SLAB), conditionsFromItem(ModBlocks.MAGENTA_TERRACOTTA_BRICK_SLAB))
                        .offerTo(exporter);

                createStairsRecipe(ModBlocks.MAGENTA_TERRACOTTA_BRICK_STAIR, Ingredient.ofItems(ModBlocks.MAGENTA_TERRACOTTA_BRICKS))
                        .criterion(hasItem(ModBlocks.MAGENTA_TERRACOTTA_BRICKS), conditionsFromItem(ModBlocks.MAGENTA_TERRACOTTA_BRICKS))
                        .offerTo(exporter);

                createSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MAGENTA_TERRACOTTA_BRICK_SLAB, Ingredient.ofItems(ModBlocks.MAGENTA_TERRACOTTA_BRICKS))
                        .criterion(hasItem(ModBlocks.MAGENTA_TERRACOTTA_BRICKS), conditionsFromItem(ModBlocks.MAGENTA_TERRACOTTA_BRICKS))
                        .offerTo(exporter);

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(ModBlocks.MAGENTA_TERRACOTTA_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_MAGENTA_TERRACOTTA_BRICKS)
                        .criterion(hasItem(ModBlocks.MAGENTA_TERRACOTTA_BRICKS), conditionsFromItem(ModBlocks.MAGENTA_TERRACOTTA_BRICKS))
                        .offerTo(exporter, "magenta_chiseled_terracotta_bricks_from_stonecutting_bricks");

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(Blocks.MAGENTA_TERRACOTTA), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_MAGENTA_TERRACOTTA_BRICKS)
                        .criterion(hasItem(Blocks.MAGENTA_TERRACOTTA), conditionsFromItem(Blocks.MAGENTA_TERRACOTTA))
                        .offerTo(exporter, "magenta_chiseled_terracotta_bricks_from_stonecutting_terracotta");

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(ModBlocks.MAGENTA_TERRACOTTA_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.MAGENTA_TERRACOTTA_BRICK_STAIR)
                        .criterion(hasItem(ModBlocks.MAGENTA_TERRACOTTA_BRICKS), conditionsFromItem(ModBlocks.MAGENTA_TERRACOTTA_BRICKS))
                        .offerTo(exporter, "magenta_terracotta_brick_stair_from_stonecutting_bricks");

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(Blocks.MAGENTA_TERRACOTTA), RecipeCategory.BUILDING_BLOCKS, ModBlocks.MAGENTA_TERRACOTTA_BRICK_STAIR)
                        .criterion(hasItem(Blocks.MAGENTA_TERRACOTTA), conditionsFromItem(Blocks.MAGENTA_TERRACOTTA))
                        .offerTo(exporter, "magenta_terracotta_brick_stair_from_stonecutting_terracotta");

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(ModBlocks.MAGENTA_TERRACOTTA_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.MAGENTA_TERRACOTTA_BRICK_SLAB, 2)
                        .criterion(hasItem(ModBlocks.MAGENTA_TERRACOTTA_BRICKS), conditionsFromItem(ModBlocks.MAGENTA_TERRACOTTA_BRICKS))
                        .offerTo(exporter, "magenta_terracotta_brick_slab_from_stonecutting_bricks");

                StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(Blocks.MAGENTA_TERRACOTTA), RecipeCategory.BUILDING_BLOCKS, ModBlocks.MAGENTA_TERRACOTTA_BRICK_SLAB, 2)
                        .criterion(hasItem(Blocks.MAGENTA_TERRACOTTA), conditionsFromItem(Blocks.MAGENTA_TERRACOTTA))
                        .offerTo(exporter, "magenta_terracotta_brick_slab_from_stonecutting_terracotta");


                createDoorRecipe(ModBlocks.GLASS_DOOR, Ingredient.ofItems(Blocks.GLASS_PANE))
                        .criterion(hasItem(Blocks.GLASS_PANE), conditionsFromItem(Blocks.GLASS_PANE))
                        .offerTo(exporter);

                createTrapdoorRecipe(ModBlocks.GLASS_TRAPDOOR, Ingredient.ofItems(Blocks.GLASS_PANE))
                        .group("stained_trapdoor")
                        .criterion(hasItem(Blocks.GLASS_PANE), conditionsFromItem(Blocks.GLASS_PANE))
                        .offerTo(exporter);

                createDoorRecipe(ModBlocks.WHITE_STAINED_GLASS_DOOR, Ingredient.ofItems(Blocks.WHITE_STAINED_GLASS_PANE))
                        .group("stained_door")
                        .criterion(hasItem(Blocks.WHITE_STAINED_GLASS_PANE), conditionsFromItem(Blocks.WHITE_STAINED_GLASS_PANE))
                        .offerTo(exporter, "white_stained_glass_door_from_pane");

                createTrapdoorRecipe(ModBlocks.WHITE_STAINED_GLASS_TRAPDOOR, Ingredient.ofItems(Blocks.WHITE_STAINED_GLASS_PANE))
                        .group("stained_trapdoor")
                        .criterion(hasItem(Blocks.WHITE_STAINED_GLASS_PANE), conditionsFromItem(Blocks.WHITE_STAINED_GLASS_PANE))
                        .offerTo(exporter, "white_stained_glass_trapdoor_from_pane");

                createDoorRecipe(ModBlocks.ORANGE_STAINED_GLASS_DOOR, Ingredient.ofItems(Blocks.ORANGE_STAINED_GLASS_PANE))
                        .group("stained_door")
                        .criterion(hasItem(Blocks.ORANGE_STAINED_GLASS_PANE), conditionsFromItem(Blocks.ORANGE_STAINED_GLASS_PANE))
                        .offerTo(exporter, "orange_stained_glass_door_from_pane");

                createTrapdoorRecipe(ModBlocks.ORANGE_STAINED_GLASS_TRAPDOOR, Ingredient.ofItems(Blocks.ORANGE_STAINED_GLASS_PANE))
                        .group("stained_trapdoor")
                        .criterion(hasItem(Blocks.ORANGE_STAINED_GLASS_PANE), conditionsFromItem(Blocks.ORANGE_STAINED_GLASS_PANE))
                        .offerTo(exporter, "orange_stained_glass_trapdoor_from_pane");

                createDoorRecipe(ModBlocks.MAGENTA_STAINED_GLASS_DOOR, Ingredient.ofItems(Blocks.MAGENTA_STAINED_GLASS_PANE))
                        .group("stained_door")
                        .criterion(hasItem(Blocks.MAGENTA_STAINED_GLASS_PANE), conditionsFromItem(Blocks.MAGENTA_STAINED_GLASS_PANE))
                        .offerTo(exporter, "magenta_stained_glass_door_from_pane");

                createTrapdoorRecipe(ModBlocks.MAGENTA_STAINED_GLASS_TRAPDOOR, Ingredient.ofItems(Blocks.MAGENTA_STAINED_GLASS_PANE))
                        .group("stained_trapdoor")
                        .criterion(hasItem(Blocks.MAGENTA_STAINED_GLASS_PANE), conditionsFromItem(Blocks.MAGENTA_STAINED_GLASS_PANE))
                        .offerTo(exporter, "magenta_stained_glass_trapdoor_from_pane");

                createDoorRecipe(ModBlocks.LIGHT_BLUE_STAINED_GLASS_DOOR, Ingredient.ofItems(Blocks.LIGHT_BLUE_STAINED_GLASS_PANE))
                        .group("stained_door")
                        .criterion(hasItem(Blocks.LIGHT_BLUE_STAINED_GLASS_PANE), conditionsFromItem(Blocks.LIGHT_BLUE_STAINED_GLASS_PANE))
                        .offerTo(exporter, "light_blue_stained_glass_door_from_pane");

                createTrapdoorRecipe(ModBlocks.LIGHT_BLUE_STAINED_GLASS_TRAPDOOR, Ingredient.ofItems(Blocks.LIGHT_BLUE_STAINED_GLASS_PANE))
                        .group("stained_trapdoor")
                        .criterion(hasItem(Blocks.LIGHT_BLUE_STAINED_GLASS_PANE), conditionsFromItem(Blocks.LIGHT_BLUE_STAINED_GLASS_PANE))
                        .offerTo(exporter, "light_blue_stained_glass_trapdoor_from_pane");

                createDoorRecipe(ModBlocks.YELLOW_STAINED_GLASS_DOOR, Ingredient.ofItems(Blocks.YELLOW_STAINED_GLASS_PANE))
                        .group("stained_door")
                        .criterion(hasItem(Blocks.YELLOW_STAINED_GLASS_PANE), conditionsFromItem(Blocks.YELLOW_STAINED_GLASS_PANE))
                        .offerTo(exporter, "yellow_stained_glass_door_from_pane");

                createTrapdoorRecipe(ModBlocks.YELLOW_STAINED_GLASS_TRAPDOOR, Ingredient.ofItems(Blocks.YELLOW_STAINED_GLASS_PANE))
                        .group("stained_trapdoor")
                        .criterion(hasItem(Blocks.YELLOW_STAINED_GLASS_PANE), conditionsFromItem(Blocks.YELLOW_STAINED_GLASS_PANE))
                        .offerTo(exporter, "yellow_stained_glass_trapdoor_from_pane");

                createDoorRecipe(ModBlocks.LIME_STAINED_GLASS_DOOR, Ingredient.ofItems(Blocks.LIME_STAINED_GLASS_PANE))
                        .group("stained_door")
                        .criterion(hasItem(Blocks.LIME_STAINED_GLASS_PANE), conditionsFromItem(Blocks.LIME_STAINED_GLASS_PANE))
                        .offerTo(exporter, "lime_stained_glass_door_from_pane");

                createTrapdoorRecipe(ModBlocks.LIME_STAINED_GLASS_TRAPDOOR, Ingredient.ofItems(Blocks.LIME_STAINED_GLASS_PANE))
                        .group("stained_trapdoor")
                        .criterion(hasItem(Blocks.LIME_STAINED_GLASS_PANE), conditionsFromItem(Blocks.LIME_STAINED_GLASS_PANE))
                        .offerTo(exporter, "lime_stained_glass_trapdoor_from_pane");

                createDoorRecipe(ModBlocks.PINK_STAINED_GLASS_DOOR, Ingredient.ofItems(Blocks.PINK_STAINED_GLASS_PANE))
                        .group("stained_door")
                        .criterion(hasItem(Blocks.PINK_STAINED_GLASS_PANE), conditionsFromItem(Blocks.PINK_STAINED_GLASS_PANE))
                        .offerTo(exporter, "pink_stained_glass_door_from_pane");

                createTrapdoorRecipe(ModBlocks.PINK_STAINED_GLASS_TRAPDOOR, Ingredient.ofItems(Blocks.PINK_STAINED_GLASS_PANE))
                        .group("stained_trapdoor")
                        .criterion(hasItem(Blocks.PINK_STAINED_GLASS_PANE), conditionsFromItem(Blocks.PINK_STAINED_GLASS_PANE))
                        .offerTo(exporter, "pink_stained_glass_trapdoor_from_pane");

                createDoorRecipe(ModBlocks.GRAY_STAINED_GLASS_DOOR, Ingredient.ofItems(Blocks.GRAY_STAINED_GLASS_PANE))
                        .group("stained_door")
                        .criterion(hasItem(Blocks.GRAY_STAINED_GLASS_PANE), conditionsFromItem(Blocks.GRAY_STAINED_GLASS_PANE))
                        .offerTo(exporter, "gray_stained_glass_door_from_pane");

                createTrapdoorRecipe(ModBlocks.GRAY_STAINED_GLASS_TRAPDOOR, Ingredient.ofItems(Blocks.GRAY_STAINED_GLASS_PANE))
                        .group("stained_trapdoor")
                        .criterion(hasItem(Blocks.GRAY_STAINED_GLASS_PANE), conditionsFromItem(Blocks.GRAY_STAINED_GLASS_PANE))
                        .offerTo(exporter, "gray_stained_glass_trapdoor_from_pane");

                createDoorRecipe(ModBlocks.LIGHT_GRAY_STAINED_GLASS_DOOR, Ingredient.ofItems(Blocks.LIGHT_GRAY_STAINED_GLASS_PANE))
                        .group("stained_door")
                        .criterion(hasItem(Blocks.LIGHT_GRAY_STAINED_GLASS_PANE), conditionsFromItem(Blocks.LIGHT_GRAY_STAINED_GLASS_PANE))
                        .offerTo(exporter, "light_gray_stained_glass_door_from_pane");

                createTrapdoorRecipe(ModBlocks.LIGHT_GRAY_STAINED_GLASS_TRAPDOOR, Ingredient.ofItems(Blocks.LIGHT_GRAY_STAINED_GLASS_PANE))
                        .group("stained_trapdoor")
                        .criterion(hasItem(Blocks.LIGHT_GRAY_STAINED_GLASS_PANE), conditionsFromItem(Blocks.LIGHT_GRAY_STAINED_GLASS_PANE))
                        .offerTo(exporter, "light_gray_stained_glass_trapdoor_from_pane");

                createDoorRecipe(ModBlocks.CYAN_STAINED_GLASS_DOOR, Ingredient.ofItems(Blocks.CYAN_STAINED_GLASS_PANE))
                        .group("stained_door")
                        .criterion(hasItem(Blocks.CYAN_STAINED_GLASS_PANE), conditionsFromItem(Blocks.CYAN_STAINED_GLASS_PANE))
                        .offerTo(exporter, "cyan_stained_glass_door_from_pane");

                createTrapdoorRecipe(ModBlocks.CYAN_STAINED_GLASS_TRAPDOOR, Ingredient.ofItems(Blocks.CYAN_STAINED_GLASS_PANE))
                        .group("stained_trapdoor")
                        .criterion(hasItem(Blocks.CYAN_STAINED_GLASS_PANE), conditionsFromItem(Blocks.CYAN_STAINED_GLASS_PANE))
                        .offerTo(exporter, "cyan_stained_glass_trapdoor_from_pane");

                createDoorRecipe(ModBlocks.PURPLE_STAINED_GLASS_DOOR, Ingredient.ofItems(Blocks.PURPLE_STAINED_GLASS_PANE))
                        .group("stained_door")
                        .criterion(hasItem(Blocks.PURPLE_STAINED_GLASS_PANE), conditionsFromItem(Blocks.PURPLE_STAINED_GLASS_PANE))
                        .offerTo(exporter, "purple_stained_glass_door_from_pane");

                createTrapdoorRecipe(ModBlocks.PURPLE_STAINED_GLASS_TRAPDOOR, Ingredient.ofItems(Blocks.PURPLE_STAINED_GLASS_PANE))
                        .group("stained_trapdoor")
                        .criterion(hasItem(Blocks.PURPLE_STAINED_GLASS_PANE), conditionsFromItem(Blocks.PURPLE_STAINED_GLASS_PANE))
                        .offerTo(exporter, "purple_stained_glass_trapdoor_from_pane");

                createDoorRecipe(ModBlocks.BLUE_STAINED_GLASS_DOOR, Ingredient.ofItems(Blocks.BLUE_STAINED_GLASS_PANE))
                        .group("stained_door")
                        .criterion(hasItem(Blocks.BLUE_STAINED_GLASS_PANE), conditionsFromItem(Blocks.BLUE_STAINED_GLASS_PANE))
                        .offerTo(exporter, "blue_stained_glass_door_from_pane");

                createTrapdoorRecipe(ModBlocks.BLUE_STAINED_GLASS_TRAPDOOR, Ingredient.ofItems(Blocks.BLUE_STAINED_GLASS_PANE))
                        .group("stained_trapdoor")
                        .criterion(hasItem(Blocks.BLUE_STAINED_GLASS_PANE), conditionsFromItem(Blocks.BLUE_STAINED_GLASS_PANE))
                        .offerTo(exporter, "blue_stained_glass_trapdoor_from_pane");

                createDoorRecipe(ModBlocks.BROWN_STAINED_GLASS_DOOR, Ingredient.ofItems(Blocks.BROWN_STAINED_GLASS_PANE))
                        .group("stained_door")
                        .criterion(hasItem(Blocks.BROWN_STAINED_GLASS_PANE), conditionsFromItem(Blocks.BROWN_STAINED_GLASS_PANE))
                        .offerTo(exporter, "brown_stained_glass_door_from_pane");

                createTrapdoorRecipe(ModBlocks.BROWN_STAINED_GLASS_TRAPDOOR, Ingredient.ofItems(Blocks.BROWN_STAINED_GLASS_PANE))
                        .group("stained_trapdoor")
                        .criterion(hasItem(Blocks.BROWN_STAINED_GLASS_PANE), conditionsFromItem(Blocks.BROWN_STAINED_GLASS_PANE))
                        .offerTo(exporter, "brown_stained_glass_trapdoor_from_pane");

                createDoorRecipe(ModBlocks.GREEN_STAINED_GLASS_DOOR, Ingredient.ofItems(Blocks.GREEN_STAINED_GLASS_PANE))
                        .group("stained_door")
                        .criterion(hasItem(Blocks.GREEN_STAINED_GLASS_PANE), conditionsFromItem(Blocks.GREEN_STAINED_GLASS_PANE))
                        .offerTo(exporter, "green_stained_glass_door_from_pane");

                createTrapdoorRecipe(ModBlocks.GREEN_STAINED_GLASS_TRAPDOOR, Ingredient.ofItems(Blocks.GREEN_STAINED_GLASS_PANE))
                        .group("stained_trapdoor")
                        .criterion(hasItem(Blocks.GREEN_STAINED_GLASS_PANE), conditionsFromItem(Blocks.GREEN_STAINED_GLASS_PANE))
                        .offerTo(exporter, "green_stained_glass_trapdoor_from_pane");

                createDoorRecipe(ModBlocks.RED_STAINED_GLASS_DOOR, Ingredient.ofItems(Blocks.RED_STAINED_GLASS_PANE))
                        .group("stained_door")
                        .criterion(hasItem(Blocks.RED_STAINED_GLASS_PANE), conditionsFromItem(Blocks.RED_STAINED_GLASS_PANE))
                        .offerTo(exporter, "red_stained_glass_door_from_pane");

                createTrapdoorRecipe(ModBlocks.RED_STAINED_GLASS_TRAPDOOR, Ingredient.ofItems(Blocks.RED_STAINED_GLASS_PANE))
                        .group("stained_trapdoor")
                        .criterion(hasItem(Blocks.RED_STAINED_GLASS_PANE), conditionsFromItem(Blocks.RED_STAINED_GLASS_PANE))
                        .offerTo(exporter, "red_stained_glass_trapdoor_from_pane");

                createDoorRecipe(ModBlocks.BLACK_STAINED_GLASS_DOOR, Ingredient.ofItems(Blocks.BLACK_STAINED_GLASS_PANE))
                        .group("stained_door")
                        .criterion(hasItem(Blocks.BLACK_STAINED_GLASS_PANE), conditionsFromItem(Blocks.BLACK_STAINED_GLASS_PANE))
                        .offerTo(exporter, "black_stained_glass_door_from_pane");

                createTrapdoorRecipe(ModBlocks.BLACK_STAINED_GLASS_TRAPDOOR, Ingredient.ofItems(Blocks.BLACK_STAINED_GLASS_PANE))
                        .group("stained_trapdoor")
                        .criterion(hasItem(Blocks.BLACK_STAINED_GLASS_PANE), conditionsFromItem(Blocks.BLACK_STAINED_GLASS_PANE))
                        .offerTo(exporter, "black_stained_glass_trapdoor_from_pane");

                // White
                this.createShapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.WHITE_STAINED_GLASS_DOOR, 1)
                        .input(ModBlocks.GLASS_DOOR).input(Items.WHITE_DYE)
                        .group("stained_glass_door_dyeing")
                        .criterion(hasItem(ModBlocks.GLASS_DOOR), conditionsFromItem(ModBlocks.GLASS_DOOR))
                        .criterion(hasItem(Items.WHITE_DYE), conditionsFromItem(Items.WHITE_DYE))
                        .offerTo(exporter);

                this.createShapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.WHITE_STAINED_GLASS_TRAPDOOR, 1)
                        .input(ModBlocks.GLASS_TRAPDOOR).input(Items.WHITE_DYE)
                        .group("stained_glass_trapdoor_dyeing")
                        .criterion(hasItem(ModBlocks.GLASS_TRAPDOOR), conditionsFromItem(ModBlocks.GLASS_TRAPDOOR))
                        .criterion(hasItem(Items.WHITE_DYE), conditionsFromItem(Items.WHITE_DYE))
                        .offerTo(exporter);

// Orange
                this.createShapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.ORANGE_STAINED_GLASS_DOOR, 1)
                        .input(ModBlocks.GLASS_DOOR).input(Items.ORANGE_DYE)
                        .group("stained_glass_door_dyeing")
                        .criterion(hasItem(ModBlocks.GLASS_DOOR), conditionsFromItem(ModBlocks.GLASS_DOOR))
                        .criterion(hasItem(Items.ORANGE_DYE), conditionsFromItem(Items.ORANGE_DYE))
                        .offerTo(exporter);

                this.createShapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.ORANGE_STAINED_GLASS_TRAPDOOR, 1)
                        .input(ModBlocks.GLASS_TRAPDOOR).input(Items.ORANGE_DYE)
                        .group("stained_glass_trapdoor_dyeing")
                        .criterion(hasItem(ModBlocks.GLASS_TRAPDOOR), conditionsFromItem(ModBlocks.GLASS_TRAPDOOR))
                        .criterion(hasItem(Items.ORANGE_DYE), conditionsFromItem(Items.ORANGE_DYE))
                        .offerTo(exporter);

// Magenta
                this.createShapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MAGENTA_STAINED_GLASS_DOOR, 1)
                        .input(ModBlocks.GLASS_DOOR).input(Items.MAGENTA_DYE)
                        .group("stained_glass_door_dyeing")
                        .criterion(hasItem(ModBlocks.GLASS_DOOR), conditionsFromItem(ModBlocks.GLASS_DOOR))
                        .criterion(hasItem(Items.MAGENTA_DYE), conditionsFromItem(Items.MAGENTA_DYE))
                        .offerTo(exporter);

                this.createShapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MAGENTA_STAINED_GLASS_TRAPDOOR, 1)
                        .input(ModBlocks.GLASS_TRAPDOOR).input(Items.MAGENTA_DYE)
                        .group("stained_glass_trapdoor_dyeing")
                        .criterion(hasItem(ModBlocks.GLASS_TRAPDOOR), conditionsFromItem(ModBlocks.GLASS_TRAPDOOR))
                        .criterion(hasItem(Items.MAGENTA_DYE), conditionsFromItem(Items.MAGENTA_DYE))
                        .offerTo(exporter);

// Light Blue
                this.createShapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.LIGHT_BLUE_STAINED_GLASS_DOOR, 1)
                        .input(ModBlocks.GLASS_DOOR).input(Items.LIGHT_BLUE_DYE)
                        .group("stained_glass_door_dyeing")
                        .criterion(hasItem(ModBlocks.GLASS_DOOR), conditionsFromItem(ModBlocks.GLASS_DOOR))
                        .criterion(hasItem(Items.LIGHT_BLUE_DYE), conditionsFromItem(Items.LIGHT_BLUE_DYE))
                        .offerTo(exporter);

                this.createShapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.LIGHT_BLUE_STAINED_GLASS_TRAPDOOR, 1)
                        .input(ModBlocks.GLASS_TRAPDOOR).input(Items.LIGHT_BLUE_DYE)
                        .group("stained_glass_trapdoor_dyeing")
                        .criterion(hasItem(ModBlocks.GLASS_TRAPDOOR), conditionsFromItem(ModBlocks.GLASS_TRAPDOOR))
                        .criterion(hasItem(Items.LIGHT_BLUE_DYE), conditionsFromItem(Items.LIGHT_BLUE_DYE))
                        .offerTo(exporter);

// Yellow
                this.createShapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.YELLOW_STAINED_GLASS_DOOR, 1)
                        .input(ModBlocks.GLASS_DOOR).input(Items.YELLOW_DYE)
                        .group("stained_glass_door_dyeing")
                        .criterion(hasItem(ModBlocks.GLASS_DOOR), conditionsFromItem(ModBlocks.GLASS_DOOR))
                        .criterion(hasItem(Items.YELLOW_DYE), conditionsFromItem(Items.YELLOW_DYE))
                        .offerTo(exporter);

                this.createShapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.YELLOW_STAINED_GLASS_TRAPDOOR, 1)
                        .input(ModBlocks.GLASS_TRAPDOOR).input(Items.YELLOW_DYE)
                        .group("stained_glass_trapdoor_dyeing")
                        .criterion(hasItem(ModBlocks.GLASS_TRAPDOOR), conditionsFromItem(ModBlocks.GLASS_TRAPDOOR))
                        .criterion(hasItem(Items.YELLOW_DYE), conditionsFromItem(Items.YELLOW_DYE))
                        .offerTo(exporter);

// Lime
                this.createShapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.LIME_STAINED_GLASS_DOOR, 1)
                        .input(ModBlocks.GLASS_DOOR).input(Items.LIME_DYE)
                        .group("stained_glass_door_dyeing")
                        .criterion(hasItem(ModBlocks.GLASS_DOOR), conditionsFromItem(ModBlocks.GLASS_DOOR))
                        .criterion(hasItem(Items.LIME_DYE), conditionsFromItem(Items.LIME_DYE))
                        .offerTo(exporter);

                this.createShapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.LIME_STAINED_GLASS_TRAPDOOR, 1)
                        .input(ModBlocks.GLASS_TRAPDOOR).input(Items.LIME_DYE)
                        .group("stained_glass_trapdoor_dyeing")
                        .criterion(hasItem(ModBlocks.GLASS_TRAPDOOR), conditionsFromItem(ModBlocks.GLASS_TRAPDOOR))
                        .criterion(hasItem(Items.LIME_DYE), conditionsFromItem(Items.LIME_DYE))
                        .offerTo(exporter);

// Pink
                this.createShapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PINK_STAINED_GLASS_DOOR, 1)
                        .input(ModBlocks.GLASS_DOOR).input(Items.PINK_DYE)
                        .group("stained_glass_door_dyeing")
                        .criterion(hasItem(ModBlocks.GLASS_DOOR), conditionsFromItem(ModBlocks.GLASS_DOOR))
                        .criterion(hasItem(Items.PINK_DYE), conditionsFromItem(Items.PINK_DYE))
                        .offerTo(exporter);

                this.createShapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PINK_STAINED_GLASS_TRAPDOOR, 1)
                        .input(ModBlocks.GLASS_TRAPDOOR).input(Items.PINK_DYE)
                        .group("stained_glass_trapdoor_dyeing")
                        .criterion(hasItem(ModBlocks.GLASS_TRAPDOOR), conditionsFromItem(ModBlocks.GLASS_TRAPDOOR))
                        .criterion(hasItem(Items.PINK_DYE), conditionsFromItem(Items.PINK_DYE))
                        .offerTo(exporter);

// Gray
                this.createShapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GRAY_STAINED_GLASS_DOOR, 1)
                        .input(ModBlocks.GLASS_DOOR).input(Items.GRAY_DYE)
                        .group("stained_glass_door_dyeing")
                        .criterion(hasItem(ModBlocks.GLASS_DOOR), conditionsFromItem(ModBlocks.GLASS_DOOR))
                        .criterion(hasItem(Items.GRAY_DYE), conditionsFromItem(Items.GRAY_DYE))
                        .offerTo(exporter);

                this.createShapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GRAY_STAINED_GLASS_TRAPDOOR, 1)
                        .input(ModBlocks.GLASS_TRAPDOOR).input(Items.GRAY_DYE)
                        .group("stained_glass_trapdoor_dyeing")
                        .criterion(hasItem(ModBlocks.GLASS_TRAPDOOR), conditionsFromItem(ModBlocks.GLASS_TRAPDOOR))
                        .criterion(hasItem(Items.GRAY_DYE), conditionsFromItem(Items.GRAY_DYE))
                        .offerTo(exporter);

// Light Gray
                this.createShapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.LIGHT_GRAY_STAINED_GLASS_DOOR, 1)
                        .input(ModBlocks.GLASS_DOOR).input(Items.LIGHT_GRAY_DYE)
                        .group("stained_glass_door_dyeing")
                        .criterion(hasItem(ModBlocks.GLASS_DOOR), conditionsFromItem(ModBlocks.GLASS_DOOR))
                        .criterion(hasItem(Items.LIGHT_GRAY_DYE), conditionsFromItem(Items.LIGHT_GRAY_DYE))
                        .offerTo(exporter);

                this.createShapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.LIGHT_GRAY_STAINED_GLASS_TRAPDOOR, 1)
                        .input(ModBlocks.GLASS_TRAPDOOR).input(Items.LIGHT_GRAY_DYE)
                        .group("stained_glass_trapdoor_dyeing")
                        .criterion(hasItem(ModBlocks.GLASS_TRAPDOOR), conditionsFromItem(ModBlocks.GLASS_TRAPDOOR))
                        .criterion(hasItem(Items.LIGHT_GRAY_DYE), conditionsFromItem(Items.LIGHT_GRAY_DYE))
                        .offerTo(exporter);

// Cyan
                this.createShapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CYAN_STAINED_GLASS_DOOR, 1)
                        .input(ModBlocks.GLASS_DOOR).input(Items.CYAN_DYE)
                        .group("stained_glass_door_dyeing")
                        .criterion(hasItem(ModBlocks.GLASS_DOOR), conditionsFromItem(ModBlocks.GLASS_DOOR))
                        .criterion(hasItem(Items.CYAN_DYE), conditionsFromItem(Items.CYAN_DYE))
                        .offerTo(exporter);

                this.createShapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CYAN_STAINED_GLASS_TRAPDOOR, 1)
                        .input(ModBlocks.GLASS_TRAPDOOR).input(Items.CYAN_DYE)
                        .group("stained_glass_trapdoor_dyeing")
                        .criterion(hasItem(ModBlocks.GLASS_TRAPDOOR), conditionsFromItem(ModBlocks.GLASS_TRAPDOOR))
                        .criterion(hasItem(Items.CYAN_DYE), conditionsFromItem(Items.CYAN_DYE))
                        .offerTo(exporter);

// Purple
                this.createShapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PURPLE_STAINED_GLASS_DOOR, 1)
                        .input(ModBlocks.GLASS_DOOR).input(Items.PURPLE_DYE)
                        .group("stained_glass_door_dyeing")
                        .criterion(hasItem(ModBlocks.GLASS_DOOR), conditionsFromItem(ModBlocks.GLASS_DOOR))
                        .criterion(hasItem(Items.PURPLE_DYE), conditionsFromItem(Items.PURPLE_DYE))
                        .offerTo(exporter);

                this.createShapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PURPLE_STAINED_GLASS_TRAPDOOR, 1)
                        .input(ModBlocks.GLASS_TRAPDOOR).input(Items.PURPLE_DYE)
                        .group("stained_glass_trapdoor_dyeing")
                        .criterion(hasItem(ModBlocks.GLASS_TRAPDOOR), conditionsFromItem(ModBlocks.GLASS_TRAPDOOR))
                        .criterion(hasItem(Items.PURPLE_DYE), conditionsFromItem(Items.PURPLE_DYE))
                        .offerTo(exporter);

// Blue
                this.createShapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.BLUE_STAINED_GLASS_DOOR, 1)
                        .input(ModBlocks.GLASS_DOOR).input(Items.BLUE_DYE)
                        .group("stained_glass_door_dyeing")
                        .criterion(hasItem(ModBlocks.GLASS_DOOR), conditionsFromItem(ModBlocks.GLASS_DOOR))
                        .criterion(hasItem(Items.BLUE_DYE), conditionsFromItem(Items.BLUE_DYE))
                        .offerTo(exporter);

                this.createShapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.BLUE_STAINED_GLASS_TRAPDOOR, 1)
                        .input(ModBlocks.GLASS_TRAPDOOR).input(Items.BLUE_DYE)
                        .group("stained_glass_trapdoor_dyeing")
                        .criterion(hasItem(ModBlocks.GLASS_TRAPDOOR), conditionsFromItem(ModBlocks.GLASS_TRAPDOOR))
                        .criterion(hasItem(Items.BLUE_DYE), conditionsFromItem(Items.BLUE_DYE))
                        .offerTo(exporter);

// Brown
                this.createShapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.BROWN_STAINED_GLASS_DOOR, 1)
                        .input(ModBlocks.GLASS_DOOR).input(Items.BROWN_DYE)
                        .group("stained_glass_door_dyeing")
                        .criterion(hasItem(ModBlocks.GLASS_DOOR), conditionsFromItem(ModBlocks.GLASS_DOOR))
                        .criterion(hasItem(Items.BROWN_DYE), conditionsFromItem(Items.BROWN_DYE))
                        .offerTo(exporter);

                this.createShapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.BROWN_STAINED_GLASS_TRAPDOOR, 1)
                        .input(ModBlocks.GLASS_TRAPDOOR).input(Items.BROWN_DYE)
                        .group("stained_glass_trapdoor_dyeing")
                        .criterion(hasItem(ModBlocks.GLASS_TRAPDOOR), conditionsFromItem(ModBlocks.GLASS_TRAPDOOR))
                        .criterion(hasItem(Items.BROWN_DYE), conditionsFromItem(Items.BROWN_DYE))
                        .offerTo(exporter);

// Green
                this.createShapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GREEN_STAINED_GLASS_DOOR, 1)
                        .input(ModBlocks.GLASS_DOOR).input(Items.GREEN_DYE)
                        .group("stained_glass_door_dyeing")
                        .criterion(hasItem(ModBlocks.GLASS_DOOR), conditionsFromItem(ModBlocks.GLASS_DOOR))
                        .criterion(hasItem(Items.GREEN_DYE), conditionsFromItem(Items.GREEN_DYE))
                        .offerTo(exporter);

                this.createShapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GREEN_STAINED_GLASS_TRAPDOOR, 1)
                        .input(ModBlocks.GLASS_TRAPDOOR).input(Items.GREEN_DYE)
                        .group("stained_glass_trapdoor_dyeing")
                        .criterion(hasItem(ModBlocks.GLASS_TRAPDOOR), conditionsFromItem(ModBlocks.GLASS_TRAPDOOR))
                        .criterion(hasItem(Items.GREEN_DYE), conditionsFromItem(Items.GREEN_DYE))
                        .offerTo(exporter);

// Red
                this.createShapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.RED_STAINED_GLASS_DOOR, 1)
                        .input(ModBlocks.GLASS_DOOR).input(Items.RED_DYE)
                        .group("stained_glass_door_dyeing")
                        .criterion(hasItem(ModBlocks.GLASS_DOOR), conditionsFromItem(ModBlocks.GLASS_DOOR))
                        .criterion(hasItem(Items.RED_DYE), conditionsFromItem(Items.RED_DYE))
                        .offerTo(exporter);

                this.createShapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.RED_STAINED_GLASS_TRAPDOOR, 1)
                        .input(ModBlocks.GLASS_TRAPDOOR).input(Items.RED_DYE)
                        .group("stained_glass_trapdoor_dyeing")
                        .criterion(hasItem(ModBlocks.GLASS_TRAPDOOR), conditionsFromItem(ModBlocks.GLASS_TRAPDOOR))
                        .criterion(hasItem(Items.RED_DYE), conditionsFromItem(Items.RED_DYE))
                        .offerTo(exporter);

// Black
                this.createShapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.BLACK_STAINED_GLASS_DOOR, 1)
                        .input(ModBlocks.GLASS_DOOR).input(Items.BLACK_DYE)
                        .group("stained_glass_door_dyeing")
                        .criterion(hasItem(ModBlocks.GLASS_DOOR), conditionsFromItem(ModBlocks.GLASS_DOOR))
                        .criterion(hasItem(Items.BLACK_DYE), conditionsFromItem(Items.BLACK_DYE))
                        .offerTo(exporter);

                this.createShapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.BLACK_STAINED_GLASS_TRAPDOOR, 1)
                        .input(ModBlocks.GLASS_TRAPDOOR).input(Items.BLACK_DYE)
                        .group("stained_glass_trapdoor_dyeing")
                        .criterion(hasItem(ModBlocks.GLASS_TRAPDOOR), conditionsFromItem(ModBlocks.GLASS_TRAPDOOR))
                        .criterion(hasItem(Items.BLACK_DYE), conditionsFromItem(Items.BLACK_DYE))
                        .offerTo(exporter);
            }
        };
    }


    @Override
    public String getName() {
        return "Supplementaries Recipes";
    }

    /**


    public static void offerStonecuttingRecipe(RecipeExporter exporter, RecipeCategory category, ItemConvertible output, ItemConvertible input) {
        offerStonecuttingRecipe(exporter, category, output, input, 1);
    }

    public static void offerStonecuttingRecipe(RecipeExporter exporter, RecipeCategory category, ItemConvertible output, ItemConvertible input, int count) {
        StonecuttingRecipeJsonBuilder var10000 = StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(new ItemConvertible[]{input}), category, output, count).criterion(hasItem(input), conditionsFromItem(input));
        String var10002 = convertBetween(output, input);
        var10000.offerTo(exporter,
                Identifier.of(
                        BunkerArsenal.MOD_ID,
                        var10002 + "_stonecutting"));
    }

    public static void offerSmelting(RecipeExporter exporter, List<ItemConvertible> inputs, RecipeCategory category, ItemConvertible output, float experience, int cookingTime, String group) {
        offerMultipleOptions(exporter, RecipeSerializer.SMELTING, SmeltingRecipe::new, inputs, category, output, experience, cookingTime, group, "_from_smelting");
    }

    public static void offerBlasting(RecipeExporter exporter, List<ItemConvertible> inputs, RecipeCategory category, ItemConvertible output, float experience, int cookingTime, String group) {
        offerMultipleOptions(exporter, RecipeSerializer.BLASTING, BlastingRecipe::new, inputs, category, output, experience, cookingTime, group, "_from_blasting");
    }

    public static <T extends AbstractCookingRecipe> void offerMultipleOptions(RecipeExporter exporter, RecipeSerializer<T> serializer, AbstractCookingRecipe.RecipeFactory<T> recipeFactory, List<ItemConvertible> inputs, RecipeCategory category, ItemConvertible output, float experience, int cookingTime, String group, String suffix) {
        for(ItemConvertible itemConvertible : inputs) {
            CookingRecipeJsonBuilder.create(Ingredient.ofItems(new ItemConvertible[]{itemConvertible}), category, output, experience, cookingTime, serializer, recipeFactory).group(group).criterion(hasItem(itemConvertible), conditionsFromItem(itemConvertible)).offerTo(
                    exporter,
                    Identifier.of(
                            BunkerArsenal.MOD_ID,
                            getItemPath(output) + suffix + "_" + getItemPath(itemConvertible)
                    )
            );
        }

    }

    public static void offerChestplateRecipe(RecipeExporter exporter, ItemConvertible output, ItemConvertible input1, ItemConvertible input2) {
        ShapedRecipeJsonBuilder.create(RecipeCategory.COMBAT, output)
                .input('X', input1)
                .input('A', input2)
                .pattern("A A")
                .pattern("AXA")
                .pattern("XXX")
                .criterion(hasItem(input1), conditionsFromItem(input1))
                .criterion(hasItem(input2), conditionsFromItem(input2))
                .offerTo(exporter);
    }
    public static void offerLeggingsRecipe(RecipeExporter exporter, ItemConvertible output, ItemConvertible input1, ItemConvertible input2) {
        ShapedRecipeJsonBuilder.create(RecipeCategory.COMBAT, output)
                .input('X', input1)
                .input('A', input2)
                .pattern("XXX")
                .pattern("A A")
                .pattern("A A")
                .criterion(hasItem(input1), conditionsFromItem(input1))
                .criterion(hasItem(input2), conditionsFromItem(input2))
                .offerTo(exporter);
    }
    public static void offerHelmetRecipe(RecipeExporter exporter, ItemConvertible output, ItemConvertible input1, ItemConvertible input2) {
        ShapedRecipeJsonBuilder.create(RecipeCategory.COMBAT, output)
                .input('X', input1)
                .input('A', input2)
                .pattern("XXX")
                .pattern("A A")
                .criterion(hasItem(input1), conditionsFromItem(input1))
                .criterion(hasItem(input2), conditionsFromItem(input2))
                .offerTo(exporter);
    }
    public static void offerBootRecipe(RecipeExporter exporter, ItemConvertible output, ItemConvertible input1, ItemConvertible input2) {
        ShapedRecipeJsonBuilder.create(RecipeCategory.COMBAT, output)
                .input('X', input1)
                .input('A', input2)
                .pattern("A A")
                .pattern("X X")
                .criterion(hasItem(input1), conditionsFromItem(input1))
                .criterion(hasItem(input2), conditionsFromItem(input2))
                .offerTo(exporter);
    }
    public static void offerArmorPlateRecipe(RecipeExporter exporter, ItemConvertible output, ItemConvertible input) {
        ShapedRecipeJsonBuilder.create(RecipeCategory.COMBAT, output, 2)
                .input('A', input)
                .input('X', ModItems.LEATHER_STRIP)
                .pattern(" A ")
                .pattern("XAX")
                .pattern(" A ")
                .criterion(hasItem(input), conditionsFromItem(input))
                .offerTo(exporter);
    }

    public static void offerTongToItemRecipe(RecipeExporter exporter, RecipeCategory recipeCategory, ItemConvertible output, ItemConvertible input) {
        ShapelessRecipeJsonBuilder.create(recipeCategory, output, 1)
                .input(input)
                .criterion(hasItem(input), conditionsFromItem(input))
                .offerTo(exporter);

        offerItemToTongRecipe(exporter, recipeCategory, input, output);
    }

    public static void offerItemToTongRecipe(RecipeExporter exporter, RecipeCategory recipeCategory, ItemConvertible output, ItemConvertible input) {
        ShapedRecipeJsonBuilder.create(recipeCategory, output, 1)
                .input('A', input)
                .input('X', ModItems.SMITHING_TONGS)
                .pattern(" A")
                .pattern("X ")
                .criterion(hasItem(input), conditionsFromItem(input))
                .offerTo(exporter);
    }
    public static void offerSignRecipe(RecipeExporter exporter, ItemConvertible output, ItemConvertible input) {
        ShapedRecipeJsonBuilder.create(RecipeCategory.DECORATIONS, output, 3)
                .group("wooden_sign")
                .input('#', input)
                .input('X', Items.STICK)
                .pattern("###")
                .pattern("###")
                .pattern(" X ")
                .criterion("has_stripped_logs", conditionsFromItem(input))
                .offerTo(exporter);
    }
     **/
}
