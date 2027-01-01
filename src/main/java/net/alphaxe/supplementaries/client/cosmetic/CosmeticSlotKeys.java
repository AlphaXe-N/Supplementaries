package net.alphaxe.supplementaries.client.cosmetic;

import dev.emi.trinkets.TrinketSlot;
import net.alphaxe.supplementaries.inventory.DecorativeArmorSlot;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ingame.CreativeInventoryScreen;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.screen.slot.Slot;

public final class CosmeticSlotKeys {

    private CosmeticSlotKeys() {}

    public static CosmeticVisibilityManager.SlotKey getKey(
            Slot slot,
            PlayerEntity player
    ) {
        if (slot instanceof CreativeDecorativeArmorSlot creativeSlot) {
            slot = creativeSlot.supplementaries$getOriginal();
        }

        if (slot instanceof DecorativeArmorSlot) {
            String name = switch (slot.getIndex()) {
                case 0 -> "helmet";
                case 1 -> "chestplate";
                case 2 -> "leggings";
                case 3 -> "boots";
                default -> null;
            };

            if (name != null) {
                return new CosmeticVisibilityManager.SlotKey(
                        "decorative_armor", name, 0
                );
            }
        }


        if (slot instanceof TrinketSlot trinketSlot) {
            var type = trinketSlot.getType();

            return new CosmeticVisibilityManager.SlotKey(
                    type.getGroup(),
                    type.getName(),
                    slot.getIndex()
            );
        }

        if (slot.inventory != player.getInventory()) {
            return null;
        }

        boolean creative = MinecraftClient.getInstance().currentScreen
                instanceof CreativeInventoryScreen;

        if (creative) {
            return switch (slot.getIndex()) {
                case 5 -> new CosmeticVisibilityManager.SlotKey(
                        "vanilla_armor", "helmet", 0);
                case 6 -> new CosmeticVisibilityManager.SlotKey(
                        "vanilla_armor", "chestplate", 0);
                case 7 -> new CosmeticVisibilityManager.SlotKey(
                        "vanilla_armor", "leggings", 0);
                case 8 -> new CosmeticVisibilityManager.SlotKey(
                        "vanilla_armor", "boots", 0);
                case 45 -> new CosmeticVisibilityManager.SlotKey(
                        "vanilla_hand", "offhand", 0);
                default -> null;
            };
        }

        return switch (slot.getIndex()) {
            case 39 -> new CosmeticVisibilityManager.SlotKey(
                    "vanilla_armor", "helmet", 0);
            case 38 -> new CosmeticVisibilityManager.SlotKey(
                    "vanilla_armor", "chestplate", 0);
            case 37 -> new CosmeticVisibilityManager.SlotKey(
                    "vanilla_armor", "leggings", 0);
            case 36 -> new CosmeticVisibilityManager.SlotKey(
                    "vanilla_armor", "boots", 0);
            case 40 -> new CosmeticVisibilityManager.SlotKey(
                    "vanilla_hand", "offhand", 0);
            default -> null;
        };
    }

    public static boolean isVanillaEquipmentSlot(
            Slot slot,
            PlayerEntity player
    ) {
        return slot.inventory == player.getInventory()
                && slot.getIndex() >= 36
                && slot.getIndex() <= 40;
    }
}