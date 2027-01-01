package net.alphaxe.supplementaries.client.cosmetic;

import net.alphaxe.supplementaries.inventory.DecorativeArmorAccess;
import net.alphaxe.supplementaries.inventory.DecorativeArmorInventory;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;

public final class DecorativeArmorRenderHelper {

    private DecorativeArmorRenderHelper() {}

    public static ItemStack getReplacement(
            PlayerEntity player,
            EquipmentSlot equipmentSlot
    ) {
        int index;
        String slotName;

        switch (equipmentSlot) {
            case HEAD -> {
                index = DecorativeArmorInventory.HELMET;
                slotName = "helmet";
            }
            case CHEST -> {
                index = DecorativeArmorInventory.CHESTPLATE;
                slotName = "chestplate";
            }
            case LEGS -> {
                index = DecorativeArmorInventory.LEGGINGS;
                slotName = "leggings";
            }
            case FEET -> {
                index = DecorativeArmorInventory.BOOTS;
                slotName = "boots";
            }
            default -> {
                return null;
            }
        }

        DecorativeArmorInventory inventory =
                ((DecorativeArmorAccess) player)
                        .supplementaries$getDecorativeArmor();

        ItemStack decorativeStack = inventory.getStack(index);

        if (decorativeStack.isEmpty()) {
            return null;
        }

        CosmeticVisibilityManager.SlotKey key =
                new CosmeticVisibilityManager.SlotKey(
                        "decorative_armor",
                        slotName,
                        0
                );

        if (CosmeticVisibilityManager.isHidden(
                player.getUuid(), key
        )) {
            return null;
        }

        return decorativeStack;
    }
}