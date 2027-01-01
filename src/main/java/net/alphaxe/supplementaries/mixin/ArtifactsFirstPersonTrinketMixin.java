package net.alphaxe.supplementaries.mixin;

import dev.emi.trinkets.api.SlotReference;
import dev.emi.trinkets.api.TrinketComponent;
import net.alphaxe.supplementaries.client.cosmetic.CosmeticVisibilityManager;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Pair;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

import java.util.List;

@Pseudo
@Mixin(
        targets = "artifacts.integration.trinkets.TrinketsRenderingHandler",
        remap = false
)
public abstract class ArtifactsFirstPersonTrinketMixin {

    @Redirect(
            method = "lambda$renderArm$0",
            at = @At(
                    value = "INVOKE",
                    target = "Ldev/emi/trinkets/api/TrinketComponent;getAllEquipped()Ljava/util/List;",
                    remap = false
            ),
            remap = false
    )
    private static List<Pair<SlotReference, ItemStack>> supplementaries$filterHiddenTrinkets(
            TrinketComponent component
    ) {
        return component.getAllEquipped().stream()
                .filter(pair -> {
                    SlotReference reference = pair.getLeft();

                    CosmeticVisibilityManager.SlotKey key =
                            new CosmeticVisibilityManager.SlotKey(
                                    reference.inventory().getSlotType().getGroup(),
                                    reference.inventory().getSlotType().getName(),
                                    reference.index()
                            );

                    return !CosmeticVisibilityManager.isHidden(
                            component.getEntity().getUuid(),
                            key
                    );
                })
                .toList();
    }
}