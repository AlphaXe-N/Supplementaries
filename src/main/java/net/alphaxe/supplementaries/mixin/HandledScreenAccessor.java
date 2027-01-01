
package net.alphaxe.supplementaries.mixin;

import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.screen.ScreenHandler;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(HandledScreen.class)
public interface HandledScreenAccessor {

    @Accessor("handler")
    ScreenHandler supplementaries$getHandler();

    @Accessor("x")
    int supplementaries$getX();

    @Accessor("y")
    int supplementaries$getY();

    @Accessor("backgroundWidth")
    int supplementaries$getBackgroundWidth();

    @Accessor("backgroundHeight")
    int supplementaries$getBackgroundHeight();

    @Accessor("backgroundHeight")
    void supplementaries$setBackgroundHeight(int height);
}
