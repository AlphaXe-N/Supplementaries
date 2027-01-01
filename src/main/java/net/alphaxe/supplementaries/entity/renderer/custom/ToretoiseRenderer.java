package net.alphaxe.supplementaries.entity.renderer.custom;

import net.alphaxe.supplementaries.Supplementaries;
import net.alphaxe.supplementaries.entity.ModModelLayers;
import net.alphaxe.supplementaries.entity.custom.ToretoiseEntity;
import net.alphaxe.supplementaries.entity.model.ToretoiseModel;
import net.alphaxe.supplementaries.entity.renderer.state.ToretoiseRenderState;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.util.Identifier;

public class ToretoiseRenderer extends MobEntityRenderer<
        ToretoiseEntity,
        ToretoiseRenderState,
        ToretoiseModel
        > {

    private static final Identifier TEXTURE =
            Identifier.of(
                    Supplementaries.MOD_ID,
                    "textures/entity/toretoise/base.png"
            );

    public ToretoiseRenderer(EntityRendererFactory.Context context) {
        super(
                context,
                new ToretoiseModel(context.getPart(ModModelLayers.TORETOISE)),
                1.0F
        );
    }

    @Override
    public ToretoiseRenderState createRenderState() {
        return new ToretoiseRenderState();
    }

    @Override
    public void updateRenderState(
            ToretoiseEntity entity,
            ToretoiseRenderState state,
            float tickProgress
    ) {
        super.updateRenderState(entity, state, tickProgress);

        state.slamAnimationProgress =
                entity.getSlamAnimationProgress(tickProgress);
        state.oreType = entity.getOreType();
        state.angeryTicks = entity.getAngeryTicks();
        state.interpolatedAngeryTicks = Math.max(
                0.0F,
                state.angeryTicks - tickProgress
        );
        state.rideTime = entity.rideTime;
        state.hasOre = entity.hasOre();
    }

    @Override
    public Identifier getTexture(ToretoiseRenderState state) {
        if (!state.hasOre || state.oreType < 1 || state.oreType > 5) {
            return TEXTURE;
        }

        return Identifier.of(
                Supplementaries.MOD_ID,
                "textures/entity/toretoise/ore" + state.oreType + "_full.png"
        );
    }
}