
package net.alphaxe.supplementaries.entity.dragon.abilities;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import net.alphaxe.supplementaries.Supplementaries;
import net.alphaxe.supplementaries.entity.dragon.TameableDragon;
import net.fabricmc.fabric.api.event.registry.FabricRegistryBuilder;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.Identifier;

import java.util.function.Function;

public interface Ability {

    /*
     * Registry containing all registered dragon ability types.
     */
    RegistryKey<Registry<MapCodec<? extends Factory<? extends Ability>>>> REGISTRY_KEY =
            RegistryKey.ofRegistry(
                    Identifier.of(Supplementaries.MOD_ID, "ability_type")
            );

    /*
     * Fabric custom registry.
     */
    Registry<MapCodec<? extends Factory<? extends Ability>>> REGISTRY =
            FabricRegistryBuilder.createSimple(REGISTRY_KEY)
                    .buildAndRegister();

    /*
     * Dispatches the correct factory codec using its registered ID.
     */
    Codec<Factory<? extends Ability>> CODEC =
            Codec.lazyInitialized(() ->
                    REGISTRY.getCodec().dispatch(
                            Factory::codec,
                            Function.identity()
                    )
            );

    /*
     * Called when the ability is added to a dragon.
     */
    default void initialize(TameableDragon dragon) {}

    /*
     * Saves ability-specific data.
     */
    default void write(TameableDragon dragon, WriteView view) {}

    default void read(TameableDragon dragon, ReadView view) {}

    /*
     * Called every dragon tick.
     */
    default void tick(TameableDragon dragon) {}

    /*
     * Called when the dragon moves.
     * Server-side only.
     */
    default void onMove(TameableDragon dragon) {}


    interface Factory<T extends Ability> {

        /*
         * Creates an ability instance for a dragon.
         */
        T create();

        /*
         * Returns the codec associated with this ability type.
         */
        MapCodec<? extends Factory<? extends Ability>> codec();
    }
}
