package net.alphaxe.supplementaries.datagen;

import net.alphaxe.supplementaries.block.ModBlocks;
import net.alphaxe.supplementaries.util.ModTags;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.block.Block;
import net.minecraft.item.Items;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.ItemTags;

import java.util.concurrent.CompletableFuture;

public class ModItemTagProvider extends FabricTagProvider.ItemTagProvider {
    public ModItemTagProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> completableFuture) {
        super(output, completableFuture);
    }

    @Override
    protected void configure(RegistryWrapper.WrapperLookup wrapperLookup) {

        valueLookupBuilder(ModTags.Items.ENCHANTABLE_BOOKS)
                .add(Items.BOOK);

        valueLookupBuilder(ItemTags.DOORS)
                .add(ModBlocks.GLASS_DOOR.asItem())
                .add(ModBlocks.WHITE_STAINED_GLASS_DOOR.asItem())
                .add(ModBlocks.ORANGE_STAINED_GLASS_DOOR.asItem())
                .add(ModBlocks.MAGENTA_STAINED_GLASS_DOOR.asItem())
                .add(ModBlocks.LIGHT_BLUE_STAINED_GLASS_DOOR.asItem())
                .add(ModBlocks.YELLOW_STAINED_GLASS_DOOR.asItem())
                .add(ModBlocks.LIME_STAINED_GLASS_DOOR.asItem())
                .add(ModBlocks.PINK_STAINED_GLASS_DOOR.asItem())
                .add(ModBlocks.GRAY_STAINED_GLASS_DOOR.asItem())
                .add(ModBlocks.LIGHT_GRAY_STAINED_GLASS_DOOR.asItem())
                .add(ModBlocks.CYAN_STAINED_GLASS_DOOR.asItem())
                .add(ModBlocks.PURPLE_STAINED_GLASS_DOOR.asItem())
                .add(ModBlocks.BLUE_STAINED_GLASS_DOOR.asItem())
                .add(ModBlocks.BROWN_STAINED_GLASS_DOOR.asItem())
                .add(ModBlocks.GREEN_STAINED_GLASS_DOOR.asItem())
                .add(ModBlocks.RED_STAINED_GLASS_DOOR.asItem())
                .add(ModBlocks.BLACK_STAINED_GLASS_DOOR.asItem());

        valueLookupBuilder(ModTags.Items.GLASS_DOORS)
                .add(ModBlocks.GLASS_DOOR.asItem())
                .add(ModBlocks.WHITE_STAINED_GLASS_DOOR.asItem())
                .add(ModBlocks.ORANGE_STAINED_GLASS_DOOR.asItem())
                .add(ModBlocks.MAGENTA_STAINED_GLASS_DOOR.asItem())
                .add(ModBlocks.LIGHT_BLUE_STAINED_GLASS_DOOR.asItem())
                .add(ModBlocks.YELLOW_STAINED_GLASS_DOOR.asItem())
                .add(ModBlocks.LIME_STAINED_GLASS_DOOR.asItem())
                .add(ModBlocks.PINK_STAINED_GLASS_DOOR.asItem())
                .add(ModBlocks.GRAY_STAINED_GLASS_DOOR.asItem())
                .add(ModBlocks.LIGHT_GRAY_STAINED_GLASS_DOOR.asItem())
                .add(ModBlocks.CYAN_STAINED_GLASS_DOOR.asItem())
                .add(ModBlocks.PURPLE_STAINED_GLASS_DOOR.asItem())
                .add(ModBlocks.BLUE_STAINED_GLASS_DOOR.asItem())
                .add(ModBlocks.BROWN_STAINED_GLASS_DOOR.asItem())
                .add(ModBlocks.GREEN_STAINED_GLASS_DOOR.asItem())
                .add(ModBlocks.RED_STAINED_GLASS_DOOR.asItem())
                .add(ModBlocks.BLACK_STAINED_GLASS_DOOR.asItem());

        valueLookupBuilder(ItemTags.TRAPDOORS)
                .add(ModBlocks.GLASS_TRAPDOOR.asItem())
                .add(ModBlocks.WHITE_STAINED_GLASS_TRAPDOOR.asItem())
                .add(ModBlocks.ORANGE_STAINED_GLASS_TRAPDOOR.asItem())
                .add(ModBlocks.MAGENTA_STAINED_GLASS_TRAPDOOR.asItem())
                .add(ModBlocks.LIGHT_BLUE_STAINED_GLASS_TRAPDOOR.asItem())
                .add(ModBlocks.YELLOW_STAINED_GLASS_TRAPDOOR.asItem())
                .add(ModBlocks.LIME_STAINED_GLASS_TRAPDOOR.asItem())
                .add(ModBlocks.PINK_STAINED_GLASS_TRAPDOOR.asItem())
                .add(ModBlocks.GRAY_STAINED_GLASS_TRAPDOOR.asItem())
                .add(ModBlocks.LIGHT_GRAY_STAINED_GLASS_TRAPDOOR.asItem())
                .add(ModBlocks.CYAN_STAINED_GLASS_TRAPDOOR.asItem())
                .add(ModBlocks.PURPLE_STAINED_GLASS_TRAPDOOR.asItem())
                .add(ModBlocks.BLUE_STAINED_GLASS_TRAPDOOR.asItem())
                .add(ModBlocks.BROWN_STAINED_GLASS_TRAPDOOR.asItem())
                .add(ModBlocks.GREEN_STAINED_GLASS_TRAPDOOR.asItem())
                .add(ModBlocks.RED_STAINED_GLASS_TRAPDOOR.asItem())
                .add(ModBlocks.BLACK_STAINED_GLASS_TRAPDOOR.asItem());

        valueLookupBuilder(ModTags.Items.GLASS_TRAPDOORS)
                .add(ModBlocks.GLASS_TRAPDOOR.asItem())
                .add(ModBlocks.WHITE_STAINED_GLASS_TRAPDOOR.asItem())
                .add(ModBlocks.ORANGE_STAINED_GLASS_TRAPDOOR.asItem())
                .add(ModBlocks.MAGENTA_STAINED_GLASS_TRAPDOOR.asItem())
                .add(ModBlocks.LIGHT_BLUE_STAINED_GLASS_TRAPDOOR.asItem())
                .add(ModBlocks.YELLOW_STAINED_GLASS_TRAPDOOR.asItem())
                .add(ModBlocks.LIME_STAINED_GLASS_TRAPDOOR.asItem())
                .add(ModBlocks.PINK_STAINED_GLASS_TRAPDOOR.asItem())
                .add(ModBlocks.GRAY_STAINED_GLASS_TRAPDOOR.asItem())
                .add(ModBlocks.LIGHT_GRAY_STAINED_GLASS_TRAPDOOR.asItem())
                .add(ModBlocks.CYAN_STAINED_GLASS_TRAPDOOR.asItem())
                .add(ModBlocks.PURPLE_STAINED_GLASS_TRAPDOOR.asItem())
                .add(ModBlocks.BLUE_STAINED_GLASS_TRAPDOOR.asItem())
                .add(ModBlocks.BROWN_STAINED_GLASS_TRAPDOOR.asItem())
                .add(ModBlocks.GREEN_STAINED_GLASS_TRAPDOOR.asItem())
                .add(ModBlocks.RED_STAINED_GLASS_TRAPDOOR.asItem())
                .add(ModBlocks.BLACK_STAINED_GLASS_TRAPDOOR.asItem());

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

        for (Block block : terracottaStairs) {
            valueLookupBuilder(ItemTags.STAIRS).add(block.asItem());
        }

        for (Block block : terracottaSlabs) {
            valueLookupBuilder(ItemTags.SLABS).add(block.asItem());
        }
    }
}
