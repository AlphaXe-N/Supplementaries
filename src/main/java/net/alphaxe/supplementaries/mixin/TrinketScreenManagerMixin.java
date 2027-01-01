
package net.alphaxe.supplementaries.mixin;

import dev.emi.trinkets.TrinketScreenManager;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.CreativeInventoryScreen;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(TrinketScreenManager.class)
public abstract class TrinketScreenManagerMixin {

    @Unique
    private static boolean supplementaries$shouldDisableGroups() {
        var screen = MinecraftClient.getInstance().currentScreen;

        return screen instanceof InventoryScreen
                || screen instanceof CreativeInventoryScreen creative
                && creative.isInventoryTabSelected();
    }

    @Inject(
            method = "update",
            at = @At("HEAD"),
            cancellable = true
    )
    private static void supplementaries$disableGroupSelection(
            float mouseX,
            float mouseY,
            CallbackInfo ci
    ) {
        if (supplementaries$shouldDisableGroups()) {
            TrinketScreenManager.removeSelections();
            ci.cancel();
        }
    }

    @Inject(
            method = "drawExtraGroups",
            at = @At("HEAD"),
            cancellable = true
    )
    private static void supplementaries$disableExtraGroups(
            DrawContext context,
            CallbackInfo ci
    ) {
        if (!supplementaries$shouldDisableGroups()) return;
        ci.cancel();
    }

    @Inject(
            method = "drawActiveGroup",
            at = @At("HEAD"),
            cancellable = true
    )
    private static void supplementaries$disableActiveGroup(
            DrawContext context,
            CallbackInfo ci
    ) {
        if (!supplementaries$shouldDisableGroups()) return;
        ci.cancel();
    }
}
