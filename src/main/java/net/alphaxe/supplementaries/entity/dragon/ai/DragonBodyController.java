
package net.alphaxe.supplementaries.entity.dragon.ai;

import net.alphaxe.supplementaries.entity.dragon.TameableDragon;
import net.minecraft.entity.ai.control.BodyControl;
import net.minecraft.util.math.MathHelper;

public class DragonBodyController extends BodyControl {

    private final TameableDragon dragon;

    public DragonBodyController(TameableDragon dragon) {
        super(dragon);
        this.dragon = dragon;
    }

    @Override
    public void tick() {
        // Keep the dragon's body aligned with its facing direction.
        dragon.bodyYaw = dragon.getYaw();

        // Prevent excessive head rotation.
        float difference = MathHelper.wrapDegrees(
                dragon.headYaw - dragon.bodyYaw
        );

        dragon.headYaw = dragon.bodyYaw + MathHelper.clamp(
                difference,
                -dragon.getMaxHeadRotation(),
                dragon.getMaxHeadRotation()
        );
    }
}
