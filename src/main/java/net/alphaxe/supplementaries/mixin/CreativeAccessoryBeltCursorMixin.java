
package net.alphaxe.supplementaries.mixin;

import dev.emi.trinkets.TrinketSlot;
import net.alphaxe.supplementaries.Supplementaries;
import net.alphaxe.supplementaries.client.cosmetic.*;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.CreativeInventoryScreen;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.screen.slot.Slot;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;


@Mixin(HandledScreen.class)
public abstract class CreativeAccessoryBeltCursorMixin {

    @Shadow @Final
    protected net.minecraft.screen.ScreenHandler handler;

    @Shadow
    protected int x;

    @Shadow
    protected int y;

    private static final int BUTTON_SIZE = 16;
    private static final int BUTTON_OFFSET_X = -1;
    private static final int BUTTON_OFFSET_Y = 1;

    private static final Identifier EYE_TEXTURE =
            Identifier.of(Supplementaries.MOD_ID,
                    "textures/gui/cosmetic/eye.png");

    private static final Identifier EYE_HIDDEN_TEXTURE =
            Identifier.of(Supplementaries.MOD_ID,
                    "textures/gui/cosmetic/eye_hidden.png");

    @Inject(
            method = "renderCursorStack",
            at = @At("HEAD")
    )
    private void supplementaries$drawBeltOverlaysBeforeCursor(
            DrawContext context,
            int mouseX,
            int mouseY,
            CallbackInfo ci
    ) {
        MinecraftClient client = MinecraftClient.getInstance();

        if (client.currentScreen instanceof CreativeInventoryScreen screen) {
            if (!screen.isInventoryTabSelected()) return;

            // Draw the accessory belt only when it has slots.
            if (CreativeAccessoryBeltPositions.getTotalSlots(handler) > 0) {
                CreativeAccessoryBeltPositions.drawScroller(
                        context, handler, x, y
                );
            }

            // Always draw vanilla equipment buttons too.
            supplementaries$drawCreativeVisibilityButtons(context);
            return;
        }

        if (client.currentScreen instanceof InventoryScreen) {
            if (!AccessoryBeltScreenState.isBeltActive(client.currentScreen)) {
                return;
            }

            if (AccessoryBeltPositions.getTotalSlots(handler) > 0) {
                AccessoryBeltPositions.drawScroller(
                        context, handler, x, y
                );
            }
        }
    }

    private void supplementaries$drawCreativeVisibilityButtons(
            DrawContext context
    ) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null) return;



        for (Slot slot : this.handler.slots) {
            var key = CosmeticSlotKeys.getKey(slot, client.player);
            if (key == null) continue;

            if (slot instanceof TrinketSlot
                    && !CreativeAccessoryBeltPositions.isVisible(slot)) continue;


            boolean hidden = CosmeticVisibilityManager.isHidden(
                    client.player.getUuid(), key
            );

            Identifier texture = hidden
                    ? EYE_HIDDEN_TEXTURE
                    : EYE_TEXTURE;

            int buttonX = this.x + slot.x
                    + 16 - BUTTON_SIZE / 2 + BUTTON_OFFSET_X;

            int buttonY = this.y + slot.y
                    - BUTTON_SIZE / 2 + BUTTON_OFFSET_Y;

            context.drawTexture(
                    net.minecraft.client.gl.RenderPipelines.GUI_TEXTURED,
                    texture,
                    buttonX,
                    buttonY,
                    0.0F,
                    0.0F,
                    BUTTON_SIZE,
                    BUTTON_SIZE,
                    16,
                    16
            );
        }
    }
}
