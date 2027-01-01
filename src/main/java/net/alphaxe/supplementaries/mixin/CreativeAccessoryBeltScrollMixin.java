
package net.alphaxe.supplementaries.mixin;

import net.alphaxe.supplementaries.client.cosmetic.CreativeAccessoryBeltPositions;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.screen.ingame.CreativeInventoryScreen;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.screen.ScreenHandler;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(HandledScreen.class)
public abstract class CreativeAccessoryBeltScrollMixin {

    @Shadow @Final
    protected ScreenHandler handler;

    @Shadow
    protected int x;

    @Shadow
    protected int y;

    @Unique
    private boolean supplementaries$creativeDragging;

    @Unique
    private double supplementaries$creativeDragOffsetY;

    @Unique
    private boolean supplementaries$isCreativeBeltActive() {
        if (!((Object) this instanceof CreativeInventoryScreen screen)) {
            return false;
        }

        if (!screen.isInventoryTabSelected()) {
            return false;
        }

        return CreativeAccessoryBeltPositions.getTotalSlots(handler) > 0;
    }

    @Unique
    private boolean supplementaries$isOnCreativeScroller(
            double localX,
            double localY
    ) {
        int scrollerY =
                CreativeAccessoryBeltPositions.getScrollerY(handler);

        return localX >= CreativeAccessoryBeltPositions.SCROLLER_X
                && localX < CreativeAccessoryBeltPositions.SCROLLER_X
                + CreativeAccessoryBeltPositions.SCROLLER_WIDTH
                && localY >= scrollerY
                && localY < scrollerY
                + CreativeAccessoryBeltPositions.SCROLLER_HEIGHT;
    }

    @Unique
    private boolean supplementaries$isOnCreativeWheelArea(
            double localX,
            double localY
    ) {
        boolean onSlots =
                localX >= CreativeAccessoryBeltPositions.BELT_X
                        && localX < CreativeAccessoryBeltPositions.BELT_X + 16
                        && localY >= CreativeAccessoryBeltPositions.SLOT_START_Y
                        && localY < CreativeAccessoryBeltPositions.SLOT_START_Y
                        + CreativeAccessoryBeltPositions.VIEWPORT_HEIGHT;

        boolean onBackground =
                localX >= CreativeAccessoryBeltPositions.SCROLL_BACKGROUND_X
                        && localX < CreativeAccessoryBeltPositions.SCROLL_BACKGROUND_X
                        + CreativeAccessoryBeltPositions.SCROLL_BACKGROUND_WIDTH
                        && localY >= CreativeAccessoryBeltPositions.SCROLL_BACKGROUND_Y
                        && localY < CreativeAccessoryBeltPositions.SCROLL_BACKGROUND_Y
                        + CreativeAccessoryBeltPositions.SCROLL_BACKGROUND_HEIGHT;

        return onSlots || onBackground;
    }

    // =====================================
    // MOUSE WHEEL
    // =====================================

    @Inject(
            method = "mouseScrolled",
            at = @At("HEAD"),
            cancellable = true
    )
    private void supplementaries$scrollCreativeBelt(
            double mouseX,
            double mouseY,
            double horizontalAmount,
            double verticalAmount,
            CallbackInfoReturnable<Boolean> cir
    ) {
        if (!supplementaries$isCreativeBeltActive()) return;
        if (verticalAmount == 0) return;

        double localX = mouseX - this.x;
        double localY = mouseY - this.y;

        if (!supplementaries$isOnCreativeWheelArea(localX, localY)) {
            return;
        }

        int direction = verticalAmount < 0 ? 1 : -1;

        if (CreativeAccessoryBeltPositions.scroll(handler, direction)) {
            cir.setReturnValue(true);
        }
    }

    // =====================================
    // CLICK / TRACK JUMP / START DRAG
    // =====================================

    @Inject(
            method = "mouseClicked",
            at = @At("HEAD"),
            cancellable = true
    )
    private void supplementaries$clickCreativeScroller(
            Click click,
            boolean doubleClick,
            CallbackInfoReturnable<Boolean> cir
    ) {
        if (!supplementaries$isCreativeBeltActive()) return;
        if (click.button() != 0) return;

        if (CreativeAccessoryBeltPositions.getMaxScrollRows(handler) <= 0) {
            return;
        }

        double localX = click.x() - this.x;
        double localY = click.y() - this.y;

        if (!CreativeAccessoryBeltPositions.isInsideScrollArea(
                localX, localY
        )) {
            return;
        }

        int scrollerY =
                CreativeAccessoryBeltPositions.getScrollerY(handler);

        if (supplementaries$isOnCreativeScroller(localX, localY)) {
            // Grab the slider without snapping it.
            supplementaries$creativeDragOffsetY =
                    localY - scrollerY;
        } else {
            // Click the track to jump the slider.
            supplementaries$creativeDragOffsetY =
                    CreativeAccessoryBeltPositions.SCROLLER_HEIGHT / 2.0;

            CreativeAccessoryBeltPositions.setScrollFromScrollerTop(
                    handler,
                    localY - supplementaries$creativeDragOffsetY
            );
        }

        supplementaries$creativeDragging = true;
        cir.setReturnValue(true);
    }

    // =====================================
    // DRAG SLIDER
    // =====================================

    @Inject(
            method = "mouseDragged",
            at = @At("HEAD"),
            cancellable = true
    )
    private void supplementaries$dragCreativeScroller(
            Click click,
            double offsetX,
            double offsetY,
            CallbackInfoReturnable<Boolean> cir
    ) {
        if (!supplementaries$isCreativeBeltActive()) return;
        if (!supplementaries$creativeDragging) return;
        if (click.button() != 0) return;

        double localMouseY =
                click.y() + offsetY - this.y;

        CreativeAccessoryBeltPositions.setScrollFromScrollerTop(
                handler,
                localMouseY - supplementaries$creativeDragOffsetY
        );

        cir.setReturnValue(true);
    }

    // =====================================
    // RELEASE
    // =====================================

    @Inject(
            method = "mouseReleased",
            at = @At("HEAD")
    )
    private void supplementaries$releaseCreativeScroller(
            Click click,
            CallbackInfoReturnable<Boolean> cir
    ) {
        if (click.button() == 0) {
            supplementaries$creativeDragging = false;
        }
    }
}
