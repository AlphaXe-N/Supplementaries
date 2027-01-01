
package net.alphaxe.supplementaries.mixin;

import dev.emi.trinkets.CreativeTrinketSlot;
import net.alphaxe.supplementaries.client.cosmetic.CreativeAccessoryBeltPositions;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ingame.CreativeInventoryScreen;
import net.minecraft.screen.slot.Slot;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(targets = "net.minecraft.client.gui.screen.ingame.CreativeInventoryScreen$CreativeSlot")
public abstract class CreativeAccessoryBeltSlotMixin {

    @Inject(
            method = "isEnabled",
            at = @At("HEAD"),
            cancellable = true
    )
    private void supplementaries$enableCreativeTrinketSlots(
            CallbackInfoReturnable<Boolean> cir
    ) {
        if (!((Object) this instanceof CreativeTrinketSlot slot)) return;

        if (!(MinecraftClient.getInstance().currentScreen
                instanceof CreativeInventoryScreen screen)) {
            return;
        }

        if (!screen.isInventoryTabSelected()) {
            cir.setReturnValue(false);
            return;
        }

        cir.setReturnValue(
                CreativeAccessoryBeltPositions.isVisible((Slot) slot)
        );
    }
}
