package net.alphaxe.supplementaries.mixin;

import net.alphaxe.supplementaries.client.cosmetic.ICapeElytraRenderState;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(PlayerEntityRenderState.class)
public abstract class PlayerEntityRenderStateMixin
        implements ICapeElytraRenderState {

    @Unique
    private ItemStack supplementaries$capeElytra = ItemStack.EMPTY;

    @Override
    public ItemStack supplementaries$getCapeElytra() {
        return supplementaries$capeElytra;
    }

    @Override
    public void supplementaries$setCapeElytra(ItemStack stack) {
        supplementaries$capeElytra = stack;
    }
}