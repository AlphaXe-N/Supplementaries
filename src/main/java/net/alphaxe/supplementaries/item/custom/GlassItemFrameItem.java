
package net.alphaxe.supplementaries.item.custom;

import net.alphaxe.supplementaries.entity.ModEntities;
import net.alphaxe.supplementaries.entity.custom.GlassItemFrameEntity;
import net.alphaxe.supplementaries.entity.custom.GlowGlassItemFrameEntity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.decoration.ItemFrameEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemFrameItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemUsageContext;
import net.minecraft.util.ActionResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.World;
import net.minecraft.world.event.GameEvent;

public class GlassItemFrameItem extends ItemFrameItem {

    private final EntityType<? extends ItemFrameEntity> frameType;

    public GlassItemFrameItem(
            Item.Settings settings,
            EntityType<? extends ItemFrameEntity> frameType
    ) {
        super(frameType, settings);
        this.frameType = frameType;
    }

    @Override
    public ActionResult useOnBlock(ItemUsageContext context) {
        BlockPos targetPos = context.getBlockPos().offset(context.getSide());
        Direction direction = context.getSide();

        PlayerEntity player = context.getPlayer();
        ItemStack stack = context.getStack();
        World world = context.getWorld();

        if (player != null &&
                !this.canPlaceOn(player, direction, stack, targetPos)) {
            return ActionResult.FAIL;
        }

        ItemFrameEntity frame;

        if (frameType == ModEntities.GLOW_GLASS_ITEM_FRAME) {
            frame = new GlowGlassItemFrameEntity(
                    ModEntities.GLOW_GLASS_ITEM_FRAME,
                    world,
                    targetPos,
                    direction
            );
        } else {
            frame = new GlassItemFrameEntity(
                    ModEntities.GLASS_ITEM_FRAME,
                    world,
                    targetPos,
                    direction
            );
        }

        EntityType.copier(world, stack, player).accept(frame);

        if (frame.canStayAttached()) {
            if (!world.isClient()) {
                frame.onPlace();

                world.emitGameEvent(
                        player,
                        GameEvent.ENTITY_PLACE,
                        frame.getEntityPos()
                );

                world.spawnEntity(frame);
            }

            stack.decrement(1);
            return ActionResult.SUCCESS;
        }

        return ActionResult.CONSUME;
    }
}
