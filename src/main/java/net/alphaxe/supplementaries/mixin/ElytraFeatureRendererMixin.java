package net.alphaxe.supplementaries.mixin;

import net.alphaxe.supplementaries.client.cosmetic.ICapeElytraRenderState;
import net.minecraft.client.render.entity.feature.ElytraFeatureRenderer;
import net.minecraft.client.render.entity.state.BipedEntityRenderState;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(ElytraFeatureRenderer.class)
public abstract class ElytraFeatureRendererMixin {

    @Redirect(
            method = "render",
            at = @At(
                    value = "FIELD",
                    target = "Lnet/minecraft/client/render/entity/state/BipedEntityRenderState;equippedChestStack:Lnet/minecraft/item/ItemStack;",
                    opcode = Opcodes.GETFIELD
            )
    )
    private ItemStack supplementaries$useCapeElytra(
            BipedEntityRenderState state
    ) {
        ItemStack chestStack = state.equippedChestStack;

        // Vanilla chest Elytra always wins.
        if (chestStack.isOf(Items.ELYTRA)) {
            return chestStack;
        }

        if (state instanceof ICapeElytraRenderState capeState) {
            ItemStack capeStack = capeState.supplementaries$getCapeElytra();

            if (!capeStack.isEmpty()) {
                return capeStack;
            }
        }

        return chestStack;
    }
}