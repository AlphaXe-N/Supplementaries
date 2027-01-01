
package net.alphaxe.supplementaries.mixin;

import net.alphaxe.supplementaries.client.model.ModelPartAccess;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.util.math.MatrixStack;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ModelPart.class)
public class ModelPartMixin implements ModelPartAccess {

    @Unique
    private float supplementaries$xScale = 1.0F;

    @Unique
    private float supplementaries$yScale = 1.0F;

    @Unique
    private float supplementaries$zScale = 1.0F;

    @Inject(method = "rotate", at = @At("TAIL"))
    private void supplementaries$applyScale(
            MatrixStack matrices,
            CallbackInfo ci
    ) {
        matrices.scale(
                supplementaries$xScale,
                supplementaries$yScale,
                supplementaries$zScale
        );
    }

    @Override
    public float getXScale() {
        return supplementaries$xScale;
    }

    @Override
    public float getYScale() {
        return supplementaries$yScale;
    }

    @Override
    public float getZScale() {
        return supplementaries$zScale;
    }

    @Override
    public void setXScale(float x) {
        supplementaries$xScale = x;
    }

    @Override
    public void setYScale(float y) {
        supplementaries$yScale = y;
    }

    @Override
    public void setZScale(float z) {
        supplementaries$zScale = z;
    }
}
