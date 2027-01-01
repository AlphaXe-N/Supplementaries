package net.alphaxe.supplementaries.mixin;

import net.alphaxe.supplementaries.inventory.DecorativeArmorAccess;
import net.alphaxe.supplementaries.inventory.DecorativeArmorInventory;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.inventory.Inventories;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PlayerEntity.class)
public abstract class PlayerEntityMixin implements DecorativeArmorAccess {

    @Unique
    private final DecorativeArmorInventory supplementaries$decorativeArmor =
            new DecorativeArmorInventory();

    @Override
    public DecorativeArmorInventory supplementaries$getDecorativeArmor() {
        return supplementaries$decorativeArmor;
    }

    @Inject(method = "readCustomData", at = @At("TAIL"))
    private void supplementaries$readDecorativeArmor(
            ReadView view,
            CallbackInfo ci
    ) {
        Inventories.readData(
                view.getReadView("SupplementariesDecorativeArmor"),
                supplementaries$decorativeArmor.getHeldStacks()
        );
    }

    @Inject(method = "writeCustomData", at = @At("TAIL"))
    private void supplementaries$writeDecorativeArmor(
            WriteView view,
            CallbackInfo ci
    ) {
        Inventories.writeData(
                view.get("SupplementariesDecorativeArmor"),
                supplementaries$decorativeArmor.getHeldStacks()
        );
    }
}