
package net.alphaxe.supplementaries.mixin;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import net.alphaxe.supplementaries.screen.EnchantmentStatsAccess;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.EnchantmentScreen;
import net.minecraft.client.gui.screen.ingame.ScreenHandlerProvider;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.screen.EnchantmentScreenHandler;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(EnchantmentScreen.class)
public abstract class EnchantmentScreenMixin {


    @Unique
    private static final int OVERLAY_X = 7;

    @Unique
    private static final int OVERLAY_Y = 74;

    @Unique
    private float supplementaries$animatedEterna;

    @Unique
    private float supplementaries$animatedQuanta;

    @Unique
    private float supplementaries$animatedArcana;

    @Unique
    private static final Identifier ENCHANTING_BACKGROUND =
            Identifier.of(
                    "supplementaries",
                    "textures/gui/enchanting_table.png"
            );

    @Unique
    private static final Identifier OVERLAY =
            Identifier.of("supplementaries", "textures/gui/enchanting_overlay.png");

    @Unique
    private static final Identifier ETERNA_FILL =
            Identifier.of("supplementaries", "textures/gui/eterna_fill.png");

    @Unique
    private static final Identifier QUANTA_FILL =
            Identifier.of("supplementaries", "textures/gui/quanta_fill.png");

    @Unique
    private static final Identifier ARCANA_FILL =
            Identifier.of("supplementaries", "textures/gui/arcana_fill.png");

    @Unique
    private static final int BAR_MAX_VALUE = 150;

    @Unique
    private static final int BAR_WIDTH = 110;

    @Unique
    private static final int BAR_HEIGHT = 5;

    @Unique
    private static final int ETERNA_X = 58;

    @Unique
    private static final int ETERNA_Y = 75;

    @Unique
    private static final int QUANTA_X = 58;

    @Unique
    private static final int QUANTA_Y = 85;

    @Unique
    private static final int ARCANA_X = 58;

    @Unique
    private static final int ARCANA_Y = 95;



    @Inject(
            method = "<init>(Lnet/minecraft/screen/EnchantmentScreenHandler;Lnet/minecraft/entity/player/PlayerInventory;Lnet/minecraft/text/Text;)V",
            at = @At("TAIL")
    )
    private void supplementaries$setBackgroundHeight(
            EnchantmentScreenHandler handler,
            PlayerInventory inventory,
            Text title,
            CallbackInfo ci
    ) {
        ((HandledScreenAccessor) (Object) this)
                .supplementaries$setBackgroundHeight(197);
    }

    @Redirect(
            method = "drawBackground",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/gui/DrawContext;drawTexture(Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lnet/minecraft/util/Identifier;IIFFIIII)V",
                    ordinal = 0
            )
    )
    private void supplementaries$replaceBackground(
            DrawContext context,
            RenderPipeline pipeline,
            Identifier texture,
            int x,
            int y,
            float u,
            float v,
            int width,
            int height,
            int textureWidth,
            int textureHeight
    ) {
        context.drawTexture(
                pipeline,
                ENCHANTING_BACKGROUND,
                x,
                y,
                0f,
                0f,
                width,
                height,
                176,
                197
        );
    }

    @Inject(method = "drawBackground", at = @At("TAIL"))
    private void supplementaries$renderBackground(
            DrawContext context,
            float deltaTicks,
            int mouseX,
            int mouseY,
            CallbackInfo ci
    ) {
        HandledScreenAccessor accessor = (HandledScreenAccessor) (Object) this;

        int x = accessor.supplementaries$getX();
        int y = accessor.supplementaries$getY();
        int width = accessor.supplementaries$getBackgroundWidth();
        int height = accessor.supplementaries$getBackgroundHeight();

        // Draw the overlay first.
        context.drawTexture(
                RenderPipelines.GUI_TEXTURED,
                OVERLAY,
                x + OVERLAY_X,
                y + OVERLAY_Y,
                0f,
                0f,
                161,
                27,
                161,
                27
        );

        // Retrieve the enchanting stats.
        EnchantmentStatsAccess stats =
                (EnchantmentStatsAccess) ((ScreenHandlerProvider<?>) (Object) this)
                        .getScreenHandler();

        // Actual synchronized values
        float targetEterna = stats.supplementaries$getEterna();
        float targetQuanta = stats.supplementaries$getQuanta();
        float targetArcana = stats.supplementaries$getArcana();

// Smoothly approach the actual values
        float animationSpeed = 0.12f;

        this.supplementaries$animatedEterna +=
                (targetEterna - this.supplementaries$animatedEterna) * animationSpeed;

        this.supplementaries$animatedQuanta +=
                (targetQuanta - this.supplementaries$animatedQuanta) * animationSpeed;

        this.supplementaries$animatedArcana +=
                (targetArcana - this.supplementaries$animatedArcana) * animationSpeed;

        // Draw the stat bars over the overlay.
        supplementaries$drawProgressBar(
                context,
                ETERNA_FILL,
                x + ETERNA_X,
                y + ETERNA_Y,
                Math.round(this.supplementaries$animatedEterna)
        );

        supplementaries$drawProgressBar(
                context,
                QUANTA_FILL,
                x + QUANTA_X,
                y + QUANTA_Y,
                Math.round(this.supplementaries$animatedQuanta)
        );

        supplementaries$drawProgressBar(
                context,
                ARCANA_FILL,
                x + ARCANA_X,
                y + ARCANA_Y,
                Math.round(this.supplementaries$animatedArcana)
        );
    }

    @Unique
    private void supplementaries$drawProgressBar(
            DrawContext context,
            Identifier texture,
            int x,
            int y,
            int value
    ) {
        int clampedValue = MathHelper.clamp(value, 0, BAR_MAX_VALUE);

        int fillWidth = Math.round(
                BAR_WIDTH * (clampedValue / (float) BAR_MAX_VALUE)
        );

        if (fillWidth <= 0) return;

        context.drawTexture(
                RenderPipelines.GUI_TEXTURED,
                texture,
                x,
                y,
                0f,
                0f,
                fillWidth,
                BAR_HEIGHT,
                BAR_WIDTH,
                BAR_HEIGHT
        );
    }
}
