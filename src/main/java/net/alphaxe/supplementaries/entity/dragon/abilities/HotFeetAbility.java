
package net.alphaxe.supplementaries.entity.dragon.abilities;

import com.mojang.serialization.MapCodec;
import net.alphaxe.supplementaries.Supplementaries;
import net.alphaxe.supplementaries.entity.dragon.TameableDragon;
import net.minecraft.block.Block;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class HotFeetAbility extends FootprintAbility
        implements Ability.Factory<HotFeetAbility> {

    public static final HotFeetAbility INSTANCE = new HotFeetAbility();
    public static final MapCodec<HotFeetAbility> CODEC = MapCodec.unit(INSTANCE);

    public static final TagKey<Block> BURNABLES_TAG =
            TagKey.of(
                    RegistryKeys.BLOCK,
                    Identifier.of(Supplementaries.MOD_ID, "hot_feet_burnables")
            );

    protected HotFeetAbility() {}

    @Override
    protected void placeFootprint(TameableDragon dragon, BlockPos pos) {
        World world = dragon.getEntityWorld();

        if (world.isClient()) {
            return;
        }

        if (world.getBlockState(pos).isIn(BURNABLES_TAG)) {
            world.removeBlock(pos, false);

            world.playSound(
                    null,
                    pos,
                    SoundEvents.BLOCK_FIRE_EXTINGUISH,
                    dragon.getSoundCategory(),
                    0.1F,
                    2.0F
            );

            ((ServerWorld) world).spawnParticles(
                    ParticleTypes.LARGE_SMOKE,
                    pos.getX(),
                    pos.getY(),
                    pos.getZ(),
                    0,
                    0,
                    1,
                    0,
                    0.05
            );
        }
    }

    @Override
    public HotFeetAbility create() {
        return this;
    }

    @Override
    public MapCodec<? extends Factory<? extends Ability>> codec() {
        return CODEC;
    }
}
