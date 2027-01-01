package net.alphaxe.supplementaries.mixin;

import net.alphaxe.supplementaries.client.cosmetic.AccessoryBeltPositions;
import net.minecraft.screen.PlayerScreenHandler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PlayerScreenHandler.class)
public abstract class AccessoryBeltLayoutMixin {

    @Inject(
            method = "trinkets$updateTrinketSlots",
            at = @At("TAIL"),
            remap = false
    )
    private void supplementaries$layoutAccessorySlots(
            boolean slotsChanged,
            CallbackInfo ci
    ) {
        AccessoryBeltPositions.layout(
                (PlayerScreenHandler) (Object) this
        );
    }
}