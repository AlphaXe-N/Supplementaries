
package net.alphaxe.supplementaries.entity.dragon.abilities;

import net.alphaxe.supplementaries.entity.dragon.TameableDragon;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.rule.GameRules;

public abstract class FootprintAbility implements Ability {

    @Override
    public void onMove(TameableDragon dragon) {
        // Only adult dragons and older juveniles leave footprints.
        if (dragon.getAgeProgress() < 0.5 || !dragon.isOnGround()) {
            return;
        }

        // Respect the world's mob-griefing gamerule.
        if (dragon.getEntityWorld() instanceof ServerWorld serverWorld
                && !serverWorld.getGameRules()
                .getValue(GameRules.DO_MOB_GRIEFING)) {
            return;
        }

        float chance = getFootprintChance(dragon);

        if (chance == 0) {
            return;
        }

        for (int i = 0; i < 4; i++) {

            // Randomly determine whether this footprint is placed.
            if (dragon.getRandom().nextFloat() > chance) {
                continue;
            }

            int bx = (int) (
                    dragon.getX()
                            + (i % 2 * 2 - 1) * dragon.getAgeScale()
            );

            int by = (int) dragon.getY();

            int bz = (int) (
                    dragon.getZ()
                            + (i / 2f % 2 * 2 - 1) * dragon.getAgeScale()
            );

            BlockPos pos = new BlockPos(bx, by, bz);

            placeFootprint(dragon, pos);
        }
    }

    protected float getFootprintChance(TameableDragon dragon) {
        return 0.05f;
    }

    protected abstract void placeFootprint(
            TameableDragon dragon,
            BlockPos pos
    );
}
