package net.alphaxe.supplementaries.client.cosmetic;

import net.alphaxe.supplementaries.inventory.DecorativeArmorSlot;
import net.alphaxe.supplementaries.network.DecorativeArmorSyncPayload;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ingame.CreativeInventoryScreen.CreativeSlot;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Identifier;

public class CreativeDecorativeArmorSlot extends CreativeSlot {

    private final DecorativeArmorSlot original;

    public CreativeDecorativeArmorSlot(
            DecorativeArmorSlot original,
            int index,
            int x,
            int y
    ) {
        super(original, index, x, y);
        this.original = original;
    }

    public DecorativeArmorSlot supplementaries$getOriginal() {
        return original;
    }

    @Override
    public Identifier getBackgroundSprite() {
        return original.getBackgroundSprite();
    }

    @Override
    public void setStack(ItemStack stack, ItemStack previousStack) {
        super.setStack(stack, previousStack);
        supplementaries$sync();
    }

    @Override
    public void setStackNoCallbacks(ItemStack stack) {
        super.setStackNoCallbacks(stack);
        supplementaries$sync();
    }

    @Override
    public ItemStack takeStack(int amount) {
        ItemStack result = super.takeStack(amount);
        supplementaries$sync();
        return result;
    }

    private void supplementaries$sync() {
        MinecraftClient client = MinecraftClient.getInstance();

        if (client.player == null || client.getNetworkHandler() == null) {
            return;
        }

        ClientPlayNetworking.send(
                new DecorativeArmorSyncPayload(
                        original.getIndex(),
                        original.getStack().copy()
                )
        );
    }
}