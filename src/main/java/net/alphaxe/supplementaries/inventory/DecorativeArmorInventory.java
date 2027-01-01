package net.alphaxe.supplementaries.inventory;

import net.minecraft.inventory.SimpleInventory;

public class DecorativeArmorInventory extends SimpleInventory {

    public static final int HELMET = 0;
    public static final int CHESTPLATE = 1;
    public static final int LEGGINGS = 2;
    public static final int BOOTS = 3;

    public DecorativeArmorInventory() {
        super(4);
    }
}