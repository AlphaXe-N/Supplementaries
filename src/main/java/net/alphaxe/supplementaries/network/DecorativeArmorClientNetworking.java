package net.alphaxe.supplementaries.network;

import net.alphaxe.supplementaries.inventory.DecorativeArmorAccess;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.entity.player.PlayerEntity;

public final class DecorativeArmorClientNetworking {

    private DecorativeArmorClientNetworking() {}

    public static void register() {
        ClientPlayNetworking.registerGlobalReceiver(
                DecorativeArmorUpdatePayload.ID,
                (payload, context) -> context.client().execute(() -> {
                    var world = context.client().world;
                    if (world == null) return;

                    if (!(world.getEntityById(payload.entityId())
                            instanceof PlayerEntity player)) {
                        return;
                    }

                    int slot = payload.slot();
                    if (slot < 0 || slot >= 4) return;

                    ((DecorativeArmorAccess) player)
                            .supplementaries$getDecorativeArmor()
                            .setStack(slot, payload.stack().copy());
                })
        );
    }
}