
package net.alphaxe.supplementaries.world.feature;

import com.mojang.serialization.Codec;
import net.alphaxe.supplementaries.block.ModBlocks;
import net.alphaxe.supplementaries.util.ModTags;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.VineBlock;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.StructureWorldAccess;
import net.minecraft.world.gen.feature.DefaultFeatureConfig;
import net.minecraft.world.gen.feature.Feature;
import net.minecraft.world.gen.feature.util.FeatureContext;

public class CaveRootFeature extends Feature<DefaultFeatureConfig> {

    private static final int ATTEMPTS = 64;
    private static final int HORIZONTAL_RADIUS = 4;
    private static final int VERTICAL_RADIUS = 2;

    public CaveRootFeature(Codec<DefaultFeatureConfig> codec) {
        super(codec);
    }

    @Override
    public boolean generate(FeatureContext<DefaultFeatureConfig> context) {
        StructureWorldAccess world = context.getWorld();
        BlockPos origin = context.getOrigin();
        Random random = context.getRandom();

        boolean placedAny = false;

        for (int i = 0; i < ATTEMPTS; i++) {
            BlockPos targetPos = origin.add(
                    random.nextInt(HORIZONTAL_RADIUS * 2 + 1) - HORIZONTAL_RADIUS,
                    random.nextInt(VERTICAL_RADIUS * 2 + 1) - VERTICAL_RADIUS,
                    random.nextInt(HORIZONTAL_RADIUS * 2 + 1) - HORIZONTAL_RADIUS
            );

            if (tryPlaceCaveRoot(world, targetPos, random)) {
                placedAny = true;

                // 30% chance to place another Cave Root directly below
                if (random.nextFloat() < 0.6F) {
                    tryPlaceCaveRoot(world, targetPos.down(), random);
                }
            }
        }

        return placedAny;
    }

    private boolean tryPlaceCaveRoot(
            StructureWorldAccess world,
            BlockPos pos,
            Random random
    ) {
        if (!world.getBlockState(pos).isAir()) {
            return false;
        }

        Direction[] directions = {
                Direction.NORTH,
                Direction.SOUTH,
                Direction.EAST,
                Direction.WEST,
                Direction.UP
        };

        // Shuffle directions to avoid directional placement bias
        for (int i = directions.length - 1; i > 0; i--) {
            int j = random.nextInt(i + 1);

            Direction temp = directions[i];
            directions[i] = directions[j];
            directions[j] = temp;
        }

        for (Direction direction : directions) {
            BlockPos supportPos = pos.offset(direction);
            BlockState supportState = world.getBlockState(supportPos);

            if (!supportState.isIn(ModTags.Blocks.CAVE_ROOT_GROWABLE)) {
                continue;
            }

            // Reduce ceiling attachment generation by 80%
            if (direction == Direction.UP && random.nextFloat() >= 0.2F) {
                continue;
            }

            BlockState caveRootState = ModBlocks.CAVE_ROOT
                    .getDefaultState()
                    .with(VineBlock.getFacingProperty(direction), true);

            return world.setBlockState(
                    pos,
                    caveRootState,
                    Block.NOTIFY_LISTENERS
            );
        }

        return false;
    }
}
