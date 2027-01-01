package net.alphaxe.supplementaries.entity.renderer.custom;

import net.alphaxe.supplementaries.Supplementaries;
import net.alphaxe.supplementaries.entity.model.ToretoiseModel;
import net.alphaxe.supplementaries.entity.renderer.state.ToretoiseRenderState;

import net.minecraft.client.render.entity.feature.FeatureRenderer;
import net.minecraft.client.render.entity.feature.FeatureRendererContext;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;

public class ToretoiseOreLayer extends FeatureRenderer<ToretoiseRenderState, ToretoiseModel> {

    public ToretoiseOreLayer(FeatureRendererContext<ToretoiseRenderState, ToretoiseModel> context) {
        super(context);
    }

    @Override
    public void render(
            MatrixStack matrices,
            OrderedRenderCommandQueue queue,
            int light,
            ToretoiseRenderState state,
            float limbAngle,
            float limbDistance
    ) {
        int ore = state.oreType;

        if (ore < 1 || ore > 5) {
            return;
        }

        Identifier texture = Identifier.of(
                Supplementaries.MOD_ID,
                "textures/entity/toretoise/ore" + ore + ".png"
        );

        renderModel(
                getContextModel(),
                texture,
                matrices,
                queue,
                light,
                state,
                0xFFFFFFFF,
                0
        );
    }
}