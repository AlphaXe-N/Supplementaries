package net.alphaxe.supplementaries.mixin;

import net.alphaxe.supplementaries.client.cosmetic.CreativeDecorativeArmorSlot;
import net.alphaxe.supplementaries.inventory.DecorativeArmorInventory;
import net.alphaxe.supplementaries.inventory.DecorativeArmorSlots;
import net.alphaxe.supplementaries.inventory.DecorativeArmorSlot;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ingame.CreativeInventoryScreen;
import net.minecraft.client.gui.screen.ingame.CreativeInventoryScreen.CreativeScreenHandler;
import net.minecraft.item.ItemGroup;
import net.minecraft.screen.slot.Slot;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(CreativeInventoryScreen.class)
public abstract class CreativeDecorativeArmorMixin {

    @Inject(
            method = "setSelectedTab",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/screen/slot/Slot;<init>(Lnet/minecraft/inventory/Inventory;III)V"
            )
    )
    private void supplementaries$addCreativeDecorativeArmor(
            ItemGroup group,
            CallbackInfo ci
    ) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null) return;

        if (group.getType() != ItemGroup.Type.INVENTORY) return;

        CreativeScreenHandler creativeHandler =
                (CreativeScreenHandler) ((HandledScreenAccessor) this)
                        .supplementaries$getHandler();

        for (Slot slot : client.player.playerScreenHandler.slots) {
            if (!(slot instanceof DecorativeArmorSlot decorativeSlot)) {
                continue;
            }

            int x;
            int y;

            switch (decorativeSlot.getIndex()) {
                case DecorativeArmorInventory.HELMET -> {
                    x = DecorativeArmorSlots.CREATIVE_HELMET_X;
                    y = DecorativeArmorSlots.CREATIVE_HELMET_Y;
                }
                case DecorativeArmorInventory.CHESTPLATE -> {
                    x = DecorativeArmorSlots.CREATIVE_CHESTPLATE_X;
                    y = DecorativeArmorSlots.CREATIVE_CHESTPLATE_Y;
                }
                case DecorativeArmorInventory.LEGGINGS -> {
                    x = DecorativeArmorSlots.CREATIVE_LEGGINGS_X;
                    y = DecorativeArmorSlots.CREATIVE_LEGGINGS_Y;
                }
                case DecorativeArmorInventory.BOOTS -> {
                    x = DecorativeArmorSlots.CREATIVE_BOOTS_X;
                    y = DecorativeArmorSlots.CREATIVE_BOOTS_Y;
                }
                default -> {
                    continue;
                }
            }

            creativeHandler.slots.add(new CreativeDecorativeArmorSlot(
                    decorativeSlot,
                    decorativeSlot.getIndex(),
                    x,
                    y
            ));
        }
    }
}