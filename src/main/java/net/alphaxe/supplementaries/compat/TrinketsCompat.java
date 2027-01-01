
package net.alphaxe.supplementaries.compat;

import dev.emi.trinkets.api.TrinketInventory;
import dev.emi.trinkets.api.TrinketsApi;
import net.alphaxe.supplementaries.item.ModItems;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;

import java.util.Map;
import java.util.Optional;

public final class TrinketsCompat {

    private TrinketsCompat() {
    }

    public static ItemStack getVoidTotem(LivingEntity entity) {
        Optional<dev.emi.trinkets.api.TrinketComponent> optional =
                TrinketsApi.getTrinketComponent(entity);

        if (optional.isEmpty()) {
            return ItemStack.EMPTY;
        }

        for (Map<String, TrinketInventory> group :
                optional.get().getInventory().values()) {

            for (TrinketInventory inventory : group.values()) {
                for (int i = 0; i < inventory.size(); i++) {
                    ItemStack stack = inventory.getStack(i);

                    if (stack.isOf(ModItems.VOID_TOTEM)) {
                        return stack;
                    }
                }
            }
        }

        return ItemStack.EMPTY;
    }
}
