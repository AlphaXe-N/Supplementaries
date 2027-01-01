package net.alphaxe.supplementaries.entity.custom;

import net.alphaxe.supplementaries.item.ModItems;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.decoration.ItemFrameEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.World;

public class GlowGlassItemFrameEntity extends ItemFrameEntity {

    public GlowGlassItemFrameEntity(EntityType<? extends GlowGlassItemFrameEntity> type, World world) {
        super(type, world);
    }

    public GlowGlassItemFrameEntity(
            EntityType<? extends GlowGlassItemFrameEntity> type,
            World world,
            BlockPos pos,
            Direction facing
    ) {
        super(type, world, pos, facing);
    }

    @Override
    protected ItemStack getAsItemStack() {
        return new ItemStack(ModItems.GLOW_GLASS_ITEM_FRAME);
    }
}