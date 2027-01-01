package net.alphaxe.supplementaries.entity.dragon.ai;

import net.alphaxe.supplementaries.entity.dragon.TameableDragon;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.goal.Goal;
import net.minecraft.entity.ai.pathing.PathNodeType;
import net.minecraft.entity.ai.pathing.WalkNodeEvaluator;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.world.World;
import net.minecraft.block.LeavesBlock;

import java.util.EnumSet;

public class DragonFollowOwnerGoal extends Goal {

    private static final int MIN_HORIZONTAL_DISTANCE = 2;
    private static final int MAX_HORIZONTAL_DISTANCE = 3;
    private static final int MIN_VERTICAL_DISTANCE = 0;
    private static final int MAX_VERTICAL_DISTANCE = 1;

    private final TameableDragon dragon;
    private final double speed;
    private final float startDistance;
    private final float stopDistance;
    private final float teleportDistance;

    private LivingEntity owner;
    private int recalculatePathTicks;
    private float oldWaterPenalty;

    public DragonFollowOwnerGoal(
            TameableDragon dragon,
            double speed,
            float startDistance,
            float stopDistance,
            float teleportDistance
    ) {
        this.dragon = dragon;
        this.speed = speed;
        this.startDistance = startDistance;
        this.stopDistance = stopDistance;
        this.teleportDistance = teleportDistance;

        this.setControls(EnumSet.of(Control.MOVE, Control.LOOK));
    }

    @Override
    public boolean canStart() {
        LivingEntity owner = dragon.getOwner();

        if (owner == null || owner.isSpectator() || dragon.isSitting()) {
            return false;
        }

        if (dragon.squaredDistanceTo(owner) < startDistance * startDistance) {
            return false;
        }

        this.owner = owner;
        return true;
    }

    @Override
    public boolean shouldContinue() {
        return owner != null
                && !dragon.getNavigation().isIdle()
                && !dragon.isSitting()
                && dragon.squaredDistanceTo(owner) >= stopDistance * stopDistance;
    }

    @Override
    public void start() {
        recalculatePathTicks = 0;

        oldWaterPenalty = dragon.getPathfindingPenalty(PathNodeType.WATER);
        dragon.setPathfindingPenalty(PathNodeType.WATER, 0.0F);
    }

    @Override
    public void stop() {
        dragon.getNavigation().stop();
        dragon.setPathfindingPenalty(PathNodeType.WATER, oldWaterPenalty);
        owner = null;
    }

    @Override
    public void tick() {
        if (owner == null) {
            return;
        }

        dragon.getLookControl().lookAt(owner, 10.0F, 10.0F);

        if (--recalculatePathTicks > 0) {
            return;
        }

        recalculatePathTicks = 10;

        if (dragon.isLeashed() || dragon.hasVehicle()) {
            return;
        }

        if (dragon.squaredDistanceTo(owner) >= teleportDistance * teleportDistance) {
            teleportToOwner();
            return;
        }

        if (!dragon.isFlying()
                && dragon.canFly()
                && owner.getBlockY() - dragon.getBlockY() >= startDistance) {
            dragon.liftOff();
            return;
        }

        dragon.getNavigation().startMovingTo(owner, speed);
    }

    private void teleportToOwner() {
        World world = dragon.getEntityWorld();
        BlockPos ownerPos = owner.getBlockPos();

        for (int i = 0; i < 10; i++) {
            int x = randomOffset();
            int y = dragon.getRandom().nextInt(
                    MAX_VERTICAL_DISTANCE - MIN_VERTICAL_DISTANCE + 1
            ) + MIN_VERTICAL_DISTANCE;

            if (dragon.getRandom().nextBoolean()) {
                y = -y;
            }

            int z = randomOffset();

            BlockPos target = ownerPos.add(x, y, z);

            if (ownerPos.getSquaredDistance(target) < 4.0) {
                continue;
            }

            if (!dragon.canFly()) {
                if (WalkNodeEvaluator.getLandNodeType(dragon, target)
                        != PathNodeType.WALKABLE) {
                    continue;
                }

                if (world.getBlockState(target.down()).getBlock() instanceof LeavesBlock) {
                    continue;
                }
            }

            BlockPos offset = target.subtract(dragon.getBlockPos());
            Box targetBox = dragon.getBoundingBox().offset(offset.getX(), offset.getY(), offset.getZ());

            if (!world.isSpaceEmpty(dragon, targetBox, true)) {
                continue;
            }

            dragon.setPosition(
                    target.getX() + 0.5,
                    target.getY(),
                    target.getZ() + 0.5
            );

            dragon.getNavigation().stop();
            return;
        }
    }

    private int randomOffset() {
        int distance = dragon.getRandom().nextInt(
                MAX_HORIZONTAL_DISTANCE - MIN_HORIZONTAL_DISTANCE + 1
        ) + MIN_HORIZONTAL_DISTANCE;

        return dragon.getRandom().nextBoolean() ? distance : -distance;
    }
}