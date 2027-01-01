package net.alphaxe.supplementaries.mixin;

import net.minecraft.screen.slot.Slot;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(Slot.class)
public interface SlotAccessor {

    @Accessor("x")
    void supplementaries$setX(int x);

    @Accessor("y")
    void supplementaries$setY(int y);
}