
package net.alphaxe.supplementaries.block.custom;

import net.alphaxe.supplementaries.util.ModTags;
import net.minecraft.block.*;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import net.minecraft.world.WorldView;
import net.minecraft.world.rule.GameRules;
import net.minecraft.world.tick.ScheduledTickView;

public class CaveRootBlock extends VineBlock implements Fertilizable {

    public CaveRootBlock(AbstractBlock.Settings settings) {
        super(settings);
    }

    // Placement and survival

    @Override
    protected boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) {
        return true;
    }

    @Override
    public BlockState getPlacementState(ItemPlacementContext ctx) {
        BlockState existing = ctx.getWorld().getBlockState(ctx.getBlockPos());
        boolean alreadyCaveRoot = existing.isOf(this);

        BlockState state = alreadyCaveRoot ? existing : getDefaultState();

        for (Direction direction : ctx.getPlacementDirections()) {
            if (direction == Direction.DOWN) {
                continue;
            }

            BooleanProperty property = getFacingProperty(direction);

            if (!state.get(property)) {
                return state.with(property, true);
            }
        }

        return alreadyCaveRoot ? state : null;
    }

    @Override
    protected BlockState getStateForNeighborUpdate(
            BlockState state,
            WorldView world,
            ScheduledTickView tickView,
            BlockPos pos,
            Direction direction,
            BlockPos neighborPos,
            BlockState neighborState,
            Random random
    ) {
        return state;
    }

    // Natural growth

    private boolean canGrowOn(BlockView world, BlockPos supportPos) {
        return (world.getBlockState(supportPos).isIn(ModTags.Blocks.CAVE_ROOT_GROWABLE));
    }


    @Override
    protected void randomTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
        // Light restriction
        if (world.getLightLevel(pos) >= 7) {
            return;
        }

        // Additional 1-in-3 throttle (kept as requested)
        if (random.nextInt(3) != 0) {
            return;
        }

        // Prevent growth when the block above shares a facing direction
        BlockState aboveState = world.getBlockState(pos.up());

        if (aboveState.isOf(this) && isFacingSameDirections(state, aboveState)) {
            return;
        }

        // Vanilla gamerule and growth chance
        if (!world.getGameRules().getValue(GameRules.SPREAD_VINES)) {
            return;
        }

        if (random.nextInt(4) != 0) {
            return;
        }

        // Preserve the relative vanilla direction probabilities,
        // excluding upward growth: 4/5 horizontal, 1/5 downward.
        Direction direction = random.nextInt(5) == 0
                ? Direction.DOWN
                : Direction.Type.HORIZONTAL.random(random);

        // --------------------
        // Sideways growth
        // --------------------
        if (direction.getAxis().isHorizontal()) {

            // Already has this facing
            if (state.get(getFacingProperty(direction))) {
                return;
            }

            // Prevent excessive sideways spreading near matching Cave Roots
            if (hasNearbyMatchingCaveRoot(world, pos, state)) {
                return;
            }

            // Only 10% chance for sideways growth
            if (random.nextFloat() >= 0.1F) {
                return;
            }

            if (!canGrowAt(world, pos)) {
                return;
            }

            BlockPos targetPos = pos.offset(direction);
            BlockState targetState = world.getBlockState(targetPos);

            if (targetState.isAir()) {
                Direction clockwise = direction.rotateYClockwise();
                Direction counterClockwise = direction.rotateYCounterclockwise();

                boolean hasClockwise = state.get(getFacingProperty(clockwise));
                boolean hasCounterClockwise = state.get(getFacingProperty(counterClockwise));

                BlockPos clockwiseSupport = targetPos.offset(clockwise);
                BlockPos counterClockwiseSupport = targetPos.offset(counterClockwise);

                if (hasClockwise && canGrowOn(world, clockwiseSupport)) {
                    world.setBlockState(
                            targetPos,
                            getDefaultState().with(getFacingProperty(clockwise), true),
                            Block.NOTIFY_LISTENERS
                    );

                } else if (hasCounterClockwise && canGrowOn(world, counterClockwiseSupport)) {
                    world.setBlockState(
                            targetPos,
                            getDefaultState().with(getFacingProperty(counterClockwise), true),
                            Block.NOTIFY_LISTENERS
                    );

                } else {
                    Direction opposite = direction.getOpposite();

                    if (hasClockwise
                            && world.isAir(clockwiseSupport)
                            && canGrowOn(world, pos.offset(clockwise))) {

                        world.setBlockState(
                                clockwiseSupport,
                                getDefaultState().with(getFacingProperty(opposite), true),
                                Block.NOTIFY_LISTENERS
                        );

                    } else if (hasCounterClockwise
                            && world.isAir(counterClockwiseSupport)
                            && canGrowOn(world, pos.offset(counterClockwise))) {

                        world.setBlockState(
                                counterClockwiseSupport,
                                getDefaultState().with(getFacingProperty(opposite), true),
                                Block.NOTIFY_LISTENERS
                        );
                    }
                }

            } else if (canGrowOn(world, targetPos)) {
                world.setBlockState(
                        pos,
                        state.with(getFacingProperty(direction), true),
                        Block.NOTIFY_LISTENERS
                );
            }

            // --------------------
            // Downward growth
            // --------------------
            // --------------------
// Downward growth
// --------------------
            // --------------------
// Downward growth
// --------------------
        } else if (direction == Direction.DOWN) {

            if (pos.getY() <= world.getBottomY()) {
                return;
            }

            BlockPos belowPos = pos.down();
            BlockState belowState = world.getBlockState(belowPos);

            if (belowState.isAir() || belowState.isOf(this)) {

                BlockState baseState = belowState.isOf(this)
                        ? belowState
                        : getDefaultState();

                BlockState grownState = getGrownState(state, baseState, random);

                for (Direction horizontal : Direction.Type.HORIZONTAL) {
                    BlockPos supportPos = belowPos.offset(horizontal);
                    BlockState supportState = world.getBlockState(supportPos);

                    // Keep the face if it has tagged support,
                    // or if the support position is air.
                    if (!supportState.isIn(ModTags.Blocks.CAVE_ROOT_GROWABLE)
                            && !supportState.isAir()) {

                        grownState = grownState.with(
                                getFacingProperty(horizontal),
                                false
                        );
                    }
                }

                if (grownState != baseState && hasHorizontalSide(grownState)) {
                    world.setBlockState(
                            belowPos,
                            grownState,
                            Block.NOTIFY_LISTENERS
                    );
                }
            }
        }
    }


    private boolean isValidGrowthSpace(BlockView world, BlockPos pos) {
        BlockState state = world.getBlockState(pos);
        return state.isAir() || state.isOf(Blocks.CAVE_AIR);
    }

    private boolean hasNearbyMatchingCaveRoot(BlockView world, BlockPos pos, BlockState state) {
        for (Direction direction : Direction.Type.HORIZONTAL) {
            BlockState neighborState = world.getBlockState(pos.offset(direction));

            if (neighborState.isOf(this)
                    && isFacingSameDirections(state, neighborState)) {
                return true;
            }
        }

        return false;
    }


    private boolean isFacingSameDirections(BlockState current, BlockState above) {
        for (Direction direction : Direction.values()) {
            if (direction == Direction.DOWN) continue;

            BooleanProperty property = getFacingProperty(direction);

            if (property != null
                    && current.get(property)
                    && above.get(property)) {
                return true;
            }
        }

        return false;
    }

    private boolean canGrowAt(BlockView world, BlockPos pos) {
        Iterable<BlockPos> positions = BlockPos.iterate(
                pos.getX() - 4,
                pos.getY() - 1,
                pos.getZ() - 4,
                pos.getX() + 4,
                pos.getY() + 1,
                pos.getZ() + 4
        );

        int remaining = 5;

        for (BlockPos blockPos : positions) {
            if (world.getBlockState(blockPos).isOf(this)) {
                if (--remaining <= 0) {
                    return false;
                }
            }
        }

        return true;
    }

    private BlockState getGrownState(BlockState above, BlockState state, Random random) {
        for (Direction direction : Direction.Type.HORIZONTAL) {
            if (random.nextBoolean()) {
                BooleanProperty property = getFacingProperty(direction);

                if (above.get(property)) {
                    state = state.with(property, true);
                }
            }
        }

        return state;
    }

    private boolean hasHorizontalSide(BlockState state) {
        return state.get(NORTH)
                || state.get(EAST)
                || state.get(SOUTH)
                || state.get(WEST);
    }

    // Bonemeal

    @Override
    public boolean isFertilizable(WorldView world, BlockPos pos, BlockState state) {
        return true;
    }

    @Override
    public boolean canGrow(World world, Random random, BlockPos pos, BlockState state) {
        return random.nextFloat() < 0.4F;
    }

    @Override
    public void grow(ServerWorld world, Random random, BlockPos pos, BlockState state) {
        super.randomTick(state, world, pos, random);
    }
}
