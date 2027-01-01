
package net.alphaxe.supplementaries.entity.dragon.abilities;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import net.alphaxe.supplementaries.entity.dragon.TameableDragon;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.entity.ai.pathing.PathNodeType;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.World;

public class FrostWalkerAbility implements Ability, Ability.Factory<FrostWalkerAbility> {

    public static final MapCodec<FrostWalkerAbility> CODEC = Codec.FLOAT
            .xmap(FrostWalkerAbility::new, ability -> ability.radiusMultiplier)
            .fieldOf("radius_multiplier");

    private final float radiusMultiplier;

    protected FrostWalkerAbility(float radiusMultiplier) {
        this.radiusMultiplier = radiusMultiplier;
    }

    public static FrostWalkerAbility create(float radiusMultiplier) {
        return new FrostWalkerAbility(radiusMultiplier);
    }

    @Override
    public void initialize(TameableDragon dragon) {
        dragon.setPathfindingPenalty(PathNodeType.WATER, 0.0F);
    }

    @Override
    public void tick(TameableDragon dragon) {

        World world = dragon.getEntityWorld();

        if (dragon.age % 3 != 0) {
            return;
        }

        if (world.isClient() || dragon.getAgeProgress() < 0.5) {
            return;
        }

        int radius = (int) (
                Math.max(radiusMultiplier * dragon.getAgeScale(), 1) + 3
        );

        BlockPos center = dragon.getBlockPos();

        BlockPos min = center.add(-radius, -2, -radius);
        BlockPos max = center.add(radius, -1, radius);

        for (BlockPos pos : BlockPos.iterate(min, max)) {

            if (!pos.isWithinDistance(dragon.getEntityPos(), radius)) {
                continue;
            }

            BlockState currentState = world.getBlockState(pos);

            if (!currentState.equals(Blocks.WATER.getDefaultState())) {
                continue;
            }

            BlockState ice = Blocks.FROSTED_ICE.getDefaultState();

            if (!ice.canPlaceAt(world, pos)) {
                continue;
            }

            VoxelShape collisionShape = ice.getCollisionShape(world, pos);

            if (!world.isSpaceEmpty(
                    dragon,
                    collisionShape.getBoundingBox().offset(pos)
            )) {
                continue;
            }

            BlockPos above = pos.up();

            if (!world.getBlockState(above).isAir()) {
                continue;
            }

            world.setBlockState(pos, ice);

            world.scheduleBlockTick(
                    pos,
                    Blocks.FROSTED_ICE,
                    MathHelper.nextInt(dragon.getRandom(), 60, 120)
            );
        }
    }

    @Override
    public FrostWalkerAbility create() {
        return this;
    }

    @Override
    public MapCodec<? extends Ability.Factory<? extends Ability>> codec() {
        return CODEC;
    }
}
