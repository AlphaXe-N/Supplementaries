
package net.alphaxe.supplementaries.entity.dragon.egg.habitats;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public record HeightHabitat(
        int points,
        boolean below,
        int height
) implements Habitat {

    public static final MapCodec<HeightHabitat> CODEC =
            RecordCodecBuilder.mapCodec(instance -> instance.group(
                    Habitat.withPoints(3, HeightHabitat::points),
                    Codec.BOOL.optionalFieldOf("below", false)
                            .forGetter(HeightHabitat::below),
                    Codec.INT.fieldOf("height")
                            .forGetter(HeightHabitat::height)
            ).apply(instance, HeightHabitat::new));

    @Override
    public int getHabitatPoints(World world, BlockPos pos) {
        int y = pos.getY();

        boolean matches = below
                ? y < height && !world.isSkyVisible(pos)
                : y > height;

        return matches ? points : 0;
    }

    @Override
    public String getType() {
        return "height";
    }

    @Override
    public MapCodec<? extends Habitat> codec() {
        return CODEC;
    }
}
