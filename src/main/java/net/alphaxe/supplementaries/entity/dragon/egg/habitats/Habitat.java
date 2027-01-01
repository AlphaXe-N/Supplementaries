
package net.alphaxe.supplementaries.entity.dragon.egg.habitats;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

import java.util.function.Function;

public interface Habitat {

    Codec<Habitat> CODEC = Codec.STRING.dispatch(
            "type",
            Habitat::getType,
            type -> switch (type) {
                case "biome" -> BiomeHabitat.CODEC;
                case "height" -> HeightHabitat.CODEC;
                case "light" -> LightHabitat.CODEC;
                case "fluid" -> FluidHabitat.CODEC;
                case "nearby_blocks" -> NearbyBlocksHabitat.CODEC;
                case "dragon_breath" -> DragonBreathHabitat.CODEC;
                case "picky" -> PickyHabitat.CODEC;
                default -> throw new IllegalArgumentException(
                        "Unknown habitat type: " + type
                );
            }
    );

    static <T extends Habitat> RecordCodecBuilder<T, Integer> withPoints(
            int defaultValue,
            Function<T, Integer> getter
    ) {
        return Codec.INT.optionalFieldOf("points", defaultValue)
                .forGetter(getter);
    }

    static <T extends Habitat> RecordCodecBuilder<T, Float> withMultiplier(
            float defaultValue,
            Function<T, Float> getter
    ) {
        return Codec.FLOAT.optionalFieldOf("point_multiplier", defaultValue)
                .forGetter(getter);
    }

    int getHabitatPoints(World world, BlockPos pos);

    String getType();

    MapCodec<? extends Habitat> codec();
}
