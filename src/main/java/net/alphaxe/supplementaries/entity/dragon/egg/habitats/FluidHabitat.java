
package net.alphaxe.supplementaries.entity.dragon.egg.habitats;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.fluid.Fluid;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public record FluidHabitat(
        float multiplier,
        TagKey<Fluid> fluidType
) implements Habitat {

    public static final MapCodec<FluidHabitat> CODEC =
            RecordCodecBuilder.mapCodec(instance -> instance.group(
                    Habitat.withMultiplier(0.5F, FluidHabitat::multiplier),
                    TagKey.codec(RegistryKeys.FLUID)
                            .fieldOf("fluid_tag")
                            .forGetter(FluidHabitat::fluidType)
            ).apply(instance, FluidHabitat::new));

    @Override
    public int getHabitatPoints(World world, BlockPos pos) {
        int count = 0;

        for (BlockPos nearby : BlockPos.iterate(
                pos.add(-1, -1, -1),
                pos.add(1, 1, 1)
        )) {
            if (world.getFluidState(nearby).isIn(fluidType)) {
                count++;
            }
        }

        return (int) (count * multiplier);
    }

    @Override
    public String getType() {
        return "fluid";
    }

    @Override
    public MapCodec<? extends Habitat> codec() {
        return CODEC;
    }
}
