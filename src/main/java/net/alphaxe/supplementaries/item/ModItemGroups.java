package net.alphaxe.supplementaries.item;

import net.alphaxe.supplementaries.Supplementaries;
import net.alphaxe.supplementaries.block.ModBlocks;
import net.alphaxe.supplementaries.entity.dragon.DragonBreed;
import net.alphaxe.supplementaries.item.custom.DragonSpawnEggItem;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class ModItemGroups {

    public static final ItemGroup PINK_GARNET_ITEMS_GROUP = Registry.register(Registries.ITEM_GROUP,
            Identifier.of(Supplementaries.MOD_ID, "supplementaries"),
            FabricItemGroup.builder().icon(() -> new ItemStack(ModBlocks.GLASS_DOOR))
                    .displayName(Text.translatable("itemgroup.supplementaries.supplementaries"))
                    .entries((displayContext, entries) -> {

                        entries.add(ModItems.VOID_TOTEM);

                        entries.add(ModBlocks.FIRESHELF);
                        entries.add(ModBlocks.INFUSED_FIRESHELF);
                        entries.add(ModBlocks.GLOWING_INFUSED_FIRESHELF);
                        entries.add(ModBlocks.MARINESHELF);
                        entries.add(ModBlocks.INFUSED_MARINESHELF);
                        entries.add(ModBlocks.GLOWING_INFUSED_MARINESHELF);

                        entries.add(ModItems.GLASS_ITEM_FRAME);
                        entries.add(ModItems.GLOW_GLASS_ITEM_FRAME);

                        entries.add(ModBlocks.CAVE_ROOT);

                        entries.add(ModItems.TORETOISE_SPAWN_EGG);
                        entries.add(ModItems.COAL_TORETOISE_SPAWN_EGG);
                        entries.add(ModItems.COPPER_TORETOISE_SPAWN_EGG);
                        entries.add(ModItems.IRON_TORETOISE_SPAWN_EGG);
                        entries.add(ModItems.REDSTONE_TORETOISE_SPAWN_EGG);
                        entries.add(ModItems.LAPIS_TORETOISE_SPAWN_EGG);

                        displayContext.lookup()
                                .getOrThrow(DragonBreed.REGISTRY_KEY)
                                .streamEntries()
                                .forEach(breed ->
                                        entries.add(DragonSpawnEggItem.create(breed))
                                );

                        entries.add(ModBlocks.CHANDELIER);
                        entries.add(ModBlocks.SOUL_CHANDELIER);
                        entries.add(ModBlocks.COPPER_CHANDELIER);

                        entries.add(ModBlocks.TERRACOTTA_BRICKS);
                        entries.add(ModBlocks.CHISELED_TERRACOTTA_BRICKS);
                        entries.add(ModBlocks.TERRACOTTA_BRICK_STAIR);
                        entries.add(ModBlocks.TERRACOTTA_BRICK_SLAB);

                        entries.add(ModBlocks.WHITE_TERRACOTTA_BRICKS);
                        entries.add(ModBlocks.CHISELED_WHITE_TERRACOTTA_BRICKS);
                        entries.add(ModBlocks.WHITE_TERRACOTTA_BRICK_STAIR);
                        entries.add(ModBlocks.WHITE_TERRACOTTA_BRICK_SLAB);

                        entries.add(ModBlocks.LIGHT_GRAY_TERRACOTTA_BRICKS);
                        entries.add(ModBlocks.CHISELED_LIGHT_GRAY_TERRACOTTA_BRICKS);
                        entries.add(ModBlocks.LIGHT_GRAY_TERRACOTTA_BRICK_STAIR);
                        entries.add(ModBlocks.LIGHT_GRAY_TERRACOTTA_BRICK_SLAB);

                        entries.add(ModBlocks.GRAY_TERRACOTTA_BRICKS);
                        entries.add(ModBlocks.CHISELED_GRAY_TERRACOTTA_BRICKS);
                        entries.add(ModBlocks.GRAY_TERRACOTTA_BRICK_STAIR);
                        entries.add(ModBlocks.GRAY_TERRACOTTA_BRICK_SLAB);

                        entries.add(ModBlocks.BLACK_TERRACOTTA_BRICKS);
                        entries.add(ModBlocks.CHISELED_BLACK_TERRACOTTA_BRICKS);
                        entries.add(ModBlocks.BLACK_TERRACOTTA_BRICK_STAIR);
                        entries.add(ModBlocks.BLACK_TERRACOTTA_BRICK_SLAB);

                        entries.add(ModBlocks.BROWN_TERRACOTTA_BRICKS);
                        entries.add(ModBlocks.CHISELED_BROWN_TERRACOTTA_BRICKS);
                        entries.add(ModBlocks.BROWN_TERRACOTTA_BRICK_STAIR);
                        entries.add(ModBlocks.BROWN_TERRACOTTA_BRICK_SLAB);

                        entries.add(ModBlocks.RED_TERRACOTTA_BRICKS);
                        entries.add(ModBlocks.CHISELED_RED_TERRACOTTA_BRICKS);
                        entries.add(ModBlocks.RED_TERRACOTTA_BRICK_STAIR);
                        entries.add(ModBlocks.RED_TERRACOTTA_BRICK_SLAB);

                        entries.add(ModBlocks.ORANGE_TERRACOTTA_BRICKS);
                        entries.add(ModBlocks.CHISELED_ORANGE_TERRACOTTA_BRICKS);
                        entries.add(ModBlocks.ORANGE_TERRACOTTA_BRICK_STAIR);
                        entries.add(ModBlocks.ORANGE_TERRACOTTA_BRICK_SLAB);

                        entries.add(ModBlocks.YELLOW_TERRACOTTA_BRICKS);
                        entries.add(ModBlocks.CHISELED_YELLOW_TERRACOTTA_BRICKS);
                        entries.add(ModBlocks.YELLOW_TERRACOTTA_BRICK_STAIR);
                        entries.add(ModBlocks.YELLOW_TERRACOTTA_BRICK_SLAB);

                        entries.add(ModBlocks.LIME_TERRACOTTA_BRICKS);
                        entries.add(ModBlocks.CHISELED_LIME_TERRACOTTA_BRICKS);
                        entries.add(ModBlocks.LIME_TERRACOTTA_BRICK_STAIR);
                        entries.add(ModBlocks.LIME_TERRACOTTA_BRICK_SLAB);

                        entries.add(ModBlocks.GREEN_TERRACOTTA_BRICKS);
                        entries.add(ModBlocks.CHISELED_GREEN_TERRACOTTA_BRICKS);
                        entries.add(ModBlocks.GREEN_TERRACOTTA_BRICK_STAIR);
                        entries.add(ModBlocks.GREEN_TERRACOTTA_BRICK_SLAB);

                        entries.add(ModBlocks.CYAN_TERRACOTTA_BRICKS);
                        entries.add(ModBlocks.CHISELED_CYAN_TERRACOTTA_BRICKS);
                        entries.add(ModBlocks.CYAN_TERRACOTTA_BRICK_STAIR);
                        entries.add(ModBlocks.CYAN_TERRACOTTA_BRICK_SLAB);

                        entries.add(ModBlocks.LIGHT_BLUE_TERRACOTTA_BRICKS);
                        entries.add(ModBlocks.CHISELED_LIGHT_BLUE_TERRACOTTA_BRICKS);
                        entries.add(ModBlocks.LIGHT_BLUE_TERRACOTTA_BRICK_STAIR);
                        entries.add(ModBlocks.LIGHT_BLUE_TERRACOTTA_BRICK_SLAB);

                        entries.add(ModBlocks.BLUE_TERRACOTTA_BRICKS);
                        entries.add(ModBlocks.CHISELED_BLUE_TERRACOTTA_BRICKS);
                        entries.add(ModBlocks.BLUE_TERRACOTTA_BRICK_STAIR);
                        entries.add(ModBlocks.BLUE_TERRACOTTA_BRICK_SLAB);

                        entries.add(ModBlocks.PURPLE_TERRACOTTA_BRICKS);
                        entries.add(ModBlocks.CHISELED_PURPLE_TERRACOTTA_BRICKS);
                        entries.add(ModBlocks.PURPLE_TERRACOTTA_BRICK_STAIR);
                        entries.add(ModBlocks.PURPLE_TERRACOTTA_BRICK_SLAB);

                        entries.add(ModBlocks.PINK_TERRACOTTA_BRICKS);
                        entries.add(ModBlocks.CHISELED_PINK_TERRACOTTA_BRICKS);
                        entries.add(ModBlocks.PINK_TERRACOTTA_BRICK_STAIR);
                        entries.add(ModBlocks.PINK_TERRACOTTA_BRICK_SLAB);

                        entries.add(ModBlocks.MAGENTA_TERRACOTTA_BRICKS);
                        entries.add(ModBlocks.CHISELED_MAGENTA_TERRACOTTA_BRICKS);
                        entries.add(ModBlocks.MAGENTA_TERRACOTTA_BRICK_STAIR);
                        entries.add(ModBlocks.MAGENTA_TERRACOTTA_BRICK_SLAB);

                        entries.add(ModBlocks.GLASS_DOOR);
                        entries.add(ModBlocks.GLASS_TRAPDOOR);

                        entries.add(ModBlocks.WHITE_STAINED_GLASS_DOOR);
                        entries.add(ModBlocks.WHITE_STAINED_GLASS_TRAPDOOR);
                        entries.add(ModBlocks.LIGHT_GRAY_STAINED_GLASS_DOOR);
                        entries.add(ModBlocks.LIGHT_GRAY_STAINED_GLASS_TRAPDOOR);
                        entries.add(ModBlocks.GRAY_STAINED_GLASS_DOOR);
                        entries.add(ModBlocks.GRAY_STAINED_GLASS_TRAPDOOR);
                        entries.add(ModBlocks.BLACK_STAINED_GLASS_DOOR);
                        entries.add(ModBlocks.BLACK_STAINED_GLASS_TRAPDOOR);
                        entries.add(ModBlocks.BROWN_STAINED_GLASS_DOOR);
                        entries.add(ModBlocks.BROWN_STAINED_GLASS_TRAPDOOR);
                        entries.add(ModBlocks.RED_STAINED_GLASS_DOOR);
                        entries.add(ModBlocks.RED_STAINED_GLASS_TRAPDOOR);
                        entries.add(ModBlocks.ORANGE_STAINED_GLASS_DOOR);
                        entries.add(ModBlocks.ORANGE_STAINED_GLASS_TRAPDOOR);
                        entries.add(ModBlocks.YELLOW_STAINED_GLASS_DOOR);
                        entries.add(ModBlocks.YELLOW_STAINED_GLASS_TRAPDOOR);
                        entries.add(ModBlocks.LIME_STAINED_GLASS_DOOR);
                        entries.add(ModBlocks.LIME_STAINED_GLASS_TRAPDOOR);
                        entries.add(ModBlocks.GREEN_STAINED_GLASS_DOOR);
                        entries.add(ModBlocks.GREEN_STAINED_GLASS_TRAPDOOR);
                        entries.add(ModBlocks.CYAN_STAINED_GLASS_DOOR);
                        entries.add(ModBlocks.CYAN_STAINED_GLASS_TRAPDOOR);
                        entries.add(ModBlocks.LIGHT_BLUE_STAINED_GLASS_DOOR);
                        entries.add(ModBlocks.LIGHT_BLUE_STAINED_GLASS_TRAPDOOR);
                        entries.add(ModBlocks.BLUE_STAINED_GLASS_DOOR);
                        entries.add(ModBlocks.BLUE_STAINED_GLASS_TRAPDOOR);
                        entries.add(ModBlocks.PURPLE_STAINED_GLASS_DOOR);
                        entries.add(ModBlocks.PURPLE_STAINED_GLASS_TRAPDOOR);
                        entries.add(ModBlocks.PINK_STAINED_GLASS_DOOR);
                        entries.add(ModBlocks.PINK_STAINED_GLASS_TRAPDOOR);
                        entries.add(ModBlocks.MAGENTA_STAINED_GLASS_DOOR);
                        entries.add(ModBlocks.MAGENTA_STAINED_GLASS_TRAPDOOR);
                    }).build());

    public static void registerItemGroups() {
        Supplementaries.LOGGER.info("Registering Item Groups for " + Supplementaries.MOD_ID);
    }
}
