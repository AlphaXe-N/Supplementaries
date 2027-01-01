
package net.alphaxe.supplementaries.mixin;

import net.minecraft.block.EnchantingTableBlock;
import net.minecraft.util.math.BlockPos;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

@Mixin(EnchantingTableBlock.class)
public abstract class EnchantingTableBlockMixin {

    @Shadow
    @Final
    @Mutable
    private static List<BlockPos> POWER_PROVIDER_OFFSETS;

    @Inject(method = "<clinit>", at = @At("TAIL"))
    private static void supplementaries$expandPowerProviderRange(CallbackInfo ci) {
        POWER_PROVIDER_OFFSETS = BlockPos.stream(
                        -4, -2, -4,
                        4,  7,  4
                )
                .filter(pos ->
                        Math.abs(pos.getX()) >= 2 ||
                                Math.abs(pos.getZ()) >= 2
                )
                .map(BlockPos::toImmutable)
                .toList();
    }
}
