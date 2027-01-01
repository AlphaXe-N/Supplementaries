package net.alphaxe.supplementaries.particle;

import net.minecraft.client.particle.AnimatedParticle;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleFactory;
import net.minecraft.client.particle.SpriteProvider;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.particle.SimpleParticleType;
import net.minecraft.util.math.random.Random;

public class VoidTotemParticle extends AnimatedParticle {

    private VoidTotemParticle(
            ClientWorld world,
            double x, double y, double z,
            double velocityX, double velocityY, double velocityZ,
            SpriteProvider sprites
    ) {
        super(world, x, y, z, sprites, 1.25F);

        this.velocityMultiplier = 0.6F;
        this.velocityX = velocityX;
        this.velocityY = velocityY;
        this.velocityZ = velocityZ;

        this.scale *= 0.75F;
        this.maxAge = 60 + this.random.nextInt(12);

        this.updateSprite(sprites);

        if (this.random.nextInt(4) == 0) {
            this.setColor(
                    this.random.nextFloat() * 0.1F,
                    0.2F + this.random.nextFloat() * 0.1F,
                    0.4F + this.random.nextFloat() * 0.2F
            );
        } else {
            this.setColor(
                    0.1F + this.random.nextFloat() * 0.2F,
                    0.4F + this.random.nextFloat() * 0.3F,
                    this.random.nextFloat() * 0.2F
            );
        }
    }

    public static class Factory implements ParticleFactory<SimpleParticleType> {

        private final SpriteProvider sprites;

        public Factory(SpriteProvider sprites) {
            this.sprites = sprites;
        }

        @Override
        public Particle createParticle(
                SimpleParticleType type,
                ClientWorld world,
                double x, double y, double z,
                double velocityX, double velocityY, double velocityZ,
                Random random
        ) {
            return new VoidTotemParticle(
                    world, x, y, z,
                    velocityX, velocityY, velocityZ,
                    sprites
            );
        }
    }
}