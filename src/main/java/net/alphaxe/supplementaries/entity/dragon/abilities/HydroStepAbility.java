
package net.alphaxe.supplementaries.entity.dragon.abilities;

import com.mojang.serialization.MapCodec;
import net.alphaxe.supplementaries.entity.dragon.TameableDragon;
import net.minecraft.block.Blocks;
import net.minecraft.block.FarmlandBlock;
import net.minecraft.block.Oxidizable;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.registry.tag.BlockTags;

public class HydroStepAbility extends FootprintAbility
        implements Ability.Factory<HydroStepAbility> {

    public static final HydroStepAbility INSTANCE = new HydroStepAbility();
    public static final MapCodec<HydroStepAbility> CODEC = MapCodec.unit(INSTANCE);

    protected HydroStepAbility() {}

    @Override
    protected void placeFootprint(TameableDragon dragon, BlockPos pos) {
        World world = dragon.getEntityWorld();

        if (world.isClient()) {
            return;
        }

        BlockPos groundPos = pos.down();
        var steppingOn = world.getBlockState(groundPos);

        ((ServerWorld) world).spawnParticles(
                ParticleTypes.FALLING_WATER,
                pos.getX(),
                pos.getY(),
                pos.getZ(),
                10,
                0.25,
                0,
                0.25,
                0
        );

        // Moisturize farmland.
        if (steppingOn.isOf(Blocks.FARMLAND)) {
            world.setBlockState(
                    groundPos,
                    steppingOn.with(FarmlandBlock.MOISTURE, FarmlandBlock.MAX_MOISTURE)
            );
            return;
        }

        // Soak sponges.
        if (steppingOn.isOf(Blocks.SPONGE)) {
            world.setBlockState(groundPos, Blocks.WET_SPONGE.getDefaultState());
            return;
        }

        // Magma becomes blackstone.
        if (steppingOn.isOf(Blocks.MAGMA_BLOCK)) {
            world.setBlockState(groundPos, Blocks.BLACKSTONE.getDefaultState());
            return;
        }

        // Advance copper oxidation by one stage.
        if (steppingOn.getBlock() instanceof Oxidizable oxidizable) {
            oxidizable.getDegradationResult(steppingOn).ifPresent(
                    nextState -> world.setBlockState(groundPos, nextState)
            );
            return;
        }

        // Extinguish fire.
        if (world.getBlockState(pos).isIn(BlockTags.FIRE)) {
            world.removeBlock(pos, false);
        }
    }

    @Override
    protected float getFootprintChance(TameableDragon dragon) {
        return 1.0F;
    }

    @Override
    public HydroStepAbility create() {
        return this;
    }

    @Override
    public MapCodec<? extends Factory<? extends Ability>> codec() {
        return CODEC;
    }
}
