
package net.alphaxe.supplementaries.client;

import net.alphaxe.supplementaries.entity.dragon.DragonBreed;
import net.alphaxe.supplementaries.item.ModItems;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.TypedEntityData;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.registry.DynamicRegistryManager;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public final class DragonSpawnEggColorProvider {

    private DragonSpawnEggColorProvider() {}

    public static int getColor(ItemStack stack, int tintIndex) {
        TypedEntityData<?> data =
                stack.get(DataComponentTypes.ENTITY_DATA);

        if (data == null) {
            return 0xFFFFFF;
        }

        NbtCompound nbt = data.copyNbt();

        Identifier breedId = Identifier.tryParse(
                nbt.getString(DragonBreed.TAMEABLE_DRAGON_BREED_KEY, "")
        );

        if (breedId == null) {
            return 0xFFFFFF;
        }

        DynamicRegistryManager registries =
                net.minecraft.client.MinecraftClient.getInstance()
                        .world == null
                        ? null
                        : net.minecraft.client.MinecraftClient.getInstance()
                        .world.getRegistryManager();

        if (registries == null) {
            return 0xFFFFFF;
        }

        Registry<DragonBreed> breeds =
                registries.getOrThrow(DragonBreed.REGISTRY_KEY);

        DragonBreed breed = breeds.get(breedId);

        if (breed == null) {
            return 0xFFFFFF;
        }

        return tintIndex == 0
                ? breed.primaryColor() | 0xFF000000
                : breed.secondaryColor() | 0xFF000000;
    }
}
