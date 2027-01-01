package net.alphaxe.supplementaries.block.entity.renderer.custom;

import net.alphaxe.supplementaries.block.entity.custom.EnchantedBookshelfBlockEntity;
import net.alphaxe.supplementaries.client.render.EnchantedBlockRenderLayers;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.block.BlockRenderManager;
import net.minecraft.client.render.block.entity.BlockEntityRenderer;
import net.minecraft.client.render.block.entity.BlockEntityRendererFactory;
import net.minecraft.client.render.block.entity.state.BlockEntityRenderState;
import net.minecraft.client.render.command.ModelCommandRenderer;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.Vec3d;

public class EnchantedBookshelfBlockEntityRenderer
        implements BlockEntityRenderer<EnchantedBookshelfBlockEntity,
        EnchantedBookshelfBlockEntityRenderer.RenderState> {

    private final BlockRenderManager blockRenderManager;

    public EnchantedBookshelfBlockEntityRenderer(
            BlockEntityRendererFactory.Context context
    ) {
        this.blockRenderManager = context.renderManager();
    }

    @Override
    public RenderState createRenderState() {
        return new RenderState();
    }

    @Override
    public void updateRenderState(
            EnchantedBookshelfBlockEntity blockEntity,
            RenderState state,
            float tickProgress,
            Vec3d cameraPos,
            ModelCommandRenderer.CrumblingOverlayCommand crumblingOverlay
    ) {
        BlockEntityRenderState.updateBlockEntityRenderState(
                blockEntity,
                state,
                crumblingOverlay
        );
    }

    @Override
    public void render(
            RenderState state,
            MatrixStack matrices,
            OrderedRenderCommandQueue queue,
            CameraRenderState cameraState
    ) {
        if (state.blockState == null) {
            return;
        }

        matrices.push();

        matrices.translate(0.5, 0.5, 0.5);
        matrices.scale(1.001F, 1.001F, 1.001F);
        matrices.translate(-0.5, -0.5, -0.5);

        queue.submitBlockStateModel(
                matrices,
                EnchantedBlockRenderLayers.BOOKSHELF_GLINT,
                blockRenderManager.getModel(state.blockState),
                1.0F,
                1.0F,
                1.0F,
                state.lightmapCoordinates,
                OverlayTexture.DEFAULT_UV,
                0
        );

        matrices.pop();
    }

    public static class RenderState extends BlockEntityRenderState {
    }
}