
package net.alphaxe.supplementaries.entity.dragon;

import net.fabricmc.fabric.api.event.registry.DynamicRegistries;

public final class ModDragonBreeds {

    private ModDragonBreeds() {}

    public static void register() {
        DynamicRegistries.registerSynced(
                DragonBreed.REGISTRY_KEY,
                DragonBreed.DIRECT_CODEC,
                DragonBreed.NETWORK_CODEC
        );
    }
}
