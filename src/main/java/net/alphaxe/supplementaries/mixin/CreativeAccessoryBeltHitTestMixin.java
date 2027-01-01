
package net.alphaxe.supplementaries.mixin;

import dev.emi.trinkets.CreativeTrinketSlot;
import net.alphaxe.supplementaries.client.cosmetic.CreativeAccessoryBeltPositions;
import net.minecraft.client.gui.screen.ingame.CreativeInventoryScreen;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.screen.slot.Slot;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(HandledScreen.class)
public abstract class CreativeAccessoryBeltHitTestMixin {

    @Inject(
            method = "isPointOverSlot",
            at = @At("HEAD"),
            cancellable = true
    )
    private void supplementaries$ignoreOffscreenCreativeSlots(
            Slot slot,
            double pointX,
            double pointY,
            CallbackInfoReturnable<Boolean> cir
    ) {
        if (!((Object) this instanceof CreativeInventoryScreen screen)) return;
        if (!(slot instanceof CreativeTrinketSlot)) return;

        // Accessory slots only participate in hit-testing on the inventory tab.
        if (!screen.isInventoryTabSelected()) {
            cir.setReturnValue(false);
            return;
        }

        if (!CreativeAccessoryBeltPositions.isVisible(slot)) {
            cir.setReturnValue(false);
        }
    }
}
