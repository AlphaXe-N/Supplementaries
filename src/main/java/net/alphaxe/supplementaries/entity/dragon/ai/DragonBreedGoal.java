package net.alphaxe.supplementaries.entity.dragon.ai;

import net.alphaxe.supplementaries.entity.dragon.TameableDragon;
import net.minecraft.entity.ExperienceOrbEntity;
import net.minecraft.entity.ai.goal.AnimalMateGoal;
import net.minecraft.world.rule.GameRules;

public class DragonBreedGoal extends AnimalMateGoal {

    private final TameableDragon dragon;

    public DragonBreedGoal(TameableDragon dragon) {
        super(dragon, 1.0D, TameableDragon.class);
        this.dragon = dragon;
    }

    @Override
    public boolean canStart() {
        if (!dragon.isAdult() || !dragon.isInLove()) {
            return false;
        }

        TameableDragon closest = null;
        double closestDistance = Double.MAX_VALUE;

        for (TameableDragon candidate : world.getEntitiesByClass(
                TameableDragon.class,
                dragon.getBoundingBox().expand(8.0D),
                other -> dragon.canMate(other)
        )) {
            double distance = dragon.squaredDistanceTo(candidate);

            if (distance < closestDistance) {
                closest = candidate;
                closestDistance = distance;
            }
        }

        mate = closest;
        return mate != null;
    }

    @Override
    protected void breed() {
        if (!(mate instanceof TameableDragon partner)) {
            return;
        }

        dragon.resetLoveTicks();
        partner.resetLoveTicks();

        dragon.spawnChildFromBreeding(world, partner);

        world.sendEntityStatus(dragon, (byte) 18);

        if (world.getGameRules().getValue(GameRules.DO_MOB_LOOT)) {
            ExperienceOrbEntity.spawn(
                    world,
                    dragon.getEntityPos(),
                    dragon.getRandom().nextInt(7) + 1
            );
        }
    }
}