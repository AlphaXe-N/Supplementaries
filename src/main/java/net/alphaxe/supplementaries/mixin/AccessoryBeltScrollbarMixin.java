package net.alphaxe.supplementaries.mixin;

import net.alphaxe.supplementaries.client.cosmetic.AccessoryBeltPositions;
import net.alphaxe.supplementaries.client.cosmetic.AccessoryBeltScreenState;
import net.alphaxe.supplementaries.inventory.DecorativeArmorSlots;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.screen.PlayerScreenHandler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(InventoryScreen.class)
public abstract class AccessoryBeltScrollbarMixin {

    @Inject(method = "drawBackground", at = @At("HEAD"))
    private void supplementaries$updateDecorativeArmorPositions(
            DrawContext context,
            float delta,
            int mouseX,
            int mouseY,
            CallbackInfo ci
    ) {
        HandledScreenAccessor accessor = (HandledScreenAccessor) this;

        DecorativeArmorSlots.updatePositions(
                (PlayerScreenHandler) accessor.supplementaries$getHandler(),
                (Screen) (Object) this
        );
    }
    @Inject(method = "drawBackground", at = @At("TAIL"))
    private void supplementaries$drawDecorativeArmorBackground(
            DrawContext context,
            float delta,
            int mouseX,
            int mouseY,
            CallbackInfo ci
    ) {
        HandledScreenAccessor accessor = (HandledScreenAccessor) this;

        int offset = DecorativeArmorSlots.getOffsetX((Screen) (Object) this);

        context.drawTexture(
                RenderPipelines.GUI_TEXTURED,
                DecorativeArmorSlots.BACKGROUND_TEXTURE,
                accessor.supplementaries$getX()
                        + DecorativeArmorSlots.BACKGROUND_X + offset,
                accessor.supplementaries$getY()
                        + DecorativeArmorSlots.BACKGROUND_Y,
                0.0f, 0.0f,
                DecorativeArmorSlots.BACKGROUND_WIDTH,
                DecorativeArmorSlots.BACKGROUND_HEIGHT,
                DecorativeArmorSlots.BACKGROUND_WIDTH,
                DecorativeArmorSlots.BACKGROUND_HEIGHT
        );
    }

    @Inject(method = "drawBackground", at = @At("TAIL"))
    private void supplementaries$drawScrollBackground(
            DrawContext context,
            float delta,
            int mouseX,
            int mouseY,
            CallbackInfo ci
    ) {
        if (!AccessoryBeltScreenState.isBeltActive(
                (Screen) (Object) this
        )) return;

        HandledScreenAccessor accessor = (HandledScreenAccessor) this;

        AccessoryBeltPositions.drawScrollBackground(
                context,
                accessor.supplementaries$getX(),
                accessor.supplementaries$getY()
        );
    }
}