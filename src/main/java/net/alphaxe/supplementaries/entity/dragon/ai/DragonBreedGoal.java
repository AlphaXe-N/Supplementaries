
package net.alphaxe.supplementaries.entity.dragon.ai;

import net.alphaxe.supplementaries.entity.dragon.TameableDragon;
import net.minecraft.entity.ExperienceOrbEntity;
import net.minecraft.entity.ai.goal.AnimalMateGoal;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.world.rule.GameRules;

public class DragonBreedGoal extends AnimalMateGoal {

    private final TameableDragon dragon;

    public DragonBreedGoal(TameableDragon dragon) {
        super(dragon, 1.0);
        this.dragon = dragon;
    }

    @Override
    public boolean canStart() {
        if (!dragon.isAdult()) {
            return false;
        }

        if (!dragon.isInLove()) {
            return false;
        }

        mate = getNearbyMate();

        return mate != null;
    }

    private TameableDragon getNearbyMate() {

        return dragon.getEntityWorld().getEntitiesByClass(
                TameableDragon.class,
                dragon.getBoundingBox().expand(8.0),
                candidate -> dragon.canMate(candidate)
        ).stream().min(
                java.util.Comparator.comparingDouble(
                        dragon::squaredDistanceTo
                )
        ).orElse(null);
    }

    @Override
    protected void breed() {

        if (!(mate instanceof TameableDragon partner)) {
            return;
        }

        dragon.resetLove();
        partner.resetLove();

        // Uses DML's custom egg-based breeding implementation.
        dragon.spawnChildFromBreeding(
                (ServerWorld) dragon.getEntityWorld(),
                partner
        );

        dragon.getEntityWorld().sendEntityStatus(dragon, (byte) 18);

        if (dragon.getEntityWorld() instanceof ServerWorld serverWorld
                && serverWorld.getGameRules()
                .getValue(GameRules.DO_MOB_LOOT)) {

            ExperienceOrbEntity.spawn(
                    serverWorld,
                    dragon.getEntityPos(),
                    dragon.getRandom().nextInt(7) + 1
            );
        }
    }
}
