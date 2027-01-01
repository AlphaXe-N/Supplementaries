package net.alphaxe.supplementaries.mixin;

import net.alphaxe.supplementaries.inventory.DecorativeArmorSlots;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.screen.PlayerScreenHandler;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PlayerScreenHandler.class)
public abstract class DecorativeArmorHandlerMixin {

    @Shadow
    @Final
    private PlayerEntity owner;

    @Unique
    private boolean supplementaries$decorativeSlotsAdded;

    @Inject(
            method = "trinkets$updateTrinketSlots",
            at = @At("TAIL"),
            remap = false
    )
    private void supplementaries$addDecorativeArmorSlots(
            boolean slotsChanged,
            CallbackInfo ci
    ) {
        if (supplementaries$decorativeSlotsAdded) return;

        DecorativeArmorSlots.add(
                (PlayerScreenHandler) (Object) this,
                owner
        );

        supplementaries$decorativeSlotsAdded = true;
    }
}