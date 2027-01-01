package net.alphaxe.supplementaries.datagen;


import net.alphaxe.supplementaries.block.ModBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootTableProvider;
import net.minecraft.block.Block;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.loot.LootPool;
import net.minecraft.loot.LootTable;
import net.minecraft.loot.entry.ItemEntry;
import net.minecraft.loot.entry.LeafEntry;
import net.minecraft.loot.function.ApplyBonusLootFunction;
import net.minecraft.loot.function.SetCountLootFunction;
import net.minecraft.loot.provider.number.ConstantLootNumberProvider;
import net.minecraft.loot.provider.number.UniformLootNumberProvider;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryWrapper;

import java.util.concurrent.CompletableFuture;

public class ModLootTableProvider extends FabricBlockLootTableProvider {
    public ModLootTableProvider(FabricDataOutput dataOutput, CompletableFuture<RegistryWrapper.WrapperLookup> registryLookup) {
        super(dataOutput, registryLookup);
    }

    @Override
    public void generate() {
        RegistryWrapper.Impl<Enchantment> impl = this.registries.getOrThrow(RegistryKeys.ENCHANTMENT);

        addDrop(ModBlocks.FIRESHELF, block -> drops(block, Items.BOOK, ConstantLootNumberProvider.create(3.0F)));
        addDrop(ModBlocks.INFUSED_FIRESHELF, block -> drops(block, Items.BOOK, ConstantLootNumberProvider.create(3.0F)));
        addDrop(ModBlocks.GLOWING_INFUSED_FIRESHELF, block -> drops(block, Items.BOOK, ConstantLootNumberProvider.create(3.0F)));
        addDrop(ModBlocks.MARINESHELF, block -> drops(block, Items.BOOK, ConstantLootNumberProvider.create(3.0F)));
        addDrop(ModBlocks.INFUSED_MARINESHELF, block -> drops(block, Items.BOOK, ConstantLootNumberProvider.create(3.0F)));
        addDrop(ModBlocks.GLOWING_INFUSED_MARINESHELF, block -> drops(block, Items.BOOK, ConstantLootNumberProvider.create(3.0F)));

        addDrop(ModBlocks.CAVE_ROOT, dropsWithShears(ModBlocks.CAVE_ROOT));

        addDrop(ModBlocks.SOUL_CHANDELIER);
        addDrop(ModBlocks.CHANDELIER);
        addDrop(ModBlocks.COPPER_CHANDELIER);

        addDrop(ModBlocks.TERRACOTTA_BRICKS);
        addDrop(ModBlocks.CHISELED_TERRACOTTA_BRICKS);
        addDrop(ModBlocks.TERRACOTTA_BRICK_STAIR);
        addDrop(ModBlocks.TERRACOTTA_BRICK_SLAB, slabDrops(ModBlocks.TERRACOTTA_BRICK_SLAB));

        addDrop(ModBlocks.RED_TERRACOTTA_BRICKS);
        addDrop(ModBlocks.CHISELED_RED_TERRACOTTA_BRICKS);
        addDrop(ModBlocks.RED_TERRACOTTA_BRICK_STAIR);
        addDrop(ModBlocks.RED_TERRACOTTA_BRICK_SLAB, slabDrops(ModBlocks.RED_TERRACOTTA_BRICK_SLAB));

        addDrop(ModBlocks.WHITE_TERRACOTTA_BRICKS);
        addDrop(ModBlocks.CHISELED_WHITE_TERRACOTTA_BRICKS);
        addDrop(ModBlocks.WHITE_TERRACOTTA_BRICK_STAIR);
        addDrop(ModBlocks.WHITE_TERRACOTTA_BRICK_SLAB, slabDrops(ModBlocks.WHITE_TERRACOTTA_BRICK_SLAB));

        addDrop(ModBlocks.LIGHT_GRAY_TERRACOTTA_BRICKS);
        addDrop(ModBlocks.CHISELED_LIGHT_GRAY_TERRACOTTA_BRICKS);
        addDrop(ModBlocks.LIGHT_GRAY_TERRACOTTA_BRICK_STAIR);
        addDrop(ModBlocks.LIGHT_GRAY_TERRACOTTA_BRICK_SLAB, slabDrops(ModBlocks.LIGHT_GRAY_TERRACOTTA_BRICK_SLAB));

        addDrop(ModBlocks.GRAY_TERRACOTTA_BRICKS);
        addDrop(ModBlocks.CHISELED_GRAY_TERRACOTTA_BRICKS);
        addDrop(ModBlocks.GRAY_TERRACOTTA_BRICK_STAIR);
        addDrop(ModBlocks.GRAY_TERRACOTTA_BRICK_SLAB, slabDrops(ModBlocks.GRAY_TERRACOTTA_BRICK_SLAB));

        addDrop(ModBlocks.BLACK_TERRACOTTA_BRICKS);
        addDrop(ModBlocks.CHISELED_BLACK_TERRACOTTA_BRICKS);
        addDrop(ModBlocks.BLACK_TERRACOTTA_BRICK_STAIR);
        addDrop(ModBlocks.BLACK_TERRACOTTA_BRICK_SLAB, slabDrops(ModBlocks.BLACK_TERRACOTTA_BRICK_SLAB));

        addDrop(ModBlocks.BROWN_TERRACOTTA_BRICKS);
        addDrop(ModBlocks.CHISELED_BROWN_TERRACOTTA_BRICKS);
        addDrop(ModBlocks.BROWN_TERRACOTTA_BRICK_STAIR);
        addDrop(ModBlocks.BROWN_TERRACOTTA_BRICK_SLAB, slabDrops(ModBlocks.BROWN_TERRACOTTA_BRICK_SLAB));

        addDrop(ModBlocks.ORANGE_TERRACOTTA_BRICKS);
        addDrop(ModBlocks.CHISELED_ORANGE_TERRACOTTA_BRICKS);
        addDrop(ModBlocks.ORANGE_TERRACOTTA_BRICK_STAIR);
        addDrop(ModBlocks.ORANGE_TERRACOTTA_BRICK_SLAB, slabDrops(ModBlocks.ORANGE_TERRACOTTA_BRICK_SLAB));

        addDrop(ModBlocks.YELLOW_TERRACOTTA_BRICKS);
        addDrop(ModBlocks.CHISELED_YELLOW_TERRACOTTA_BRICKS);
        addDrop(ModBlocks.YELLOW_TERRACOTTA_BRICK_STAIR);
        addDrop(ModBlocks.YELLOW_TERRACOTTA_BRICK_SLAB, slabDrops(ModBlocks.YELLOW_TERRACOTTA_BRICK_SLAB));

        addDrop(ModBlocks.LIME_TERRACOTTA_BRICKS);
        addDrop(ModBlocks.CHISELED_LIME_TERRACOTTA_BRICKS);
        addDrop(ModBlocks.LIME_TERRACOTTA_BRICK_STAIR);
        addDrop(ModBlocks.LIME_TERRACOTTA_BRICK_SLAB, slabDrops(ModBlocks.LIME_TERRACOTTA_BRICK_SLAB));

        addDrop(ModBlocks.GREEN_TERRACOTTA_BRICKS);
        addDrop(ModBlocks.CHISELED_GREEN_TERRACOTTA_BRICKS);
        addDrop(ModBlocks.GREEN_TERRACOTTA_BRICK_STAIR);
        addDrop(ModBlocks.GREEN_TERRACOTTA_BRICK_SLAB, slabDrops(ModBlocks.GREEN_TERRACOTTA_BRICK_SLAB));

        addDrop(ModBlocks.CYAN_TERRACOTTA_BRICKS);
        addDrop(ModBlocks.CHISELED_CYAN_TERRACOTTA_BRICKS);
        addDrop(ModBlocks.CYAN_TERRACOTTA_BRICK_STAIR);
        addDrop(ModBlocks.CYAN_TERRACOTTA_BRICK_SLAB, slabDrops(ModBlocks.CYAN_TERRACOTTA_BRICK_SLAB));

        addDrop(ModBlocks.LIGHT_BLUE_TERRACOTTA_BRICKS);
        addDrop(ModBlocks.CHISELED_LIGHT_BLUE_TERRACOTTA_BRICKS);
        addDrop(ModBlocks.LIGHT_BLUE_TERRACOTTA_BRICK_STAIR);
        addDrop(ModBlocks.LIGHT_BLUE_TERRACOTTA_BRICK_SLAB, slabDrops(ModBlocks.LIGHT_BLUE_TERRACOTTA_BRICK_SLAB));

        addDrop(ModBlocks.BLUE_TERRACOTTA_BRICKS);
        addDrop(ModBlocks.CHISELED_BLUE_TERRACOTTA_BRICKS);
        addDrop(ModBlocks.BLUE_TERRACOTTA_BRICK_STAIR);
        addDrop(ModBlocks.BLUE_TERRACOTTA_BRICK_SLAB, slabDrops(ModBlocks.BLUE_TERRACOTTA_BRICK_SLAB));

        addDrop(ModBlocks.PURPLE_TERRACOTTA_BRICKS);
        addDrop(ModBlocks.CHISELED_PURPLE_TERRACOTTA_BRICKS);
        addDrop(ModBlocks.PURPLE_TERRACOTTA_BRICK_STAIR);
        addDrop(ModBlocks.PURPLE_TERRACOTTA_BRICK_SLAB, slabDrops(ModBlocks.PURPLE_TERRACOTTA_BRICK_SLAB));

        addDrop(ModBlocks.PINK_TERRACOTTA_BRICKS);
        addDrop(ModBlocks.CHISELED_PINK_TERRACOTTA_BRICKS);
        addDrop(ModBlocks.PINK_TERRACOTTA_BRICK_STAIR);
        addDrop(ModBlocks.PINK_TERRACOTTA_BRICK_SLAB, slabDrops(ModBlocks.PINK_TERRACOTTA_BRICK_SLAB));

        addDrop(ModBlocks.MAGENTA_TERRACOTTA_BRICKS);
        addDrop(ModBlocks.CHISELED_MAGENTA_TERRACOTTA_BRICKS);
        addDrop(ModBlocks.MAGENTA_TERRACOTTA_BRICK_STAIR);
        addDrop(ModBlocks.MAGENTA_TERRACOTTA_BRICK_SLAB, slabDrops(ModBlocks.MAGENTA_TERRACOTTA_BRICK_SLAB));

        addDoorDropWithSilkTouch(ModBlocks.GLASS_DOOR);
        addDropWithSilkTouch(ModBlocks.GLASS_TRAPDOOR);

        addDoorDropWithSilkTouch(ModBlocks.WHITE_STAINED_GLASS_DOOR);
        addDropWithSilkTouch(ModBlocks.WHITE_STAINED_GLASS_TRAPDOOR);

        addDoorDropWithSilkTouch(ModBlocks.ORANGE_STAINED_GLASS_DOOR);
        addDropWithSilkTouch(ModBlocks.ORANGE_STAINED_GLASS_TRAPDOOR);

        addDoorDropWithSilkTouch(ModBlocks.MAGENTA_STAINED_GLASS_DOOR);
        addDropWithSilkTouch(ModBlocks.MAGENTA_STAINED_GLASS_TRAPDOOR);

        addDoorDropWithSilkTouch(ModBlocks.LIGHT_BLUE_STAINED_GLASS_DOOR);
        addDropWithSilkTouch(ModBlocks.LIGHT_BLUE_STAINED_GLASS_TRAPDOOR);

        addDoorDropWithSilkTouch(ModBlocks.YELLOW_STAINED_GLASS_DOOR);
        addDropWithSilkTouch(ModBlocks.YELLOW_STAINED_GLASS_TRAPDOOR);

        addDoorDropWithSilkTouch(ModBlocks.LIME_STAINED_GLASS_DOOR);
        addDropWithSilkTouch(ModBlocks.LIME_STAINED_GLASS_TRAPDOOR);

        addDoorDropWithSilkTouch(ModBlocks.PINK_STAINED_GLASS_DOOR);
        addDropWithSilkTouch(ModBlocks.PINK_STAINED_GLASS_TRAPDOOR);

        addDoorDropWithSilkTouch(ModBlocks.GRAY_STAINED_GLASS_DOOR);
        addDropWithSilkTouch(ModBlocks.GRAY_STAINED_GLASS_TRAPDOOR);

        addDoorDropWithSilkTouch(ModBlocks.LIGHT_GRAY_STAINED_GLASS_DOOR);
        addDropWithSilkTouch(ModBlocks.LIGHT_GRAY_STAINED_GLASS_TRAPDOOR);

        addDoorDropWithSilkTouch(ModBlocks.CYAN_STAINED_GLASS_DOOR);
        addDropWithSilkTouch(ModBlocks.CYAN_STAINED_GLASS_TRAPDOOR);

        addDoorDropWithSilkTouch(ModBlocks.PURPLE_STAINED_GLASS_DOOR);
        addDropWithSilkTouch(ModBlocks.PURPLE_STAINED_GLASS_TRAPDOOR);

        addDoorDropWithSilkTouch(ModBlocks.BLUE_STAINED_GLASS_DOOR);
        addDropWithSilkTouch(ModBlocks.BLUE_STAINED_GLASS_TRAPDOOR);

        addDoorDropWithSilkTouch(ModBlocks.BROWN_STAINED_GLASS_DOOR);
        addDropWithSilkTouch(ModBlocks.BROWN_STAINED_GLASS_TRAPDOOR);

        addDoorDropWithSilkTouch(ModBlocks.GREEN_STAINED_GLASS_DOOR);
        addDropWithSilkTouch(ModBlocks.GREEN_STAINED_GLASS_TRAPDOOR);

        addDoorDropWithSilkTouch(ModBlocks.RED_STAINED_GLASS_DOOR);
        addDropWithSilkTouch(ModBlocks.RED_STAINED_GLASS_TRAPDOOR);

        addDoorDropWithSilkTouch(ModBlocks.BLACK_STAINED_GLASS_DOOR);
        addDropWithSilkTouch(ModBlocks.BLACK_STAINED_GLASS_TRAPDOOR);
    }
    public LootTable.Builder multipleOreDrops(Block drop, Item item, float minDrops, float maxDrops) {
        RegistryWrapper.Impl<Enchantment> impl = this.registries.getOrThrow(RegistryKeys.ENCHANTMENT);
        return this.dropsWithSilkTouch(drop, this.applyExplosionDecay(drop, ((LeafEntry.Builder<?>)
                ItemEntry.builder(item).apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(minDrops, maxDrops))))
                .apply(ApplyBonusLootFunction.oreDrops(impl.getOrThrow(Enchantments.FORTUNE)))));
    }


    public void addDoorDropWithSilkTouch(Block door) {
        addDrop(door, LootTable.builder().pool(
                this.addSurvivesExplosionCondition(
                        door,
                        LootPool.builder()
                                .rolls(ConstantLootNumberProvider.create(1.0F))
                                .with(
                                        ItemEntry.builder(door)
                                                // Condition 1: Allow breaking from EITHER lower or upper half using AnyOfLootCondition
                                                .conditionally(
                                                        net.minecraft.loot.condition.AnyOfLootCondition.builder(
                                                                net.minecraft.loot.condition.BlockStatePropertyLootCondition.builder(door)
                                                                        .properties(net.minecraft.predicate.StatePredicate.Builder.create().exactMatch(net.minecraft.block.DoorBlock.HALF, net.minecraft.block.enums.DoubleBlockHalf.LOWER)),
                                                                net.minecraft.loot.condition.BlockStatePropertyLootCondition.builder(door)
                                                                        .properties(net.minecraft.predicate.StatePredicate.Builder.create().exactMatch(net.minecraft.block.DoorBlock.HALF, net.minecraft.block.enums.DoubleBlockHalf.UPPER))
                                                        )
                                                )
                                                // Condition 2: Must be mined with Silk Touch
                                                .conditionally(this.createSilkTouchCondition())
                                )
                )
        ));
    }
}

