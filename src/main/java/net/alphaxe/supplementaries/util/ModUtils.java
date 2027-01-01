package net.alphaxe.supplementaries.util;

import net.alphaxe.supplementaries.compat.TrinketsCompat;
import net.alphaxe.supplementaries.item.ModItems;
import net.alphaxe.supplementaries.mixin.ServerPlayNetworkHandlerAccessor;
import net.alphaxe.supplementaries.network.ILivingEntityMixin;
import net.alphaxe.supplementaries.network.ModNetworking;
import net.alphaxe.supplementaries.particle.ModParticles;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.advancement.criterion.Criteria;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.tag.DamageTypeTags;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.stat.Stats;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.Heightmap;
import net.minecraft.world.World;
import net.minecraft.world.event.GameEvent;

import java.util.Arrays;
import java.util.stream.IntStream;

public final class ModUtils {

    private ModUtils() {
    }

    public static boolean canProtectFromVoid(LivingEntity entity, DamageSource source) {
        boolean isInVoid = source.isIn(DamageTypeTags.BYPASSES_INVULNERABILITY)
                && entity.getY() < entity.getEntityWorld().getBottomY();

        boolean isAwaitingPosition = entity instanceof ServerPlayerEntity player
                && ((ServerPlayNetworkHandlerAccessor) player.networkHandler)
                .voidtotem$getRequestedTeleportPos() != null;

        return isInVoid && !isAwaitingPosition && hasVoidTotem(entity);
    }

    public static void handleVoidTotem(LivingEntity entity) {
        ItemStack stack = getTotemItemStack(entity);

        if (stack == null) return;

        ItemStack copiedStack = shrinkItemStack(stack, entity);

        if (entity instanceof ServerPlayerEntity player) {

            player.incrementStat(Stats.USED.getOrCreateStat(stack.getItem()));
            Criteria.USED_TOTEM.trigger(player, copiedStack);
            player.emitGameEvent(GameEvent.ITEM_INTERACT_FINISH);
        }

        resetEntityState(entity);
        teleportToSavePosition(entity);
        ModNetworking.sendTotemEffect(copiedStack, entity);
    }

    public static void handleDefaultTotemActivation(LivingEntity entity) {
        ItemStack stack = getTotemItemStack(entity);

        if (stack == null) return;

        ItemStack copiedStack = shrinkItemStack(stack, entity);

        if (entity instanceof ServerPlayerEntity player) {
            player.incrementStat(Stats.USED.getOrCreateStat(stack.getItem()));
            Criteria.USED_TOTEM.trigger(player, new ItemStack(Items.TOTEM_OF_UNDYING));
            entity.emitGameEvent(GameEvent.ITEM_INTERACT_FINISH);
        }

        entity.setHealth(1.0F);
        giveTotemEffects(entity, true);
        ModNetworking.sendTotemEffect(copiedStack, entity);
    }

    public static boolean hasVoidTotem(LivingEntity entity) {
        return getTotemItemStack(entity) != null;
    }

    public static void setLastSaveBlockPos(LivingEntity entity) {
        World world = entity.getEntityWorld();
        BlockPos currentPos = entity.getBlockPos();
        BlockPos lastPos = BlockPos.fromLong(
                ((ILivingEntityMixin) entity).voidtotem$getLastSaveBlockPosAsLong()
        );

        if (isSaveBlockPos(world, currentPos.down())) {
            if (!lastPos.equals(currentPos)
                    || !isSaveBlockPos(world, lastPos.down())) {

                ((ILivingEntityMixin) entity)
                        .voidtotem$setLastSaveBlockPosAsLong(currentPos.asLong());

                ((ILivingEntityMixin) entity)
                        .voidtotem$setLastSaveBlockDim(world.getDimension());
            }
        }
    }

    public static void resetFallDamageImmunity(LivingEntity entity) {
        ILivingEntityMixin data = (ILivingEntityMixin) entity;

        if (!data.voidtotem$isFallDamageImmune()) return;

        boolean canFly = entity instanceof PlayerEntity player
                && (player.getAbilities().flying || player.getAbilities().allowFlying);

        boolean isInWater = entity.isTouchingWater();
        boolean isInCobweb = entity.getEntityWorld()
                .getBlockState(entity.getBlockPos()).isOf(Blocks.COBWEB);

        if (entity instanceof ServerPlayerEntity player) {

        }

        if (canFly || isInCobweb || isInWater) {
            data.voidtotem$setFallDamageImmune(false);
        }
    }

    private static void resetEntityState(LivingEntity entity) {
        entity.stopRiding();
        entity.removeAllPassengers();
        entity.setHealth(1.0F);

        ((ILivingEntityMixin) entity).voidtotem$setFallDamageImmune(true);

        giveTotemEffects(entity, false);
    }

    private static ItemStack shrinkItemStack(ItemStack stack, LivingEntity entity) {
        ItemStack copy = stack.copy();

        if (!(entity instanceof PlayerEntity player && player.isCreative())) {
            stack.decrement(1);
        }

        return copy;
    }

    private static ItemStack getTotemItemStack(LivingEntity entity) {
        // Check hands first
        ItemStack handStack = Arrays.stream(Hand.values())
                .map(entity::getStackInHand)
                .filter(ModUtils::isVoidTotemItem)
                .findFirst()
                .orElse(null);

        if (handStack != null) {
            return handStack;
        }

        // Check Trinkets if installed
        if (FabricLoader.getInstance().isModLoaded("trinkets")) {
            ItemStack trinketStack = TrinketsCompat.getVoidTotem(entity);

            if (!trinketStack.isEmpty()) {
                return trinketStack;
            }
        }

        return null;
    }

    private static ItemStack getTotemFromHands(LivingEntity entity) {
        return Arrays.stream(Hand.values())
                .map(entity::getStackInHand)
                .filter(ModUtils::isVoidTotemItem)
                .findFirst()
                .orElse(null);
    }

    private static void giveTotemEffects(LivingEntity entity, boolean giveFireRes) {
        entity.clearStatusEffects();

        entity.addStatusEffect(new StatusEffectInstance(
                StatusEffects.REGENERATION, 900, 1
        ));

        entity.addStatusEffect(new StatusEffectInstance(
                StatusEffects.ABSORPTION, 100, 1
        ));

        if (giveFireRes) {
            entity.addStatusEffect(new StatusEffectInstance(
                    StatusEffects.FIRE_RESISTANCE, 800, 0
            ));
        }
        if (!giveFireRes) {
            entity.addStatusEffect(new StatusEffectInstance(
                    StatusEffects.SLOW_FALLING, 900, 0
            ));
        }
    }

    private static boolean isVoidTotemItem(ItemStack stack) {
        return stack.isOf(ModItems.VOID_TOTEM);
    }

    private static void teleportToSavePosition(LivingEntity entity) {
        BlockPos lastPos = getNearLastPos(entity);

        if (lastPos != null) {
            entity.requestTeleport(
                    lastPos.getX() + 0.5,
                    lastPos.getY() + 2.0,
                    lastPos.getZ() + 0.5
            );
        } else {
            BlockPos currentPos = entity.getBlockPos();

            entity.requestTeleport(
                    currentPos.getX(),
                    entity.getEntityWorld().getTopY(
                            Heightmap.Type.WORLD_SURFACE,
                            currentPos.getX(),
                            currentPos.getZ()
                    ) + 10,
                    currentPos.getZ()
            );

            if (entity instanceof ServerPlayerEntity player) {

            }
        }
    }

    public static void playActivateAnimation(ItemStack itemStack, int entityId) {
        MinecraftClient client = MinecraftClient.getInstance();
        ClientWorld world = client.world;

        if (world == null) return;

        Entity entity = world.getEntityById(entityId);

        if (entity == null) return;

        client.particleManager.addEmitter(
                entity,
                ModParticles.VOID_TOTEM_PARTICLE,
                30
        );

        world.playSoundClient(
                entity.getX(),
                entity.getY(),
                entity.getZ(),
                SoundEvents.ITEM_TOTEM_USE,
                SoundCategory.PLAYERS,
                1.0F,
                1.0F,
                false
        );

        if (entity == client.player) {
            client.gameRenderer.showFloatingItem(itemStack);
        }
    }

    private static BlockPos getNearLastPos(LivingEntity entity) {
        ILivingEntityMixin data = (ILivingEntityMixin) entity;

        BlockPos lastPos = BlockPos.fromLong(
                data.voidtotem$getLastSaveBlockPosAsLong()
        );

        World world = entity.getEntityWorld();

        if (data.voidtotem$getLastSaveBlockDim() != world.getDimension()) {
            return null;
        }

        return IntStream.range(0, 16)
                .mapToObj(i -> {
                    double x = lastPos.getX()
                            + (entity.getRandom().nextDouble() - 0.5) * 16.0;

                    double y = MathHelper.clamp(
                            lastPos.getY() + entity.getRandom().nextInt(16) - 8,
                            world.getBottomY(),
                            world.getBottomY() + world.getHeight() - 1
                    );

                    double z = lastPos.getZ()
                            + (entity.getRandom().nextDouble() - 0.5) * 16.0;

                    return BlockPos.ofFloored(x, y, z);
                })
                .filter(pos -> {
                    double targetX = pos.getX() + 0.5;
                    double targetY = pos.getY() + 5.0;
                    double targetZ = pos.getZ() + 0.5;

                    return world.isSpaceEmpty(entity,
                            entity.getBoundingBox().offset(
                                    targetX - entity.getX(),
                                    targetY - entity.getY(),
                                    targetZ - entity.getZ()
                            )
                    );
                })
                .findFirst()
                .orElse(null);
    }

    private static boolean isSaveBlockPos(World world, BlockPos pos) {
        return world.getBlockState(pos).isSolidBlock(world, pos);
    }


}