package net.alphaxe.supplementaries.network;

import net.alphaxe.supplementaries.inventory.DecorativeArmorAccess;
import net.alphaxe.supplementaries.inventory.DecorativeArmorInventory;
import net.fabricmc.fabric.api.networking.v1.*;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.server.network.ServerPlayerEntity;

import java.util.HashSet;
import java.util.Set;

public class ModNetworking {

    public static void registerPayloads() {
        PayloadTypeRegistry.playS2C().register(
                DecorativeArmorUpdatePayload.ID,
                DecorativeArmorUpdatePayload.CODEC
        );

        PayloadTypeRegistry.playS2C().register(
                TotemEffectPacket.ID,
                TotemEffectPacket.CODEC
        );

        PayloadTypeRegistry.playC2S().register(
                DecorativeArmorSyncPayload.ID,
                DecorativeArmorSyncPayload.CODEC
        );

        PayloadTypeRegistry.playC2S().register(
                DragonFlightControlPayload.ID,
                DragonFlightControlPayload.CODEC
        );

        ServerPlayNetworking.registerGlobalReceiver(
                DecorativeArmorSyncPayload.ID,
                (payload, context) -> {
                    var player = context.player();

                    // Only accept changes from creative-mode players.
                    if (!player.isCreative()) return;

                    int slot = payload.slot();
                    if (slot < 0 || slot >= 4) return;

                    ItemStack stack = payload.stack();

                    // Validate the armor type on the server.
                    boolean valid = stack.isEmpty() || switch (slot) {
                        case DecorativeArmorInventory.HELMET ->
                                stack.isIn(ItemTags.HEAD_ARMOR);
                        case DecorativeArmorInventory.CHESTPLATE ->
                                stack.isIn(ItemTags.CHEST_ARMOR);
                        case DecorativeArmorInventory.LEGGINGS ->
                                stack.isIn(ItemTags.LEG_ARMOR);
                        case DecorativeArmorInventory.BOOTS ->
                                stack.isIn(ItemTags.FOOT_ARMOR);
                        default -> false;
                    };

                    if (!valid) return;

                    DecorativeArmorInventory inventory =
                            ((DecorativeArmorAccess) player)
                                    .supplementaries$getDecorativeArmor();

                    ItemStack copy = stack.copy();

                    if (!copy.isEmpty()) {
                        copy.setCount(1);
                    }

                    inventory.setStack(slot, copy);

                    // Update the owner and everyone tracking them.
                    sendDecorativeArmor(player, player, slot);

                    for (ServerPlayerEntity tracker : PlayerLookup.tracking(player)) {
                        sendDecorativeArmor(tracker, player, slot);
                    }
                }
        );

        ServerPlayNetworking.registerGlobalReceiver(
                DragonFlightControlPayload.ID,
                (payload, context) -> {
                    context.server().execute(() -> {
                        ServerPlayerEntity player = context.player();

                        if (!(player.getVehicle()
                                instanceof net.alphaxe.supplementaries.entity.dragon.TameableDragon dragon)) {
                            return;
                        }

                        if (dragon.getControllingPassenger() != player) {
                            return;
                        }

                        dragon.setRiderDescending(payload.descending());
                    });
                }
        );

        EntityTrackingEvents.START_TRACKING.register((entity, player) -> {
            if (entity instanceof ServerPlayerEntity owner) {
                sendAllDecorativeArmor(player, owner);
            }
        });

        ServerPlayConnectionEvents.JOIN.register((handler, sender, server) -> {
            sendAllDecorativeArmor(handler.player, handler.player);
        });
    }

    private static void sendDecorativeArmor(
            ServerPlayerEntity receiver,
            ServerPlayerEntity owner,
            int slot
    ) {
        DecorativeArmorInventory inventory =
                ((DecorativeArmorAccess) owner)
                        .supplementaries$getDecorativeArmor();

        ServerPlayNetworking.send(
                receiver,
                new DecorativeArmorUpdatePayload(
                        owner.getId(),
                        slot,
                        inventory.getStack(slot).copy()
                )
        );
    }

    public static void syncDecorativeArmorToOwner(
            ServerPlayerEntity player
    ) {
        for (int i = 0; i < 4; i++) {
            sendDecorativeArmor(player, player, i);
        }
    }

    private static void sendAllDecorativeArmor(
            ServerPlayerEntity receiver,
            ServerPlayerEntity owner
    ) {
        for (int i = 0; i < 4; i++) {
            sendDecorativeArmor(receiver, owner, i);
        }
    }

    public static void sendTotemEffect(ItemStack stack, Entity entity) {
        Set<ServerPlayerEntity> players =
                new HashSet<>(PlayerLookup.tracking(entity));

        if (entity instanceof ServerPlayerEntity player) {
            players.add(player);
        }

        TotemEffectPacket packet =
                new TotemEffectPacket(stack.copy(), entity.getId());

        for (ServerPlayerEntity player : players) {
            ServerPlayNetworking.send(player, packet);
        }
    }
}