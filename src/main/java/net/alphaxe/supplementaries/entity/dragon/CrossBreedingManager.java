
package net.alphaxe.supplementaries.entity.dragon;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import net.fabricmc.fabric.api.resource.SimpleSynchronousResourceReloadListener;
import net.fabricmc.fabric.api.resource.ResourceManagerHelper;
import net.minecraft.resource.ResourceManager;
import net.minecraft.resource.ResourceType;
import net.minecraft.util.Identifier;

import java.io.Reader;
import java.util.HashMap;
import java.util.Map;

public final class CrossBreedingManager
        implements SimpleSynchronousResourceReloadListener {

    public static final CrossBreedingManager INSTANCE =
            new CrossBreedingManager();

    private static final String PATH = "dragonmounts/cross_breeding";

    private final Map<Couple, Identifier> crosses = new HashMap<>();

    private CrossBreedingManager() {
    }

    public static void register() {
        ResourceManagerHelper
                .get(ResourceType.SERVER_DATA)
                .registerReloadListener(INSTANCE);
    }

    @Override
    public Identifier getFabricId() {
        return Identifier.of(
                "supplementaries",
                "dragon_cross_breeding"
        );
    }

    @Override
    public void reload(ResourceManager manager) {
        crosses.clear();

        Map<Identifier, net.minecraft.resource.Resource> resources =
                manager.findResources(
                        PATH,
                        id -> id.getPath().endsWith(".json")
                );

        for (var entry : resources.entrySet()) {
            Identifier fileId = entry.getKey();

            try (Reader reader = entry.getValue().getReader()) {
                JsonObject json = JsonParser.parseReader(reader)
                        .getAsJsonObject();

                Identifier parent1 = readId(json, "parent1");
                Identifier parent2 = readId(json, "parent2");
                Identifier child = readId(json, "child");

                if (parent1 == null || parent2 == null || child == null) {
                    System.err.println(
                            "[Supplementaries] Invalid dragon cross-breeding recipe: "
                                    + fileId
                    );
                    continue;
                }

                crosses.put(new Couple(parent1, parent2), child);

            } catch (Exception exception) {
                System.err.println(
                        "[Supplementaries] Failed to load dragon cross-breeding recipe: "
                                + fileId
                );
                exception.printStackTrace();
            }
        }
    }

    private Identifier readId(JsonObject json, String key) {
        if (!json.has(key) || !json.get(key).isJsonPrimitive()) {
            return null;
        }

        return Identifier.tryParse(json.get(key).getAsString());
    }

    public Identifier getCrossBreed(
            Identifier parent1,
            Identifier parent2
    ) {
        return crosses.get(new Couple(parent1, parent2));
    }

    private record Couple(Identifier parent1, Identifier parent2) {

        @Override
        public boolean equals(Object object) {
            if (this == object) return true;
            if (!(object instanceof Couple couple)) return false;

            return (parent1.equals(couple.parent1)
                    && parent2.equals(couple.parent2))
                    || (parent1.equals(couple.parent2)
                    && parent2.equals(couple.parent1));
        }

        @Override
        public int hashCode() {
            return parent1.hashCode() + parent2.hashCode();
        }
    }
}
