
package net.alphaxe.supplementaries.entity.dragon.egg.habitats;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.block.Block;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public record NearbyBlocksHabitat(
        float multiplier,
        TagKey<Block> tag
) implements Habitat {

    public static final MapCodec<NearbyBlocksHabitat> CODEC =
            RecordCodecBuilder.mapCodec(instance -> instance.group(
                    Habitat.withMultiplier(0.5F, NearbyBlocksHabitat::multiplier),
                    TagKey.codec(RegistryKeys.BLOCK)
                            .fieldOf("block_tag")
                            .forGetter(NearbyBlocksHabitat::tag)
            ).apply(instance, NearbyBlocksHabitat::new));

    @Override
    public int getHabitatPoints(World world, BlockPos basePos) {
        int count = 0;

        for (BlockPos nearby : BlockPos.iterate(
                basePos.add(-1, -1, -1),
                basePos.add(1, 1, 1)
        )) {
            if (world.getBlockState(nearby).isIn(tag)) {
                count++;
            }
        }

        return (int) (count * multiplier);
    }

    @Override
    public String getType() {
        return "nearby_blocks";
    }

    @Override
    public MapCodec<? extends Habitat> codec() {
        return CODEC;
    }
}
