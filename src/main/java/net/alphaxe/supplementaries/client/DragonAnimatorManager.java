
package net.alphaxe.supplementaries.client;

import net.alphaxe.supplementaries.entity.dragon.TameableDragon;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public final class DragonAnimatorManager {

    private static final Map<Integer, DragonAnimator> ANIMATORS =
            new HashMap<>();

    private static ClientWorld currentWorld;

    private DragonAnimatorManager() {
    }

    public static void register() {
        ClientTickEvents.END_CLIENT_TICK.register(
                DragonAnimatorManager::tick
        );
    }

    public static DragonAnimator get(TameableDragon dragon) {
        return ANIMATORS.computeIfAbsent(
                dragon.getId(),
                id -> new DragonAnimator(dragon)
        );
    }

    private static void tick(MinecraftClient client) {
        ClientWorld world = client.world;

        if (world != currentWorld) {
            ANIMATORS.clear();
            currentWorld = world;
        }

        if (world == null) {
            return;
        }

        Iterator<Map.Entry<Integer, DragonAnimator>> iterator =
                ANIMATORS.entrySet().iterator();

        while (iterator.hasNext()) {
            Map.Entry<Integer, DragonAnimator> entry = iterator.next();

            Entity entity = world.getEntityById(entry.getKey());

            if (!(entity instanceof TameableDragon dragon)) {
                iterator.remove();
                continue;
            }

            DragonAnimator animator = entry.getValue();

            Vec3d velocity = dragon.getVelocity();

            float horizontalSpeed = (float) Math.sqrt(
                    velocity.x * velocity.x +
                            velocity.z * velocity.z
            );

            animator.setMovement(
                    dragon.age,
                    horizontalSpeed
            );

            animator.setLook(
                    MathHelper.wrapDegrees(
                            dragon.getHeadYaw() - dragon.bodyYaw
                    ),
                    dragon.getPitch()
            );

            animator.tick();
        }
    }

    public static void clear() {
        ANIMATORS.clear();
        currentWorld = null;
    }
}
