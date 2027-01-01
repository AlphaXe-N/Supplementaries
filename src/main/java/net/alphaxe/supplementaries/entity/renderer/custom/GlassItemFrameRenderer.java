package net.alphaxe.supplementaries.entity.renderer.custom;

import net.alphaxe.supplementaries.entity.ModEntities;
import net.minecraft.block.BlockState;
import net.minecraft.client.item.ItemModelManager;
import net.minecraft.client.render.LightmapTextureManager;
import net.minecraft.client.render.MapRenderer;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.block.BlockRenderManager;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.state.ItemFrameEntityRenderState;
import net.minecraft.client.render.model.BlockStateModel;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.texture.SpriteAtlasTexture;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.component.type.MapIdComponent;
import net.minecraft.entity.decoration.ItemFrameEntity;
import net.minecraft.item.ItemDisplayContext;
import net.minecraft.item.ItemStack;
import net.minecraft.item.map.MapState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.math.Vec3d;

public class GlassItemFrameRenderer
        extends EntityRenderer<ItemFrameEntity, ItemFrameEntityRenderState> {

    private final BlockRenderManager blockRenderManager;
    private final ItemModelManager itemModelManager;
    private final MapRenderer mapRenderer;

    public GlassItemFrameRenderer(EntityRendererFactory.Context context) {
        super(context);

        this.blockRenderManager = context.getBlockRenderManager();
        this.itemModelManager = context.getItemModelManager();
        this.mapRenderer = context.getMapRenderer();
    }

    @Override
    public ItemFrameEntityRenderState createRenderState() {
        return new ItemFrameEntityRenderState();
    }

    @Override
    protected int getBlockLight(ItemFrameEntity entity, BlockPos pos) {
        if (entity.getType() == ModEntities.GLOW_GLASS_ITEM_FRAME) {
            return Math.max(5, super.getBlockLight(entity, pos));
        }

        return super.getBlockLight(entity, pos);
    }

    @Override
    public Vec3d getPositionOffset(ItemFrameEntityRenderState state) {
        Direction direction = state.facing;

        return new Vec3d(
                direction.getOffsetX() * 0.3F,
                -0.25,
                direction.getOffsetZ() * 0.3F
        );
    }

    @Override
    public void updateRenderState(
            ItemFrameEntity entity,
            ItemFrameEntityRenderState state,
            float tickDelta
    ) {
        super.updateRenderState(entity, state, tickDelta);

        state.facing = entity.getHorizontalFacing();

        ItemStack stack = entity.getHeldItemStack();

        this.itemModelManager.updateForNonLivingEntity(
                state.itemRenderState,
                stack,
                ItemDisplayContext.FIXED,
                entity
        );

        state.rotation = entity.getRotation();

        state.glow = entity.getType() == ModEntities.GLOW_GLASS_ITEM_FRAME;

        state.mapId = null;

        if (!stack.isEmpty()) {
            MapIdComponent mapId = entity.getMapId(stack);

            if (mapId != null) {
                MapState mapState = entity.getEntityWorld().getMapState(mapId);

                if (mapState != null) {
                    this.mapRenderer.update(
                            mapId,
                            mapState,
                            state.mapRenderState
                    );

                    state.mapId = mapId;
                }
            }
        }
    }

    @Override
    public void render(
            ItemFrameEntityRenderState state,
            MatrixStack matrices,
            OrderedRenderCommandQueue queue,
            CameraRenderState camera
    ) {
        super.render(state, matrices, queue, camera);

        matrices.push();

        Direction direction = state.facing;

        // Exact vanilla position offset
        Vec3d offset = this.getPositionOffset(state);

        matrices.translate(-offset.getX(), -offset.getY(), -offset.getZ());

        // Exact vanilla frame positioning
        matrices.translate(
                direction.getOffsetX() * 0.46875,
                direction.getOffsetY() * 0.46875,
                direction.getOffsetZ() * 0.46875
        );

        float xRotation;
        float yRotation;

        if (direction.getAxis().isHorizontal()) {
            xRotation = 0.0F;
            yRotation = 180.0F - direction.getPositiveHorizontalDegrees();
        } else {
            xRotation = -90.0F * direction.getDirection().offset();
            yRotation = 180.0F;
        }

        matrices.multiply(
                RotationAxis.POSITIVE_X.rotationDegrees(xRotation)
        );

        matrices.multiply(
                RotationAxis.POSITIVE_Y.rotationDegrees(yRotation)
        );

        // Custom glass frame model
        boolean hasNormalItem =
                state.mapId == null && !state.itemRenderState.isEmpty();

        if (!state.invisible && !hasNormalItem) {
            BlockState frameState =
                    GlassItemFrameBlockStates.getStateForItemFrame(
                            state.glow,
                            state.mapId != null
                    );

            BlockStateModel model = this.blockRenderManager.getModel(frameState);

            matrices.push();

            matrices.translate(-0.5F, -0.5F, -0.5F);

            queue.submitBlockStateModel(
                    matrices,
                    RenderLayers.itemEntityTranslucentCull(
                            SpriteAtlasTexture.BLOCK_ATLAS_TEXTURE
                    ),
                    model,
                    1.0F,
                    1.0F,
                    1.0F,
                    state.light,
                    OverlayTexture.DEFAULT_UV,
                    state.outlineColor
            );

            matrices.pop();
        }

        // Exact vanilla item/map positioning
        if (state.invisible) {
            matrices.translate(0.0F, 0.0F, 0.5F);
        } else {
            matrices.translate(0.0F, 0.0F, 0.4375F);
        }

        if (state.mapId != null) {
            int rotation = state.rotation % 4 * 2;

            matrices.multiply(
                    RotationAxis.POSITIVE_Z.rotationDegrees(
                            rotation * 360.0F / 8.0F
                    )
            );

            matrices.multiply(
                    RotationAxis.POSITIVE_Z.rotationDegrees(180.0F)
            );

            matrices.scale(0.0078125F, 0.0078125F, 0.0078125F);

            matrices.translate(-64.0F, -64.0F, 0.0F);

            matrices.translate(0.0F, 0.0F, 8.0F);

            int light = state.glow
                    ? LightmapTextureManager.MAX_SKY_LIGHT_COORDINATE | 210
                    : state.light;

            this.mapRenderer.draw(
                    state.mapRenderState,
                    matrices,
                    queue,
                    true,
                    light
            );

        } else if (!state.itemRenderState.isEmpty()) {
            matrices.multiply(
                    RotationAxis.POSITIVE_Z.rotationDegrees(state.rotation * 360.0F / 8.0F)
            );

            int i = this.getLight(
                    state.glow,
                    LightmapTextureManager.MAX_LIGHT_COORDINATE,
                    state.light
            );

            matrices.scale(0.5F, 0.5F, 0.5F);

            state.itemRenderState.render(
                    matrices,
                    queue,
                    i,
                    OverlayTexture.DEFAULT_UV,
                    state.outlineColor
            );
        }

        matrices.pop();
    }
    private int getLight(boolean glow, int glowLight, int regularLight) {
        return glow ? glowLight : regularLight;
    }

}