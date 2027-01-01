package net.alphaxe.supplementaries.block.dragon;

import net.alphaxe.supplementaries.block.entity.ModBlockEntities;
import net.alphaxe.supplementaries.block.entity.custom.HatchableEggBlockEntity;
import net.minecraft.block.BlockState;
import net.minecraft.block.BlockWithEntity;
import net.minecraft.block.DragonEggBlock;
import net.minecraft.block.BlockEntityProvider;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BlockEntityTicker;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.state.property.IntProperty;
import net.minecraft.util.ActionResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.hit.BlockHitResult;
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
    protected void appendProperties(StateManager.Builder<net.minecraft.block.Block, BlockState> builder) {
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
        if (type != ModBlockEntities.HATCHABLE_EGG_BE) {
            return null;
        }

        return BlockWithEntity.validateTicker(
                type,
                ModBlockEntities.HATCHABLE_EGG_BE,
                (tickWorld, pos, blockState, blockEntity) ->
                        blockEntity.tickTransition()
        );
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
                    net.minecraft.block.Block.NOTIFY_ALL
            );
        }

        return ActionResult.SUCCESS;
    }

    public static boolean isHatching(BlockState state) {
        return state.contains(HATCHING) && state.get(HATCHING);
    }
}