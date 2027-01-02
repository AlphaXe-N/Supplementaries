
package net.alphaxe.supplementaries.entity.renderer.custom;

import net.alphaxe.supplementaries.entity.model.DragonModel;
import net.alphaxe.supplementaries.entity.renderer.state.DragonRenderState;
import net.minecraft.client.render.entity.feature.FeatureRenderer;
import net.minecraft.client.render.entity.feature.FeatureRendererContext;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.util.math.MatrixStack;

public class DragonSaddleLayer extends FeatureRenderer<
        DragonRenderState,
        DragonModel
        > {

    public DragonSaddleLayer(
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
        if (state.dying || !state.saddled || state.saddleTexture == null) {
            return;
        }

        renderModel(
                getContextModel(),
                state.saddleTexture,
                matrices,
                queue,
                light,
                state,
                0xFFFFFFFF,
                0
        );
    }
}
