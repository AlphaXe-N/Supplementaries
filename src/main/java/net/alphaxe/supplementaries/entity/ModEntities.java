
package net.alphaxe.supplementaries.entity;

import net.alphaxe.supplementaries.Supplementaries;
import net.alphaxe.supplementaries.entity.custom.GlassItemFrameEntity;
import net.alphaxe.supplementaries.entity.custom.GlowGlassItemFrameEntity;
import net.alphaxe.supplementaries.entity.custom.ToretoiseEntity;
import net.alphaxe.supplementaries.entity.dragon.TameableDragon;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricEntityType;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.entity.SpawnLocationTypes;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.util.Identifier;
import net.minecraft.world.Heightmap;
import net.minecraft.world.biome.BiomeKeys;

public class ModEntities {

    public static final EntityType<TameableDragon> TAMEABLE_DRAGON =
            register(
                    "tameable_dragon",
                    EntityType.Builder.<TameableDragon>create(
                                    TameableDragon::new,
                                    SpawnGroup.CREATURE
                            )
                            .dimensions(
                                    TameableDragon.BASE_WIDTH,
                                    TameableDragon.BASE_HEIGHT
                            )
                            .maxTrackingRange(10)
                            .trackingTickInterval(3)
            );

    public static final EntityType<GlassItemFrameEntity> GLASS_ITEM_FRAME =
            register("glass_item_frame",
                    EntityType.Builder.<GlassItemFrameEntity>create(
                                    GlassItemFrameEntity::new,
                                    SpawnGroup.MISC
                            )
                            .dropsNothing()
                            .dimensions(0.5F, 0.5F)
                            .eyeHeight(0.0F)
                            .maxTrackingRange(10)
                            .trackingTickInterval(Integer.MAX_VALUE)
            );

    public static final EntityType<GlowGlassItemFrameEntity> GLOW_GLASS_ITEM_FRAME =
            register("glow_glass_item_frame",
                    EntityType.Builder.<GlowGlassItemFrameEntity>create(
                                    GlowGlassItemFrameEntity::new,
                                    SpawnGroup.MISC
                            )
                            .dropsNothing()
                            .dimensions(0.5F, 0.5F)
                            .eyeHeight(0.0F)
                            .maxTrackingRange(10)
                            .trackingTickInterval(Integer.MAX_VALUE)
            );

    public static final EntityType<ToretoiseEntity> TORETOISE =
            register("toretoise",
                    FabricEntityType.Builder.createMob(
                                    ToretoiseEntity::new,
                                    SpawnGroup.CREATURE,
                                    mobBuilder -> mobBuilder.spawnRestriction(
                                            SpawnLocationTypes.ON_GROUND,
                                            Heightmap.Type.MOTION_BLOCKING_NO_LEAVES,
                                            ToretoiseEntity::canSpawn
                                    )
                            )
                            .makeFireImmune()
                            .dimensions(1.5F, 1.0F)
                            .maxTrackingRange(10)
            );

    private static <T extends net.minecraft.entity.Entity> EntityType<T> register(
            String name,
            EntityType.Builder<T> builder
    ) {
        RegistryKey<EntityType<?>> key = RegistryKey.of(
                Registries.ENTITY_TYPE.getKey(),
                Identifier.of(Supplementaries.MOD_ID, name)
        );

        return Registry.register(
                Registries.ENTITY_TYPE,
                key,
                builder.build(key)
        );
    }

    public static void registerModEntities() {
        Supplementaries.LOGGER.info("Registering Mod Entities for " + Supplementaries.MOD_ID);

        FabricDefaultAttributeRegistry.register(
                TORETOISE,
                ToretoiseEntity.createToretoiseAttributes()
        );

        // Quark-style natural spawning: Overworld, groups of 2–4.
// General Overworld spawning
        BiomeModifications.addSpawn(
                BiomeSelectors.foundInOverworld(),
                SpawnGroup.MONSTER,
                TORETOISE,
                120,
                1,
                2
        );

// Increased spawning in lush and dripstone caves
        BiomeModifications.addSpawn(
                BiomeSelectors.includeByKey(
                        BiomeKeys.LUSH_CAVES,
                        BiomeKeys.DRIPSTONE_CAVES
                ),
                SpawnGroup.MONSTER,
                TORETOISE,
                50,
                1,
                2
        );

        FabricDefaultAttributeRegistry.register(
                TAMEABLE_DRAGON,
                TameableDragon.createAttributes()
        );

    }
}
