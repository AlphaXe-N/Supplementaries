package net.alphaxe.supplementaries.world;

import net.alphaxe.supplementaries.Supplementaries;
import net.alphaxe.supplementaries.world.feature.CaveRootFeature;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.minecraft.world.gen.feature.DefaultFeatureConfig;
import net.minecraft.world.gen.feature.Feature;

public class ModFeatures {

    public static final Feature<DefaultFeatureConfig> CAVE_ROOT =
            Registry.register(
                    Registries.FEATURE,
                    Identifier.of (Supplementaries.MOD_ID, "cave_root"),
                    new CaveRootFeature(DefaultFeatureConfig.CODEC)
            );

    public static void register() {
        // Triggers static registration.
    }
}