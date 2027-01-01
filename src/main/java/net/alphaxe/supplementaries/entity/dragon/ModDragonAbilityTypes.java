
package net.alphaxe.supplementaries.entity.dragon;

import net.alphaxe.supplementaries.Supplementaries;
import net.alphaxe.supplementaries.entity.dragon.abilities.Ability;
import net.alphaxe.supplementaries.entity.dragon.abilities.FrostWalkerAbility;
import net.alphaxe.supplementaries.entity.dragon.abilities.GreenToesAbility;
import net.alphaxe.supplementaries.entity.dragon.abilities.HotFeetAbility;
import net.alphaxe.supplementaries.entity.dragon.abilities.HydroStepAbility;
import net.alphaxe.supplementaries.entity.dragon.abilities.ReaperStepAbility;
import net.alphaxe.supplementaries.entity.dragon.abilities.SnowStepperAbility;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public final class ModDragonAbilityTypes {

    private ModDragonAbilityTypes() {}

    public static void register() {
        Supplementaries.LOGGER.info(
                "Registering Dragon Ability Types for " + Supplementaries.MOD_ID
        );

        register("frost_walker", FrostWalkerAbility.CODEC);
        register("green_toes", GreenToesAbility.CODEC);
        register("snow_stepper", SnowStepperAbility.CODEC);
        register("hot_feet", HotFeetAbility.CODEC);
        register("reaper_step", ReaperStepAbility.CODEC);
        register("hydro_step", HydroStepAbility.CODEC);
    }

    private static void register(
            String name,
            com.mojang.serialization.MapCodec<? extends Ability.Factory<? extends Ability>> codec
    ) {
        Registry.register(
                Ability.REGISTRY,
                Identifier.of(Supplementaries.MOD_ID, name),
                codec
        );
    }
}
