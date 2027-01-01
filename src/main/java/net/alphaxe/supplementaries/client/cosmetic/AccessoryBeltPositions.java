
package net.alphaxe.supplementaries.client.cosmetic;

import dev.emi.trinkets.SurvivalTrinketSlot;
import net.alphaxe.supplementaries.Supplementaries;
import net.alphaxe.supplementaries.mixin.SlotPositionAccessor;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.util.Identifier;

import java.util.Map;
import java.util.WeakHashMap;

public final class AccessoryBeltPositions {
    private AccessoryBeltPositions() {}

    private static final Map<Slot, int[]> ORIGINAL_POSITIONS = new WeakHashMap<>();

    public static final int BELT_X = -18;

    public static final int SLOT_START_Y = 12;
    public static final int SLOT_SPACING = 18;

    public static final int VISIBLE_ROWS = 8;
    public static final int VIEWPORT_HEIGHT = 144;

// Accessory belt scrollbar
// =====================================
// ACCESSORY BELT SCROLLBAR CONFIGURATION
// =====================================

    // Slider texture
    public static final int SCROLLER_WIDTH = 12;
    public static final int SCROLLER_HEIGHT = 15;

    // Slider position (relative to inventory GUI)
    public static int SCROLLER_X = -37;
    public static int SCROLLER_Y = 12;

    // Background texture
    public static int SCROLL_BACKGROUND_WIDTH = 46;
    public static int SCROLL_BACKGROUND_HEIGHT = 158;

    // Background position (relative to inventory GUI)
    public static int SCROLL_BACKGROUND_X = -45;
    public static int SCROLL_BACKGROUND_Y = 4;
    // Slider texture dimensions

    // Scrollbar interaction area (relative to inventory GUI)
    public static int SCROLL_AREA_X1 = -37;
    public static int SCROLL_AREA_Y1 = 12;

    public static int SCROLL_AREA_X2 = -25;
    public static int SCROLL_AREA_Y2 = 154;

    // =====================================
// VANILLA GUI INTERACTION AREA
// =====================================

    // Relative to the inventory GUI's top-left corner.
    public static int GUI_AREA_X1 = -45;
    public static int GUI_AREA_Y1 = 4;

    public static int GUI_AREA_X2 = 0;
    public static int GUI_AREA_Y2 = 162;

    public static boolean isInsideGuiArea(
            double localX,
            double localY
    ) {
        return localX >= GUI_AREA_X1
                && localX < GUI_AREA_X2
                && localY >= GUI_AREA_Y1
                && localY < GUI_AREA_Y2;
    }


    public static boolean isInsideScrollArea(
            double localX,
            double localY
    ) {
        return localX >= SCROLL_AREA_X1
                && localX < SCROLL_AREA_X2
                && localY >= SCROLL_AREA_Y1
                && localY < SCROLL_AREA_Y2;
    }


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
                    "textures/gui/cosmetic/scroll_background.png"
            );
    public static void layout(ScreenHandler handler) {
        int total = getTotalSlots(handler);
        scrollRows = clamp(scrollRows, 0, Math.max(0, total - VISIBLE_ROWS));

        int index = 0;

        for (Slot slot : handler.slots) {
            if (!(slot instanceof SurvivalTrinketSlot)) continue;

            ORIGINAL_POSITIONS.putIfAbsent(slot, new int[]{slot.x, slot.y});

            SlotPositionAccessor accessor = (SlotPositionAccessor) slot;
            accessor.supplementaries$setX(BELT_X);
            accessor.supplementaries$setY(
                    SLOT_START_Y + (index - scrollRows) * SLOT_SPACING
            );

            index++;
        }
    }

    public static boolean isVisible(Slot slot) {
        return slot.y >= SLOT_START_Y
                && slot.y + 16 <= SLOT_START_Y + VIEWPORT_HEIGHT;
    }

    public static int getTotalSlots(ScreenHandler handler) {
        int total = 0;

        for (Slot slot : handler.slots) {
            if (slot instanceof SurvivalTrinketSlot) {
                total++;
            }
        }

        return total;
    }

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

        if (next == scrollRows) {
            return false;
        }

        scrollRows = next;
        layout(handler);
        return true;
    }

    public static final int SCROLLER_BOTTOM_PADDING = 16;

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

        int travel = getScrollerTravel();

        return SCROLLER_Y + (int) Math.round(
                (double) travel * scrollRows / maxScroll
        );
    }

    public static void setScrollFromScrollerTop(
            ScreenHandler handler,
            double scrollerTop
    ) {
        int maxScroll = getMaxScrollRows(handler);
        if (maxScroll <= 0) return;

        int travel = getScrollerTravel();
        if (travel <= 0) return;

        double progress =
                (scrollerTop - SCROLLER_Y) / travel;

        progress = Math.max(0.0, Math.min(1.0, progress));

        setScrollRows(
                handler,
                (int) Math.round(progress * maxScroll)
        );
    }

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




    public static void restore(ScreenHandler handler) {
        for (Slot slot : handler.slots) {
            if (!(slot instanceof SurvivalTrinketSlot)) continue;

            int[] original = ORIGINAL_POSITIONS.get(slot);
            if (original == null) continue;

            SlotPositionAccessor accessor = (SlotPositionAccessor) slot;
            accessor.supplementaries$setX(original[0]);
            accessor.supplementaries$setY(original[1]);
        }
    }

    private static int clamp(int value, int min, int max) {
        return Math.max(min, Math.min(max, value));
    }
}
