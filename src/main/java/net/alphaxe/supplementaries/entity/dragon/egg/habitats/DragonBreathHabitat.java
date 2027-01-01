
package net.alphaxe.supplementaries.entity.dragon.egg.habitats;

import com.mojang.serialization.MapCodec;
import net.minecraft.entity.AreaEffectCloudEntity;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.world.World;

public enum DragonBreathHabitat implements Habitat {

    INSTANCE;

    public static final MapCodec<DragonBreathHabitat> CODEC =
            MapCodec.unit(INSTANCE);

    @Override
    public int getHabitatPoints(World world, BlockPos pos) {
        Box box = new Box(pos);

        boolean found = !world.getEntitiesByClass(
                AreaEffectCloudEntity.class,
                box,
                cloud -> cloud.getParticleType() == ParticleTypes.DRAGON_BREATH
        ).isEmpty();

        return found ? 10 : 0;
    }

    @Override
    public String getType() {
        return "dragon_breath";
    }

    @Override
    public MapCodec<? extends Habitat> codec() {
        return CODEC;
    }
}
