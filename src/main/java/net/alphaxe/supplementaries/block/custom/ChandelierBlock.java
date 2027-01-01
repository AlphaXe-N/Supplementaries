
package net.alphaxe.supplementaries.block.custom;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.ShapeContext;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;

public class ChandelierBlock extends Block {

    protected final VoxelShape CHANDELIER_SHAPE =
            Block.createCuboidShape(2.0D, 0.0D, 2.0D, 14.0D, 12.0D, 14.0D);

    private final boolean isSoul;
    private final boolean isCopper;

    public ChandelierBlock(Settings settings, boolean isSoul, boolean isCopper) {
        super(settings);
        this.isSoul = isSoul;
        this.isCopper = isCopper;
    }

    @Override
    public VoxelShape getOutlineShape(
            BlockState state,
            BlockView world,
            BlockPos pos,
            ShapeContext context
    ) {
        return CHANDELIER_SHAPE;
    }

    @Override
    public void randomDisplayTick(
            BlockState state,
            World world,
            BlockPos pos,
            Random random
    ) {
        double d0 = pos.getX() + 0.5D;
        double d1 = pos.getY() + 0.7D;
        double d2 = pos.getZ() + 0.5D;

        double off1 = 0.1875D;
        double off2 = 0.3125D;
        double off3 = 0.0625D;

        // Smoke particles
        world.addParticleClient(ParticleTypes.SMOKE,
                d0 - off1, d1, d2 - off2, 0, 0, 0);

        world.addParticleClient(ParticleTypes.SMOKE,
                d0 - off2 - off3, d1, d2 + off1 - off3, 0, 0, 0);

        world.addParticleClient(ParticleTypes.SMOKE,
                d0 + off1 - off3, d1, d2 + off2 + off3, 0, 0, 0);

        world.addParticleClient(ParticleTypes.SMOKE,
                d0 + off2, d1, d2 - off1, 0, 0, 0);

        // Select flame particle
        var flameParticle = isSoul
                ? ParticleTypes.SOUL_FIRE_FLAME
                : isCopper
                ? ParticleTypes.COPPER_FIRE_FLAME
                : ParticleTypes.FLAME;

        // Flame particles
        world.addParticleClient(flameParticle,
                d0 - off1, d1, d2 - off2, 0, 0, 0);

        world.addParticleClient(flameParticle,
                d0 - off2 - off3, d1, d2 + off1 - off3, 0, 0, 0);

        world.addParticleClient(flameParticle,
                d0 + off1 - off3, d1, d2 + off2 + off3, 0, 0, 0);

        world.addParticleClient(flameParticle,
                d0 + off2, d1, d2 - off1, 0, 0, 0);
    }
}
