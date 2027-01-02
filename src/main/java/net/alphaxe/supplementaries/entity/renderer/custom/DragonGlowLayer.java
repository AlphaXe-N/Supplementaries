
package net.alphaxe.supplementaries.entity.renderer.custom;

import net.alphaxe.supplementaries.entity.model.DragonModel;
import net.alphaxe.supplementaries.entity.renderer.state.DragonRenderState;
import net.minecraft.client.render.entity.feature.FeatureRenderer;
import net.minecraft.client.render.entity.feature.FeatureRendererContext;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.util.math.MatrixStack;

public class DragonGlowLayer extends FeatureRenderer<
        DragonRenderState,
        DragonModel
        > {

    private static final int FULL_BRIGHT = 0x00F000F0;

    public DragonGlowLayer(
            FeatureRendererContext<DragonRenderState, DragonModel> context
    ) {
        super(context);
    }

    @Override
    public void render(
            MatrixStack matrices,
            OrderedRenderCommandQueue queue,
            int light,
            DragonRenderState state,
            float limbAngle,
            float limbDistance
    ) {
        if (state.dying || state.glowTexture == null) {
            return;
        }

        renderModel(
                getContextModel(),
                state.glowTexture,
                matrices,
                queue,
                FULL_BRIGHT,
                state,
                0xFFFFFFFF,
                0
        );
    }
}
