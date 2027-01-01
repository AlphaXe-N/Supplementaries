
package net.alphaxe.supplementaries.entity.dragon.egg.habitats;

import com.mojang.serialization.MapCodec;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

import java.util.List;

public record PickyHabitat(List<Habitat> habitats) implements Habitat {

    public static final MapCodec<PickyHabitat> CODEC =
            Habitat.CODEC.listOf()
                    .fieldOf("required_habitats")
                    .xmap(PickyHabitat::new, PickyHabitat::habitats);

    @Override
    public int getHabitatPoints(World world, BlockPos pos) {
        int points = 0;

        for (Habitat habitat : habitats) {
            int result = habitat.getHabitatPoints(world, pos);

            if (result == 0) {
                return 0;
            }

            points += result;
        }

        return points;
    }

    @Override
    public String getType() {
        return "picky";
    }

    @Override
    public MapCodec<? extends Habitat> codec() {
        return CODEC;
    }
}
