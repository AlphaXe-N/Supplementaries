
package net.alphaxe.supplementaries.mixin;

import net.minecraft.screen.AnvilScreenHandler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

@Mixin(AnvilScreenHandler.class)
public abstract class AnvilScreenHandlerMixin {

    // First 40 is the stack-count cost assignment.
    // Second 40 is the rename-only cost cap.
    @ModifyConstant(
            method = "updateResult",
            constant = @Constant(intValue = 40, ordinal = 1)
    )
    private int supplementaries$increaseRenameCostLimit(int original) {
        return 150;
    }

    @ModifyConstant(
            method = "updateResult",
            constant = @Constant(intValue = 39)
    )
    private int supplementaries$increaseRenameCostCap(int original) {
        return 149;
    }

    // Third 40 is the Too Expensive output restriction.
    @ModifyConstant(
            method = "updateResult",
            constant = @Constant(intValue = 40, ordinal = 2)
    )
    private int supplementaries$increaseTooExpensiveLimit(int original) {
        return 150;
    }
}
