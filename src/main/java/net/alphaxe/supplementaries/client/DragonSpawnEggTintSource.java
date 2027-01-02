
package net.alphaxe.supplementaries.client;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.alphaxe.supplementaries.entity.dragon.DragonBreed;
import net.alphaxe.supplementaries.entity.dragon.TameableDragon;
import net.minecraft.client.render.item.tint.TintSource;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.TypedEntityData;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import org.jetbrains.annotations.Nullable;

public record DragonSpawnEggTintSource(int layer)
        implements TintSource {

    public static final MapCodec<DragonSpawnEggTintSource> CODEC =
            RecordCodecBuilder.mapCodec(instance ->
                    instance.group(
                            com.mojang.serialization.Codec.INT
                                    .fieldOf("layer")
                                    .forGetter(DragonSpawnEggTintSource::layer)
                    ).apply(instance, DragonSpawnEggTintSource::new)
            );

    @Override
    public int getTint(
            ItemStack stack,
            @Nullable ClientWorld world,
            @Nullable LivingEntity user
    ) {
        if (world == null) {
            return 0xFFFFFFFF;
        }

        TypedEntityData<?> data =
                stack.get(DataComponentTypes.ENTITY_DATA);

        if (data == null) {
            return 0xFFFFFFFF;
        }

        NbtCompound nbt = data.copyNbtWithoutId();

        Identifier breedId = Identifier.tryParse(
                nbt.getString(TameableDragon.NBT_BREED).orElse("")
        );

        if (breedId == null) {
            return 0xFFFFFFFF;
        }

        Registry<DragonBreed> breeds =
                world.getRegistryManager()
                        .getOrThrow(DragonBreed.REGISTRY_KEY);

        DragonBreed breed = breeds.get(breedId);

        if (breed == null) {
            return 0xFFFFFFFF;
        }

        int color = layer == 0
                ? breed.primaryColor()
                : breed.secondaryColor();

        return color | 0xFF000000;
    }

    @Override
    public MapCodec<? extends TintSource> getCodec() {
        return CODEC;
    }
}
