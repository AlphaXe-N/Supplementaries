package net.alphaxe.supplementaries.block.custom;

import com.mojang.serialization.MapCodec;
import net.alphaxe.supplementaries.block.entity.custom.EnchantedBookshelfBlockEntity;
import net.minecraft.block.BlockWithEntity;
import net.minecraft.block.BlockState;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.util.math.BlockPos;

public class EnchantedBookshelfBlock extends BlockWithEntity {

    public static final MapCodec<EnchantedBookshelfBlock> CODEC =
            createCodec(EnchantedBookshelfBlock::new);

    public EnchantedBookshelfBlock(AbstractBlock.Settings settings) {
        super(settings);
    }

    @Override
    protected MapCodec<? extends BlockWithEntity> getCodec() {
        return CODEC;
    }

    @Override
    public BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
        return new EnchantedBookshelfBlockEntity(pos, state);
    }
}