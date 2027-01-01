package net.alphaxe.supplementaries.inventory;

import net.alphaxe.supplementaries.Supplementaries;
import net.alphaxe.supplementaries.mixin.RecipeBookScreenAccessor;
import net.alphaxe.supplementaries.mixin.SlotAccessor;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.screen.PlayerScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.util.Identifier;

public final class DecorativeArmorSlots {

    private DecorativeArmorSlots() {}

    // Normal positions
    public static int HELMET_X = 98;
    public static int HELMET_Y = 62;

    public static int CHESTPLATE_X = 116;
    public static int CHESTPLATE_Y = 62;

    public static int LEGGINGS_X = 134;
    public static int LEGGINGS_Y = 62;

    public static int BOOTS_X = 152;
    public static int BOOTS_Y = 62;

    // Horizontal offset while recipe book is open
    public static int RECIPE_BOOK_OFFSET_X = 0;

    // Reserved click area
    public static int AREA_X1 = 150;
    public static int AREA_Y1 = 6;
    public static int AREA_X2 = 230;
    public static int AREA_Y2 = 80;

    public static final Identifier BACKGROUND_TEXTURE =
            Identifier.of(Supplementaries.MOD_ID, "textures/gui/decorative_armor.png");

    public static final Identifier CREATIVE_BACKGROUND_TEXTURE =
            Identifier.of(Supplementaries.MOD_ID, "textures/gui/creative_decorative_armor.png");

    // Background position (relative to the inventory GUI)
    //175
    public static int BACKGROUND_X = 97;
    public static int BACKGROUND_Y = 61;

    // Texture dimensions
    public static int BACKGROUND_WIDTH = 72;
    public static int BACKGROUND_HEIGHT = 18;


    // Creative inventory background
    public static int CREATIVE_BACKGROUND_X = 8;
    public static int CREATIVE_BACKGROUND_Y = 5;

    public static int CREATIVE_BACKGROUND_WIDTH = 162;
    public static int CREATIVE_BACKGROUND_HEIGHT = 45;

    public static int CREATIVE_HELMET_X = 9;
    public static int CREATIVE_HELMET_Y = 6;

    public static int CREATIVE_CHESTPLATE_X = 9;
    public static int CREATIVE_CHESTPLATE_Y = 33;

    public static int CREATIVE_LEGGINGS_X = 153;
    public static int CREATIVE_LEGGINGS_Y = 6;

    public static int CREATIVE_BOOTS_X = 153;
    public static int CREATIVE_BOOTS_Y = 33;

    public static boolean isRecipeBookOpen(Screen screen) {
        if (!(screen instanceof InventoryScreen)) return false;

        return ((RecipeBookScreenAccessor) screen)
                .supplementaries$getRecipeBook().isOpen();
    }

    public static int getOffsetX(Screen screen) {
        return isRecipeBookOpen(screen)
                ? RECIPE_BOOK_OFFSET_X : 0;
    }

    public static boolean isInsideArea(
            double x,
            double y,
            Screen screen
    ) {
        int offset = getOffsetX(screen);

        return x >= AREA_X1 + offset
                && x < AREA_X2 + offset
                && y >= AREA_Y1
                && y < AREA_Y2;
    }

    public static void updatePositions(
            PlayerScreenHandler handler,
            Screen screen
    ) {
        int offset = getOffsetX(screen);

        for (Slot slot : handler.slots) {
            if (!(slot instanceof DecorativeArmorSlot)) continue;

            switch (slot.getIndex()) {
                case DecorativeArmorInventory.HELMET -> {
                    SlotAccessor accessor = (SlotAccessor) slot;
                    accessor.supplementaries$setX(HELMET_X + offset);
                    accessor.supplementaries$setY(HELMET_Y);
                }
                case DecorativeArmorInventory.CHESTPLATE -> {
                    SlotAccessor accessor = (SlotAccessor) slot;
                    accessor.supplementaries$setX(CHESTPLATE_X + offset);
                    accessor.supplementaries$setY(CHESTPLATE_Y);
                }
                case DecorativeArmorInventory.LEGGINGS -> {
                    SlotAccessor accessor = (SlotAccessor) slot;
                    accessor.supplementaries$setX(LEGGINGS_X + offset);
                    accessor.supplementaries$setY(LEGGINGS_Y);
                }
                case DecorativeArmorInventory.BOOTS -> {
                    SlotAccessor accessor = (SlotAccessor) slot;
                    accessor.supplementaries$setX(BOOTS_X + offset);
                    accessor.supplementaries$setY(BOOTS_Y);
                }
            }
        }
    }

    public static void add(
            PlayerScreenHandler handler,
            PlayerEntity player
    ) {
        DecorativeArmorInventory inventory =
                ((DecorativeArmorAccess) player)
                        .supplementaries$getDecorativeArmor();

        var accessor =
                (net.alphaxe.supplementaries.mixin.ScreenHandlerAccessor) handler;

        accessor.supplementaries$addSlot(new DecorativeArmorSlot(
                inventory, DecorativeArmorInventory.HELMET,
                HELMET_X, HELMET_Y, ItemTags.HEAD_ARMOR,
                PlayerScreenHandler.EMPTY_HELMET_SLOT_TEXTURE
        ));

        accessor.supplementaries$addSlot(new DecorativeArmorSlot(
                inventory, DecorativeArmorInventory.CHESTPLATE,
                CHESTPLATE_X, CHESTPLATE_Y, ItemTags.CHEST_ARMOR,
                PlayerScreenHandler.EMPTY_CHESTPLATE_SLOT_TEXTURE
        ));

        accessor.supplementaries$addSlot(new DecorativeArmorSlot(
                inventory, DecorativeArmorInventory.LEGGINGS,
                LEGGINGS_X, LEGGINGS_Y, ItemTags.LEG_ARMOR,
                PlayerScreenHandler.EMPTY_LEGGINGS_SLOT_TEXTURE
        ));

        accessor.supplementaries$addSlot(new DecorativeArmorSlot(
                inventory, DecorativeArmorInventory.BOOTS,
                BOOTS_X, BOOTS_Y, ItemTags.FOOT_ARMOR,
                PlayerScreenHandler.EMPTY_BOOTS_SLOT_TEXTURE
        ));
    }


}