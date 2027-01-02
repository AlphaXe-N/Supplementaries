
package net.alphaxe.supplementaries.entity.renderer.custom;

import net.alphaxe.supplementaries.Supplementaries;
import net.alphaxe.supplementaries.client.DragonAnimator;
import net.alphaxe.supplementaries.client.DragonAnimatorManager;
import net.alphaxe.supplementaries.entity.ModModelLayers;
import net.alphaxe.supplementaries.entity.dragon.TameableDragon;
import net.alphaxe.supplementaries.entity.model.DragonModel;
import net.alphaxe.supplementaries.entity.model.DragonModelPropertiesLoader;
import net.alphaxe.supplementaries.entity.renderer.state.DragonRenderState;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.RotationAxis;

public class DragonRenderer extends MobEntityRenderer<
        TameableDragon,
        DragonRenderState,
        DragonModel
        > {



    private final DragonModel defaultModel;


    private static final Identifier DEFAULT_TEXTURE =
            Identifier.of(
                    Supplementaries.MOD_ID,
                    "textures/entity/dragon/end/body.png"
            );

    public DragonRenderer(EntityRendererFactory.Context context) {
        super(
                context,
                new DragonModel(context.getPart(ModModelLayers.DRAGON)),
                2.0F
        );
        addFeature(new DragonGlowLayer(this));
        addFeature(new DragonSaddleLayer(this));
        this.defaultModel = this.model;
    }

    @Override
    public DragonRenderState createRenderState() {
        return new DragonRenderState();
    }


    @Override
    public void updateRenderState(
            TameableDragon entity,
            DragonRenderState state,
            float tickProgress
    ) {
        super.updateRenderState(entity, state, tickProgress);

        state.animator = DragonAnimatorManager.get(entity);

        if (state.animator != null) {
            state.animator.setPartialTicks(tickProgress);
        }

        state.ageScale = entity.getAgeScale();
        state.saddled = entity.isSaddled();
        state.dying = entity.deathTime > 0;

        Identifier breedId = entity.getBreedHolder() == null
                ? null
                : Identifier.tryParse(
                entity.getBreedHolder().getIdAsString()
        );

        // Select the model belonging to this dragon's breed.
        DragonModel breedModel = breedId == null
                ? null
                : DragonModelPropertiesLoader.getModel(breedId);

        this.model = breedModel != null
                ? breedModel
                : defaultModel;

        // Select breed-specific textures.
        String breedPath = breedId == null
                ? "end"
                : breedId.getPath();

        String namespace = breedId == null
                ? Supplementaries.MOD_ID
                : breedId.getNamespace();

        state.texture = Identifier.of(
                namespace,
                "textures/entity/dragon/" + breedPath + "/body.png"
        );

        state.glowTexture = Identifier.of(
                namespace,
                "textures/entity/dragon/" + breedPath + "/glow.png"
        );

        state.saddleTexture = Identifier.of(
                namespace,
                "textures/entity/dragon/" + breedPath + "/saddle.png"
        );
    }


    @Override
    protected void scale(
            DragonRenderState state,
            MatrixStack matrices
    ) {
        super.scale(state, matrices);

        float scale = state.ageScale;

        matrices.scale(scale, scale, scale);

        DragonAnimator animator = state.animator;

        if (animator == null) {
            return;
        }

        matrices.translate(
                animator.getModelOffsetX(),
                animator.getModelOffsetY(),
                animator.getModelOffsetZ()
        );

        // Rotate around the dragon's saddle position.
        matrices.translate(0.0F, 1.5F, 0.5F);

        matrices.multiply(
                RotationAxis.POSITIVE_X.rotationDegrees(
                        animator.getModelPitch()
                )
        );

        matrices.translate(0.0F, -1.5F, -0.5F);
    }

    @Override
    public Identifier getTexture(DragonRenderState state) {
        return state.texture == null
                ? DEFAULT_TEXTURE
                : state.texture;
    }
}
