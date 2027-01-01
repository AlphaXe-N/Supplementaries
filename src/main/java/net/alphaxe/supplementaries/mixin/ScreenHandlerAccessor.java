package net.alphaxe.supplementaries.mixin;

import net.minecraft.screen.Property;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.util.collection.DefaultedList;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(ScreenHandler.class)
public interface ScreenHandlerAccessor {

    @Invoker("addSlot")
    Slot supplementaries$addSlot(Slot slot);

    @Invoker("addProperty")
    Property supplementaries$invokeAddProperty(Property property);


    @Accessor("slots")
    DefaultedList<Slot> supplementaries$getSlots();
}