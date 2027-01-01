
package net.alphaxe.supplementaries.mixin;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.EnchantmentScreen;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(HandledScreen.class)
public abstract class HandledScreenMixin {


    // Eterna position
    @Unique
    private static final int ETERNA_TEXT_X = 19;

    @Unique
    private static final int ETERNA_TEXT_Y = 74;

    // Quanta position
    @Unique
    private static final int QUANTA_TEXT_X = 19;

    @Unique
    private static final int QUANTA_TEXT_Y = 84;

    // Arcana position
    @Unique
    private static final int ARCANA_TEXT_X = 19;

    @Unique
    private static final int ARCANA_TEXT_Y = 94;

    // Hide only the vanilla Inventory label in the enchanting screen.
    @Redirect(
            method = "drawForeground",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/gui/DrawContext;drawText(Lnet/minecraft/client/font/TextRenderer;Lnet/minecraft/text/Text;IIIZ)V"
            )
    )
    private void supplementaries$moveInventoryLabel(
            DrawContext context,
            net.minecraft.client.font.TextRenderer textRenderer,
            Text text,
            int x,
            int y,
            int color,
            boolean shadow
    ) {
        if ((Object) this instanceof EnchantmentScreen
                && text.equals(Text.translatable("container.inventory"))) {

            context.drawText(textRenderer, text, 7, 105, color, shadow);
            return;
        }

        context.drawText(textRenderer, text, x, y, color, shadow);
    }

    // Draw our replacement labels.
    @Inject(method = "drawForeground", at = @At("TAIL"))
    private void supplementaries$renderCustomLabels(
            DrawContext context,
            int mouseX,
            int mouseY,
            CallbackInfo ci
    ) {
        if (!((Object) this instanceof EnchantmentScreen)) {
            return;
        }

        var textRenderer = MinecraftClient.getInstance().textRenderer;

        context.drawText(
                textRenderer,
                Text.literal("Eterna"),
                ETERNA_TEXT_X,
                ETERNA_TEXT_Y,
                0xFF3DB53D,
                false
        );

        context.drawText(
                textRenderer,
                Text.literal("Quanta"),
                QUANTA_TEXT_X,
                QUANTA_TEXT_Y,
                0xFFFC5454,
                false
        );

        context.drawText(
                textRenderer,
                Text.literal("Arcana"),
                ARCANA_TEXT_X,
                ARCANA_TEXT_Y,
                0xFFA800A8,
                false
        );
    }
}
