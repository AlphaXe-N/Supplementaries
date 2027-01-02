
package net.alphaxe.supplementaries.block.dragon;

import net.alphaxe.supplementaries.block.entity.ModBlockEntities;
import net.alphaxe.supplementaries.block.entity.custom.HatchableEggBlockEntity;
import net.alphaxe.supplementaries.entity.ModEntities;
import net.alphaxe.supplementaries.entity.dragon.DragonBreed;
import net.alphaxe.supplementaries.entity.dragon.TameableDragon;
import net.minecraft.block.Block;
import net.minecraft.block.BlockEntityProvider;
import net.minecraft.block.BlockState;
import net.minecraft.block.DragonEggBlock;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BlockEntityTicker;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.state.property.IntProperty;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;

public class HatchableEggBlock extends DragonEggBlock implements BlockEntityProvider {

    public static final IntProperty HATCH_STAGE =
            IntProperty.of("hatch_stage", 0, 3);

    public static final BooleanProperty HATCHING =
            BooleanProperty.of("hatching");

    public static final float DEFAULT_HATCH_CHANCE = 0.1F;

    public HatchableEggBlock(Settings settings) {
        super(settings);

        setDefaultState(getDefaultState()
                .with(HATCH_STAGE, 0)
                .with(HATCHING, false));
    }

    @Override
    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(HATCH_STAGE, HATCHING);
    }

    @Override
    public BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
        return new HatchableEggBlockEntity(pos, state);
    }

    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(
            World world,
            BlockState state,
            BlockEntityType<T> type
    ) {
        if (world.isClient()) {
            return null;
        }

        if (type != ModBlockEntities.HATCHABLE_EGG_BE) {
            return null;
        }

        return (tickWorld, pos, blockState, blockEntity) ->
                ((HatchableEggBlockEntity) blockEntity).tickTransition();
    }

    @Override
    protected ActionResult onUse(
            BlockState state,
            World world,
            BlockPos pos,
            PlayerEntity player,
            BlockHitResult hit
    ) {
        if (state.get(HATCHING)) {
            return ActionResult.PASS;
        }

        if (!world.isClient()) {
            world.setBlockState(
                    pos,
                    state.with(HATCHING, true),
                    Block.NOTIFY_ALL
            );
        }

        return ActionResult.SUCCESS;
    }

    /**
     * Dragon egg hatching progression.
     *
     * The egg advances through four stages. A successful
     * hatch chance at the final stage spawns the dragon.
     */
    @Override
    protected void randomTick(
            BlockState state,
            ServerWorld world,
            BlockPos pos,
            Random random
    ) {
        if (!state.get(HATCHING)) {
            return;
        }

        if (!(world.getBlockEntity(pos) instanceof HatchableEggBlockEntity egg)
                || !egg.hasBreed()) {
            return;
        }

        int stage = state.get(HATCH_STAGE);
        boolean finalStage = stage >= 3;

        if (random.nextFloat() < getHatchChance(egg)) {
            if (finalStage) {
                hatch(world, pos, egg, random);
            } else {
                crack(world, pos, random);

                world.setBlockState(
                        pos,
                        state.with(HATCH_STAGE, stage + 1),
                        Block.NOTIFY_ALL
                );
            }

            return;
        }

        if (finalStage) {
            crack(world, pos, random);
        } else if (!egg.getTransition().isRunning()) {
            egg.updateHabitat();
        }
    }

    private float getHatchChance(HatchableEggBlockEntity egg) {
        DragonBreed breed = DragonBreed.registry(
                egg.getWorld().getRegistryManager()
        ).get(egg.getBreedId());

        return breed == null
                ? DEFAULT_HATCH_CHANCE
                : breed.hatchChance();
    }

    private void crack(ServerWorld world, BlockPos pos, Random random) {
        world.playSound(
                null,
                pos,
                SoundEvents.ENTITY_TURTLE_EGG_CRACK,
                SoundCategory.BLOCKS,
                0.85F,
                0.95F + random.nextFloat() * 0.2F
        );
    }

    private void hatch(
            ServerWorld world,
            BlockPos pos,
            HatchableEggBlockEntity egg,
            Random random
    ) {
        RegistryEntry<DragonBreed> breed = DragonBreed.parse(
                egg.getBreedId().toString(),
                world.getRegistryManager()
        );

        if (breed == null) {
            breed = DragonBreed.getRandom(
                    world.getRegistryManager(),
                    random
            );
        }

        TameableDragon dragon = new TameableDragon(
                ModEntities.TAMEABLE_DRAGON,
                world
        );

        if (dragon == null) {
            return;
        }

        dragon.setBreed(breed);
        dragon.setBaby(true);

        String customName = egg.getCustomName();

        if (customName != null && !customName.isEmpty()) {
            dragon.setCustomName(Text.literal(customName));
        }

        dragon.refreshPositionAndAngles(
                pos.getX() + 0.5,
                pos.getY(),
                pos.getZ() + 0.5,
                random.nextFloat() * 360.0F,
                0.0F
        );

        world.playSound(
                null,
                pos,
                SoundEvents.ENTITY_TURTLE_EGG_HATCH,
                SoundCategory.BLOCKS,
                1.2F,
                0.95F + random.nextFloat() * 0.2F
        );

        world.removeBlock(pos, false);
        world.spawnEntity(dragon);
    }

    public static boolean isHatching(BlockState state) {
        return state.contains(HATCHING) && state.get(HATCHING);
    }
}
