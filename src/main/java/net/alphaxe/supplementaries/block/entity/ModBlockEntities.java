package net.alphaxe.supplementaries.block.entity;

import net.alphaxe.supplementaries.Supplementaries;
import net.alphaxe.supplementaries.block.ModBlocks;
import net.alphaxe.supplementaries.block.entity.custom.EnchantedBookshelfBlockEntity;
import net.alphaxe.supplementaries.block.entity.custom.HatchableEggBlockEntity;
import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModBlockEntities {

    public static final BlockEntityType<HatchableEggBlockEntity> HATCHABLE_EGG_BE =
            Registry.register(
                    Registries.BLOCK_ENTITY_TYPE,
                    Identifier.of(Supplementaries.MOD_ID, "hatchable_egg_be"),
                    FabricBlockEntityTypeBuilder.create(
                            HatchableEggBlockEntity::new,
                            ModBlocks.HATCHABLE_EGG
                    ).build(null)
            );

    public static final BlockEntityType<EnchantedBookshelfBlockEntity> ENCHANTED_BOOKSHELF =
            Registry.register(
                    Registries.BLOCK_ENTITY_TYPE,
                    Identifier.of(Supplementaries.MOD_ID, "enchanted_bookshelf"),
                    FabricBlockEntityTypeBuilder.create(
                            EnchantedBookshelfBlockEntity::new,
                            ModBlocks.INFUSED_FIRESHELF,
                            ModBlocks.GLOWING_INFUSED_FIRESHELF,
                            ModBlocks.INFUSED_MARINESHELF,
                            ModBlocks.GLOWING_INFUSED_MARINESHELF
                    ).build()
            );

    public static void registerBlockEntities() {
        Supplementaries.LOGGER.info(
                "Registering Block Entities for " + Supplementaries.MOD_ID
        );
    }
}