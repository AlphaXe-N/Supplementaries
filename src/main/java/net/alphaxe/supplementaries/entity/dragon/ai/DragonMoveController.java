
package net.alphaxe.supplementaries.entity.dragon.ai;

import net.alphaxe.supplementaries.entity.dragon.TameableDragon;
import net.minecraft.entity.ai.control.MoveControl;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.util.math.MathHelper;

public class DragonMoveController extends MoveControl {

    private final TameableDragon dragon;

    public DragonMoveController(TameableDragon dragon) {
        super(dragon);
        this.dragon = dragon;
    }

    @Override
    public void tick() {

        // Use normal Minecraft movement while grounded.
        if (!dragon.isFlying()) {
            super.tick();
            return;
        }

        if (state == State.MOVE_TO) {
            state = State.WAIT;

            double xDif = targetX - entity.getX();
            double yDif = targetY - entity.getY();
            double zDif = targetZ - entity.getZ();

            double distanceSquared =
                    xDif * xDif + yDif * yDif + zDif * zDif;

            if (distanceSquared < 2.5000003E-7F) {
                entity.setUpwardSpeed(0.0F);
                entity.setForwardSpeed(0.0F);
                return;
            }

            float movementSpeed = (float) (
                    speed * entity.getAttributeValue(
                            EntityAttributes.FLYING_SPEED
                    )
            );

            double horizontalDistance = Math.sqrt(
                    xDif * xDif + zDif * zDif
            );

            entity.setMovementSpeed(movementSpeed);

            if (Math.abs(yDif) > 1.0E-5F
                    || Math.abs(horizontalDistance) > 1.0E-5F) {

                entity.setUpwardSpeed(
                        (float) yDif * movementSpeed
                );
            }

            float targetYaw = (float) (
                    MathHelper.atan2(zDif, xDif)
                            * (180.0F / Math.PI)
            ) - 90.0F;

            entity.setYaw(
                    wrapDegrees(entity.getYaw(), targetYaw, 6.0F)
            );

        } else {
            entity.setUpwardSpeed(0.0F);
            entity.setForwardSpeed(0.0F);
        }
    }
}
