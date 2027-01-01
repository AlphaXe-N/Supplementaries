
package net.alphaxe.supplementaries.mixin;

import dev.emi.trinkets.TrinketSlot;
import net.alphaxe.supplementaries.Supplementaries;
import net.alphaxe.supplementaries.client.cosmetic.AccessoryBeltPositions;
import net.alphaxe.supplementaries.client.cosmetic.CosmeticSlotKeys;
import net.alphaxe.supplementaries.client.cosmetic.CosmeticVisibilityManager;
import net.alphaxe.supplementaries.client.cosmetic.CreativeAccessoryBeltPositions;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.CreativeInventoryScreen;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(HandledScreen.class)
public abstract class CosmeticVisibilityScreenMixin {

    @Shadow @Final protected ScreenHandler handler;
    @Shadow protected int x;
    @Shadow protected int y;

    private static final int BUTTON_SIZE = 16;

    private static final int CLICK_SIZE = 6;

    // Position of the 6x6 clickable area inside the 16x16 texture.
    private static final int CLICK_OFFSET_X = 5;
    private static final int CLICK_OFFSET_Y = 5;

    // Fine-tune the position relative to the slot's top-right corner.
    private static final int BUTTON_OFFSET_X = -1;
    private static final int BUTTON_OFFSET_Y = 1;

    private static final Identifier EYE_TEXTURE =
            Identifier.of(Supplementaries.MOD_ID, "textures/gui/cosmetic/eye.png");

    private static final Identifier EYE_HIDDEN_TEXTURE =
            Identifier.of(Supplementaries.MOD_ID, "textures/gui/cosmetic/eye_hidden.png");

    private static int getButtonX(Slot slot) {
        return slot.x + 16 - BUTTON_SIZE / 2 + BUTTON_OFFSET_X;
    }

    private static int getButtonY(Slot slot) {
        return slot.y - BUTTON_SIZE / 2 + BUTTON_OFFSET_Y;
    }

    @Inject(method = "drawSlot", at = @At("TAIL"))
    private void supplementaries$drawVisibilityButton(
            DrawContext context,
            Slot slot,
            int mouseX,
            int mouseY,
            CallbackInfo ci
    ) {
        MinecraftClient client = MinecraftClient.getInstance();

        // Creative buttons are drawn separately.
        if (client.currentScreen instanceof CreativeInventoryScreen) return;
        if (client.player == null) return;

        var key = CosmeticSlotKeys.getKey(slot, client.player);
        if (key == null) return;

        // Don't show buttons for empty vanilla equipment slots.


        // Check whether a Trinkets slot is currently visible.
        if (slot instanceof TrinketSlot
                && !AccessoryBeltPositions.isVisible(slot)) return;

        boolean hidden = CosmeticVisibilityManager.isHidden(
                client.player.getUuid(), key
        );

        Identifier texture = hidden
                ? EYE_HIDDEN_TEXTURE
                : EYE_TEXTURE;

        context.drawTexture(
                RenderPipelines.GUI_TEXTURED,
                texture,
                getButtonX(slot),
                getButtonY(slot),
                0.0F,
                0.0F,
                BUTTON_SIZE,
                BUTTON_SIZE,
                16,
                16
        );
    }

    @Inject(
            method = "mouseClicked",
            at = @At("HEAD"),
            cancellable = true
    )
    private void supplementaries$clickVisibilityButton(
            Click click,
            boolean doubleClick,
            CallbackInfoReturnable<Boolean> cir
    ) {
        if (click.button() != 0) return;

        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null) return;

        double mouseX = click.x();
        double mouseY = click.y();

        double localX = mouseX - this.x;
        double localY = mouseY - this.y;

        boolean creative =
                client.currentScreen instanceof CreativeInventoryScreen;

        if (creative) {
            if (!((CreativeInventoryScreen) client.currentScreen)
                    .isInventoryTabSelected()) {
                return;
            }
        }

        for (Slot slot : this.handler.slots) {

            var key = CosmeticSlotKeys.getKey(slot, client.player);
            if (key == null) continue;

            // Don't show or activate buttons for empty vanilla equipment slots.


            // Trinkets slots have their own visibility/layout rules.
            if (slot instanceof TrinketSlot) {
                boolean visible = creative
                        ? CreativeAccessoryBeltPositions.isVisible(slot)
                        : AccessoryBeltPositions.isVisible(slot);

                if (!visible) continue;
            }

            int bx = getButtonX(slot) + CLICK_OFFSET_X;
            int by = getButtonY(slot) + CLICK_OFFSET_Y;

            boolean inside =
                    localX >= bx && localX < bx + CLICK_SIZE
                            && localY >= by && localY < by + CLICK_SIZE;

            if (!inside) continue;

            CosmeticVisibilityManager.toggle(
                    client.player.getUuid(), key
            );

            cir.setReturnValue(true);
            return;
        }
    }
}
