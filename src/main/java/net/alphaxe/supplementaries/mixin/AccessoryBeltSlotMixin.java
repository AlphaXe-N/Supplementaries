
package net.alphaxe.supplementaries.mixin;

import dev.emi.trinkets.SurvivalTrinketSlot;
import net.alphaxe.supplementaries.client.cosmetic.AccessoryBeltPositions;
import net.alphaxe.supplementaries.client.cosmetic.AccessoryBeltScreenState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.screen.slot.Slot;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(SurvivalTrinketSlot.class)
public abstract class AccessoryBeltSlotMixin {

    private boolean supplementaries$isSurvivalInventory() {
        return AccessoryBeltScreenState.isBeltActive(
                MinecraftClient.getInstance().currentScreen
        );
    }



    @Inject(method = "isEnabled", at = @At("HEAD"), cancellable = true)
    private void supplementaries$alwaysEnable(
            CallbackInfoReturnable<Boolean> cir
    ) {
        if (!supplementaries$isSurvivalInventory()) return;

        cir.setReturnValue(
                AccessoryBeltPositions.isVisible((Slot) (Object) this)
        );
    }


    @Inject(method = "isTrinketFocused", at = @At("HEAD"), cancellable = true)
    private void supplementaries$alwaysFocused(
            CallbackInfoReturnable<Boolean> cir
    ) {
        if (!supplementaries$isSurvivalInventory()) return;
        cir.setReturnValue(true);
    }

    @Inject(method = "renderAfterRegularSlots", at = @At("HEAD"), cancellable = true)
    private void supplementaries$renderNormally(
            CallbackInfoReturnable<Boolean> cir
    ) {
        if (!supplementaries$isSurvivalInventory()) return;
        cir.setReturnValue(false);
    }
}
