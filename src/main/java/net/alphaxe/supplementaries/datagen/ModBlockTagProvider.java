package net.alphaxe.supplementaries.datagen;

import net.alphaxe.supplementaries.block.ModBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.block.Block;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.BlockTags;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagProvider extends FabricTagProvider.BlockTagProvider {
    public ModBlockTagProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected void configure(RegistryWrapper.WrapperLookup wrapperLookup) {

        valueLookupBuilder(BlockTags.REPLACEABLE_BY_TREES)
                .add(ModBlocks.CAVE_ROOT);

        valueLookupBuilder(BlockTags.AXE_MINEABLE)
                .add(ModBlocks.CAVE_ROOT);

        valueLookupBuilder(BlockTags.SWORD_EFFICIENT)
                .add(ModBlocks.CAVE_ROOT);

        valueLookupBuilder(BlockTags.MANGROVE_ROOTS_CAN_GROW_THROUGH)
                .add(ModBlocks.CAVE_ROOT);


        valueLookupBuilder(BlockTags.DOORS)
                .add(ModBlocks.GLASS_DOOR)
                .add(ModBlocks.WHITE_STAINED_GLASS_DOOR)
                .add(ModBlocks.ORANGE_STAINED_GLASS_DOOR)
                .add(ModBlocks.MAGENTA_STAINED_GLASS_DOOR)
                .add(ModBlocks.LIGHT_BLUE_STAINED_GLASS_DOOR)
                .add(ModBlocks.YELLOW_STAINED_GLASS_DOOR)
                .add(ModBlocks.LIME_STAINED_GLASS_DOOR)
                .add(ModBlocks.PINK_STAINED_GLASS_DOOR)
                .add(ModBlocks.GRAY_STAINED_GLASS_DOOR)
                .add(ModBlocks.LIGHT_GRAY_STAINED_GLASS_DOOR)
                .add(ModBlocks.CYAN_STAINED_GLASS_DOOR)
                .add(ModBlocks.PURPLE_STAINED_GLASS_DOOR)
                .add(ModBlocks.BLUE_STAINED_GLASS_DOOR)
                .add(ModBlocks.BROWN_STAINED_GLASS_DOOR)
                .add(ModBlocks.GREEN_STAINED_GLASS_DOOR)
                .add(ModBlocks.RED_STAINED_GLASS_DOOR)
                .add(ModBlocks.BLACK_STAINED_GLASS_DOOR);

        valueLookupBuilder(BlockTags.TRAPDOORS)
                .add(ModBlocks.GLASS_TRAPDOOR)
                .add(ModBlocks.WHITE_STAINED_GLASS_TRAPDOOR)
                .add(ModBlocks.ORANGE_STAINED_GLASS_TRAPDOOR)
                .add(ModBlocks.MAGENTA_STAINED_GLASS_TRAPDOOR)
                .add(ModBlocks.LIGHT_BLUE_STAINED_GLASS_TRAPDOOR)
                .add(ModBlocks.YELLOW_STAINED_GLASS_TRAPDOOR)
                .add(ModBlocks.LIME_STAINED_GLASS_TRAPDOOR)
                .add(ModBlocks.PINK_STAINED_GLASS_TRAPDOOR)
                .add(ModBlocks.GRAY_STAINED_GLASS_TRAPDOOR)
                .add(ModBlocks.LIGHT_GRAY_STAINED_GLASS_TRAPDOOR)
                .add(ModBlocks.CYAN_STAINED_GLASS_TRAPDOOR)
                .add(ModBlocks.PURPLE_STAINED_GLASS_TRAPDOOR)
                .add(ModBlocks.BLUE_STAINED_GLASS_TRAPDOOR)
                .add(ModBlocks.BROWN_STAINED_GLASS_TRAPDOOR)
                .add(ModBlocks.GREEN_STAINED_GLASS_TRAPDOOR)
                .add(ModBlocks.RED_STAINED_GLASS_TRAPDOOR)
                .add(ModBlocks.BLACK_STAINED_GLASS_TRAPDOOR);

        valueLookupBuilder(BlockTags.PICKAXE_MINEABLE)
                .add(ModBlocks.FIRESHELF)
                .add(ModBlocks.INFUSED_FIRESHELF)
                .add(ModBlocks.GLOWING_INFUSED_FIRESHELF)
                .add(ModBlocks.MARINESHELF)
                .add(ModBlocks.INFUSED_MARINESHELF)
                .add(ModBlocks.GLOWING_INFUSED_MARINESHELF);

        Block[] terracottaBricks = {
                ModBlocks.TERRACOTTA_BRICKS,
                ModBlocks.CHISELED_TERRACOTTA_BRICKS,
                ModBlocks.TERRACOTTA_BRICK_STAIR,
                ModBlocks.TERRACOTTA_BRICK_SLAB,

                ModBlocks.RED_TERRACOTTA_BRICKS,
                ModBlocks.CHISELED_RED_TERRACOTTA_BRICKS,
                ModBlocks.RED_TERRACOTTA_BRICK_STAIR,
                ModBlocks.RED_TERRACOTTA_BRICK_SLAB,

                ModBlocks.WHITE_TERRACOTTA_BRICKS,
                ModBlocks.CHISELED_WHITE_TERRACOTTA_BRICKS,
                ModBlocks.WHITE_TERRACOTTA_BRICK_STAIR,
                ModBlocks.WHITE_TERRACOTTA_BRICK_SLAB,

                ModBlocks.LIGHT_GRAY_TERRACOTTA_BRICKS,
                ModBlocks.CHISELED_LIGHT_GRAY_TERRACOTTA_BRICKS,
                ModBlocks.LIGHT_GRAY_TERRACOTTA_BRICK_STAIR,
                ModBlocks.LIGHT_GRAY_TERRACOTTA_BRICK_SLAB,

                ModBlocks.GRAY_TERRACOTTA_BRICKS,
                ModBlocks.CHISELED_GRAY_TERRACOTTA_BRICKS,
                ModBlocks.GRAY_TERRACOTTA_BRICK_STAIR,
                ModBlocks.GRAY_TERRACOTTA_BRICK_SLAB,

                ModBlocks.BLACK_TERRACOTTA_BRICKS,
                ModBlocks.CHISELED_BLACK_TERRACOTTA_BRICKS,
                ModBlocks.BLACK_TERRACOTTA_BRICK_STAIR,
                ModBlocks.BLACK_TERRACOTTA_BRICK_SLAB,

                ModBlocks.BROWN_TERRACOTTA_BRICKS,
                ModBlocks.CHISELED_BROWN_TERRACOTTA_BRICKS,
                ModBlocks.BROWN_TERRACOTTA_BRICK_STAIR,
                ModBlocks.BROWN_TERRACOTTA_BRICK_SLAB,

                ModBlocks.ORANGE_TERRACOTTA_BRICKS,
                ModBlocks.CHISELED_ORANGE_TERRACOTTA_BRICKS,
                ModBlocks.ORANGE_TERRACOTTA_BRICK_STAIR,
                ModBlocks.ORANGE_TERRACOTTA_BRICK_SLAB,

                ModBlocks.YELLOW_TERRACOTTA_BRICKS,
                ModBlocks.CHISELED_YELLOW_TERRACOTTA_BRICKS,
                ModBlocks.YELLOW_TERRACOTTA_BRICK_STAIR,
                ModBlocks.YELLOW_TERRACOTTA_BRICK_SLAB,

                ModBlocks.LIME_TERRACOTTA_BRICKS,
                ModBlocks.CHISELED_LIME_TERRACOTTA_BRICKS,
                ModBlocks.LIME_TERRACOTTA_BRICK_STAIR,
                ModBlocks.LIME_TERRACOTTA_BRICK_SLAB,

                ModBlocks.GREEN_TERRACOTTA_BRICKS,
                ModBlocks.CHISELED_GREEN_TERRACOTTA_BRICKS,
                ModBlocks.GREEN_TERRACOTTA_BRICK_STAIR,
                ModBlocks.GREEN_TERRACOTTA_BRICK_SLAB,

                ModBlocks.CYAN_TERRACOTTA_BRICKS,
                ModBlocks.CHISELED_CYAN_TERRACOTTA_BRICKS,
                ModBlocks.CYAN_TERRACOTTA_BRICK_STAIR,
                ModBlocks.CYAN_TERRACOTTA_BRICK_SLAB,

                ModBlocks.LIGHT_BLUE_TERRACOTTA_BRICKS,
                ModBlocks.CHISELED_LIGHT_BLUE_TERRACOTTA_BRICKS,
                ModBlocks.LIGHT_BLUE_TERRACOTTA_BRICK_STAIR,
                ModBlocks.LIGHT_BLUE_TERRACOTTA_BRICK_SLAB,

                ModBlocks.BLUE_TERRACOTTA_BRICKS,
                ModBlocks.CHISELED_BLUE_TERRACOTTA_BRICKS,
                ModBlocks.BLUE_TERRACOTTA_BRICK_STAIR,
                ModBlocks.BLUE_TERRACOTTA_BRICK_SLAB,

                ModBlocks.PURPLE_TERRACOTTA_BRICKS,
                ModBlocks.CHISELED_PURPLE_TERRACOTTA_BRICKS,
                ModBlocks.PURPLE_TERRACOTTA_BRICK_STAIR,
                ModBlocks.PURPLE_TERRACOTTA_BRICK_SLAB,

                ModBlocks.PINK_TERRACOTTA_BRICKS,
                ModBlocks.CHISELED_PINK_TERRACOTTA_BRICKS,
                ModBlocks.PINK_TERRACOTTA_BRICK_STAIR,
                ModBlocks.PINK_TERRACOTTA_BRICK_SLAB,

                ModBlocks.MAGENTA_TERRACOTTA_BRICKS,
                ModBlocks.CHISELED_MAGENTA_TERRACOTTA_BRICKS,
                ModBlocks.MAGENTA_TERRACOTTA_BRICK_STAIR,
                ModBlocks.MAGENTA_TERRACOTTA_BRICK_SLAB
        };

        for (Block block : terracottaBricks) {
            valueLookupBuilder(BlockTags.PICKAXE_MINEABLE).add(block);
        }
        Block[] terracottaStairs = {
                ModBlocks.RED_TERRACOTTA_BRICK_STAIR,
                ModBlocks.TERRACOTTA_BRICK_STAIR,
                ModBlocks.WHITE_TERRACOTTA_BRICK_STAIR,
                ModBlocks.LIGHT_GRAY_TERRACOTTA_BRICK_STAIR,
                ModBlocks.GRAY_TERRACOTTA_BRICK_STAIR,
                ModBlocks.BLACK_TERRACOTTA_BRICK_STAIR,
                ModBlocks.BROWN_TERRACOTTA_BRICK_STAIR,
                ModBlocks.ORANGE_TERRACOTTA_BRICK_STAIR,
                ModBlocks.YELLOW_TERRACOTTA_BRICK_STAIR,
                ModBlocks.LIME_TERRACOTTA_BRICK_STAIR,
                ModBlocks.GREEN_TERRACOTTA_BRICK_STAIR,
                ModBlocks.CYAN_TERRACOTTA_BRICK_STAIR,
                ModBlocks.LIGHT_BLUE_TERRACOTTA_BRICK_STAIR,
                ModBlocks.BLUE_TERRACOTTA_BRICK_STAIR,
                ModBlocks.PURPLE_TERRACOTTA_BRICK_STAIR,
                ModBlocks.PINK_TERRACOTTA_BRICK_STAIR,
                ModBlocks.MAGENTA_TERRACOTTA_BRICK_STAIR
        };

        for (Block block : terracottaStairs) {
            valueLookupBuilder(BlockTags.STAIRS).add(block);
        }



        Block[] terracottaSlabs = {
                ModBlocks.RED_TERRACOTTA_BRICK_SLAB,
                ModBlocks.TERRACOTTA_BRICK_SLAB,
                ModBlocks.WHITE_TERRACOTTA_BRICK_SLAB,
                ModBlocks.LIGHT_GRAY_TERRACOTTA_BRICK_SLAB,
                ModBlocks.GRAY_TERRACOTTA_BRICK_SLAB,
                ModBlocks.BLACK_TERRACOTTA_BRICK_SLAB,
                ModBlocks.BROWN_TERRACOTTA_BRICK_SLAB,
                ModBlocks.ORANGE_TERRACOTTA_BRICK_SLAB,
                ModBlocks.YELLOW_TERRACOTTA_BRICK_SLAB,
                ModBlocks.LIME_TERRACOTTA_BRICK_SLAB,
                ModBlocks.GREEN_TERRACOTTA_BRICK_SLAB,
                ModBlocks.CYAN_TERRACOTTA_BRICK_SLAB,
                ModBlocks.LIGHT_BLUE_TERRACOTTA_BRICK_SLAB,
                ModBlocks.BLUE_TERRACOTTA_BRICK_SLAB,
                ModBlocks.PURPLE_TERRACOTTA_BRICK_SLAB,
                ModBlocks.PINK_TERRACOTTA_BRICK_SLAB,
                ModBlocks.MAGENTA_TERRACOTTA_BRICK_SLAB
        };

        for (Block block : terracottaSlabs) {
            valueLookupBuilder(BlockTags.SLABS).add(block);
        }

        valueLookupBuilder(BlockTags.AXE_MINEABLE)
                .add(ModBlocks.CHANDELIER)
                .add(ModBlocks.SOUL_CHANDELIER)
                .add(ModBlocks.COPPER_CHANDELIER);

    }
}
