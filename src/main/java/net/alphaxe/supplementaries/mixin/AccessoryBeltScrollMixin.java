package net.alphaxe.supplementaries.mixin;

import net.alphaxe.supplementaries.client.cosmetic.AccessoryBeltPositions;
import net.alphaxe.supplementaries.client.cosmetic.AccessoryBeltScreenState;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.screen.Screen;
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
public abstract class AccessoryBeltScrollMixin {

    @Shadow @Final
    protected ScreenHandler handler;

    @Shadow
    protected int x;

    @Shadow
    protected int y;

    @Unique
    private boolean supplementaries$draggingScrollbar;

    @Unique
    private double supplementaries$dragOffsetY;

    private boolean supplementaries$isInventory() {
        return AccessoryBeltScreenState.isBeltActive(
                (Screen) (Object) this
        );
    }

    @Unique
    private boolean supplementaries$isInsideScrollArea(
            double localX,
            double localY
    ) {
        return localX >= AccessoryBeltPositions.SCROLL_AREA_X1
                && localX < AccessoryBeltPositions.SCROLL_AREA_X2
                && localY >= AccessoryBeltPositions.SCROLL_AREA_Y1
                && localY < AccessoryBeltPositions.SCROLL_AREA_Y2;
    }

    @Unique
    private boolean supplementaries$isOnScroller(
            double localX,
            double localY
    ) {
        int scrollerY = AccessoryBeltPositions.getScrollerY(handler);

        return localX >= AccessoryBeltPositions.SCROLLER_X
                && localX < AccessoryBeltPositions.SCROLLER_X
                + AccessoryBeltPositions.SCROLLER_WIDTH
                && localY >= scrollerY
                && localY < scrollerY
                + AccessoryBeltPositions.SCROLLER_HEIGHT;
    }

    private boolean supplementaries$isOnScrollArea(
            double localX,
            double localY
    ) {
        boolean onSlots =
                localX >= AccessoryBeltPositions.BELT_X
                        && localX < AccessoryBeltPositions.BELT_X + 16
                        && localY >= AccessoryBeltPositions.SLOT_START_Y
                        && localY < AccessoryBeltPositions.SLOT_START_Y
                        + AccessoryBeltPositions.VIEWPORT_HEIGHT;

        boolean onScrollbar =
                localX >= AccessoryBeltPositions.SCROLL_BACKGROUND_X
                        && localX < AccessoryBeltPositions.SCROLL_BACKGROUND_X
                        + AccessoryBeltPositions.SCROLL_BACKGROUND_WIDTH
                        && localY >= AccessoryBeltPositions.SCROLL_BACKGROUND_Y
                        && localY < AccessoryBeltPositions.SCROLL_BACKGROUND_Y
                        + AccessoryBeltPositions.SCROLL_BACKGROUND_HEIGHT;

        return onSlots || onScrollbar;
    }

    // Mouse wheel scrolling over the accessory belt.
    @Inject(
            method = "mouseScrolled",
            at = @At("HEAD"),
            cancellable = true
    )
    private void supplementaries$scrollAccessoryBelt(
            double mouseX,
            double mouseY,
            double horizontalAmount,
            double verticalAmount,
            CallbackInfoReturnable<Boolean> cir
    ) {
        if (!supplementaries$isInventory()) return;

        double localX = mouseX - this.x;
        double localY = mouseY - this.y;

        if (!supplementaries$isOnScrollArea(localX, localY)) {
            return;
        }

        if (verticalAmount == 0) return;

        int direction = verticalAmount < 0 ? 1 : -1;

        if (AccessoryBeltPositions.scroll(handler, direction)) {
            cir.setReturnValue(true);
        }
    }

    // Clicking the background or slider.
    @Inject(
            method = "mouseClicked",
            at = @At("HEAD"),
            cancellable = true
    )
    private void supplementaries$startScrollbarDrag(
            Click click,
            boolean doubleClick,
            CallbackInfoReturnable<Boolean> cir
    ) {
        if (!supplementaries$isInventory()) return;
        if (click.button() != 0) return;
        if (AccessoryBeltPositions.getMaxScrollRows(handler) <= 0) return;

        double localX = click.x() - this.x;
        double localY = click.y() - this.y;

        // Only clicks inside our adjustable interaction rectangle.
        if (!supplementaries$isInsideScrollArea(localX, localY)) return;

        int scrollerY = AccessoryBeltPositions.getScrollerY(handler);

        if (supplementaries$isOnScroller(localX, localY)) {
            // Grab the slider without snapping it.
            supplementaries$dragOffsetY = localY - scrollerY;
        } else {
            // Click the track to jump the slider.
            supplementaries$dragOffsetY =
                    AccessoryBeltPositions.SCROLLER_HEIGHT / 2.0;

            AccessoryBeltPositions.setScrollFromScrollerTop(
                    handler,
                    localY - supplementaries$dragOffsetY
            );
        }

        supplementaries$draggingScrollbar = true;
        cir.setReturnValue(true);
    }

    // Dragging the slider.
    @Inject(
            method = "mouseDragged",
            at = @At("HEAD"),
            cancellable = true
    )
    private void supplementaries$dragScrollbar(
            Click click,
            double offsetX,
            double offsetY,
            CallbackInfoReturnable<Boolean> cir
    ) {
        if (!supplementaries$isInventory()) return;
        if (!supplementaries$draggingScrollbar) return;
        if (click.button() != 0) return;

        double localMouseY =
                click.y() + offsetY - this.y;

        AccessoryBeltPositions.setScrollFromScrollerTop(
                handler,
                localMouseY - supplementaries$dragOffsetY
        );

        cir.setReturnValue(true);
    }

    // Stop dragging when the mouse button is released.
    @Inject(
            method = "mouseReleased",
            at = @At("HEAD")
    )
    private void supplementaries$stopScrollbarDrag(
            Click click,
            CallbackInfoReturnable<Boolean> cir
    ) {
        if (click.button() == 0) {
            supplementaries$draggingScrollbar = false;
        }
    }
}