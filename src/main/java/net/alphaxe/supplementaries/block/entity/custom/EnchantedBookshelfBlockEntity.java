package net.alphaxe.supplementaries.block.entity.custom;

import net.alphaxe.supplementaries.block.entity.ModBlockEntities;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.util.math.BlockPos;

public class EnchantedBookshelfBlockEntity extends BlockEntity {

    public EnchantedBookshelfBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.ENCHANTED_BOOKSHELF, pos, state);
    }
}