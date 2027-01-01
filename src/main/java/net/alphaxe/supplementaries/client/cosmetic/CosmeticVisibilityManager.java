
package net.alphaxe.supplementaries.client.cosmetic;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

public final class CosmeticVisibilityManager {

    private CosmeticVisibilityManager() {}

    public record SlotKey(String group, String slot, int index) {}

    private static final Map<UUID, Set<SlotKey>> HIDDEN_SLOTS =
            new HashMap<>();

    public static boolean isHidden(UUID player, SlotKey key) {
        return HIDDEN_SLOTS
                .getOrDefault(player, Set.of())
                .contains(key);
    }

    public static boolean toggle(UUID player, SlotKey key) {
        Set<SlotKey> hidden = HIDDEN_SLOTS.computeIfAbsent(
                player, uuid -> new HashSet<>()
        );

        if (hidden.contains(key)) {
            hidden.remove(key);
            return false;
        }

        hidden.add(key);
        return true;
    }
}
