package net.alphaxe.supplementaries;


import net.alphaxe.supplementaries.block.ModBlocks;
import net.alphaxe.supplementaries.block.entity.ModBlockEntities;
import net.alphaxe.supplementaries.block.entity.renderer.custom.EnchantedBookshelfBlockEntityRenderer;
import net.alphaxe.supplementaries.client.DragonAnimatorManager;
import net.alphaxe.supplementaries.client.DragonSpawnEggTintSource;
import net.alphaxe.supplementaries.client.model.DragonEggModelPlugin;
import net.alphaxe.supplementaries.entity.ModEntities;
import net.alphaxe.supplementaries.entity.ModModelLayers;
import net.alphaxe.supplementaries.entity.model.DragonModelPropertiesLoader;
import net.alphaxe.supplementaries.entity.renderer.custom.DragonRenderer;
import net.alphaxe.supplementaries.entity.renderer.custom.GlassItemFrameRenderer;
import net.alphaxe.supplementaries.entity.renderer.custom.ToretoiseRenderer;
import net.alphaxe.supplementaries.network.DecorativeArmorClientNetworking;
import net.alphaxe.supplementaries.network.TotemEffectPacket;
import net.alphaxe.supplementaries.particle.ModParticles;
import net.alphaxe.supplementaries.particle.VoidTotemParticle;
import net.alphaxe.supplementaries.util.ModUtils;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.model.loading.v1.ModelLoadingPlugin;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.particle.v1.ParticleFactoryRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.BlockRenderLayerMap;
import net.minecraft.client.render.BlockRenderLayer;
import net.minecraft.client.render.block.entity.BlockEntityRendererFactories;
import net.minecraft.client.render.entity.EntityRendererFactories;
import net.minecraft.client.render.item.tint.TintSourceTypes;
import net.minecraft.util.Identifier;

public class SupplementariesClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        DragonAnimatorManager.register();
        DecorativeArmorClientNetworking.register();

        BlockEntityRendererFactories.register(
                ModBlockEntities.ENCHANTED_BOOKSHELF,
                EnchantedBookshelfBlockEntityRenderer::new
        );
        EntityRendererFactories.register(
                ModEntities.TORETOISE,
                ToretoiseRenderer::new
        );
        ClientPlayNetworking.registerGlobalReceiver(
                TotemEffectPacket.ID,
                (payload, context) -> context.client().execute(() ->
                        ModUtils.playActivateAnimation(
                                payload.itemStack(),
                                payload.entityId()
                        )
                )
        );

        EntityRendererFactories.register(
                ModEntities.TAMEABLE_DRAGON,
                DragonRenderer::new
        );


        ModelLoadingPlugin.register(new DragonEggModelPlugin());

        TintSourceTypes.ID_MAPPER.put(
                Identifier.of(Supplementaries.MOD_ID, "dragon_spawn_egg"),
                DragonSpawnEggTintSource.CODEC
        );

        DragonModelPropertiesLoader.register();

        ParticleFactoryRegistry.getInstance().register(
                ModParticles.VOID_TOTEM_PARTICLE,
                VoidTotemParticle.Factory::new
        );

        ModModelLayers.registerModelLayers();
        EntityRendererFactories.register(ModEntities.GLASS_ITEM_FRAME, GlassItemFrameRenderer::new);
        EntityRendererFactories.register(ModEntities.GLOW_GLASS_ITEM_FRAME, GlassItemFrameRenderer::new);
        BlockRenderLayerMap.putBlock(ModBlocks.CAVE_ROOT, BlockRenderLayer.CUTOUT);
        BlockRenderLayerMap.putBlock(ModBlocks.CHANDELIER, BlockRenderLayer.CUTOUT);
        BlockRenderLayerMap.putBlock(ModBlocks.SOUL_CHANDELIER, BlockRenderLayer.CUTOUT);
        BlockRenderLayerMap.putBlock(ModBlocks.COPPER_CHANDELIER, BlockRenderLayer.CUTOUT);
        BlockRenderLayerMap.putBlock(ModBlocks.GLASS_DOOR, BlockRenderLayer.TRANSLUCENT);
        BlockRenderLayerMap.putBlock(ModBlocks.GLASS_TRAPDOOR, BlockRenderLayer.TRANSLUCENT);
        BlockRenderLayerMap.putBlock(ModBlocks.BLACK_STAINED_GLASS_DOOR, BlockRenderLayer.TRANSLUCENT);
        BlockRenderLayerMap.putBlock(ModBlocks.BLACK_STAINED_GLASS_TRAPDOOR, BlockRenderLayer.TRANSLUCENT);
        BlockRenderLayerMap.putBlock(ModBlocks.GRAY_STAINED_GLASS_DOOR, BlockRenderLayer.TRANSLUCENT);
        BlockRenderLayerMap.putBlock(ModBlocks.GRAY_STAINED_GLASS_TRAPDOOR, BlockRenderLayer.TRANSLUCENT);
        BlockRenderLayerMap.putBlock(ModBlocks.LIGHT_GRAY_STAINED_GLASS_DOOR, BlockRenderLayer.TRANSLUCENT);
        BlockRenderLayerMap.putBlock(ModBlocks.LIGHT_GRAY_STAINED_GLASS_TRAPDOOR, BlockRenderLayer.TRANSLUCENT);
        BlockRenderLayerMap.putBlock(ModBlocks.WHITE_STAINED_GLASS_DOOR, BlockRenderLayer.TRANSLUCENT);
        BlockRenderLayerMap.putBlock(ModBlocks.WHITE_STAINED_GLASS_TRAPDOOR, BlockRenderLayer.TRANSLUCENT);
        BlockRenderLayerMap.putBlock(ModBlocks.PINK_STAINED_GLASS_DOOR, BlockRenderLayer.TRANSLUCENT);
        BlockRenderLayerMap.putBlock(ModBlocks.PINK_STAINED_GLASS_TRAPDOOR, BlockRenderLayer.TRANSLUCENT);
        BlockRenderLayerMap.putBlock(ModBlocks.RED_STAINED_GLASS_DOOR, BlockRenderLayer.TRANSLUCENT);
        BlockRenderLayerMap.putBlock(ModBlocks.RED_STAINED_GLASS_TRAPDOOR, BlockRenderLayer.TRANSLUCENT);
        BlockRenderLayerMap.putBlock(ModBlocks.ORANGE_STAINED_GLASS_DOOR, BlockRenderLayer.TRANSLUCENT);
        BlockRenderLayerMap.putBlock(ModBlocks.ORANGE_STAINED_GLASS_TRAPDOOR, BlockRenderLayer.TRANSLUCENT);
        BlockRenderLayerMap.putBlock(ModBlocks.YELLOW_STAINED_GLASS_DOOR, BlockRenderLayer.TRANSLUCENT);
        BlockRenderLayerMap.putBlock(ModBlocks.YELLOW_STAINED_GLASS_TRAPDOOR, BlockRenderLayer.TRANSLUCENT);
        BlockRenderLayerMap.putBlock(ModBlocks.GREEN_STAINED_GLASS_DOOR, BlockRenderLayer.TRANSLUCENT);
        BlockRenderLayerMap.putBlock(ModBlocks.GREEN_STAINED_GLASS_TRAPDOOR, BlockRenderLayer.TRANSLUCENT);
        BlockRenderLayerMap.putBlock(ModBlocks.LIME_STAINED_GLASS_DOOR, BlockRenderLayer.TRANSLUCENT);
        BlockRenderLayerMap.putBlock(ModBlocks.LIME_STAINED_GLASS_TRAPDOOR, BlockRenderLayer.TRANSLUCENT);
        BlockRenderLayerMap.putBlock(ModBlocks.CYAN_STAINED_GLASS_DOOR, BlockRenderLayer.TRANSLUCENT);
        BlockRenderLayerMap.putBlock(ModBlocks.CYAN_STAINED_GLASS_TRAPDOOR, BlockRenderLayer.TRANSLUCENT);
        BlockRenderLayerMap.putBlock(ModBlocks.BLUE_STAINED_GLASS_DOOR, BlockRenderLayer.TRANSLUCENT);
        BlockRenderLayerMap.putBlock(ModBlocks.BLUE_STAINED_GLASS_TRAPDOOR, BlockRenderLayer.TRANSLUCENT);
        BlockRenderLayerMap.putBlock(ModBlocks.LIGHT_BLUE_STAINED_GLASS_DOOR, BlockRenderLayer.TRANSLUCENT);
        BlockRenderLayerMap.putBlock(ModBlocks.LIGHT_BLUE_STAINED_GLASS_TRAPDOOR, BlockRenderLayer.TRANSLUCENT);
        BlockRenderLayerMap.putBlock(ModBlocks.BROWN_STAINED_GLASS_DOOR, BlockRenderLayer.TRANSLUCENT);
        BlockRenderLayerMap.putBlock(ModBlocks.BROWN_STAINED_GLASS_TRAPDOOR, BlockRenderLayer.TRANSLUCENT);
        BlockRenderLayerMap.putBlock(ModBlocks.MAGENTA_STAINED_GLASS_DOOR, BlockRenderLayer.TRANSLUCENT);
        BlockRenderLayerMap.putBlock(ModBlocks.MAGENTA_STAINED_GLASS_TRAPDOOR, BlockRenderLayer.TRANSLUCENT);
        BlockRenderLayerMap.putBlock(ModBlocks.PURPLE_STAINED_GLASS_DOOR, BlockRenderLayer.TRANSLUCENT);
        BlockRenderLayerMap.putBlock(ModBlocks.PURPLE_STAINED_GLASS_TRAPDOOR, BlockRenderLayer.TRANSLUCENT);

    }
}
