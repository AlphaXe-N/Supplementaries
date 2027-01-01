package net.alphaxe.supplementaries.block;

import net.alphaxe.supplementaries.Supplementaries;
import net.alphaxe.supplementaries.block.custom.CaveRootBlock;
import net.alphaxe.supplementaries.block.custom.ChandelierBlock;
import net.alphaxe.supplementaries.block.custom.EnchantedBookshelfBlock;
import net.alphaxe.supplementaries.block.dragon.HatchableEggBlock;
import net.minecraft.block.*;
import net.minecraft.block.enums.NoteBlockInstrument;
import net.minecraft.block.piston.PistonBehavior;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.Identifier;

import java.util.function.Function;

public class ModBlocks {

    public static final Block HATCHABLE_EGG = registerBlock(
            "hatchable_egg",
            properties -> new HatchableEggBlock(
                    AbstractBlock.Settings.create()
                            .mapColor(MapColor.BLACK)
                            .strength(0.0F, 9.0F)
                            .luminance(state -> 1)
                            .nonOpaque()
                            .ticksRandomly()
            )
    );

    public static final Block GLASS_DOOR = registerBlock("glass_door",
            properties -> new DoorBlock(ModBlockSetType.GLASS, properties
                    .strength(0.3f)
                    .sounds(BlockSoundGroup.GLASS)
                    .nonOpaque()
                    .allowsSpawning(Blocks::never)
                    .solidBlock(Blocks::never)
                    .suffocates(Blocks::never)
                    .blockVision(Blocks::never)));

    public static final Block GLASS_TRAPDOOR = registerBlock("glass_trapdoor",
            properties -> new TrapdoorBlock(ModBlockSetType.GLASS, properties
                    .strength(0.3f)
                    .sounds(BlockSoundGroup.GLASS)
                    .nonOpaque()
                    .allowsSpawning(Blocks::never)
                    .solidBlock(Blocks::never)
                    .suffocates(Blocks::never)
                    .blockVision(Blocks::never)));

    public static final Block BLACK_STAINED_GLASS_DOOR = registerBlock("black_stained_glass_door",
            properties -> new DoorBlock(ModBlockSetType.GLASS, properties
                    .strength(0.3f)
                    .sounds(BlockSoundGroup.GLASS)
                    .nonOpaque()
                    .allowsSpawning(Blocks::never)
                    .solidBlock(Blocks::never)
                    .suffocates(Blocks::never)
                    .blockVision(Blocks::never)));

    public static final Block BLACK_STAINED_GLASS_TRAPDOOR = registerBlock("black_stained_glass_trapdoor",
            properties -> new TrapdoorBlock(ModBlockSetType.GLASS, properties
                    .strength(0.3f)
                    .sounds(BlockSoundGroup.GLASS)
                    .nonOpaque()
                    .allowsSpawning(Blocks::never)
                    .solidBlock(Blocks::never)
                    .suffocates(Blocks::never)
                    .blockVision(Blocks::never)));


    public static final Block GRAY_STAINED_GLASS_DOOR = registerBlock("gray_stained_glass_door",
            properties -> new DoorBlock(ModBlockSetType.GLASS, properties
                    .strength(0.3f)
                    .sounds(BlockSoundGroup.GLASS)
                    .nonOpaque()
                    .allowsSpawning(Blocks::never)
                    .solidBlock(Blocks::never)
                    .suffocates(Blocks::never)
                    .blockVision(Blocks::never)));

    public static final Block GRAY_STAINED_GLASS_TRAPDOOR = registerBlock("gray_stained_glass_trapdoor",
            properties -> new TrapdoorBlock(ModBlockSetType.GLASS, properties
                    .strength(0.3f)
                    .sounds(BlockSoundGroup.GLASS)
                    .nonOpaque()
                    .allowsSpawning(Blocks::never)
                    .solidBlock(Blocks::never)
                    .suffocates(Blocks::never)
                    .blockVision(Blocks::never)));


    public static final Block LIGHT_GRAY_STAINED_GLASS_DOOR = registerBlock("light_gray_stained_glass_door",
            properties -> new DoorBlock(ModBlockSetType.GLASS, properties
                    .strength(0.3f)
                    .sounds(BlockSoundGroup.GLASS)
                    .nonOpaque()
                    .allowsSpawning(Blocks::never)
                    .solidBlock(Blocks::never)
                    .suffocates(Blocks::never)
                    .blockVision(Blocks::never)));

    public static final Block LIGHT_GRAY_STAINED_GLASS_TRAPDOOR = registerBlock("light_gray_stained_glass_trapdoor",
            properties -> new TrapdoorBlock(ModBlockSetType.GLASS, properties
                    .strength(0.3f)
                    .sounds(BlockSoundGroup.GLASS)
                    .nonOpaque()
                    .allowsSpawning(Blocks::never)
                    .solidBlock(Blocks::never)
                    .suffocates(Blocks::never)
                    .blockVision(Blocks::never)));


    public static final Block WHITE_STAINED_GLASS_DOOR = registerBlock("white_stained_glass_door",
            properties -> new DoorBlock(ModBlockSetType.GLASS, properties
                    .strength(0.3f)
                    .sounds(BlockSoundGroup.GLASS)
                    .nonOpaque()
                    .allowsSpawning(Blocks::never)
                    .solidBlock(Blocks::never)
                    .suffocates(Blocks::never)
                    .blockVision(Blocks::never)));

    public static final Block WHITE_STAINED_GLASS_TRAPDOOR = registerBlock("white_stained_glass_trapdoor",
            properties -> new TrapdoorBlock(ModBlockSetType.GLASS, properties
                    .strength(0.3f)
                    .sounds(BlockSoundGroup.GLASS)
                    .nonOpaque()
                    .allowsSpawning(Blocks::never)
                    .solidBlock(Blocks::never)
                    .suffocates(Blocks::never)
                    .blockVision(Blocks::never)));


    public static final Block PINK_STAINED_GLASS_DOOR = registerBlock("pink_stained_glass_door",
            properties -> new DoorBlock(ModBlockSetType.GLASS, properties
                    .strength(0.3f)
                    .sounds(BlockSoundGroup.GLASS)
                    .nonOpaque()
                    .allowsSpawning(Blocks::never)
                    .solidBlock(Blocks::never)
                    .suffocates(Blocks::never)
                    .blockVision(Blocks::never)));

    public static final Block PINK_STAINED_GLASS_TRAPDOOR = registerBlock("pink_stained_glass_trapdoor",
            properties -> new TrapdoorBlock(ModBlockSetType.GLASS, properties
                    .strength(0.3f)
                    .sounds(BlockSoundGroup.GLASS)
                    .nonOpaque()
                    .allowsSpawning(Blocks::never)
                    .solidBlock(Blocks::never)
                    .suffocates(Blocks::never)
                    .blockVision(Blocks::never)));


    public static final Block RED_STAINED_GLASS_DOOR = registerBlock("red_stained_glass_door",
            properties -> new DoorBlock(ModBlockSetType.GLASS, properties
                    .strength(0.3f)
                    .sounds(BlockSoundGroup.GLASS)
                    .nonOpaque()
                    .allowsSpawning(Blocks::never)
                    .solidBlock(Blocks::never)
                    .suffocates(Blocks::never)
                    .blockVision(Blocks::never)));

    public static final Block RED_STAINED_GLASS_TRAPDOOR = registerBlock("red_stained_glass_trapdoor",
            properties -> new TrapdoorBlock(ModBlockSetType.GLASS, properties
                    .strength(0.3f)
                    .sounds(BlockSoundGroup.GLASS)
                    .nonOpaque()
                    .allowsSpawning(Blocks::never)
                    .solidBlock(Blocks::never)
                    .suffocates(Blocks::never)
                    .blockVision(Blocks::never)));


    public static final Block ORANGE_STAINED_GLASS_DOOR = registerBlock("orange_stained_glass_door",
            properties -> new DoorBlock(ModBlockSetType.GLASS, properties
                    .strength(0.3f)
                    .sounds(BlockSoundGroup.GLASS)
                    .nonOpaque()
                    .allowsSpawning(Blocks::never)
                    .solidBlock(Blocks::never)
                    .suffocates(Blocks::never)
                    .blockVision(Blocks::never)));

    public static final Block ORANGE_STAINED_GLASS_TRAPDOOR = registerBlock("orange_stained_glass_trapdoor",
            properties -> new TrapdoorBlock(ModBlockSetType.GLASS, properties
                    .strength(0.3f)
                    .sounds(BlockSoundGroup.GLASS)
                    .nonOpaque()
                    .allowsSpawning(Blocks::never)
                    .solidBlock(Blocks::never)
                    .suffocates(Blocks::never)
                    .blockVision(Blocks::never)));


    public static final Block YELLOW_STAINED_GLASS_DOOR = registerBlock("yellow_stained_glass_door",
            properties -> new DoorBlock(ModBlockSetType.GLASS, properties
                    .strength(0.3f)
                    .sounds(BlockSoundGroup.GLASS)
                    .nonOpaque()
                    .allowsSpawning(Blocks::never)
                    .solidBlock(Blocks::never)
                    .suffocates(Blocks::never)
                    .blockVision(Blocks::never)));

    public static final Block YELLOW_STAINED_GLASS_TRAPDOOR = registerBlock("yellow_stained_glass_trapdoor",
            properties -> new TrapdoorBlock(ModBlockSetType.GLASS, properties
                    .strength(0.3f)
                    .sounds(BlockSoundGroup.GLASS)
                    .nonOpaque()
                    .allowsSpawning(Blocks::never)
                    .solidBlock(Blocks::never)
                    .suffocates(Blocks::never)
                    .blockVision(Blocks::never)));


    public static final Block GREEN_STAINED_GLASS_DOOR = registerBlock("green_stained_glass_door",
            properties -> new DoorBlock(ModBlockSetType.GLASS, properties
                    .strength(0.3f)
                    .sounds(BlockSoundGroup.GLASS)
                    .nonOpaque()
                    .allowsSpawning(Blocks::never)
                    .solidBlock(Blocks::never)
                    .suffocates(Blocks::never)
                    .blockVision(Blocks::never)));

    public static final Block GREEN_STAINED_GLASS_TRAPDOOR = registerBlock("green_stained_glass_trapdoor",
            properties -> new TrapdoorBlock(ModBlockSetType.GLASS, properties
                    .strength(0.3f)
                    .sounds(BlockSoundGroup.GLASS)
                    .nonOpaque()
                    .allowsSpawning(Blocks::never)
                    .solidBlock(Blocks::never)
                    .suffocates(Blocks::never)
                    .blockVision(Blocks::never)));


    public static final Block LIME_STAINED_GLASS_DOOR = registerBlock("lime_stained_glass_door",
            properties -> new DoorBlock(ModBlockSetType.GLASS, properties
                    .strength(0.3f)
                    .sounds(BlockSoundGroup.GLASS)
                    .nonOpaque()
                    .allowsSpawning(Blocks::never)
                    .solidBlock(Blocks::never)
                    .suffocates(Blocks::never)
                    .blockVision(Blocks::never)));

    public static final Block LIME_STAINED_GLASS_TRAPDOOR = registerBlock("lime_stained_glass_trapdoor",
            properties -> new TrapdoorBlock(ModBlockSetType.GLASS, properties
                    .strength(0.3f)
                    .sounds(BlockSoundGroup.GLASS)
                    .nonOpaque()
                    .allowsSpawning(Blocks::never)
                    .solidBlock(Blocks::never)
                    .suffocates(Blocks::never)
                    .blockVision(Blocks::never)));


    public static final Block CYAN_STAINED_GLASS_DOOR = registerBlock("cyan_stained_glass_door",
            properties -> new DoorBlock(ModBlockSetType.GLASS, properties
                    .strength(0.3f)
                    .sounds(BlockSoundGroup.GLASS)
                    .nonOpaque()
                    .allowsSpawning(Blocks::never)
                    .solidBlock(Blocks::never)
                    .suffocates(Blocks::never)
                    .blockVision(Blocks::never)));

    public static final Block CYAN_STAINED_GLASS_TRAPDOOR = registerBlock("cyan_stained_glass_trapdoor",
            properties -> new TrapdoorBlock(ModBlockSetType.GLASS, properties
                    .strength(0.3f)
                    .sounds(BlockSoundGroup.GLASS)
                    .nonOpaque()
                    .allowsSpawning(Blocks::never)
                    .solidBlock(Blocks::never)
                    .suffocates(Blocks::never)
                    .blockVision(Blocks::never)));


    public static final Block BLUE_STAINED_GLASS_DOOR = registerBlock("blue_stained_glass_door",
            properties -> new DoorBlock(ModBlockSetType.GLASS, properties
                    .strength(0.3f)
                    .sounds(BlockSoundGroup.GLASS)
                    .nonOpaque()
                    .allowsSpawning(Blocks::never)
                    .solidBlock(Blocks::never)
                    .suffocates(Blocks::never)
                    .blockVision(Blocks::never)));

    public static final Block BLUE_STAINED_GLASS_TRAPDOOR = registerBlock("blue_stained_glass_trapdoor",
            properties -> new TrapdoorBlock(ModBlockSetType.GLASS, properties
                    .strength(0.3f)
                    .sounds(BlockSoundGroup.GLASS)
                    .nonOpaque()
                    .allowsSpawning(Blocks::never)
                    .solidBlock(Blocks::never)
                    .suffocates(Blocks::never)
                    .blockVision(Blocks::never)));


    public static final Block LIGHT_BLUE_STAINED_GLASS_DOOR = registerBlock("light_blue_stained_glass_door",
            properties -> new DoorBlock(ModBlockSetType.GLASS, properties
                    .strength(0.3f)
                    .sounds(BlockSoundGroup.GLASS)
                    .nonOpaque()
                    .allowsSpawning(Blocks::never)
                    .solidBlock(Blocks::never)
                    .suffocates(Blocks::never)
                    .blockVision(Blocks::never)));

    public static final Block LIGHT_BLUE_STAINED_GLASS_TRAPDOOR = registerBlock("light_blue_stained_glass_trapdoor",
            properties -> new TrapdoorBlock(ModBlockSetType.GLASS, properties
                    .strength(0.3f)
                    .sounds(BlockSoundGroup.GLASS)
                    .nonOpaque()
                    .allowsSpawning(Blocks::never)
                    .solidBlock(Blocks::never)
                    .suffocates(Blocks::never)
                    .blockVision(Blocks::never)));


    public static final Block BROWN_STAINED_GLASS_TRAPDOOR = registerBlock("brown_stained_glass_trapdoor",
            properties -> new TrapdoorBlock(ModBlockSetType.GLASS, properties
                    .strength(0.3f)
                    .sounds(BlockSoundGroup.GLASS)
                    .nonOpaque()
                    .allowsSpawning(Blocks::never)
                    .solidBlock(Blocks::never)
                    .suffocates(Blocks::never)
                    .blockVision(Blocks::never)));


    public static final Block BROWN_STAINED_GLASS_DOOR = registerBlock("brown_stained_glass_door",
            properties -> new DoorBlock(ModBlockSetType.GLASS, properties
                    .strength(0.3f)
                    .sounds(BlockSoundGroup.GLASS)
                    .nonOpaque()
                    .allowsSpawning(Blocks::never)
                    .solidBlock(Blocks::never)
                    .suffocates(Blocks::never)
                    .blockVision(Blocks::never)));

    public static final Block MAGENTA_STAINED_GLASS_TRAPDOOR = registerBlock("magenta_stained_glass_trapdoor",
            properties -> new TrapdoorBlock(ModBlockSetType.GLASS, properties
                    .strength(0.3f)
                    .sounds(BlockSoundGroup.GLASS)
                    .nonOpaque()
                    .allowsSpawning(Blocks::never)
                    .solidBlock(Blocks::never)
                    .suffocates(Blocks::never)
                    .blockVision(Blocks::never)));


    public static final Block MAGENTA_STAINED_GLASS_DOOR = registerBlock("magenta_stained_glass_door",
            properties -> new DoorBlock(ModBlockSetType.GLASS, properties
                    .strength(0.3f)
                    .sounds(BlockSoundGroup.GLASS)
                    .nonOpaque()
                    .allowsSpawning(Blocks::never)
                    .solidBlock(Blocks::never)
                    .suffocates(Blocks::never)
                    .blockVision(Blocks::never)));

    public static final Block PURPLE_STAINED_GLASS_TRAPDOOR = registerBlock("purple_stained_glass_trapdoor",
            properties -> new TrapdoorBlock(ModBlockSetType.GLASS, properties
                    .strength(0.3f)
                    .sounds(BlockSoundGroup.GLASS)
                    .nonOpaque()
                    .allowsSpawning(Blocks::never)
                    .solidBlock(Blocks::never)
                    .suffocates(Blocks::never)
                    .blockVision(Blocks::never)));


    public static final Block PURPLE_STAINED_GLASS_DOOR = registerBlock("purple_stained_glass_door",
            properties -> new DoorBlock(ModBlockSetType.GLASS, properties
                    .strength(0.3f)
                    .sounds(BlockSoundGroup.GLASS)
                    .nonOpaque()
                    .allowsSpawning(Blocks::never)
                    .solidBlock(Blocks::never)
                    .suffocates(Blocks::never)
                    .blockVision(Blocks::never)));

    public static final Block CHANDELIER = registerBlock("chandelier",
            properties -> new ChandelierBlock(properties.strength(0.3f)
                    .sounds(BlockSoundGroup.WOOD)
                    .nonOpaque()
                    .pistonBehavior(PistonBehavior.DESTROY)
                    .luminance(state -> 14),
                    false,
                    false));

    public static final Block SOUL_CHANDELIER  = registerBlock("soul_chandelier",
            properties -> new ChandelierBlock(properties.strength(0.3f)
                    .sounds(BlockSoundGroup.WOOD)
                    .nonOpaque()
                    .pistonBehavior(PistonBehavior.DESTROY)
                    .luminance(state -> 10),
                    true,
                    false));

    public static final Block COPPER_CHANDELIER = registerBlock("copper_chandelier",
            properties -> new ChandelierBlock(properties.strength(0.3f)
                    .sounds(BlockSoundGroup.WOOD)
                    .nonOpaque()
                    .pistonBehavior(PistonBehavior.DESTROY)
                    .luminance(state -> 14),
                    false,
                    true));

    public static final Block TERRACOTTA_BRICKS = registerBlock("terracotta_bricks",
            Block::new, AbstractBlock.Settings.copy(Blocks.TERRACOTTA));

    public static final Block CHISELED_TERRACOTTA_BRICKS = registerBlock("chiseled_terracotta_bricks",
            Block::new, AbstractBlock.Settings.copy(Blocks.TERRACOTTA));

    public static final Block TERRACOTTA_BRICK_STAIR = registerBlock("terracotta_brick_stair",
            properties -> new StairsBlock(ModBlocks.TERRACOTTA_BRICKS.getDefaultState(), properties
                            .mapColor(MapColor.ORANGE)
                            .requiresTool()
                            .strength(1.25F, 4.2F)));

    public static final Block TERRACOTTA_BRICK_SLAB = registerBlock("terracotta_brick_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.ORANGE)
                    .requiresTool()
                    .strength(1.25F, 4.2F)));

    public static final Block RED_TERRACOTTA_BRICKS = registerBlock("red_terracotta_bricks",
            Block::new, AbstractBlock.Settings.copy(Blocks.RED_TERRACOTTA));

    public static final Block CHISELED_RED_TERRACOTTA_BRICKS = registerBlock("chiseled_red_terracotta_bricks",
            Block::new, AbstractBlock.Settings.copy(Blocks.RED_TERRACOTTA));

    public static final Block RED_TERRACOTTA_BRICK_STAIR = registerBlock("red_terracotta_brick_stair",
            properties -> new StairsBlock(ModBlocks.RED_TERRACOTTA_BRICKS.getDefaultState(), properties),
            AbstractBlock.Settings.copy(TERRACOTTA_BRICK_STAIR).mapColor(MapColor.TERRACOTTA_RED));

    public static final Block RED_TERRACOTTA_BRICK_SLAB = registerBlock("red_terracotta_brick_slab",
            SlabBlock::new, AbstractBlock.Settings.copy(TERRACOTTA_BRICK_SLAB).mapColor(MapColor.TERRACOTTA_RED));


    // White
    public static final Block WHITE_TERRACOTTA_BRICKS = registerBlock("white_terracotta_bricks",
            Block::new, AbstractBlock.Settings.copy(Blocks.WHITE_TERRACOTTA));
    public static final Block CHISELED_WHITE_TERRACOTTA_BRICKS = registerBlock("chiseled_white_terracotta_bricks",
            Block::new, AbstractBlock.Settings.copy(Blocks.WHITE_TERRACOTTA));
    public static final Block WHITE_TERRACOTTA_BRICK_STAIR = registerBlock("white_terracotta_brick_stair",
            p -> new StairsBlock(WHITE_TERRACOTTA_BRICKS.getDefaultState(), p),
            AbstractBlock.Settings.copy(TERRACOTTA_BRICK_STAIR).mapColor(MapColor.TERRACOTTA_WHITE));
    public static final Block WHITE_TERRACOTTA_BRICK_SLAB = registerBlock("white_terracotta_brick_slab",
            SlabBlock::new, AbstractBlock.Settings.copy(TERRACOTTA_BRICK_SLAB).mapColor(MapColor.TERRACOTTA_WHITE));

    // Light Gray
    public static final Block LIGHT_GRAY_TERRACOTTA_BRICKS = registerBlock("light_gray_terracotta_bricks",
            Block::new, AbstractBlock.Settings.copy(Blocks.LIGHT_GRAY_TERRACOTTA));
    public static final Block CHISELED_LIGHT_GRAY_TERRACOTTA_BRICKS = registerBlock("chiseled_light_gray_terracotta_bricks",
            Block::new, AbstractBlock.Settings.copy(Blocks.LIGHT_GRAY_TERRACOTTA));
    public static final Block LIGHT_GRAY_TERRACOTTA_BRICK_STAIR = registerBlock("light_gray_terracotta_brick_stair",
            p -> new StairsBlock(LIGHT_GRAY_TERRACOTTA_BRICKS.getDefaultState(), p),
            AbstractBlock.Settings.copy(TERRACOTTA_BRICK_STAIR).mapColor(MapColor.TERRACOTTA_LIGHT_GRAY));
    public static final Block LIGHT_GRAY_TERRACOTTA_BRICK_SLAB = registerBlock("light_gray_terracotta_brick_slab",
            SlabBlock::new, AbstractBlock.Settings.copy(TERRACOTTA_BRICK_SLAB).mapColor(MapColor.TERRACOTTA_LIGHT_GRAY));

    // Gray
    public static final Block GRAY_TERRACOTTA_BRICKS = registerBlock("gray_terracotta_bricks",
            Block::new, AbstractBlock.Settings.copy(Blocks.GRAY_TERRACOTTA));
    public static final Block CHISELED_GRAY_TERRACOTTA_BRICKS = registerBlock("chiseled_gray_terracotta_bricks",
            Block::new, AbstractBlock.Settings.copy(Blocks.GRAY_TERRACOTTA));
    public static final Block GRAY_TERRACOTTA_BRICK_STAIR = registerBlock("gray_terracotta_brick_stair",
            p -> new StairsBlock(GRAY_TERRACOTTA_BRICKS.getDefaultState(), p),
            AbstractBlock.Settings.copy(TERRACOTTA_BRICK_STAIR).mapColor(MapColor.TERRACOTTA_GRAY));
    public static final Block GRAY_TERRACOTTA_BRICK_SLAB = registerBlock("gray_terracotta_brick_slab",
            SlabBlock::new, AbstractBlock.Settings.copy(TERRACOTTA_BRICK_SLAB).mapColor(MapColor.TERRACOTTA_GRAY));

    // Black
    public static final Block BLACK_TERRACOTTA_BRICKS = registerBlock("black_terracotta_bricks",
            Block::new, AbstractBlock.Settings.copy(Blocks.BLACK_TERRACOTTA));
    public static final Block CHISELED_BLACK_TERRACOTTA_BRICKS = registerBlock("chiseled_black_terracotta_bricks",
            Block::new, AbstractBlock.Settings.copy(Blocks.BLACK_TERRACOTTA));
    public static final Block BLACK_TERRACOTTA_BRICK_STAIR = registerBlock("black_terracotta_brick_stair",
            p -> new StairsBlock(BLACK_TERRACOTTA_BRICKS.getDefaultState(), p),
            AbstractBlock.Settings.copy(TERRACOTTA_BRICK_STAIR).mapColor(MapColor.TERRACOTTA_BLACK));
    public static final Block BLACK_TERRACOTTA_BRICK_SLAB = registerBlock("black_terracotta_brick_slab",
            SlabBlock::new, AbstractBlock.Settings.copy(TERRACOTTA_BRICK_SLAB).mapColor(MapColor.TERRACOTTA_BLACK));

    // Brown
    public static final Block BROWN_TERRACOTTA_BRICKS = registerBlock("brown_terracotta_bricks",
            Block::new, AbstractBlock.Settings.copy(Blocks.BROWN_TERRACOTTA));
    public static final Block CHISELED_BROWN_TERRACOTTA_BRICKS = registerBlock("chiseled_brown_terracotta_bricks",
            Block::new, AbstractBlock.Settings.copy(Blocks.BROWN_TERRACOTTA));
    public static final Block BROWN_TERRACOTTA_BRICK_STAIR = registerBlock("brown_terracotta_brick_stair",
            p -> new StairsBlock(BROWN_TERRACOTTA_BRICKS.getDefaultState(), p),
            AbstractBlock.Settings.copy(TERRACOTTA_BRICK_STAIR).mapColor(MapColor.TERRACOTTA_BROWN));
    public static final Block BROWN_TERRACOTTA_BRICK_SLAB = registerBlock("brown_terracotta_brick_slab",
            SlabBlock::new, AbstractBlock.Settings.copy(TERRACOTTA_BRICK_SLAB).mapColor(MapColor.TERRACOTTA_BROWN));

    // Orange
    public static final Block ORANGE_TERRACOTTA_BRICKS = registerBlock("orange_terracotta_bricks",
            Block::new, AbstractBlock.Settings.copy(Blocks.ORANGE_TERRACOTTA));
    public static final Block CHISELED_ORANGE_TERRACOTTA_BRICKS = registerBlock("chiseled_orange_terracotta_bricks",
            Block::new, AbstractBlock.Settings.copy(Blocks.ORANGE_TERRACOTTA));
    public static final Block ORANGE_TERRACOTTA_BRICK_STAIR = registerBlock("orange_terracotta_brick_stair",
            p -> new StairsBlock(ORANGE_TERRACOTTA_BRICKS.getDefaultState(), p),
            AbstractBlock.Settings.copy(TERRACOTTA_BRICK_STAIR).mapColor(MapColor.TERRACOTTA_ORANGE));
    public static final Block ORANGE_TERRACOTTA_BRICK_SLAB = registerBlock("orange_terracotta_brick_slab",
            SlabBlock::new, AbstractBlock.Settings.copy(TERRACOTTA_BRICK_SLAB).mapColor(MapColor.TERRACOTTA_ORANGE));

    // Yellow
    public static final Block YELLOW_TERRACOTTA_BRICKS = registerBlock("yellow_terracotta_bricks",
            Block::new, AbstractBlock.Settings.copy(Blocks.YELLOW_TERRACOTTA));
    public static final Block CHISELED_YELLOW_TERRACOTTA_BRICKS = registerBlock("chiseled_yellow_terracotta_bricks",
            Block::new, AbstractBlock.Settings.copy(Blocks.YELLOW_TERRACOTTA));
    public static final Block YELLOW_TERRACOTTA_BRICK_STAIR = registerBlock("yellow_terracotta_brick_stair",
            p -> new StairsBlock(YELLOW_TERRACOTTA_BRICKS.getDefaultState(), p),
            AbstractBlock.Settings.copy(TERRACOTTA_BRICK_STAIR).mapColor(MapColor.TERRACOTTA_YELLOW));
    public static final Block YELLOW_TERRACOTTA_BRICK_SLAB = registerBlock("yellow_terracotta_brick_slab",
            SlabBlock::new, AbstractBlock.Settings.copy(TERRACOTTA_BRICK_SLAB).mapColor(MapColor.TERRACOTTA_YELLOW));

    // Lime
    public static final Block LIME_TERRACOTTA_BRICKS = registerBlock("lime_terracotta_bricks",
            Block::new, AbstractBlock.Settings.copy(Blocks.LIME_TERRACOTTA));
    public static final Block CHISELED_LIME_TERRACOTTA_BRICKS = registerBlock("chiseled_lime_terracotta_bricks",
            Block::new, AbstractBlock.Settings.copy(Blocks.LIME_TERRACOTTA));
    public static final Block LIME_TERRACOTTA_BRICK_STAIR = registerBlock("lime_terracotta_brick_stair",
            p -> new StairsBlock(LIME_TERRACOTTA_BRICKS.getDefaultState(), p),
            AbstractBlock.Settings.copy(TERRACOTTA_BRICK_STAIR).mapColor(MapColor.TERRACOTTA_LIME));
    public static final Block LIME_TERRACOTTA_BRICK_SLAB = registerBlock("lime_terracotta_brick_slab",
            SlabBlock::new, AbstractBlock.Settings.copy(TERRACOTTA_BRICK_SLAB).mapColor(MapColor.TERRACOTTA_LIME));

    // Green
    public static final Block GREEN_TERRACOTTA_BRICKS = registerBlock("green_terracotta_bricks",
            Block::new, AbstractBlock.Settings.copy(Blocks.GREEN_TERRACOTTA));
    public static final Block CHISELED_GREEN_TERRACOTTA_BRICKS = registerBlock("chiseled_green_terracotta_bricks",
            Block::new, AbstractBlock.Settings.copy(Blocks.GREEN_TERRACOTTA));
    public static final Block GREEN_TERRACOTTA_BRICK_STAIR = registerBlock("green_terracotta_brick_stair",
            p -> new StairsBlock(GREEN_TERRACOTTA_BRICKS.getDefaultState(), p),
            AbstractBlock.Settings.copy(TERRACOTTA_BRICK_STAIR).mapColor(MapColor.TERRACOTTA_GREEN));
    public static final Block GREEN_TERRACOTTA_BRICK_SLAB = registerBlock("green_terracotta_brick_slab",
            SlabBlock::new, AbstractBlock.Settings.copy(TERRACOTTA_BRICK_SLAB).mapColor(MapColor.TERRACOTTA_GREEN));

    // Cyan
    public static final Block CYAN_TERRACOTTA_BRICKS = registerBlock("cyan_terracotta_bricks",
            Block::new, AbstractBlock.Settings.copy(Blocks.CYAN_TERRACOTTA));
    public static final Block CHISELED_CYAN_TERRACOTTA_BRICKS = registerBlock("chiseled_cyan_terracotta_bricks",
            Block::new, AbstractBlock.Settings.copy(Blocks.CYAN_TERRACOTTA));
    public static final Block CYAN_TERRACOTTA_BRICK_STAIR = registerBlock("cyan_terracotta_brick_stair",
            p -> new StairsBlock(CYAN_TERRACOTTA_BRICKS.getDefaultState(), p),
            AbstractBlock.Settings.copy(TERRACOTTA_BRICK_STAIR).mapColor(MapColor.TERRACOTTA_CYAN));
    public static final Block CYAN_TERRACOTTA_BRICK_SLAB = registerBlock("cyan_terracotta_brick_slab",
            SlabBlock::new, AbstractBlock.Settings.copy(TERRACOTTA_BRICK_SLAB).mapColor(MapColor.TERRACOTTA_CYAN));

    // Light Blue
    public static final Block LIGHT_BLUE_TERRACOTTA_BRICKS = registerBlock("light_blue_terracotta_bricks",
            Block::new, AbstractBlock.Settings.copy(Blocks.LIGHT_BLUE_TERRACOTTA));
    public static final Block CHISELED_LIGHT_BLUE_TERRACOTTA_BRICKS = registerBlock("chiseled_light_blue_terracotta_bricks",
            Block::new, AbstractBlock.Settings.copy(Blocks.LIGHT_BLUE_TERRACOTTA));
    public static final Block LIGHT_BLUE_TERRACOTTA_BRICK_STAIR = registerBlock("light_blue_terracotta_brick_stair",
            p -> new StairsBlock(LIGHT_BLUE_TERRACOTTA_BRICKS.getDefaultState(), p),
            AbstractBlock.Settings.copy(TERRACOTTA_BRICK_STAIR).mapColor(MapColor.TERRACOTTA_LIGHT_BLUE));
    public static final Block LIGHT_BLUE_TERRACOTTA_BRICK_SLAB = registerBlock("light_blue_terracotta_brick_slab",
            SlabBlock::new, AbstractBlock.Settings.copy(TERRACOTTA_BRICK_SLAB).mapColor(MapColor.TERRACOTTA_LIGHT_BLUE));

    // Blue
    public static final Block BLUE_TERRACOTTA_BRICKS = registerBlock("blue_terracotta_bricks",
            Block::new, AbstractBlock.Settings.copy(Blocks.BLUE_TERRACOTTA));
    public static final Block CHISELED_BLUE_TERRACOTTA_BRICKS = registerBlock("chiseled_blue_terracotta_bricks",
            Block::new, AbstractBlock.Settings.copy(Blocks.BLUE_TERRACOTTA));
    public static final Block BLUE_TERRACOTTA_BRICK_STAIR = registerBlock("blue_terracotta_brick_stair",
            p -> new StairsBlock(BLUE_TERRACOTTA_BRICKS.getDefaultState(), p),
            AbstractBlock.Settings.copy(TERRACOTTA_BRICK_STAIR).mapColor(MapColor.TERRACOTTA_BLUE));
    public static final Block BLUE_TERRACOTTA_BRICK_SLAB = registerBlock("blue_terracotta_brick_slab",
            SlabBlock::new, AbstractBlock.Settings.copy(TERRACOTTA_BRICK_SLAB).mapColor(MapColor.TERRACOTTA_BLUE));

    // Purple
    public static final Block PURPLE_TERRACOTTA_BRICKS = registerBlock("purple_terracotta_bricks",
            Block::new, AbstractBlock.Settings.copy(Blocks.PURPLE_TERRACOTTA));
    public static final Block CHISELED_PURPLE_TERRACOTTA_BRICKS = registerBlock("chiseled_purple_terracotta_bricks",
            Block::new, AbstractBlock.Settings.copy(Blocks.PURPLE_TERRACOTTA));
    public static final Block PURPLE_TERRACOTTA_BRICK_STAIR = registerBlock("purple_terracotta_brick_stair",
            p -> new StairsBlock(PURPLE_TERRACOTTA_BRICKS.getDefaultState(), p),
            AbstractBlock.Settings.copy(TERRACOTTA_BRICK_STAIR).mapColor(MapColor.TERRACOTTA_PURPLE));
    public static final Block PURPLE_TERRACOTTA_BRICK_SLAB = registerBlock("purple_terracotta_brick_slab",
            SlabBlock::new, AbstractBlock.Settings.copy(TERRACOTTA_BRICK_SLAB).mapColor(MapColor.TERRACOTTA_PURPLE));

    // Pink
    public static final Block PINK_TERRACOTTA_BRICKS = registerBlock("pink_terracotta_bricks",
            Block::new, AbstractBlock.Settings.copy(Blocks.PINK_TERRACOTTA));
    public static final Block CHISELED_PINK_TERRACOTTA_BRICKS = registerBlock("chiseled_pink_terracotta_bricks",
            Block::new, AbstractBlock.Settings.copy(Blocks.PINK_TERRACOTTA));
    public static final Block PINK_TERRACOTTA_BRICK_STAIR = registerBlock("pink_terracotta_brick_stair",
            p -> new StairsBlock(PINK_TERRACOTTA_BRICKS.getDefaultState(), p),
            AbstractBlock.Settings.copy(TERRACOTTA_BRICK_STAIR).mapColor(MapColor.TERRACOTTA_PINK));
    public static final Block PINK_TERRACOTTA_BRICK_SLAB = registerBlock("pink_terracotta_brick_slab",
            SlabBlock::new, AbstractBlock.Settings.copy(TERRACOTTA_BRICK_SLAB).mapColor(MapColor.TERRACOTTA_PINK));

    // Magenta
    public static final Block MAGENTA_TERRACOTTA_BRICKS = registerBlock("magenta_terracotta_bricks",
            Block::new, AbstractBlock.Settings.copy(Blocks.MAGENTA_TERRACOTTA));
    public static final Block CHISELED_MAGENTA_TERRACOTTA_BRICKS = registerBlock("chiseled_magenta_terracotta_bricks",
            Block::new, AbstractBlock.Settings.copy(Blocks.MAGENTA_TERRACOTTA));
    public static final Block MAGENTA_TERRACOTTA_BRICK_STAIR = registerBlock("magenta_terracotta_brick_stair",
            p -> new StairsBlock(MAGENTA_TERRACOTTA_BRICKS.getDefaultState(), p),
            AbstractBlock.Settings.copy(TERRACOTTA_BRICK_STAIR).mapColor(MapColor.TERRACOTTA_MAGENTA));
    public static final Block MAGENTA_TERRACOTTA_BRICK_SLAB = registerBlock("magenta_terracotta_brick_slab",
            SlabBlock::new, AbstractBlock.Settings.copy(TERRACOTTA_BRICK_SLAB).mapColor(MapColor.TERRACOTTA_MAGENTA));


    public static final Block CAVE_ROOT = registerBlock(
            "cave_root",
            CaveRootBlock::new,
            AbstractBlock.Settings.create()
                    .mapColor(MapColor.OFF_WHITE)
                    .noCollision()
                    .ticksRandomly()
                    .strength(0.2F)
                    .sounds(BlockSoundGroup.VINE)
                    .burnable()
                    .pistonBehavior(PistonBehavior.DESTROY)
    );

    public static final Block FIRESHELF = registerBlock(
            "fireshelf",
            Block::new,
            AbstractBlock.Settings.create()
                    .mapColor(MapColor.DARK_RED)
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(2.0F, 6.0F)
                    .sounds(BlockSoundGroup.NETHER_BRICKS)
    );
    public static final Block INFUSED_FIRESHELF = registerEnchantedBlock(
            "infused_fireshelf",
            EnchantedBookshelfBlock::new,
            AbstractBlock.Settings.create()
                    .mapColor(MapColor.DARK_RED)
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(2.5F, 6.0F)
                    .sounds(BlockSoundGroup.NETHER_BRICKS)
    );
    public static final Block GLOWING_INFUSED_FIRESHELF = registerEnchantedBlock(
            "glowing_infused_fireshelf",
            EnchantedBookshelfBlock::new,
            AbstractBlock.Settings.create()
                    .mapColor(MapColor.DARK_RED)
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(2.3F, 6.0F)
                    .sounds(BlockSoundGroup.NETHER_BRICKS)
    );

    public static final Block MARINESHELF = registerBlock(
            "marineshelf",
            Block::new,
            AbstractBlock.Settings.create()
                    .mapColor(MapColor.DIAMOND_BLUE)
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(2.0F, 6.0F)
                    .sounds(BlockSoundGroup.STONE)
    );
    public static final Block INFUSED_MARINESHELF = registerEnchantedBlock(
            "infused_marineshelf",
            EnchantedBookshelfBlock::new,
            AbstractBlock.Settings.create()
                    .mapColor(MapColor.DIAMOND_BLUE)
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(2.5F, 6.0F)
                    .sounds(BlockSoundGroup.STONE)

    );
    public static final Block GLOWING_INFUSED_MARINESHELF = registerEnchantedBlock(
            "glowing_infused_marineshelf",
            EnchantedBookshelfBlock::new,
            AbstractBlock.Settings.create()
                    .mapColor(MapColor.DIAMOND_BLUE)
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(2.3F, 6.0F)
                    .sounds(BlockSoundGroup.STONE)
    );


   private static Block registerBlock(
            String name,
            Function<AbstractBlock.Settings, Block> factory,
            AbstractBlock.Settings settings
    ) {
        Identifier id = Identifier.of(Supplementaries.MOD_ID, name);

        settings = settings.registryKey(
                RegistryKey.of(RegistryKeys.BLOCK, id)
        );

        Block block = factory.apply(settings);
        registerBlockItem(name, block);

        return Registry.register(Registries.BLOCK, id, block);
    }

    private static Block registerEnchantedBlock(
            String name,
            Function<AbstractBlock.Settings, Block> factory,
            AbstractBlock.Settings settings
    ) {
        Identifier id = Identifier.of(Supplementaries.MOD_ID, name);

        settings = settings.registryKey(
                RegistryKey.of(RegistryKeys.BLOCK, id)
        );

        Block block = factory.apply(settings);
        registerEnchantedBlockItem(name, block);

        return Registry.register(Registries.BLOCK, id, block);
    }

    private static Block registerBlock(String name, Function<AbstractBlock.Settings, Block> function) {
        Block toRegister = function.apply(AbstractBlock.Settings.create().registryKey(RegistryKey.of(RegistryKeys.BLOCK, Identifier.of(Supplementaries.MOD_ID, name))));
        registerBlockItem(name, toRegister);
        return Registry.register(Registries.BLOCK, Identifier.of(Supplementaries.MOD_ID, name), toRegister);
    }

    private static Block registerBlockWithoutBlockItem(String name, Function<AbstractBlock.Settings, Block> function) {
        return Registry.register(Registries.BLOCK, Identifier.of(Supplementaries.MOD_ID, name),
                function.apply(AbstractBlock.Settings.create().registryKey(RegistryKey.of(RegistryKeys.BLOCK, Identifier.of(Supplementaries.MOD_ID, name)))));
    }

    private static void registerBlockItem(String name, Block block) {
        Registry.register(Registries.ITEM, Identifier.of(Supplementaries.MOD_ID, name),
                new BlockItem(block, new Item.Settings().useBlockPrefixedTranslationKey()
                        .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(Supplementaries.MOD_ID, name)))));
    }

    private static void registerEnchantedBlockItem(String name, Block block) {
        Registry.register(Registries.ITEM, Identifier.of(Supplementaries.MOD_ID, name),
                new BlockItem(block, new Item.Settings().component(DataComponentTypes.ENCHANTMENT_GLINT_OVERRIDE, true).useBlockPrefixedTranslationKey()
                        .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(Supplementaries.MOD_ID, name)))));
    }

    private static Block registerBlockWithoutBlockItem(String name, Block block) {
        return Registry.register(Registries.BLOCK, Identifier.of(Supplementaries.MOD_ID, name), block);
    }

    public static Block createFlowerPotBlock(Block flower) {
        return new FlowerPotBlock(flower, AbstractBlock.Settings.create().breakInstantly().nonOpaque().pistonBehavior(PistonBehavior.DESTROY));
    }

    public static void registerModBlocks() {
        Supplementaries.LOGGER.info("Registering Mod Blocks for " + Supplementaries.MOD_ID);
    }
}
