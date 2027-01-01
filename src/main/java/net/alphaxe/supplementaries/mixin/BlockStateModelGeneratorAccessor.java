package net.alphaxe.supplementaries.mixin;

import net.minecraft.block.Block;
import net.minecraft.client.data.BlockModelDefinitionCreator;
import net.minecraft.client.data.BlockStateModelGenerator;
import net.minecraft.client.data.ModelSupplier;
import net.minecraft.client.render.model.json.WeightedVariant;
import net.minecraft.item.Item;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

import java.util.function.BiConsumer;
import java.util.function.Consumer;

@Mixin(BlockStateModelGenerator.class)
public interface BlockStateModelGeneratorAccessor {

    @Accessor("modelCollector")
    BiConsumer<Identifier, ModelSupplier> supplementaries$getModelCollector();

    @Accessor("blockStateCollector")
    Consumer<BlockModelDefinitionCreator> supplementaries$getBlockStateCollector();

    @Invoker("createDoorBlockState")
    static BlockModelDefinitionCreator supplementaries$createDoorBlockState(
            Block doorBlock,
            WeightedVariant bottomLeftClosed,
            WeightedVariant bottomLeftOpen,
            WeightedVariant bottomRightClosed,
            WeightedVariant bottomRightOpen,
            WeightedVariant topLeftClosed,
            WeightedVariant topLeftOpen,
            WeightedVariant topRightClosed,
            WeightedVariant topRightOpen
    ) {
        throw new AssertionError();
    }

    @Invoker("createTrapdoorBlockState")
    static BlockModelDefinitionCreator supplementaries$createTrapdoorBlockState(
            Block trapdoorBlock,
            WeightedVariant top,
            WeightedVariant bottom,
            WeightedVariant open
    ) {
        throw new AssertionError();
    }

    @Invoker("registerParentedItemModel")
    void supplementaries$registerParentedItemModel(
            Block block,
            Identifier parent
    );

    @Invoker("registerItemModel")
    void supplementaries$registerItemModel(Item item);
}