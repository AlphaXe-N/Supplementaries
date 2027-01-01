
package net.alphaxe.supplementaries.entity.dragon.egg.habitats;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public record LightHabitat(
        int points,
        boolean below,
        int light
) implements Habitat {

    public static final MapCodec<LightHabitat> CODEC =
            RecordCodecBuilder.mapCodec(instance -> instance.group(
                    Habitat.withPoints(3, LightHabitat::points),
                    Codec.BOOL.optionalFieldOf("below", false)
                            .forGetter(LightHabitat::below),
                    Codec.INT.fieldOf("light")
                            .forGetter(LightHabitat::light)
            ).apply(instance, LightHabitat::new));

    @Override
    public int getHabitatPoints(World world, BlockPos pos) {
        int emission = world.getLightLevel(pos);

        boolean matches = below
                ? emission < light
                : emission > light;

        return matches ? points : 0;
    }

    @Override
    public String getType() {
        return "light";
    }

    @Override
    public MapCodec<? extends Habitat> codec() {
        return CODEC;
    }
}
