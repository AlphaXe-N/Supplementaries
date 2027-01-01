package net.alphaxe.supplementaries.inventory;

import net.minecraft.inventory.Inventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.screen.slot.Slot;
import net.minecraft.util.Identifier;

public class DecorativeArmorSlot extends Slot {

    private final TagKey<Item> acceptedArmor;
    private final Identifier backgroundSprite;

    public DecorativeArmorSlot(
            Inventory inventory,
            int index,
            int x,
            int y,
            TagKey<Item> acceptedArmor,
            Identifier backgroundSprite
    ) {
        super(inventory, index, x, y);
        this.acceptedArmor = acceptedArmor;
        this.backgroundSprite = backgroundSprite;
    }

    @Override
    public Identifier getBackgroundSprite() {
        return backgroundSprite;
    }

    @Override
    public boolean canInsert(ItemStack stack) {
        return stack.isIn(acceptedArmor);
    }

    @Override
    public int getMaxItemCount() {
        return 1;
    }
}