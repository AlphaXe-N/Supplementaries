
package net.alphaxe.supplementaries.entity.dragon.abilities;

import com.mojang.serialization.MapCodec;
import net.alphaxe.supplementaries.entity.dragon.TameableDragon;
import net.minecraft.block.Blocks;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class SnowStepperAbility extends FootprintAbility
        implements Ability.Factory<SnowStepperAbility> {

    public static final SnowStepperAbility INSTANCE = new SnowStepperAbility();
    public static final MapCodec<SnowStepperAbility> CODEC = MapCodec.unit(INSTANCE);

    protected SnowStepperAbility() {}

    @Override
    protected void placeFootprint(TameableDragon dragon, BlockPos pos) {
        World world = dragon.getEntityWorld();

        if (world.isClient()) {
            return;
        }

        var snow = Blocks.SNOW.getDefaultState();

        if (world.getBlockState(pos).isAir() && snow.canPlaceAt(world, pos)) {
            world.setBlockState(pos, snow);

            if (world instanceof ServerWorld serverWorld) {
                serverWorld.spawnParticles(
                        ParticleTypes.SNOWFLAKE,
                        pos.getX() + 0.5,
                        pos.getY(),
                        pos.getZ() + 0.5,
                        dragon.getRandom().nextInt(6) + 2,
                        0.5,
                        0.5,
                        0.5,
                        0
                );
            }
        }
    }

    @Override
    protected float getFootprintChance(TameableDragon dragon) {
        BlockPos pos = dragon.getBlockPos();

        return dragon.getEntityWorld()
                .getBiome(pos)
                .value()
                .isCold(pos, dragon.getEntityWorld().getSeaLevel())
                ? 0.5F
                : 0.0F;
    }

    @Override
    public SnowStepperAbility create() {
        return this;
    }

    @Override
    public MapCodec<? extends Factory<? extends Ability>> codec() {
        return CODEC;
    }
}
