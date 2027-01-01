package net.alphaxe.supplementaries.particle;

import net.alphaxe.supplementaries.Supplementaries;
import net.fabricmc.fabric.api.particle.v1.FabricParticleTypes;
import net.minecraft.particle.SimpleParticleType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModParticles {

    public static final SimpleParticleType VOID_TOTEM_PARTICLE =
            FabricParticleTypes.simple();

    public static void registerParticles() {
        Registry.register(
                Registries.PARTICLE_TYPE,
                Identifier.of(Supplementaries.MOD_ID, "void_totem"),
                VOID_TOTEM_PARTICLE
        );
    }
}