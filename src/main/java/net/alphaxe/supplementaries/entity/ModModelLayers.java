
package net.alphaxe.supplementaries.entity;

import net.alphaxe.supplementaries.Supplementaries;
import net.alphaxe.supplementaries.entity.model.DragonModel;
import net.alphaxe.supplementaries.entity.model.ToretoiseModel;

import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;

import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.util.Identifier;

public class ModModelLayers {

    public static final EntityModelLayer TORETOISE =
            new EntityModelLayer(
                    Identifier.of(Supplementaries.MOD_ID, "toretoise"),
                    "main"
            );

    public static final EntityModelLayer DRAGON =
            new EntityModelLayer(
                    Identifier.of(Supplementaries.MOD_ID, "dragon"),
                    "main"
            );

    public static void registerModelLayers() {

        EntityModelLayerRegistry.registerModelLayer(
                TORETOISE,
                ToretoiseModel::getTexturedModelData
        );

        EntityModelLayerRegistry.registerModelLayer(
                DRAGON,
                () -> DragonModel.getTexturedModelData(
                        DragonModel.Properties.STANDARD
                )
        );
    }
}
