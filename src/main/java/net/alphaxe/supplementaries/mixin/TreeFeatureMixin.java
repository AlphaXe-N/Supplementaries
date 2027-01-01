package net.alphaxe.supplementaries.mixin;

import net.alphaxe.supplementaries.block.ModBlocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.TestableWorld;
import net.minecraft.world.gen.feature.TreeFeature;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(TreeFeature.class)
public abstract class TreeFeatureMixin {

    @Inject(method = "isVine", at = @At("HEAD"), cancellable = true)
    private static void supplementaries$recognizeCaveRoot(
            TestableWorld world,
            BlockPos pos,
            CallbackInfoReturnable<Boolean> cir
    ) {
        if (world.testBlockState(pos, state -> state.isOf(ModBlocks.CAVE_ROOT))) {
            cir.setReturnValue(true);
        }
    }
}