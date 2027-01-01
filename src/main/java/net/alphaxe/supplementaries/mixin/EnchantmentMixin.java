
package net.alphaxe.supplementaries.mixin;

import net.minecraft.enchantment.Enchantment;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Enchantment.class)
public abstract class EnchantmentMixin {

    @Inject(
            method = "getMaxPower(I)I",
            at = @At("RETURN"),
            cancellable = true
    )
    private void supplementaries$increaseMaximumEnchantingPower(
            int level,
            CallbackInfoReturnable<Integer> cir
    ) {
        cir.setReturnValue(
                Math.max(cir.getReturnValue(), 200)
        );
    }
}
