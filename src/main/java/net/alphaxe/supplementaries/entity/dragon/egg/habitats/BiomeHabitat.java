
package net.alphaxe.supplementaries.entity.dragon.egg.habitats;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;

public record BiomeHabitat(
        int points,
        TagKey<Biome> biomeTag
) implements Habitat {

    public static final MapCodec<BiomeHabitat> CODEC =
            RecordCodecBuilder.mapCodec(instance -> instance.group(
                    Habitat.withPoints(2, BiomeHabitat::points),
                    TagKey.codec(RegistryKeys.BIOME)
                            .fieldOf("biome_tag")
                            .forGetter(BiomeHabitat::biomeTag)
            ).apply(instance, BiomeHabitat::new));

    @Override
    public int getHabitatPoints(World world, BlockPos pos) {
        return world.getBiome(pos).isIn(biomeTag) ? points : 0;
    }

    @Override
    public String getType() {
        return "biome";
    }

    @Override
    public MapCodec<? extends Habitat> codec() {
        return CODEC;
    }
}
