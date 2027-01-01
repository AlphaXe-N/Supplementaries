package net.alphaxe.supplementaries.mixin;

import net.alphaxe.supplementaries.client.cosmetic.DecorativeArmorRenderHelper;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.PlayerLikeEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.client.render.entity.PlayerEntityRenderer;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PlayerEntityRenderer.class)
public abstract class PlayerEntityRendererMixin {

    @Inject(
            method = "updateRenderState",
            at = @At("TAIL")
    )
    private void supplementaries$replaceDecorativeArmor(
            PlayerLikeEntity entity,
            PlayerEntityRenderState state,
            float tickProgress,
            CallbackInfo ci
    ) {
        if (!(entity instanceof PlayerEntity player)) {
            return;
        }

        ItemStack helmet = DecorativeArmorRenderHelper.getReplacement(
                player, EquipmentSlot.HEAD
        );

        ItemStack chestplate = DecorativeArmorRenderHelper.getReplacement(
                player, EquipmentSlot.CHEST
        );

        ItemStack leggings = DecorativeArmorRenderHelper.getReplacement(
                player, EquipmentSlot.LEGS
        );

        ItemStack boots = DecorativeArmorRenderHelper.getReplacement(
                player, EquipmentSlot.FEET
        );

        if (helmet != null) {
            state.equippedHeadStack = helmet;
        }

        if (chestplate != null) {
            state.equippedChestStack = chestplate;
        }

        if (leggings != null) {
            state.equippedLegsStack = leggings;
        }

        if (boots != null) {
            state.equippedFeetStack = boots;
        }
    }
}