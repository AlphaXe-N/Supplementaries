
package net.alphaxe.supplementaries.mixin;

import net.alphaxe.supplementaries.client.cosmetic.CosmeticVisibilityManager;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.item.HeldItemRenderer;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemDisplayContext;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Arm;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(HeldItemRenderer.class)
public abstract class FirstPersonOffhandMixin {

    @Inject(
            method = "renderItem(Lnet/minecraft/entity/LivingEntity;Lnet/minecraft/item/ItemStack;Lnet/minecraft/item/ItemDisplayContext;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;I)V",
            at = @At("HEAD"),
            cancellable = true
    )
    private void supplementaries$hideFirstPersonOffhand(
            LivingEntity entity,
            ItemStack stack,
            ItemDisplayContext renderMode,
            net.minecraft.client.util.math.MatrixStack matrices,
            net.minecraft.client.render.command.OrderedRenderCommandQueue queue,
            int light,
            CallbackInfo ci
    ) {
        MinecraftClient client = MinecraftClient.getInstance();

        if (client.player == null || entity != client.player) {
            return;
        }

        boolean offhandIsLeft =
                client.player.getMainArm() == Arm.RIGHT;

        boolean renderingOffhand =
                offhandIsLeft
                        ? renderMode == ItemDisplayContext.FIRST_PERSON_LEFT_HAND
                        : renderMode == ItemDisplayContext.FIRST_PERSON_RIGHT_HAND;

        if (!renderingOffhand) {
            return;
        }

        CosmeticVisibilityManager.SlotKey key =
                new CosmeticVisibilityManager.SlotKey(
                        "vanilla_hand",
                        "offhand",
                        0
                );

        if (CosmeticVisibilityManager.isHidden(
                client.player.getUuid(), key
        )) {
            ci.cancel();
        }
    }
}
