
package net.alphaxe.supplementaries.block;

import net.minecraft.block.BlockSetType;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.sound.SoundEvents;

public class ModBlockSetType {
    public static final BlockSetType GLASS = new BlockSetType(
            "glass",
            true,
            true,
            true,
            BlockSetType.ActivationRule.EVERYTHING,
            BlockSoundGroup.GLASS,
            SoundEvents.BLOCK_COPPER_DOOR_CLOSE,
            SoundEvents.BLOCK_COPPER_DOOR_OPEN,
            SoundEvents.BLOCK_COPPER_TRAPDOOR_CLOSE,
            SoundEvents.BLOCK_COPPER_TRAPDOOR_OPEN,
            SoundEvents.BLOCK_METAL_PRESSURE_PLATE_CLICK_OFF,
            SoundEvents.BLOCK_METAL_PRESSURE_PLATE_CLICK_ON,
            SoundEvents.BLOCK_STONE_BUTTON_CLICK_OFF,
            SoundEvents.BLOCK_STONE_BUTTON_CLICK_ON
    );
}
