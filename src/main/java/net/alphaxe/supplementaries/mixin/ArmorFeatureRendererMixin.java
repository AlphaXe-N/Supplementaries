package net.alphaxe.supplementaries.mixin;

import net.alphaxe.supplementaries.client.cosmetic.CosmeticVisibilityManager;
import net.alphaxe.supplementaries.client.cosmetic.DecorativeArmorRenderHelper;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.entity.feature.ArmorFeatureRenderer;
import net.minecraft.client.render.entity.state.BipedEntityRenderState;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ArmorFeatureRenderer.class)
public abstract class ArmorFeatureRendererMixin {

    @Inject(
            method = "renderArmor",
            at = @At("HEAD"),
            cancellable = true
    )
    private void supplementaries$hideVanillaArmor(
            MatrixStack matrices,
            OrderedRenderCommandQueue queue,
            ItemStack stack,
            EquipmentSlot slot,
            int light,
            BipedEntityRenderState state,
            CallbackInfo ci
    ) {
        if (!(state instanceof PlayerEntityRenderState playerState)) {
            return;
        }

        MinecraftClient client = MinecraftClient.getInstance();

        if (client.world == null) return;

        if (!(client.world.getEntityById(playerState.id)
                instanceof PlayerEntity player)) {
            return;
        }

        // A visible decorative item takes priority over vanilla visibility.
        if (DecorativeArmorRenderHelper.getReplacement(player, slot) != null) {
            return;
        }

        String slotName = switch (slot) {
            case HEAD -> "helmet";
            case CHEST -> "chestplate";
            case LEGS -> "leggings";
            case FEET -> "boots";
            default -> null;
        };

        if (slotName == null) return;

        CosmeticVisibilityManager.SlotKey key =
                new CosmeticVisibilityManager.SlotKey(
                        "vanilla_armor",
                        slotName,
                        0
                );

        if (CosmeticVisibilityManager.isHidden(
                player.getUuid(), key
        )) {
            ci.cancel();
        }
    }
}