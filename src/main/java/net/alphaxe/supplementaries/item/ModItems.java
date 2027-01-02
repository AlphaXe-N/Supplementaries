
package net.alphaxe.supplementaries.item;

import net.alphaxe.supplementaries.Supplementaries;
import net.alphaxe.supplementaries.entity.ModEntities;
import net.alphaxe.supplementaries.item.custom.DragonSpawnEggItem;
import net.alphaxe.supplementaries.item.custom.GlassItemFrameItem;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.TypedEntityData;
import net.minecraft.item.Item;
import net.minecraft.item.SpawnEggItem;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import net.minecraft.util.Rarity;

import java.util.function.Function;

public class ModItems {

    public static final Item DRAGON_SPAWN_EGG =
            registerItem(
                    "dragon_spawn_egg",
                    DragonSpawnEggItem::new
            );

    public static final Item VOID_TOTEM =
            registerItem("totem_of_void_undying",
                    settings -> new Item(
                            settings
                                    .maxCount(1)
                                    .rarity(Rarity.UNCOMMON)

                    ));

    public static final Item GLASS_ITEM_FRAME =
            registerItem("glass_item_frame",
                    settings -> new GlassItemFrameItem(
                            settings,
                            ModEntities.GLASS_ITEM_FRAME
                    ));

    public static final Item GLOW_GLASS_ITEM_FRAME =
            registerItem("glow_glass_item_frame",
                    settings -> new GlassItemFrameItem(
                            settings,
                            ModEntities.GLOW_GLASS_ITEM_FRAME
                    ));

    // Toretoise spawn eggs
    public static final Item TORETOISE_SPAWN_EGG =
            registerToretoiseEgg("toretoise_spawn_egg", 0);

    public static final Item COAL_TORETOISE_SPAWN_EGG =
            registerToretoiseEgg("coal_toretoise_spawn_egg", 1);

    public static final Item IRON_TORETOISE_SPAWN_EGG =
            registerToretoiseEgg("iron_toretoise_spawn_egg", 2);

    public static final Item REDSTONE_TORETOISE_SPAWN_EGG =
            registerToretoiseEgg("redstone_toretoise_spawn_egg", 3);

    public static final Item LAPIS_TORETOISE_SPAWN_EGG =
            registerToretoiseEgg("lapis_toretoise_spawn_egg", 4);

    public static final Item COPPER_TORETOISE_SPAWN_EGG =
            registerToretoiseEgg("copper_toretoise_spawn_egg", 5);


    private static Item registerToretoiseEgg(String name, int oreType) {
        return registerItem(name, settings -> {
            NbtCompound entityData = new NbtCompound();
            entityData.putInt("OreType", oreType);
            entityData.putBoolean("HasOre", oreType != 0);

            return new SpawnEggItem(
                    settings.component(
                            DataComponentTypes.ENTITY_DATA,
                            TypedEntityData.create(ModEntities.TORETOISE, entityData)
                    )
            );
        });
    }


    private static Item registerItem(
            String name,
            Function<Item.Settings, Item> function
    ) {
        Identifier id = Identifier.of(Supplementaries.MOD_ID, name);

        return Registry.register(
                Registries.ITEM,
                id,
                function.apply(
                        new Item.Settings().registryKey(
                                RegistryKey.of(RegistryKeys.ITEM, id)
                        )
                )
        );
    }


    public static void registerModItems() {
        Supplementaries.LOGGER.info(
                "Registering Mod Items for " + Supplementaries.MOD_ID
        );
    }
}
