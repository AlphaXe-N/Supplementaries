package net.alphaxe.supplementaries.datagen;

import net.alphaxe.supplementaries.block.ModBlocks;
import net.alphaxe.supplementaries.item.ModItems;
import net.alphaxe.supplementaries.mixin.BlockStateModelGeneratorAccessor;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.client.data.*;
import net.minecraft.client.render.model.json.WeightedVariant;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;

public class ModModelProvider extends FabricModelProvider {

    public ModModelProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockStateModelGenerator generator) {

        registerVine(generator, ModBlocks.CAVE_ROOT);

        BlockStateModelGenerator.BlockTexturePool terracotta =  generator.registerCubeAllModelTexturePool(ModBlocks.TERRACOTTA_BRICKS);
        terracotta.stairs(ModBlocks.TERRACOTTA_BRICK_STAIR);
        terracotta.slab(ModBlocks.TERRACOTTA_BRICK_SLAB);
        generator.registerSingleton(ModBlocks.CHISELED_TERRACOTTA_BRICKS, TexturedModel.CUBE_BOTTOM_TOP);

        BlockStateModelGenerator.BlockTexturePool red_terracotta =  generator.registerCubeAllModelTexturePool(ModBlocks.RED_TERRACOTTA_BRICKS);
        red_terracotta.stairs(ModBlocks.RED_TERRACOTTA_BRICK_STAIR);
        red_terracotta.slab(ModBlocks.RED_TERRACOTTA_BRICK_SLAB);
        generator.registerSingleton(ModBlocks.CHISELED_RED_TERRACOTTA_BRICKS, TexturedModel.CUBE_BOTTOM_TOP);

        BlockStateModelGenerator.BlockTexturePool white_terracotta =
                generator.registerCubeAllModelTexturePool(ModBlocks.WHITE_TERRACOTTA_BRICKS);
        white_terracotta.stairs(ModBlocks.WHITE_TERRACOTTA_BRICK_STAIR);
        white_terracotta.slab(ModBlocks.WHITE_TERRACOTTA_BRICK_SLAB);
        generator.registerSingleton(ModBlocks.CHISELED_WHITE_TERRACOTTA_BRICKS, TexturedModel.CUBE_BOTTOM_TOP);

        BlockStateModelGenerator.BlockTexturePool light_gray_terracotta =
                generator.registerCubeAllModelTexturePool(ModBlocks.LIGHT_GRAY_TERRACOTTA_BRICKS);
        light_gray_terracotta.stairs(ModBlocks.LIGHT_GRAY_TERRACOTTA_BRICK_STAIR);
        light_gray_terracotta.slab(ModBlocks.LIGHT_GRAY_TERRACOTTA_BRICK_SLAB);
        generator.registerSingleton(ModBlocks.CHISELED_LIGHT_GRAY_TERRACOTTA_BRICKS, TexturedModel.CUBE_BOTTOM_TOP);

        BlockStateModelGenerator.BlockTexturePool gray_terracotta =
                generator.registerCubeAllModelTexturePool(ModBlocks.GRAY_TERRACOTTA_BRICKS);
        gray_terracotta.stairs(ModBlocks.GRAY_TERRACOTTA_BRICK_STAIR);
        gray_terracotta.slab(ModBlocks.GRAY_TERRACOTTA_BRICK_SLAB);
        generator.registerSingleton(ModBlocks.CHISELED_GRAY_TERRACOTTA_BRICKS, TexturedModel.CUBE_BOTTOM_TOP);

        BlockStateModelGenerator.BlockTexturePool black_terracotta =
                generator.registerCubeAllModelTexturePool(ModBlocks.BLACK_TERRACOTTA_BRICKS);
        black_terracotta.stairs(ModBlocks.BLACK_TERRACOTTA_BRICK_STAIR);
        black_terracotta.slab(ModBlocks.BLACK_TERRACOTTA_BRICK_SLAB);
        generator.registerSingleton(ModBlocks.CHISELED_BLACK_TERRACOTTA_BRICKS, TexturedModel.CUBE_BOTTOM_TOP);

        BlockStateModelGenerator.BlockTexturePool brown_terracotta =
                generator.registerCubeAllModelTexturePool(ModBlocks.BROWN_TERRACOTTA_BRICKS);
        brown_terracotta.stairs(ModBlocks.BROWN_TERRACOTTA_BRICK_STAIR);
        brown_terracotta.slab(ModBlocks.BROWN_TERRACOTTA_BRICK_SLAB);
        generator.registerSingleton(ModBlocks.CHISELED_BROWN_TERRACOTTA_BRICKS, TexturedModel.CUBE_BOTTOM_TOP);

        BlockStateModelGenerator.BlockTexturePool orange_terracotta =
                generator.registerCubeAllModelTexturePool(ModBlocks.ORANGE_TERRACOTTA_BRICKS);
        orange_terracotta.stairs(ModBlocks.ORANGE_TERRACOTTA_BRICK_STAIR);
        orange_terracotta.slab(ModBlocks.ORANGE_TERRACOTTA_BRICK_SLAB);
        generator.registerSingleton(ModBlocks.CHISELED_ORANGE_TERRACOTTA_BRICKS, TexturedModel.CUBE_BOTTOM_TOP);

        BlockStateModelGenerator.BlockTexturePool yellow_terracotta =
                generator.registerCubeAllModelTexturePool(ModBlocks.YELLOW_TERRACOTTA_BRICKS);
        yellow_terracotta.stairs(ModBlocks.YELLOW_TERRACOTTA_BRICK_STAIR);
        yellow_terracotta.slab(ModBlocks.YELLOW_TERRACOTTA_BRICK_SLAB);
        generator.registerSingleton(ModBlocks.CHISELED_YELLOW_TERRACOTTA_BRICKS, TexturedModel.CUBE_BOTTOM_TOP);

        BlockStateModelGenerator.BlockTexturePool lime_terracotta =
                generator.registerCubeAllModelTexturePool(ModBlocks.LIME_TERRACOTTA_BRICKS);
        lime_terracotta.stairs(ModBlocks.LIME_TERRACOTTA_BRICK_STAIR);
        lime_terracotta.slab(ModBlocks.LIME_TERRACOTTA_BRICK_SLAB);
        generator.registerSingleton(ModBlocks.CHISELED_LIME_TERRACOTTA_BRICKS, TexturedModel.CUBE_BOTTOM_TOP);

        BlockStateModelGenerator.BlockTexturePool green_terracotta =
                generator.registerCubeAllModelTexturePool(ModBlocks.GREEN_TERRACOTTA_BRICKS);
        green_terracotta.stairs(ModBlocks.GREEN_TERRACOTTA_BRICK_STAIR);
        green_terracotta.slab(ModBlocks.GREEN_TERRACOTTA_BRICK_SLAB);
        generator.registerSingleton(ModBlocks.CHISELED_GREEN_TERRACOTTA_BRICKS, TexturedModel.CUBE_BOTTOM_TOP);

        BlockStateModelGenerator.BlockTexturePool cyan_terracotta =
                generator.registerCubeAllModelTexturePool(ModBlocks.CYAN_TERRACOTTA_BRICKS);
        cyan_terracotta.stairs(ModBlocks.CYAN_TERRACOTTA_BRICK_STAIR);
        cyan_terracotta.slab(ModBlocks.CYAN_TERRACOTTA_BRICK_SLAB);
        generator.registerSingleton(ModBlocks.CHISELED_CYAN_TERRACOTTA_BRICKS, TexturedModel.CUBE_BOTTOM_TOP);

        BlockStateModelGenerator.BlockTexturePool light_blue_terracotta =
                generator.registerCubeAllModelTexturePool(ModBlocks.LIGHT_BLUE_TERRACOTTA_BRICKS);
        light_blue_terracotta.stairs(ModBlocks.LIGHT_BLUE_TERRACOTTA_BRICK_STAIR);
        light_blue_terracotta.slab(ModBlocks.LIGHT_BLUE_TERRACOTTA_BRICK_SLAB);
        generator.registerSingleton(ModBlocks.CHISELED_LIGHT_BLUE_TERRACOTTA_BRICKS, TexturedModel.CUBE_BOTTOM_TOP);

        BlockStateModelGenerator.BlockTexturePool blue_terracotta =
                generator.registerCubeAllModelTexturePool(ModBlocks.BLUE_TERRACOTTA_BRICKS);
        blue_terracotta.stairs(ModBlocks.BLUE_TERRACOTTA_BRICK_STAIR);
        blue_terracotta.slab(ModBlocks.BLUE_TERRACOTTA_BRICK_SLAB);
        generator.registerSingleton(ModBlocks.CHISELED_BLUE_TERRACOTTA_BRICKS, TexturedModel.CUBE_BOTTOM_TOP);

        BlockStateModelGenerator.BlockTexturePool purple_terracotta =
                generator.registerCubeAllModelTexturePool(ModBlocks.PURPLE_TERRACOTTA_BRICKS);
        purple_terracotta.stairs(ModBlocks.PURPLE_TERRACOTTA_BRICK_STAIR);
        purple_terracotta.slab(ModBlocks.PURPLE_TERRACOTTA_BRICK_SLAB);
        generator.registerSingleton(ModBlocks.CHISELED_PURPLE_TERRACOTTA_BRICKS, TexturedModel.CUBE_BOTTOM_TOP);

        BlockStateModelGenerator.BlockTexturePool pink_terracotta =
                generator.registerCubeAllModelTexturePool(ModBlocks.PINK_TERRACOTTA_BRICKS);
        pink_terracotta.stairs(ModBlocks.PINK_TERRACOTTA_BRICK_STAIR);
        pink_terracotta.slab(ModBlocks.PINK_TERRACOTTA_BRICK_SLAB);
        generator.registerSingleton(ModBlocks.CHISELED_PINK_TERRACOTTA_BRICKS, TexturedModel.CUBE_BOTTOM_TOP);

        BlockStateModelGenerator.BlockTexturePool magenta_terracotta =
                generator.registerCubeAllModelTexturePool(ModBlocks.MAGENTA_TERRACOTTA_BRICKS);
        magenta_terracotta.stairs(ModBlocks.MAGENTA_TERRACOTTA_BRICK_STAIR);
        magenta_terracotta.slab(ModBlocks.MAGENTA_TERRACOTTA_BRICK_SLAB);
        generator.registerSingleton(ModBlocks.CHISELED_MAGENTA_TERRACOTTA_BRICKS, TexturedModel.CUBE_BOTTOM_TOP);

        registerDoor(generator, ModBlocks.GLASS_DOOR);
        registerTrapdoor(generator, ModBlocks.GLASS_TRAPDOOR);

        registerDoor(generator, ModBlocks.WHITE_STAINED_GLASS_DOOR);
        registerTrapdoor(generator, ModBlocks.WHITE_STAINED_GLASS_TRAPDOOR);

        registerDoor(generator, ModBlocks.ORANGE_STAINED_GLASS_DOOR);
        registerTrapdoor(generator, ModBlocks.ORANGE_STAINED_GLASS_TRAPDOOR);

        registerDoor(generator, ModBlocks.MAGENTA_STAINED_GLASS_DOOR);
        registerTrapdoor(generator, ModBlocks.MAGENTA_STAINED_GLASS_TRAPDOOR);

        registerDoor(generator, ModBlocks.LIGHT_BLUE_STAINED_GLASS_DOOR);
        registerTrapdoor(generator, ModBlocks.LIGHT_BLUE_STAINED_GLASS_TRAPDOOR);

        registerDoor(generator, ModBlocks.YELLOW_STAINED_GLASS_DOOR);
        registerTrapdoor(generator, ModBlocks.YELLOW_STAINED_GLASS_TRAPDOOR);

        registerDoor(generator, ModBlocks.LIME_STAINED_GLASS_DOOR);
        registerTrapdoor(generator, ModBlocks.LIME_STAINED_GLASS_TRAPDOOR);

        registerDoor(generator, ModBlocks.PINK_STAINED_GLASS_DOOR);
        registerTrapdoor(generator, ModBlocks.PINK_STAINED_GLASS_TRAPDOOR);

        registerDoor(generator, ModBlocks.GRAY_STAINED_GLASS_DOOR);
        registerTrapdoor(generator, ModBlocks.GRAY_STAINED_GLASS_TRAPDOOR);

        registerDoor(generator, ModBlocks.LIGHT_GRAY_STAINED_GLASS_DOOR);
        registerTrapdoor(generator, ModBlocks.LIGHT_GRAY_STAINED_GLASS_TRAPDOOR);

        registerDoor(generator, ModBlocks.CYAN_STAINED_GLASS_DOOR);
        registerTrapdoor(generator, ModBlocks.CYAN_STAINED_GLASS_TRAPDOOR);

        registerDoor(generator, ModBlocks.PURPLE_STAINED_GLASS_DOOR);
        registerTrapdoor(generator, ModBlocks.PURPLE_STAINED_GLASS_TRAPDOOR);

        registerDoor(generator, ModBlocks.BLUE_STAINED_GLASS_DOOR);
        registerTrapdoor(generator, ModBlocks.BLUE_STAINED_GLASS_TRAPDOOR);

        registerDoor(generator, ModBlocks.BROWN_STAINED_GLASS_DOOR);
        registerTrapdoor(generator, ModBlocks.BROWN_STAINED_GLASS_TRAPDOOR);

        registerDoor(generator, ModBlocks.GREEN_STAINED_GLASS_DOOR);
        registerTrapdoor(generator, ModBlocks.GREEN_STAINED_GLASS_TRAPDOOR);

        registerDoor(generator, ModBlocks.RED_STAINED_GLASS_DOOR);
        registerTrapdoor(generator, ModBlocks.RED_STAINED_GLASS_TRAPDOOR);

        registerDoor(generator, ModBlocks.BLACK_STAINED_GLASS_DOOR);
        registerTrapdoor(generator, ModBlocks.BLACK_STAINED_GLASS_TRAPDOOR);

        registerBookshelf(generator, ModBlocks.FIRESHELF, Blocks.NETHER_BRICKS);
        registerBookshelf(generator, ModBlocks.INFUSED_FIRESHELF, Blocks.NETHER_BRICKS);
        registerBookshelf(generator, ModBlocks.GLOWING_INFUSED_FIRESHELF, Blocks.NETHER_BRICKS);
        registerBookshelf(generator, ModBlocks.MARINESHELF, Blocks.PRISMARINE_BRICKS);
        registerBookshelf(generator, ModBlocks.INFUSED_MARINESHELF, Blocks.PRISMARINE_BRICKS);
        registerBookshelf(generator, ModBlocks.GLOWING_INFUSED_MARINESHELF, Blocks.PRISMARINE_BRICKS);
    }

    private void registerBookshelf(BlockStateModelGenerator generator, Block side, Block top) {
        TextureMap textureMap = TextureMap.sideEnd(TextureMap.getId(side), TextureMap.getId(top));
        WeightedVariant weightedVariant = generator.createWeightedVariant(Models.CUBE_COLUMN.upload(side, textureMap, generator.modelCollector));
        generator.blockStateCollector.accept(generator.createSingletonBlockState(side, weightedVariant));
    }

    @Override
    public void generateItemModels(ItemModelGenerator generator) {
        generator.register(ModItems.VOID_TOTEM, Models.GENERATED);
        generator.register(ModItems.TORETOISE_SPAWN_EGG, Models.GENERATED);
        generator.register(ModItems.COAL_TORETOISE_SPAWN_EGG, Models.GENERATED);
        generator.register(ModItems.IRON_TORETOISE_SPAWN_EGG, Models.GENERATED);
        generator.register(ModItems.COPPER_TORETOISE_SPAWN_EGG, Models.GENERATED);
        generator.register(ModItems.LAPIS_TORETOISE_SPAWN_EGG, Models.GENERATED);
        generator.register(ModItems.REDSTONE_TORETOISE_SPAWN_EGG, Models.GENERATED);
        generator.register(ModItems.GLOW_GLASS_ITEM_FRAME, Models.GENERATED);
        generator.register(ModItems.GLASS_ITEM_FRAME, Models.GENERATED);
        // Register item models here.
    }




    private void registerVine(BlockStateModelGenerator generator, Block vine) {
        generator.registerMultifaceBlockModel(vine);
        generator.registerItemModel(vine.asItem());
    }

    private void registerDoor(
            BlockStateModelGenerator generator,
            Block doorBlock) {

        var accessor =
                (BlockStateModelGeneratorAccessor) (Object) generator;

        var collector = accessor.supplementaries$getModelCollector();

        TextureMap bottomTextures = doorTextures(doorBlock, false);
        TextureMap topTextures = doorTextures(doorBlock, true);

        WeightedVariant bottomLeft = BlockStateModelGenerator.createWeightedVariant(
                ModModels.GLASS_DOOR_BOTTOM_LEFT.upload(
                        doorBlock, bottomTextures, collector));

        WeightedVariant bottomLeftOpen = BlockStateModelGenerator.createWeightedVariant(
                ModModels.GLASS_DOOR_BOTTOM_LEFT_OPEN.upload(
                        doorBlock, bottomTextures, collector));

        WeightedVariant bottomRight = BlockStateModelGenerator.createWeightedVariant(
                ModModels.GLASS_DOOR_BOTTOM_RIGHT.upload(
                        doorBlock, bottomTextures, collector));

        WeightedVariant bottomRightOpen = BlockStateModelGenerator.createWeightedVariant(
                ModModels.GLASS_DOOR_BOTTOM_RIGHT_OPEN.upload(
                        doorBlock, bottomTextures, collector));

        WeightedVariant topLeft = BlockStateModelGenerator.createWeightedVariant(
                ModModels.GLASS_DOOR_TOP_LEFT.upload(
                        doorBlock, topTextures, collector));

        WeightedVariant topLeftOpen = BlockStateModelGenerator.createWeightedVariant(
                ModModels.GLASS_DOOR_TOP_LEFT_OPEN.upload(
                        doorBlock, topTextures, collector));

        WeightedVariant topRight = BlockStateModelGenerator.createWeightedVariant(
                ModModels.GLASS_DOOR_TOP_RIGHT.upload(
                        doorBlock, topTextures, collector));

        WeightedVariant topRightOpen = BlockStateModelGenerator.createWeightedVariant(
                ModModels.GLASS_DOOR_TOP_RIGHT_OPEN.upload(
                        doorBlock, topTextures, collector));

        accessor.supplementaries$getBlockStateCollector().accept(
                BlockStateModelGeneratorAccessor.supplementaries$createDoorBlockState(
                        doorBlock,
                        bottomLeft, bottomLeftOpen,
                        bottomRight, bottomRightOpen,
                        topLeft, topLeftOpen,
                        topRight, topRightOpen
                )
        );
        accessor.supplementaries$registerItemModel(doorBlock.asItem());
    }

    private static TextureMap doorTextures(
            Block doorBlock,
            boolean upper) {

        Identifier id = Registries.BLOCK.getId(doorBlock);
        String base = id.getPath();

        Identifier mainTexture = Identifier.of(
                id.getNamespace(), "block/" + base + (upper ? "_top" : "_bottom"));

        Identifier faceTexture = Identifier.of(
                id.getNamespace(), "block/" + base + (upper ? "_up" : "_down"));

        Identifier sideTexture = Identifier.of(
                id.getNamespace(), "block/" + base + (upper ? "_top_side" : "_bottom_side"));

        return new TextureMap()
                .put(TextureKey.PARTICLE, mainTexture)
                .put(upper ? TextureKey.TOP : TextureKey.BOTTOM, mainTexture)
                .put(upper ? TextureKey.UP : TextureKey.DOWN, faceTexture)
                .put(TextureKey.SIDE, sideTexture);
    }

    private void registerTrapdoor(
            BlockStateModelGenerator generator,
            Block trapdoorBlock
    ) {
        var accessor =
                (BlockStateModelGeneratorAccessor) (Object) generator;

        var collector = accessor.supplementaries$getModelCollector();

        TextureMap textureMap = trapdoorTextures(trapdoorBlock);

        TextureMap openTextures = trapdoorTextures(trapdoorBlock)
                .put(
                        TextureKey.UP,
                        Identifier.of(
                                Registries.BLOCK.getId(trapdoorBlock).getNamespace(),
                                "block/" + Registries.BLOCK.getId(trapdoorBlock).getPath() + "_side_1"
                        )
                );



        WeightedVariant top = BlockStateModelGenerator.createWeightedVariant(
                ModModels.TEMPLATE_GLASS_TRAPDOOR_TOP.upload(
                        trapdoorBlock, textureMap, collector));

        Identifier bottomModel =
                ModModels.TEMPLATE_GLASS_TRAPDOOR_BOTTOM.upload(
                        trapdoorBlock, textureMap, collector);

        WeightedVariant bottom =
                BlockStateModelGenerator.createWeightedVariant(bottomModel);

        WeightedVariant open = BlockStateModelGenerator.createWeightedVariant(
                ModModels.TEMPLATE_GLASS_TRAPDOOR_OPEN.upload(
                        trapdoorBlock, openTextures, collector
                )
        );

        accessor.supplementaries$getBlockStateCollector().accept(
                BlockStateModelGeneratorAccessor
                        .supplementaries$createTrapdoorBlockState(
                                trapdoorBlock, top, bottom, open
                        )
        );

        accessor.supplementaries$registerParentedItemModel(
                trapdoorBlock, bottomModel
        );
    }
    private static TextureMap trapdoorTextures(Block trapdoorBlock) {
        Identifier id = Registries.BLOCK.getId(trapdoorBlock);

        Identifier side = Identifier.of(
                id.getNamespace(), "block/" + id.getPath() + "_side");

        return new TextureMap()
                .put(TextureKey.TEXTURE, TextureMap.getId(trapdoorBlock))
                .put(TextureKey.SIDE, side);
    }

}