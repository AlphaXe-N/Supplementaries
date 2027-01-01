package net.alphaxe.supplementaries.world;

import net.alphaxe.supplementaries.Supplementaries;
import net.minecraft.registry.Registerable;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Identifier;
import net.minecraft.world.gen.YOffset;
import net.minecraft.world.gen.feature.ConfiguredFeature;
import net.minecraft.world.gen.feature.Feature;
import net.minecraft.world.gen.feature.FeatureConfig;
import net.minecraft.world.gen.feature.PlacedFeature;
import net.minecraft.world.gen.placementmodifier.*;

import java.util.List;

public class ModPlacedFeatures {

    public static final RegistryKey<PlacedFeature> CAVE_ROOT_PLACED_KEY = registerKey("cave_root_placed");
    public static final RegistryKey<PlacedFeature> EXTRA_CAVE_ROOT_PLACED_KEY = registerKey("extra_cave_root_placed");


    public static void bootstrap(Registerable<PlacedFeature> context) {
        var configuredFeatures = context.getRegistryLookup(RegistryKeys.CONFIGURED_FEATURE);

        register(
                context,
                CAVE_ROOT_PLACED_KEY,
                configuredFeatures.getOrThrow(ModConfiguredFeatures.CAVE_ROOT_KEY),
                RarityFilterPlacementModifier.of(5),
                CountPlacementModifier.of(1),
                SquarePlacementModifier.of(),
                HeightRangePlacementModifier.uniform(
                        YOffset.getBottom(),
                        YOffset.fixed(32)
                ),
                BiomePlacementModifier.of()
        );
        register(
                context,
                EXTRA_CAVE_ROOT_PLACED_KEY,
                configuredFeatures.getOrThrow(ModConfiguredFeatures.CAVE_ROOT_KEY),
                CountPlacementModifier.of(1),
                SquarePlacementModifier.of(),
                HeightRangePlacementModifier.uniform(
                        YOffset.getBottom(),
                        YOffset.fixed(32)
                ),
                BiomePlacementModifier.of()
        );

    }

    public static RegistryKey<PlacedFeature> registerKey(String name) {
        return RegistryKey.of(RegistryKeys.PLACED_FEATURE, Identifier.of(Supplementaries.MOD_ID, name));
    }

    private static void register(Registerable<PlacedFeature> context, RegistryKey<PlacedFeature> key, RegistryEntry<ConfiguredFeature<?, ?>> configuration,
                                 List<PlacementModifier> modifiers) {
        context.register(key, new PlacedFeature(configuration, List.copyOf(modifiers)));
    }

    private static <FC extends FeatureConfig, F extends Feature<FC>> void register(Registerable<PlacedFeature> context, RegistryKey<PlacedFeature> key,
                                                                                   RegistryEntry<ConfiguredFeature<?, ?>> configuration,
                                                                                   PlacementModifier... modifiers) {
        register(context, key, configuration, List.of(modifiers));
    }
}