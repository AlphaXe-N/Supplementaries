
package net.alphaxe.supplementaries.entity.dragon.abilities;

import com.mojang.serialization.MapCodec;
import net.alphaxe.supplementaries.entity.dragon.TameableDragon;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.Fertilizable;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.WorldEvents;

import java.util.List;

public class GreenToesAbility extends FootprintAbility
        implements Ability.Factory<GreenToesAbility> {

    public static final GreenToesAbility INSTANCE = new GreenToesAbility();
    public static final MapCodec<GreenToesAbility> CODEC = MapCodec.unit(INSTANCE);

    protected GreenToesAbility() {}

    @Override
    protected void placeFootprint(TameableDragon dragon, BlockPos pos) {
        World world = dragon.getEntityWorld();

        BlockPos groundPos = pos.down();
        BlockState steppingOn = world.getBlockState(groundPos);
        BlockState steppingOver = world.getBlockState(pos);

        // Regrow grass on dirt.
        if (steppingOn.isOf(Blocks.DIRT)) {
            world.setBlockState(groundPos, Blocks.GRASS_BLOCK.getDefaultState());
            world.syncWorldEvent(WorldEvents.BONE_MEAL_USED, groundPos, 2);
            return;
        }

        // Place flowers and mushrooms.
        if (steppingOver.isAir()) {
            BlockState placing = null;

            if (steppingOn.isIn(BlockTags.MUSHROOM_GROW_BLOCK)) {
                placing = (dragon.getRandom().nextBoolean()
                        ? Blocks.RED_MUSHROOM
                        : Blocks.BROWN_MUSHROOM).getDefaultState();

            } else if (steppingOn.isIn(BlockTags.DIRT)
                    && !steppingOn.isOf(Blocks.MOSS_BLOCK)) {

                Registry<Block> blockRegistry =
                        world.getRegistryManager().getOrThrow(RegistryKeys.BLOCK);

                var smallFlowers = blockRegistry.getOptional(BlockTags.SMALL_FLOWERS);

                List<RegistryEntry<Block>> flowers = smallFlowers
                        .map(entries -> entries.stream()
                                .filter(entry -> entry.value() != Blocks.WITHER_ROSE)
                                .toList())
                        .orElse(List.of());

                Block flower = flowers.isEmpty()
                        ? Blocks.DANDELION
                        : flowers.get(dragon.getRandom().nextInt(flowers.size())).value();

                placing = flower.getDefaultState();
            }

            if (placing != null && placing.canPlaceAt(world, pos)) {
                world.setBlockState(pos, placing);
                world.syncWorldEvent(WorldEvents.BONE_MEAL_USED, pos, 0);
                return;
            }
        }

        // Avoid growing dangerous structures onto the dragon.
        if (steppingOn.isIn(BlockTags.SAPLINGS)
                || steppingOver.isIn(BlockTags.SAPLINGS)
                || steppingOver.isOf(Blocks.BROWN_MUSHROOM)
                || steppingOver.isOf(Blocks.RED_MUSHROOM)
                || steppingOver.isOf(Blocks.WARPED_FUNGUS)
                || steppingOver.isOf(Blocks.CRIMSON_FUNGUS)) {
            return;
        }

        // Perform standard fertilization on the block above or below.
        BlockPos caret = pos;

        for (int i = 0; i < 2; i++) {
            BlockState state = world.getBlockState(caret);

            if (state.getBlock() instanceof Fertilizable fertilizable
                    && fertilizable.isFertilizable(world, caret, state)
                    && fertilizable.canGrow(world, dragon.getRandom(), caret, state)) {

                fertilizable.grow(
                        (ServerWorld) world,
                        dragon.getRandom(),
                        caret,
                        state
                );

                world.syncWorldEvent(WorldEvents.BONE_MEAL_USED, caret, 0);
                return;
            }

            caret = groundPos;
        }
    }

    @Override
    public GreenToesAbility create() {
        return this;
    }

    @Override
    public MapCodec<? extends Factory<? extends Ability>> codec() {
        return CODEC;
    }
}
