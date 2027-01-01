
package net.alphaxe.supplementaries.client.cosmetic;

import dev.emi.trinkets.CreativeTrinketSlot;
import net.alphaxe.supplementaries.Supplementaries;
import net.alphaxe.supplementaries.mixin.SlotPositionAccessor;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.util.Identifier;

public final class CreativeAccessoryBeltPositions {

    private CreativeAccessoryBeltPositions() {}

    // =====================================
    // CREATIVE BELT CONFIGURATION
    // =====================================

    public static int SCROLL_AREA_X1 = -38;
    public static int SCROLL_AREA_Y1 = 8;
    public static int SCROLL_AREA_X2 = -26;
    public static int SCROLL_AREA_Y2 = 150;

    public static int BELT_X = -19;
    public static int SLOT_START_Y = 8;
    public static int SLOT_SPACING = 18;

    public static int VISIBLE_ROWS = 8;
    public static int VIEWPORT_HEIGHT = 144;

    // =====================================
    // CREATIVE SCROLLBAR CONFIGURATION
    // =====================================

    public static int SCROLLER_WIDTH = 12;
    public static int SCROLLER_HEIGHT = 15;

    public static int SCROLLER_X = -38;
    public static int SCROLLER_Y = 8;

    public static int SCROLL_BACKGROUND_WIDTH = 49;
    public static int SCROLL_BACKGROUND_HEIGHT = 158;

    public static int SCROLL_BACKGROUND_X = -46;
    public static int SCROLL_BACKGROUND_Y = 0;

    public static int SCROLLER_BOTTOM_PADDING = 16;

    // =====================================
    // INTERNAL STATE
    // =====================================

    private static int scrollRows = 0;

    private static final Identifier SCROLLER_TEXTURE =
            Identifier.of(
                    Supplementaries.MOD_ID,
                    "textures/gui/cosmetic/scroller.png"
            );

    private static final Identifier SCROLLER_DISABLED_TEXTURE =
            Identifier.of(
                    Supplementaries.MOD_ID,
                    "textures/gui/cosmetic/scroller_disabled.png"
            );

    private static final Identifier SCROLL_BACKGROUND_TEXTURE =
            Identifier.of(
                    Supplementaries.MOD_ID,
                    "textures/gui/cosmetic/scroll_background_creative.png"
            );

    // =====================================
    // SLOT LAYOUT
    // =====================================

    // =====================================
// VANILLA GUI INTERACTION AREA
// =====================================

    // Relative to the creative inventory GUI's top-left corner.
    public static int GUI_AREA_X1 = -46;
    public static int GUI_AREA_Y1 = 0;

    public static int GUI_AREA_X2 = 3;
    public static int GUI_AREA_Y2 = 158;

    public static boolean isInsideGuiArea(
            double localX,
            double localY
    ) {
        return localX >= GUI_AREA_X1
                && localX < GUI_AREA_X2
                && localY >= GUI_AREA_Y1
                && localY < GUI_AREA_Y2;
    }

    public static void layout(ScreenHandler handler) {
        int total = getTotalSlots(handler);

        scrollRows = clamp(
                scrollRows,
                0,
                Math.max(0, total - VISIBLE_ROWS)
        );

        int index = 0;

        for (Slot slot : handler.slots) {
            if (!(slot instanceof CreativeTrinketSlot)) continue;

            SlotPositionAccessor accessor =
                    (SlotPositionAccessor) slot;

            accessor.supplementaries$setX(BELT_X);

            accessor.supplementaries$setY(
                    SLOT_START_Y + (index - scrollRows) * SLOT_SPACING
            );

            index++;
        }
    }

    public static int getTotalSlots(ScreenHandler handler) {
        int total = 0;

        for (Slot slot : handler.slots) {
            if (slot instanceof CreativeTrinketSlot) {
                total++;
            }
        }

        return total;
    }

    public static boolean isVisible(Slot slot) {
        return slot.y >= SLOT_START_Y
                && slot.y + 16 <= SLOT_START_Y + VIEWPORT_HEIGHT;
    }

    // =====================================
    // SCROLLING
    // =====================================

    public static int getMaxScrollRows(ScreenHandler handler) {
        return Math.max(0, getTotalSlots(handler) - VISIBLE_ROWS);
    }

    public static int getScrollRows() {
        return scrollRows;
    }

    public static boolean scroll(ScreenHandler handler, int amount) {
        return setScrollRows(handler, scrollRows + amount);
    }

    public static boolean setScrollRows(ScreenHandler handler, int rows) {
        int next = clamp(rows, 0, getMaxScrollRows(handler));

        if (next == scrollRows) return false;

        scrollRows = next;
        layout(handler);
        return true;
    }

    // =====================================
    // SCROLLER POSITION
    // =====================================

    public static int getScrollerTravel() {
        return Math.max(
                0,
                SCROLL_BACKGROUND_HEIGHT
                        - SCROLLER_HEIGHT
                        - SCROLLER_BOTTOM_PADDING
        );
    }

    public static int getScrollerY(ScreenHandler handler) {
        int maxScroll = getMaxScrollRows(handler);

        if (maxScroll <= 0) return SCROLLER_Y;

        return SCROLLER_Y + (int) Math.round(
                (double) getScrollerTravel() * scrollRows / maxScroll
        );
    }

    public static void setScrollFromScrollerTop(
            ScreenHandler handler,
            double scrollerTop
    ) {
        int maxScroll = getMaxScrollRows(handler);
        int travel = getScrollerTravel();

        if (maxScroll <= 0 || travel <= 0) return;

        double progress =
                (scrollerTop - SCROLLER_Y) / travel;

        progress = Math.max(0.0, Math.min(1.0, progress));

        setScrollRows(
                handler,
                (int) Math.round(progress * maxScroll)
        );
    }

    // =====================================
    // INTERACTION AREA
    // =====================================

    public static boolean isInsideScrollArea(
            double localX,
            double localY
    ) {
        return localX >= SCROLL_AREA_X1
                && localX < SCROLL_AREA_X2
                && localY >= SCROLL_AREA_Y1
                && localY < SCROLL_AREA_Y2;
    }

    // =====================================
    // DRAWING
    // =====================================

    public static void drawScrollBackground(
            DrawContext context,
            int screenX,
            int screenY
    ) {
        context.drawTexture(
                RenderPipelines.GUI_TEXTURED,
                SCROLL_BACKGROUND_TEXTURE,
                screenX + SCROLL_BACKGROUND_X,
                screenY + SCROLL_BACKGROUND_Y,
                0, 0,
                SCROLL_BACKGROUND_WIDTH,
                SCROLL_BACKGROUND_HEIGHT,
                SCROLL_BACKGROUND_WIDTH,
                SCROLL_BACKGROUND_HEIGHT
        );
    }

    public static void drawScroller(
            DrawContext context,
            ScreenHandler handler,
            int screenX,
            int screenY
    ) {
        if (getTotalSlots(handler) <= 0) return;
        boolean enabled = getMaxScrollRows(handler) > 0;

        Identifier texture = enabled
                ? SCROLLER_TEXTURE
                : SCROLLER_DISABLED_TEXTURE;

        context.drawTexture(
                RenderPipelines.GUI_TEXTURED,
                texture,
                screenX + SCROLLER_X,
                screenY + getScrollerY(handler),
                0, 0,
                SCROLLER_WIDTH,
                SCROLLER_HEIGHT,
                SCROLLER_WIDTH,
                SCROLLER_HEIGHT
        );
    }

    private static int clamp(int value, int min, int max) {
        return Math.max(min, Math.min(max, value));
    }
}
