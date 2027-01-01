package net.alphaxe.supplementaries.mixin;

import dev.emi.trinkets.TrinketEntityRenderState;
import dev.emi.trinkets.TrinketFeatureRenderer;
import dev.emi.trinkets.api.SlotReference;
import dev.emi.trinkets.api.SlotType;
import net.alphaxe.supplementaries.client.cosmetic.CosmeticVisibilityManager;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Pair;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

@Mixin(TrinketFeatureRenderer.class)
public abstract class TrinketFeatureRendererMixin {

    @Inject(method = "update", at = @At("TAIL"))
    private static void supplementaries$filterHiddenTrinkets(
            LivingEntity entity,
            LivingEntityRenderState entityState,
            float tickDelta,
            TrinketEntityRenderState state,
            CallbackInfo ci
    ) {
        List<Pair<ItemStack, SlotReference>> visible =
                state.trinkets$getState().stream()
                        .filter(pair -> {
                            SlotReference reference = pair.getRight();
                            SlotType slotType =
                                    reference.inventory().getSlotType();

                            CosmeticVisibilityManager.SlotKey key =
                                    new CosmeticVisibilityManager.SlotKey(
                                            slotType.getGroup(),
                                            slotType.getName(),
                                            reference.index()
                                    );

                            return !CosmeticVisibilityManager.isHidden(
                                    entity.getUuid(), key
                            );
                        })
                        .toList();

        state.trinkets$setState(visible);
    }
}