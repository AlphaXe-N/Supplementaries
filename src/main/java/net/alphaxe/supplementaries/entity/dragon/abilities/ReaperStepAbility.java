
package net.alphaxe.supplementaries.entity.dragon.abilities;

import com.mojang.serialization.MapCodec;
import net.alphaxe.supplementaries.Supplementaries;
import net.alphaxe.supplementaries.entity.dragon.TameableDragon;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.entity.ItemEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class ReaperStepAbility extends FootprintAbility
        implements Ability.Factory<ReaperStepAbility> {

    public static final ReaperStepAbility INSTANCE = new ReaperStepAbility();
    public static final MapCodec<ReaperStepAbility> CODEC = MapCodec.unit(INSTANCE);

    public static final TagKey<Block> PLANT_DEATH_TAG =
            createTag("reaper_plant_death");

    public static final TagKey<Block> PLANT_DESTRUCTION_TAG =
            createTag("reaper_plant_destruction");

    public static final TagKey<Block> REAPER_TRANSFORM =
            createTag("reaper_transform");

    private static TagKey<Block> createTag(String name) {
        return TagKey.of(
                RegistryKeys.BLOCK,
                Identifier.of(Supplementaries.MOD_ID, name)
        );
    }

    protected ReaperStepAbility() {}

    @Override
    protected void placeFootprint(TameableDragon dragon, BlockPos pos) {
        World world = dragon.getEntityWorld();

        if (world.isClient()) {
            return;
        }

        var steppingOn = world.getBlockState(pos);

        if (steppingOn.isIn(PLANT_DEATH_TAG)) {
            world.removeBlock(pos, false);

            playEffect(dragon, pos);

            var replacement = (
                    dragon.getRandom().nextDouble() < 0.05
                            ? Blocks.WITHER_ROSE
                            : Blocks.DEAD_BUSH
            ).getDefaultState();

            world.setBlockState(pos, replacement, Block.NOTIFY_ALL);
        }

        else if (steppingOn.isIn(PLANT_DESTRUCTION_TAG)) {
            world.breakBlock(pos, false);

            playEffect(dragon, pos);

            ItemEntity sticks = new ItemEntity(
                    world,
                    pos.getX(),
                    pos.getY(),
                    pos.getZ(),
                    new ItemStack(Items.STICK)
            );

            sticks.setPickupDelay(40);
            world.spawnEntity(sticks);
        }

        else {
            BlockPos groundPos = pos.down();
            steppingOn = world.getBlockState(groundPos);

            if (!steppingOn.isIn(REAPER_TRANSFORM)) {
                return;
            }

            if (steppingOn.isOf(Blocks.GRASS_BLOCK)) {
                destroyAndReplace(world, Blocks.DIRT.getDefaultState(), groundPos);
            }

            else if (steppingOn.isIn(BlockTags.SAND)) {
                destroyAndReplace(world, Blocks.SOUL_SAND.getDefaultState(), groundPos);
            }

            else if (steppingOn.isIn(BlockTags.DIRT)) {
                destroyAndReplace(world, Blocks.SOUL_SOIL.getDefaultState(), groundPos);
            }
        }
    }

    private static void playEffect(TameableDragon dragon, BlockPos pos) {
        World world = dragon.getEntityWorld();

        world.playSound(
                null,
                pos,
                SoundEvents.BLOCK_FIRE_EXTINGUISH,
                SoundCategory.NEUTRAL,
                0.1F,
                2.0F
        );

        if (world instanceof net.minecraft.server.world.ServerWorld serverWorld) {
            serverWorld.spawnParticles(
                    ParticleTypes.SOUL,
                    pos.getX(),
                    pos.getY(),
                    pos.getZ(),
                    0,
                    0,
                    1,
                    0,
                    0.05
            );
        }
    }

    private static void destroyAndReplace(
            World world,
            net.minecraft.block.BlockState replacement,
            BlockPos pos
    ) {
        world.breakBlock(pos, false);
        world.setBlockState(pos, replacement, Block.NOTIFY_ALL);
    }

    @Override
    protected float getFootprintChance(TameableDragon dragon) {
        return 0.025F;
    }

    @Override
    public ReaperStepAbility create() {
        return this;
    }

    @Override
    public MapCodec<? extends Factory<? extends Ability>> codec() {
        return CODEC;
    }
}
