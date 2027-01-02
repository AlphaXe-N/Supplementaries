
package net.alphaxe.supplementaries.item.custom;

import net.alphaxe.supplementaries.entity.ModEntities;
import net.alphaxe.supplementaries.entity.dragon.DragonBreed;
import net.alphaxe.supplementaries.entity.dragon.TameableDragon;
import net.alphaxe.supplementaries.item.ModItems;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.TypedEntityData;
import net.minecraft.item.ItemStack;
import net.minecraft.item.SpawnEggItem;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.registry.entry.RegistryEntry;

public class DragonSpawnEggItem extends SpawnEggItem {

    public DragonSpawnEggItem(Settings settings) {
        super(settings.component(
                DataComponentTypes.ENTITY_DATA,
                TypedEntityData.create(
                        ModEntities.TAMEABLE_DRAGON,
                        new NbtCompound()
                )
        ));
    }

    public static ItemStack create(RegistryEntry<DragonBreed> breed) {
        ItemStack stack = new ItemStack(
                ModItems.DRAGON_SPAWN_EGG
        );

        NbtCompound entityData = new NbtCompound();
        entityData.putString(
                TameableDragon.NBT_BREED,
                breed.getIdAsString()
        );

        stack.set(
                DataComponentTypes.ENTITY_DATA,
                TypedEntityData.create(
                        ModEntities.TAMEABLE_DRAGON,
                        entityData
                )
        );

        return stack;
    }
}
