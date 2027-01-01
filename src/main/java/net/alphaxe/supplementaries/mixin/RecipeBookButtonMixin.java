package net.alphaxe.supplementaries.mixin;

import net.alphaxe.supplementaries.inventory.RecipeBookButtonPositions;
import net.minecraft.client.gui.ScreenPos;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(InventoryScreen.class)
public abstract class RecipeBookButtonMixin {

    @Inject(
            method = "getRecipeBookButtonPos",
            at = @At("RETURN"),
            cancellable = true
    )
    private void supplementaries$moveRecipeBookButton(
            CallbackInfoReturnable<ScreenPos> cir
    ) {
        ScreenPos original = cir.getReturnValue();

        cir.setReturnValue(new ScreenPos(
                original.x() + RecipeBookButtonPositions.OFFSET_X,
                original.y() + RecipeBookButtonPositions.OFFSET_Y
        ));
    }
}