package net.alphaxe.supplementaries.mixin;

import dev.emi.trinkets.api.TrinketInventory;
import dev.emi.trinkets.api.TrinketsApi;
import net.alphaxe.supplementaries.Supplementaries;
import net.alphaxe.supplementaries.network.ILivingEntityMixin;
import net.alphaxe.supplementaries.util.ModUtils;
import net.minecraft.advancement.criterion.Criteria;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.DeathProtectionComponent;
import net.minecraft.entity.EntityStatuses;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.tag.DamageTypeTags;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.stat.Stats;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.world.dimension.DimensionType;
import net.minecraft.world.event.GameEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Stream;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin implements ILivingEntityMixin {

    @Unique
    private boolean voidtotem$isFallDamageImmune;

    @Unique
    private long voidtotem$lastSaveBlockPos;

    @Unique
    private DimensionType voidtotem$lastSaveBlockDim;

    @Inject(
            method = "tryUseDeathProtector",
            at = @At("HEAD"),
            cancellable = true
    )
    private void voidtotem$checkTotemDeathProtection(
            DamageSource source,
            CallbackInfoReturnable<Boolean> cir
    ) {
        LivingEntity entity = (LivingEntity) (Object) this;

        if (ModUtils.canProtectFromVoid(entity, source)) {
            ModUtils.handleVoidTotem(entity);
            cir.setReturnValue(true);
        } else if (!source.isIn(DamageTypeTags.BYPASSES_INVULNERABILITY)
                && ModUtils.hasVoidTotem(entity)) {
            ModUtils.handleDefaultTotemActivation(entity);
            cir.setReturnValue(true);
        }
    }

    @Inject(
            method = "tryUseDeathProtector",
            at = @At("RETURN"),
            cancellable = true
    )
    private void supplementaries$useTrinketTotem(
            DamageSource source,
            CallbackInfoReturnable<Boolean> cir
    ) {
        // Another totem has already activated.
        if (cir.getReturnValueZ()) return;

        if (source.isIn(DamageTypeTags.BYPASSES_INVULNERABILITY)) return;

        LivingEntity entity = (LivingEntity) (Object) this;

        if (entity.getEntityWorld().isClient()) return;

        ItemStack totem = supplementaries$findTrinketTotem(entity);
        if (totem == null) return;

        DeathProtectionComponent protection = Objects.requireNonNull(
                totem.get(DataComponentTypes.DEATH_PROTECTION)
        );

        ItemStack copy = totem.copy();
        totem.decrement(1);

        if (entity instanceof ServerPlayerEntity player) {
            player.incrementStat(
                    Stats.USED.getOrCreateStat(copy.getItem())
            );

            Criteria.USED_TOTEM.trigger(player, copy);
        }

        entity.setHealth(1.0F);

        protection.applyDeathEffects(copy, entity);

        entity.getEntityWorld().sendEntityStatus(
                entity,
                EntityStatuses.USE_TOTEM_OF_UNDYING
        );

        entity.emitGameEvent(GameEvent.ITEM_INTERACT_FINISH);

        cir.setReturnValue(true);
    }

    @Inject(
            method = "canGlide",
            at = @At("RETURN"),
            cancellable = true
    )
    private void supplementaries$allowCapeElytra(
            CallbackInfoReturnable<Boolean> cir
    ) {
        if (cir.getReturnValueZ()) return;

        LivingEntity entity = (LivingEntity) (Object) this;

        // Preserve vanilla's gliding restrictions.
        if (entity.isOnGround()
                || entity.hasVehicle()
                || entity.hasStatusEffect(StatusEffects.LEVITATION)) {
            return;
        }

        ItemStack elytra = supplementaries$getCapeElytra();

        if (!elytra.isEmpty()
                && LivingEntity.canGlideWith(elytra, EquipmentSlot.CHEST)) {
            cir.setReturnValue(true);
        }
    }

    @Redirect(
            method = "tickGliding",
            at = @At(
                    value = "INVOKE",
                    target = "Ljava/util/stream/Stream;toList()Ljava/util/List;"
            )
    )
    private List<EquipmentSlot> supplementaries$includeCapeElytra(
            Stream<EquipmentSlot> stream
    ) {
        List<EquipmentSlot> slots = stream.toList();

        ItemStack capeElytra = supplementaries$getCapeElytra();

        if (!capeElytra.isEmpty()
                && LivingEntity.canGlideWith(capeElytra, EquipmentSlot.CHEST)
                && !slots.contains(EquipmentSlot.CHEST)) {

            slots = new ArrayList<>(slots);
            slots.add(EquipmentSlot.CHEST);
        }

        return slots;
    }

    @Redirect(
            method = "tickGliding",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/item/ItemStack;damage(ILnet/minecraft/entity/LivingEntity;Lnet/minecraft/entity/EquipmentSlot;)V"
            )
    )
    private void supplementaries$damageCapeElytra(
            ItemStack originalStack,
            int amount,
            LivingEntity entity,
            EquipmentSlot slot
    ) {
        if (slot == EquipmentSlot.CHEST
                && !LivingEntity.canGlideWith(originalStack, slot)) {

            ItemStack capeElytra = supplementaries$getCapeElytra();

            if (!capeElytra.isEmpty()
                    && LivingEntity.canGlideWith(capeElytra, slot)) {
                capeElytra.damage(amount, entity, slot);
                return;
            }
        }

        originalStack.damage(amount, entity, slot);
    }

    @Unique
    private ItemStack supplementaries$getCapeElytra() {
        LivingEntity entity = (LivingEntity) (Object) this;

        var component = TrinketsApi.getTrinketComponent(entity);
        if (component.isEmpty()) return ItemStack.EMPTY;

        for (Map<String, TrinketInventory> group
                : component.get().getInventory().values()) {

            TrinketInventory cape = group.get("cape");
            if (cape == null) continue;

            for (int i = 0; i < cape.size(); i++) {
                ItemStack stack = cape.getStack(i);

                if (stack.isOf(Items.ELYTRA)) {
                    return stack;
                }
            }
        }

        return ItemStack.EMPTY;
    }


    private static ItemStack supplementaries$findTrinketTotem(
            LivingEntity entity
    ) {
        var component = TrinketsApi.getTrinketComponent(entity);

        if (component.isEmpty()) return null;

        for (Map<String, TrinketInventory> group
                : component.get().getInventory().values()) {

            for (TrinketInventory inventory : group.values()) {
                for (int i = 0; i < inventory.size(); i++) {
                    ItemStack stack = inventory.getStack(i);

                    if (stack.isOf(Items.TOTEM_OF_UNDYING)) {
                        return stack;
                    }
                }
            }
        }

        return null;
    }

    @Inject(method = "handleFallDamage", at = @At("HEAD"), cancellable = true)
    private void voidtotem$causeFallDamage(
            double fallDistance,
            float damageMultiplier,
            DamageSource damageSource,
            CallbackInfoReturnable<Boolean> cir
    ) {
        LivingEntity entity = (LivingEntity) (Object) this;

        if (voidtotem$isFallDamageImmune) {
            if (entity instanceof ServerPlayerEntity player) {


            }

            voidtotem$setFallDamageImmune(false);
            cir.setReturnValue(false);
        }
    }

    @Inject(method = "tick", at = @At("TAIL"))
    private void voidtotem$tick(CallbackInfo ci) {
        LivingEntity entity = (LivingEntity) (Object) this;

        ModUtils.setLastSaveBlockPos(entity);
        ModUtils.resetFallDamageImmunity(entity);
    }

    @Inject(method = "readCustomData", at = @At("TAIL"))
    private void voidtotem$readNbt(ReadView view, CallbackInfo ci) {
        ILivingEntityMixin self = (ILivingEntityMixin) this;

        self.voidtotem$setFallDamageImmune(
                view.getBoolean(Supplementaries.IS_FALL_DAMAGE_IMMUNE, false)
        );

        self.voidtotem$setLastSaveBlockPosAsLong(
                view.getLong(Supplementaries.LAST_SAVE_BLOCK_POS, -1L)
        );
    }

    @Inject(method = "writeCustomData", at = @At("TAIL"))
    private void voidtotem$writeNbt(WriteView view, CallbackInfo ci) {
        ILivingEntityMixin self = (ILivingEntityMixin) this;

        view.putBoolean(
                Supplementaries.IS_FALL_DAMAGE_IMMUNE,
                self.voidtotem$isFallDamageImmune()
        );

        view.putLong(
                Supplementaries.LAST_SAVE_BLOCK_POS,
                self.voidtotem$getLastSaveBlockPosAsLong()
        );
    }

    @Override
    public boolean voidtotem$isFallDamageImmune() {
        return voidtotem$isFallDamageImmune;
    }

    @Override
    public void voidtotem$setFallDamageImmune(boolean immune) {
        voidtotem$isFallDamageImmune = immune;
    }

    @Override
    public long voidtotem$getLastSaveBlockPosAsLong() {
        return voidtotem$lastSaveBlockPos;
    }

    @Override
    public void voidtotem$setLastSaveBlockPosAsLong(long pos) {
        voidtotem$lastSaveBlockPos = pos;
    }

    @Override
    public DimensionType voidtotem$getLastSaveBlockDim() {
        return voidtotem$lastSaveBlockDim;
    }

    @Override
    public void voidtotem$setLastSaveBlockDim(DimensionType dimensionType) {
        voidtotem$lastSaveBlockDim = dimensionType;
    }
}