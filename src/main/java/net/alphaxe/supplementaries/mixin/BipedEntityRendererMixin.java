package net.alphaxe.supplementaries.mixin;

import dev.emi.trinkets.api.TrinketInventory;
import dev.emi.trinkets.api.TrinketsApi;
import net.alphaxe.supplementaries.client.cosmetic.ICapeElytraRenderState;
import net.minecraft.client.item.ItemModelManager;
import net.minecraft.client.render.entity.BipedEntityRenderer;
import net.minecraft.client.render.entity.state.BipedEntityRenderState;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Map;

@Mixin(BipedEntityRenderer.class)
public abstract class BipedEntityRendererMixin {

    @Inject(
            method = "updateBipedRenderState",
            at = @At("TAIL")
    )
    private static void supplementaries$captureCapeElytra(
            LivingEntity entity,
            BipedEntityRenderState state,
            float tickProgress,
            ItemModelManager itemModelResolver,
            CallbackInfo ci
    ) {
        if (!(state instanceof ICapeElytraRenderState capeState)) {
            return;
        }

        // Chest Elytra has priority over cape Elytra.
        if (state.equippedChestStack.isOf(Items.ELYTRA)) {
            capeState.supplementaries$setCapeElytra(ItemStack.EMPTY);
            return;
        }

        ItemStack capeElytra = ItemStack.EMPTY;

        var component = TrinketsApi.getTrinketComponent(entity);

        if (component.isPresent()) {
            for (Map<String, TrinketInventory> group
                    : component.get().getInventory().values()) {

                TrinketInventory cape = group.get("cape");

                if (cape == null) continue;

                for (int i = 0; i < cape.size(); i++) {
                    ItemStack stack = cape.getStack(i);

                    if (stack.isOf(Items.ELYTRA)) {
                        capeElytra = stack.copy();
                        break;
                    }
                }

                if (!capeElytra.isEmpty()) break;
            }
        }

        capeState.supplementaries$setCapeElytra(capeElytra);
    }
}