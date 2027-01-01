package net.alphaxe.supplementaries.mixin;

import dev.emi.trinkets.SurvivalTrinketSlot;
import net.alphaxe.supplementaries.client.cosmetic.AccessoryBeltPositions;
import net.alphaxe.supplementaries.client.cosmetic.AccessoryBeltScreenState;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.client.gui.screen.ingame.RecipeBookScreen;
import net.minecraft.screen.slot.Slot;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(RecipeBookScreen.class)
public abstract class AccessoryBeltClickBoundsMixin {

    @Inject(
            method = "isClickOutsideBounds",
            at = @At("HEAD"),
            cancellable = true
    )
    private void supplementaries$allowBeltClicks(
            double mouseX,
            double mouseY,
            int left,
            int top,
            CallbackInfoReturnable<Boolean> cir
    ) {
        if (!((Object) this instanceof InventoryScreen screen)) return;

        double localX = mouseX - left;
        double localY = mouseY - top;

        // Accessory belt is inactive while recipe book is open.
        if (!AccessoryBeltScreenState.isBeltActive(screen)) return;

        if (AccessoryBeltPositions.isInsideGuiArea(localX, localY)
                || AccessoryBeltPositions.isInsideScrollArea(localX, localY)) {
            cir.setReturnValue(false);
            return;
        }

        var handler =
                ((HandledScreenAccessor) this).supplementaries$getHandler();

        for (Slot slot : handler.slots) {
            if (!(slot instanceof SurvivalTrinketSlot)) continue;

            boolean inside =
                    localX >= slot.x && localX < slot.x + 16
                            && localY >= slot.y && localY < slot.y + 16;

            if (inside) {
                cir.setReturnValue(false);
                return;
            }
        }
    }
}