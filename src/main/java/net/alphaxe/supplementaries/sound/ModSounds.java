
package net.alphaxe.supplementaries.sound;

import net.alphaxe.supplementaries.Supplementaries;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.Identifier;

public class ModSounds {

    public static final SoundEvent DRAGON_AMBIENT =
            registerSoundEvent("entity.dragon.ambient");

    public static final SoundEvent DRAGON_STEP =
            registerSoundEvent("entity.dragon.step");

    public static final SoundEvent DRAGON_DEATH =
            registerSoundEvent("entity.dragon.death");

    public static final SoundEvent TORETOISE_IDLE =
            registerSoundEvent("entity.toretoise.idle");

    public static final SoundEvent TORETOISE_HURT =
            registerSoundEvent("entity.toretoise.hurt");

    public static final SoundEvent TORETOISE_DIE =
            registerSoundEvent("entity.toretoise.die");

    public static final SoundEvent TORETOISE_ANGRY =
            registerSoundEvent("entity.toretoise.angry");

    public static final SoundEvent TORETOISE_HARVEST =
            registerSoundEvent("entity.toretoise.harvest");

    public static final SoundEvent TORETOISE_EAT =
            registerSoundEvent("entity.toretoise.eat");

    public static final SoundEvent TORETOISE_EAT_SATIATED =
            registerSoundEvent("entity.toretoise.eat_satiated");

    public static final SoundEvent TORETOISE_REGROW =
            registerSoundEvent("entity.toretoise.regrow");


    private static SoundEvent registerSoundEvent(String name) {
        Identifier id = Identifier.of(Supplementaries.MOD_ID, name);

        return Registry.register(
                Registries.SOUND_EVENT,
                id,
                SoundEvent.of(id)
        );
    }

    public static void registerSounds() {
        Supplementaries.LOGGER.info(
                "Registering Mod Sounds for " + Supplementaries.MOD_ID
        );
    }
}
