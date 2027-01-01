package net.alphaxe.supplementaries.mixin;

import net.alphaxe.supplementaries.client.cosmetic.AccessoryBeltPositions;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.screen.PlayerScreenHandler;
import net.minecraft.screen.ScreenHandler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(InventoryScreen.class)
public abstract class AccessoryBeltScreenMixin {

    @Inject(method = "init", at = @At("TAIL"))
    private void supplementaries$reapplyBeltLayout(CallbackInfo ci) {
        ScreenHandler handler =
                ((HandledScreenAccessor) this).supplementaries$getHandler();

        if (handler instanceof PlayerScreenHandler playerHandler) {
            AccessoryBeltPositions.layout(playerHandler);
        }
    }
}