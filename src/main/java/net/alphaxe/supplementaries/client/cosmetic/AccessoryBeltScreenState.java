package net.alphaxe.supplementaries.client.cosmetic;

import net.alphaxe.supplementaries.mixin.RecipeBookScreenAccessor;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;

public final class AccessoryBeltScreenState {

    private AccessoryBeltScreenState() {}

    public static boolean isBeltActive(Screen screen) {
        if (!(screen instanceof InventoryScreen)) {
            return false;
        }

        RecipeBookScreenAccessor accessor =
                (RecipeBookScreenAccessor) screen;

        return !accessor.supplementaries$getRecipeBook().isOpen();
    }
}