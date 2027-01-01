
package net.alphaxe.supplementaries.mixin;

import net.minecraft.screen.slot.Slot;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(Slot.class)
public interface SlotPositionAccessor {

    @Accessor("y")
    int supplementaries$getY();

    @Mutable
    @Accessor("x")
    void supplementaries$setX(int x);

    @Mutable
    @Accessor("y")
    void supplementaries$setY(int y);
}
