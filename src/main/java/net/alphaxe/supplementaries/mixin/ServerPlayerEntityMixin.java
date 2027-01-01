package net.alphaxe.supplementaries.mixin;

import net.alphaxe.supplementaries.inventory.DecorativeArmorAccess;
import net.alphaxe.supplementaries.inventory.DecorativeArmorInventory;
import net.alphaxe.supplementaries.network.ModNetworking;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.network.ServerPlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ServerPlayerEntity.class)
public abstract class ServerPlayerEntityMixin {

    @Inject(method = "copyFrom", at = @At("TAIL"))
    private void supplementaries$copyDecorativeArmor(
            ServerPlayerEntity oldPlayer,
            boolean alive,
            CallbackInfo ci
    ) {
        ServerPlayerEntity newPlayer =
                (ServerPlayerEntity) (Object) this;

        DecorativeArmorInventory oldInventory =
                ((DecorativeArmorAccess) oldPlayer)
                        .supplementaries$getDecorativeArmor();

        DecorativeArmorInventory newInventory =
                ((DecorativeArmorAccess) newPlayer)
                        .supplementaries$getDecorativeArmor();

        for (int i = 0; i < 4; i++) {
            newInventory.setStack(i, oldInventory.getStack(i).copy());
        }

        ModNetworking.syncDecorativeArmorToOwner(newPlayer);
    }
}