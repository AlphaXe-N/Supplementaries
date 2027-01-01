
package net.alphaxe.supplementaries.entity.dragon;

import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.alphaxe.supplementaries.Supplementaries;
import net.alphaxe.supplementaries.block.dragon.HatchableEggBlock;
import net.alphaxe.supplementaries.entity.dragon.abilities.Ability;
import net.alphaxe.supplementaries.entity.dragon.egg.habitats.Habitat;
import net.alphaxe.supplementaries.util.ModCodecs;
import net.minecraft.entity.attribute.EntityAttribute;
import net.minecraft.entity.damage.DamageType;
import net.minecraft.item.Item;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.*;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.entry.RegistryEntryList;
import net.minecraft.registry.entry.RegistryFixedCodec;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.registry.Registries;
import net.minecraft.sound.SoundEvent;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.random.Random;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Map;
import java.util.Optional;

public record DragonBreed(
        int primaryColor,
        int secondaryColor,
        Optional<ParticleEffect> hatchParticles,
        Map<RegistryEntry<EntityAttribute>, Double> attributes,
        List<Ability.Factory<? extends Ability>> abilityTypes,
        List<Habitat> habitats,
        RegistryEntryList<DamageType> immunities,
        Optional<RegistryEntry<SoundEvent>> ambientSound,
        int growthTime,
        float hatchChance,
        float sizeModifier,
        RegistryEntryList<Item> tamingItems,
        RegistryEntryList<Item> breedingItems,
        Either<Integer, String> reproLimit
) {

    /*
     * Full breed definition codec.
     * Used when loading breed data from datapacks.
     */

    public static final RegistryKey<Registry<DragonBreed>> REGISTRY_KEY =
            RegistryKey.ofRegistry(
                    Identifier.of(Supplementaries.MOD_ID, "dragon_breeds")
            );

    public static final Codec<DragonBreed> DIRECT_CODEC =
            RecordCodecBuilder.create(instance -> instance.group(

                    ModCodecs.HEX_CODEC
                            .fieldOf("primary_color")
                            .forGetter(DragonBreed::primaryColor),

                    ModCodecs.HEX_CODEC
                            .fieldOf("secondary_color")
                            .forGetter(DragonBreed::secondaryColor),

                    ParticleTypes.TYPE_CODEC
                            .optionalFieldOf("hatch_particles")
                            .forGetter(DragonBreed::hatchParticles),

                    Codec.unboundedMap(
                                    EntityAttribute.CODEC,
                                    Codec.DOUBLE
                            )
                            .optionalFieldOf("attributes", Map.of())
                            .forGetter(DragonBreed::attributes),

                    Ability.CODEC.listOf()
                            .optionalFieldOf("abilities", List.of())
                            .forGetter(DragonBreed::abilityTypes),

                    Habitat.CODEC.listOf()
                            .optionalFieldOf("habitats", List.of())
                            .forGetter(DragonBreed::habitats),

                    RegistryCodecs.entryList(RegistryKeys.DAMAGE_TYPE)
                            .optionalFieldOf(
                                    "immunities",
                                    RegistryEntryList.empty()
                            )
                            .forGetter(DragonBreed::immunities),

                    SoundEvent.ENTRY_CODEC
                            .optionalFieldOf("ambient_sound")
                            .forGetter(DragonBreed::ambientSound),

                    Codec.INT.optionalFieldOf(
                            "growth_time",
                            TameableDragon.BASE_GROWTH_TIME
                    ).forGetter(DragonBreed::growthTime),

                    Codec.FLOAT.optionalFieldOf(
                            "hatch_chance",
                            HatchableEggBlock.DEFAULT_HATCH_CHANCE
                    ).forGetter(DragonBreed::hatchChance),

                    Codec.FLOAT.optionalFieldOf(
                            "size_modifier",
                            TameableDragon.BASE_SIZE_MODIFIER
                    ).forGetter(DragonBreed::sizeModifier),

                    RegistryCodecs.entryList(RegistryKeys.ITEM)
                            .optionalFieldOf(
                                    "taming_items",
                                    RegistryEntryList.of(
                                            Registries.ITEM,
                                            ItemTags.FISHES
                                    )
                            )
                            .forGetter(DragonBreed::tamingItems),

                    RegistryCodecs.entryList(RegistryKeys.ITEM)
                            .optionalFieldOf(
                                    "breeding_items",
                                    RegistryEntryList.of(
                                            Registries.ITEM,
                                            ItemTags.FISHES
                                    )
                            )
                            .forGetter(DragonBreed::breedingItems),

                    Codec.either(Codec.INT, Codec.STRING)
                            .optionalFieldOf(
                                    "reproduction_limit",
                                    Either.left(-1)
                            )
                            .forGetter(DragonBreed::reproLimit)

            ).apply(instance, DragonBreed::new));


    /*
     * Reduced codec used for network synchronization.
     * Server-only information such as abilities and habitats
     * is intentionally excluded.
     */
    public static final Codec<DragonBreed> NETWORK_CODEC =
            RecordCodecBuilder.create(instance -> instance.group(

                    Codec.INT.fieldOf("primary_color")
                            .forGetter(DragonBreed::primaryColor),

                    Codec.INT.fieldOf("secondary_color")
                            .forGetter(DragonBreed::secondaryColor),

                    ParticleTypes.TYPE_CODEC
                            .optionalFieldOf("hatch_particles")
                            .forGetter(DragonBreed::hatchParticles),

                    SoundEvent.ENTRY_CODEC
                            .optionalFieldOf("ambient_sound")
                            .forGetter(DragonBreed::ambientSound),

                    Codec.INT.fieldOf("growth_time")
                            .forGetter(DragonBreed::growthTime),

                    Codec.FLOAT.optionalFieldOf(
                            "size_modifier",
                            TameableDragon.BASE_SIZE_MODIFIER
                    ).forGetter(DragonBreed::sizeModifier)

            ).apply(instance, DragonBreed::fromNetwork));


    /*
     * Registry reference codec.
     * This is NOT the full breed definition codec.
     */
    public static final Codec<RegistryEntry<DragonBreed>> CODEC =
            RegistryFixedCodec.of(REGISTRY_KEY);


    /*
     * Registry reference packet codec.
     */
    public static final PacketCodec<
            RegistryByteBuf,
            RegistryEntry<DragonBreed>
            > STREAM_CODEC =
            PacketCodecs.registryEntry(REGISTRY_KEY);




    @Nullable
    public static RegistryEntry<DragonBreed> parse(
            String value,
            DynamicRegistryManager registries
    ) {
        Identifier id = Identifier.tryParse(value);

        if (id == null) {
            return null;
        }

        Registry<DragonBreed> registry =
                registries.getOrThrow(REGISTRY_KEY);

        return registry.getEntry(id).orElse(null);
    }


    @Nullable
    public static RegistryEntry<DragonBreed> get(
            RegistryKey<DragonBreed> key,
            DynamicRegistryManager registries
    ) {
        Registry<DragonBreed> registry =
                registries.getOrThrow(REGISTRY_KEY);

        return registry.getEntry(key.getValue()).orElse(null);
    }


    public static RegistryEntry<DragonBreed> getRandom(
            DynamicRegistryManager registries,
            Random random
    ) {
        return registries.getOrThrow(REGISTRY_KEY)
                .getRandom(random)
                .orElseThrow();
    }


    public static Registry<DragonBreed> registry(
            DynamicRegistryManager registries
    ) {
        return registries.getOrThrow(REGISTRY_KEY);
    }


    /*
     * Creates the reduced breed instance received by clients.
     */
    private static DragonBreed fromNetwork(
            int primaryColor,
            int secondaryColor,
            Optional<ParticleEffect> hatchParticles,
            Optional<RegistryEntry<SoundEvent>> ambientSound,
            int growthTime,
            float sizeModifier
    ) {
        return new DragonBreed(
                primaryColor,
                secondaryColor,
                hatchParticles,
                Map.of(),
                List.of(),
                List.of(),
                RegistryEntryList.empty(),
                ambientSound,
                growthTime,
                0.0F,
                sizeModifier,
                RegistryEntryList.empty(),
                RegistryEntryList.empty(),
                Either.left(0)
        );
    }


    /*
     * Initializes a dragon using this breed's attributes
     * and ability factories.
     */
    public void initialize(TameableDragon dragon) {
        applyAttributes(dragon);

        for (Ability.Factory<? extends Ability> factory : abilityTypes) {
            Ability ability = factory.create();

            dragon.getAbilities().add(ability);
            ability.initialize(dragon);
        }
    }


    /*
     * Resolves the reproduction limit.
     *
     * Numeric values are used directly.
     * Config-based values currently fall back to the
     * normal dragon reproduction limit until the Fabric
     * configuration system is ported.
     */
    public int getReproductionLimit() {
        return reproLimit.map(
                limit -> limit,
                configKey -> TameableDragon.BASE_REPRO_LIMIT
        );
    }


    /*
     * Returns the translation key for a registered breed.
     */
    public static Text getTranslation(RegistryEntry<DragonBreed> breed) {
        return Text.translatable(
                "dragon_breed."
                        + breed.getIdAsString().replace(':', '.')
        );
    }


    /*
     * Applies breed-specific base attributes while
     * preserving the dragon's current health percentage.
     */
    private void applyAttributes(TameableDragon dragon) {
        float healthFraction = dragon.getMaxHealth() <= 0.0F
                ? 1.0F
                : dragon.getHealth() / dragon.getMaxHealth();

        attributes.forEach((attribute, value) -> {
            var instance = dragon.getAttributeInstance(attribute);

            if (instance != null) {
                instance.setBaseValue(value);
            }
        });

        dragon.setHealth(
                dragon.getMaxHealth() * healthFraction
        );
    }


    public static final class BuiltIn {

        public static final RegistryKey<DragonBreed> AETHER = key("aether");
        public static final RegistryKey<DragonBreed> END = key("end");
        public static final RegistryKey<DragonBreed> FIRE = key("fire");
        public static final RegistryKey<DragonBreed> FOREST = key("forest");
        public static final RegistryKey<DragonBreed> GHOST = key("ghost");
        public static final RegistryKey<DragonBreed> ICE = key("ice");
        public static final RegistryKey<DragonBreed> NETHER = key("nether");
        public static final RegistryKey<DragonBreed> WATER = key("water");


        private static RegistryKey<DragonBreed> key(String name) {
            return RegistryKey.of(
                    REGISTRY_KEY,
                    Identifier.of(Supplementaries.MOD_ID, name)
            );
        }


        private BuiltIn() {}
    }
}
