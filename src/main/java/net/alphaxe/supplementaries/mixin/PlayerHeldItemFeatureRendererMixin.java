package net.alphaxe.supplementaries.mixin;

import net.alphaxe.supplementaries.client.cosmetic.CosmeticVisibilityManager;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.feature.PlayerHeldItemFeatureRenderer;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.render.item.ItemRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Arm;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PlayerHeldItemFeatureRenderer.class)
public abstract class PlayerHeldItemFeatureRendererMixin {

    @Inject(
            method = "renderItem",
            at = @At("HEAD"),
            cancellable = true
    )
    private void supplementaries$hideOffhand(
            PlayerEntityRenderState state,
            ItemRenderState itemRenderState,
            ItemStack stack,
            Arm arm,
            MatrixStack matrices,
            OrderedRenderCommandQueue queue,
            int light,
            CallbackInfo ci
    ) {
        // The arm opposite the player's main arm is their offhand.
        if (arm == state.mainArm) return;

        MinecraftClient client = MinecraftClient.getInstance();

        if (client.world == null) return;

        if (!(client.world.getEntityById(state.id)
                instanceof PlayerEntity player)) {
            return;
        }

        CosmeticVisibilityManager.SlotKey key =
                new CosmeticVisibilityManager.SlotKey(
                        "vanilla_hand",
                        "offhand",
                        0
                );

        if (CosmeticVisibilityManager.isHidden(
                player.getUuid(), key
        )) {
            ci.cancel();
        }
    }
}