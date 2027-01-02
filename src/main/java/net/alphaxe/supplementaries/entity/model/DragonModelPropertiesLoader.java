
package net.alphaxe.supplementaries.entity.model;

import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import com.mojang.serialization.JsonOps;
import net.alphaxe.supplementaries.Supplementaries;
import net.fabricmc.fabric.api.resource.ResourceManagerHelper;
import net.fabricmc.fabric.api.resource.SimpleSynchronousResourceReloadListener;
import net.minecraft.client.model.ModelPart;
import net.minecraft.resource.ResourceManager;
import net.minecraft.resource.ResourceType;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.Reader;
import java.util.HashMap;
import java.util.Map;

public final class DragonModelPropertiesLoader
        implements SimpleSynchronousResourceReloadListener {

    private static final Logger LOGGER =
            LoggerFactory.getLogger("Dragon Model Properties");

    private static final String FOLDER =
            "models/entity/dragon/breed/properties";

    public static final DragonModelPropertiesLoader INSTANCE =
            new DragonModelPropertiesLoader();

    private static Map<Identifier, DragonModel> MODELS = Map.of();

    private DragonModelPropertiesLoader() {
    }

    public static void register() {
        ResourceManagerHelper.get(ResourceType.CLIENT_RESOURCES)
                .registerReloadListener(INSTANCE);
    }

    @Override
    public Identifier getFabricId() {
        return Identifier.of(
                Supplementaries.MOD_ID,
                "dragon_model_properties"
        );
    }

    @Override
    public void reload(ResourceManager manager) {
        Map<Identifier, DragonModel> loaded = new HashMap<>();

        manager.findResources(
                FOLDER,
                id -> id.getPath().endsWith(".json")
        ).forEach((fileId, resource) -> {
            String path = fileId.getPath();

            String breedPath = path.substring(
                    FOLDER.length() + 1,
                    path.length() - 5
            );

            Identifier breedId = Identifier.of(
                    fileId.getNamespace(),
                    breedPath
            );

            try (Reader reader = resource.getReader()) {
                JsonElement json = JsonParser.parseReader(reader);

                DragonModel.Properties properties =
                        DragonModel.Properties.CODEC
                                .parse(JsonOps.INSTANCE, json)
                                .getOrThrow(IllegalArgumentException::new);

                ModelPart root = DragonModel
                        .getTexturedModelData(properties)
                        .createModel();

                loaded.put(breedId, new DragonModel(root));

                LOGGER.info("Loaded dragon model properties for {}", breedId);

            } catch (Exception exception) {
                LOGGER.error(
                        "Failed to load dragon model properties for {}",
                        breedId,
                        exception
                );
            }
        });

        MODELS = Map.copyOf(loaded);

        LOGGER.info("Loaded {} dragon breed model definitions", MODELS.size());
    }

    public static DragonModel getModel(Identifier breedId) {
        return MODELS.get(breedId);
    }

    public static Map<Identifier, DragonModel> getModels() {
        return MODELS;
    }
}
