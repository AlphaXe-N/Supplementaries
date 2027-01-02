
package net.alphaxe.supplementaries.entity.dragon;

import net.alphaxe.supplementaries.Supplementaries;
import net.alphaxe.supplementaries.block.ModBlocks;
import net.alphaxe.supplementaries.block.dragon.HatchableEggBlock;
import net.alphaxe.supplementaries.block.entity.custom.HatchableEggBlockEntity;
import net.alphaxe.supplementaries.entity.dragon.abilities.Ability;
import net.alphaxe.supplementaries.entity.dragon.ai.DragonBreedGoal;
import net.alphaxe.supplementaries.entity.dragon.ai.DragonFollowOwnerGoal;
import net.alphaxe.supplementaries.entity.dragon.ai.DragonMoveController;
import net.alphaxe.supplementaries.sound.ModSounds;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricTrackedDataRegistry;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.entity.*;
import net.minecraft.entity.ai.goal.*;
import net.minecraft.entity.ai.pathing.BirdNavigation;
import net.minecraft.entity.ai.pathing.MobNavigation;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandler;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.entity.passive.PassiveEntity;
import net.minecraft.entity.passive.TameableEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class TameableDragon extends TameableEntity {

    // =========================================================
    // BASE ATTRIBUTES
    // =========================================================

    public static final double BASE_SPEED_GROUND = 0.3;
    public static final double BASE_SPEED_FLYING = 0.32;
    public static final double BASE_DAMAGE = 8;
    public static final double BASE_HEALTH = 60;
    public static final double BASE_FOLLOW_RANGE = 16;
    public static final double BASE_KB_RESISTANCE = 1;

    public static final int BASE_REPRO_LIMIT = 2;

    public static final float BASE_SIZE_MODIFIER = 1.0F;

    // =========================================================
    // OTHER CONSTANTS
    // =========================================================

    private static final TrackedDataHandler<Optional<RegistryEntry<DragonBreed>>>
            DRAGON_BREED_HANDLER =
            TrackedDataHandler.create(
                    PacketCodecs.registryEntry(DragonBreed.REGISTRY_KEY)
                            .collect(PacketCodecs::optional)
            );

    static {
        FabricTrackedDataRegistry.register(
                Identifier.of(Supplementaries.MOD_ID, "dragon_breed"),
                DRAGON_BREED_HANDLER
        );
    }

    private static final TrackedData<Optional<RegistryEntry<DragonBreed>>> DATA_BREED =
            DataTracker.registerData(
                    TameableDragon.class,
                    DRAGON_BREED_HANDLER
            );

    public static final int GROUND_CLEARANCE_THRESHOLD = 3;

    public static final String NBT_BREED = "Breed";

    private static final String NBT_SADDLED = "Saddle";
    private static final String NBT_REPRO_COUNT = "ReproCount";
    // =========================================================
    // ENTITY STATE
    // =========================================================

    private final List<Ability> abilities = new ArrayList<>();

    private int reproductionCount;
    private boolean riderDescending;

    private boolean flying;
    private boolean nearGround;

    // =========================================================
    // NAVIGATION
    // =========================================================

    private final MobNavigation groundNavigation;
    private final BirdNavigation flyingNavigation;

    // =========================================================
    // CONSTRUCTOR
    // =========================================================

    private void updateAgeProperties() {
        setBreedingAge(dataTracker.get(DATA_AGE));

        updateAgeProgress();
        calculateDimensions();
        getAttributeInstance(EntityAttributes.STEP_HEIGHT)
                .setBaseValue(Math.max(2.0F * getAgeProgress(), 1.0F));

        if (!getEntityWorld().isClient()) {
            float healthFraction = getHealthFraction();

            double modifierValue =
                    -(1.0D - Math.max(getAgeProgress(), 0.1F));

            EntityAttributeModifier modifier =
                    new EntityAttributeModifier(
                            AGE_ATTRIBUTE_MODIFIER_ID,
                            modifierValue,
                            EntityAttributeModifier.Operation.ADD_MULTIPLIED_BASE
                    );

            getAttributeInstance(EntityAttributes.MAX_HEALTH)
                    .overwritePersistentModifier(modifier);

            getAttributeInstance(EntityAttributes.ATTACK_DAMAGE)
                    .updateModifier(modifier);

            setHealth(healthFraction * getMaxHealth());
        }
    }

    @Override
    public boolean isBreedingItem(ItemStack stack) {
        DragonBreed breed = getBreed();

        return breed != null && stack.isIn(breed.breedingItems());
    }

    // =========================================================
// DAMAGE AND DEATH
// =========================================================

    public void setRiderDescending(boolean descending) {
        this.riderDescending = descending;
    }

    public boolean isRiderDescending() {
        return riderDescending;
    }

    @Override
    public boolean handleFallDamage(
            double fallDistance,
            float damagePerDistance,
            DamageSource damageSource
    ) {
        // Dragons capable of flight are immune to fall damage.
        return !canFly()
                && super.handleFallDamage(
                fallDistance,
                damagePerDistance,
                damageSource
        );
    }

    @Override
    public boolean isInvulnerableTo(
            ServerWorld world,
            DamageSource source
    ) {
        // Prevent a dragon from damaging itself or its passengers.
        if (source.getAttacker() == this
                || (source.getAttacker() != null
                && hasPassenger(source.getAttacker()))) {
            return true;
        }

        // Apply breed-specific damage immunities.
        DragonBreed breed = getBreed();

        if (breed != null
                && breed.immunities().contains(
                source.getTypeRegistryEntry()
        )) {
            return true;
        }

        return super.isInvulnerableTo(world, source);
    }



    @Override
    public int getMinAmbientSoundDelay() {
        return 240;
    }

    @Override
    public float getSoundPitch() {
        return 2.0F - getAgeScale();
    }


    @Override
    protected float getSoundVolume() {
        return getAgeScale();
    }

    @Override
    public void playAmbientSound() {
        // The breed may not be initialized during entity construction.
        if (getBreed() != null) {
            super.playAmbientSound();
        }
    }

    @Override
    public void onDeath(DamageSource damageSource) {
        removeAllPassengers();
        setVelocity(Vec3d.ZERO);
        super.onDeath(damageSource);
    }

    private double lastAbilityX;
    private double lastAbilityY;
    private double lastAbilityZ;
    private boolean abilityPositionInitialized;
    // =========================================================
// FLIGHT STATE
// =========================================================

    // =========================================================
// DRAGON SOUNDS
// =========================================================

    @Override
    protected SoundEvent getAmbientSound() {
        DragonBreed breed = getBreed();

        if (breed != null && breed.ambientSound().isPresent()) {
            return breed.ambientSound().get().value();
        }

        return ModSounds.DRAGON_AMBIENT;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.ENTITY_ENDER_DRAGON_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return ModSounds.DRAGON_DEATH;
    }

    @Override
    protected void playStepSound(BlockPos pos, BlockState state) {
        if (!isTouchingWater()) {
            playSound(
                    ModSounds.DRAGON_STEP,
                    0.5F,
                    0.8F + getRandom().nextFloat() * 0.4F
            );
        }
    }

    public SoundEvent getWingsSound() {
        return SoundEvents.ENTITY_ENDER_DRAGON_FLAP;
    }

    public RegistryEntry.Reference<SoundEvent> getAttackSound() {
        return SoundEvents.ENTITY_GENERIC_EAT;
    }

    private void updateNearGround() {
        double clearance = GROUND_CLEARANCE_THRESHOLD * getAgeScale();

        Box clearanceBox = new Box(
                getX() - 0.1,
                getY() - clearance,
                getZ() - 0.1,
                getX() + 0.1,
                getY(),
                getZ() + 0.1
        );

        nearGround = isOnGround()
                || !getEntityWorld().isSpaceEmpty(this, clearanceBox);
    }

    public boolean shouldFly() {
        if (isFlying()) {
            return !isOnGround();
        }

        return canFly() && !isTouchingWater() && !isNearGround();
    }

    private void updateFlightState() {
        boolean shouldFly = shouldFly();

        if (shouldFly == isFlying()) {
            return;
        }

        setFlying(shouldFly);

        if (!getEntityWorld().isClient()) {
            setNavigation(shouldFly);
        }
    }

    private void updateMovementAbilities() {
        if (getEntityWorld().isClient()) {
            return;
        }

        if (!abilityPositionInitialized) {
            lastAbilityX = getX();
            lastAbilityY = getY();
            lastAbilityZ = getZ();
            abilityPositionInitialized = true;
            return;
        }

        double dx = getX() - lastAbilityX;
        double dy = getY() - lastAbilityY;
        double dz = getZ() - lastAbilityZ;

        double movementSquared = dx * dx + dy * dy + dz * dz;

        lastAbilityX = getX();
        lastAbilityY = getY();
        lastAbilityZ = getZ();

        if (movementSquared < 0.0025D) {
            return;
        }

        for (Ability ability : getAbilities()) {
            ability.onMove(this);
        }
    }

// =========================================================
// DRAGON TICKING
// =========================================================

    @Override
    public void tick() {
        super.tick();

        if (getEntityWorld().isClient()) {
            // Vanilla does not continuously advance the dragon's age client-side.
            int age = getBreedingAge();

            if (age < 0) {
                setBreedingAge(age + 1);
            } else if (age > 0) {
                setBreedingAge(age - 1);
            }
        } else {
            // Periodically synchronize the age to clients.
            if (!isAdult() && age % AGE_UPDATE_INTERVAL == 0) {
                dataTracker.set(DATA_AGE, getBreedingAge());
            }

            if (isAlive() && getRandom().nextFloat() < 0.001F) {
                heal(1.0F);
            }
        }

        updateAgeProgress();
        updateNearGround();
        updateFlightState();

        for (Ability ability : getAbilities()) {
            ability.tick(this);
        }

        updateMovementAbilities();
    }


    @Override
    public ActionResult interactMob(PlayerEntity player, Hand hand) {
        ItemStack stack = player.getStackInHand(hand);
        DragonBreed breed = getBreed();

        // Taming
        if (!isTamed()) {
            if (breed == null || !stack.isIn(breed.tamingItems())) {
                return ActionResult.PASS;
            }

            if (!getEntityWorld().isClient()) {
                if (!player.isCreative()) {
                    stack.decrement(1);
                }

                if (getRandom().nextInt(5) == 0) {
                    setTamedBy(player);
                    setSitting(true);
                    getEntityWorld().sendEntityStatus(this, (byte) 7);
                } else {
                    getEntityWorld().sendEntityStatus(this, (byte) 6);
                }
            }

            return ActionResult.SUCCESS;
        }

        // Only the owner can manage or ride their dragon.
        if (!isOwner(player)) {
            return ActionResult.PASS;
        }

        // Feeding and healing
        if (getHealth() < getMaxHealth()
                && stack.isIn(ItemTags.MEAT)) {

            if (!getEntityWorld().isClient()) {
                heal(4.0F);

                playSound(
                        SoundEvents.ENTITY_GENERIC_EAT.value(),
                        0.7F,
                        1.0F
                );


                if (!player.isCreative()) {
                    stack.decrement(1);
                }
            }

            return ActionResult.SUCCESS;
        }

        // Saddling
        if (!isSaddled() && stack.isOf(Items.SADDLE)) {
            if (!getEntityWorld().isClient()) {
                if (!player.isCreative()) {
                    stack.decrement(1);
                }

                setSaddled(true);
                getEntityWorld().playSound(
                        null,
                        getX(), getY(), getZ(),
                        SoundEvents.ENTITY_HORSE_SADDLE,
                        SoundCategory.NEUTRAL,
                        0.5F,
                        1.0F
                );
            }

            return ActionResult.SUCCESS;
        }
// Recover saddle with shears
        if (isSaddled() && stack.isOf(Items.SHEARS)) {
            if (!getEntityWorld().isClient()) {
                getEntityWorld().spawnEntity(
                        new ItemEntity(
                                getEntityWorld(),
                                getX(),
                                getY(),
                                getZ(),
                                new ItemStack(Items.SADDLE)
                        )
                );
                setSaddled(false);

                playSound(SoundEvents.ENTITY_SHEEP_SHEAR, 1.0F, 1.0F);
            }

            return ActionResult.SUCCESS;
        }

        // Sit / stand
        if (player.isSneaking() || stack.isOf(Items.BONE)) {
            if (!getEntityWorld().isClient()) {
                boolean sitting = !isSitting();

                setSitting(sitting);

                if (sitting) {
                    getNavigation().stop();
                    setTarget(null);
                }
            }

            return ActionResult.SUCCESS;
        }

        // Mounting
        if (isSaddled() && !isHatchling() && stack.isEmpty()) {
            if (!getEntityWorld().isClient()) {
                getNavigation().stop();
                setTarget(null);
                player.startRiding(this);
            }

            setSitting(false);
            setInSittingPose(false);

            return ActionResult.SUCCESS;
        }

        return super.interactMob(player, hand);
    }

// =========================================================
// RIDING AND FLIGHT CONTROLS
// =========================================================

    @Override
    @Nullable
    public LivingEntity getControllingPassenger() {
        return getFirstPassenger() instanceof PlayerEntity player
                && isOwner(player)
                ? player
                : null;
    }

    @Override
    protected void tickControlled(
            PlayerEntity controllingPlayer,
            Vec3d movementInput
    ) {
        super.tickControlled(controllingPlayer, movementInput);

        // Follow the rider's direction.
        float targetYaw = controllingPlayer.getYaw();

        setYaw(MathHelper.lerpAngleDegrees(
                0.35F,
                getYaw(),
                targetYaw
        ));

        // Allow the rider's view to influence the dragon's pitch.
        setPitch(controllingPlayer.getPitch() * 0.68F);

        bodyYaw = getYaw();
        headYaw = getYaw();

        // Upward movement can initiate takeoff.
        if (!isFlying() && canFly() && movementInput.y > 0.1D) {
            liftOff();
        }
    }

    @Override
    protected Vec3d getControlledMovementInput(
            PlayerEntity controllingPlayer,
            Vec3d movementInput
    ) {
        Vec3d input = super.getControlledMovementInput(
                controllingPlayer,
                movementInput
        );

        if (!isFlying()) {
            return input;
        }

        // Looking upward makes the dragon ascend;
        // looking downward makes it descend.
        double vertical;

        if (controllingPlayer.isJumping()) {
            vertical = 1.0D;
        } else if (isRiderDescending()) {
            vertical = -1.0D;
        } else {
            vertical = MathHelper.clamp(
                    -controllingPlayer.getPitch() / 90.0D,
                    -1.0D,
                    1.0D
            );
        }

        return new Vec3d(
                input.x,
                vertical,
                input.z
        );
    }

    @Override
    public void travel(Vec3d movementInput) {
        if (isFlying() && getControllingPassenger() != null) {
            travelFlying(
                    movementInput,
                    (float) getAttributeValue(
                            EntityAttributes.FLYING_SPEED
                    )
            );
            return;
        }

        super.travel(movementInput);
    }

    @Override
    protected float getJumpVelocity() {
        return super.getJumpVelocity() * (canFly() ? 3.0F : 1.0F);
    }

    @Override
    protected void writeCustomData(WriteView view) {
        super.writeCustomData(view);

        if (getBreedHolder() != null) {
            view.putString(NBT_BREED, getBreedHolder().getIdAsString());

            for (Ability ability : getAbilities()) {
                ability.write(this, view);
            }
        }

        view.putBoolean(NBT_SADDLED, isSaddled());
        view.putInt(NBT_REPRO_COUNT, reproductionCount);
    }

    @Override
    protected void readCustomData(ReadView view) {
        String breedId = view.getString(NBT_BREED, "");

        RegistryEntry<DragonBreed> breed = DragonBreed.parse(
                breedId,
                getEntityWorld().getRegistryManager()
        );

        if (breed == null) {
            breed = DragonBreed.getRandom(
                    getEntityWorld().getRegistryManager(),
                    getRandom()
            );
        }

        setBreed(breed);

        super.readCustomData(view);

        setSaddled(view.getBoolean(NBT_SADDLED, false));

        reproductionCount = view.getInt(NBT_REPRO_COUNT, 0);

        for (Ability ability : getAbilities()) {
            ability.read(this, view);
        }

        dataTracker.set(DATA_AGE, getBreedingAge());
    }


    public float getAgeScale() {
        float breedModifier = getBreed() == null
                ? 1.0F
                : getBreed().sizeModifier();

        return (0.33F + (0.67F * getAgeProgress()))
                * breedModifier;
    }


    public List<Ability> getAbilities() {
        return abilities;
    }


    public void setBreed(RegistryEntry<DragonBreed> breed) {
        if (getBreedHolder() != null) {
            throw new IllegalStateException(
                    "Trying to set breed of a dragon that already has one!"
            );
        }

        dataTracker.set(DATA_BREED, Optional.of(breed));
    }

    @Nullable
    public RegistryEntry<DragonBreed> getBreedHolder() {
        return dataTracker.get(DATA_BREED).orElse(null);
    }

    @Nullable
    public DragonBreed getBreed() {
        RegistryEntry<DragonBreed> holder = getBreedHolder();
        return holder == null ? null : holder.value();
    }




    @Override
    protected EntityDimensions getBaseDimensions(EntityPose pose) {
        return isInSittingPose()
                ? SITTING_DIMENSIONS.scaled(getAgeScale(), getAgeScale())
                : super.getBaseDimensions(pose);
    }

    public static final float BASE_WIDTH = 2.75F;
    public static final float BASE_HEIGHT = 2.75F;

    private static final EntityDimensions SITTING_DIMENSIONS =
            EntityDimensions.changing(BASE_WIDTH, 2.15F)
                    .withEyeHeight(2.58F);

    private static final TrackedData<Boolean> DATA_SADDLED =
            DataTracker.registerData(
                    TameableDragon.class,
                    TrackedDataHandlerRegistry.BOOLEAN
            );

    private static final TrackedData<Integer> DATA_AGE =
            DataTracker.registerData(
                    TameableDragon.class,
                    TrackedDataHandlerRegistry.INTEGER
            );

    public static final int BASE_GROWTH_TIME = 72000;
    public static final int AGE_UPDATE_INTERVAL = 100;
    private static final Identifier AGE_ATTRIBUTE_MODIFIER_ID =
            Identifier.of(Supplementaries.MOD_ID, "age_scale_modifier");

    public float getHealthFraction() {
        return getMaxHealth() <= 0.0F
                ? 1.0F
                : getHealth() / getMaxHealth();
    }

    private float ageProgress = 1.0F;

    public void updateAgeProgress() {
        float growthTime = -BASE_GROWTH_TIME;

        if (getBreed() != null) {
            growthTime = -getBreed().growthTime();
        }

        float minimumAge = Math.min(getBreedingAge(), 0);

        ageProgress = 1.0F - (minimumAge / growthTime);
    }

    public float getAgeProgress() {
        return ageProgress;
    }

    public boolean canReproduce() {
        DragonBreed breed = getBreed();

        if (!isTamed() || breed == null) {
            return false;
        }

        int limit = breed.getReproductionLimit();

        return limit == -1 || reproductionCount < limit;
    }

    public boolean canMate(TameableDragon mate) {
        return mate != null
                && mate != this
                && canReproduce()
                && mate.canReproduce()
                && isInLove()
                && mate.isInLove();
    }

    public boolean canFly() {
        return !isHatchling();
    }

    public void liftOff() {
        if (canFly()) {
            jump();
        }
    }


    @Override
    protected void initGoals() {
        goalSelector.add(1, new SwimGoal(this));
        goalSelector.add(2, new SitGoal(this));
        goalSelector.add(3, new MeleeAttackGoal(this, 1.0, true));

        goalSelector.add(5, new DragonFollowOwnerGoal(this, 1.0D, 8.0F, 3.0F, 12.0F));
        goalSelector.add(5, new DragonBreedGoal(this));
        goalSelector.add(6, new WanderAroundFarGoal(this, 0.85F));
        goalSelector.add(7, new LookAtEntityGoal(
                this, LivingEntity.class, 16.0F
        ));
        goalSelector.add(8, new LookAroundGoal(this));

        targetSelector.add(0, new TrackOwnerAttackerGoal(this));
        targetSelector.add(1, new AttackWithOwnerGoal(this));
        targetSelector.add(2, new RevengeGoal(this));

        targetSelector.add(3, new UntamedActiveTargetGoal<>(
                this,
                AnimalEntity.class,
                false,
                (target, serverWorld) ->
                        !(target instanceof TameableDragon)
        ));
    }

    public boolean isHatchling() {
        return getAgeProgress() < 0.5F;
    }

    public boolean isJuvenile() {
        return getAgeProgress() >= 0.5F
                && getAgeProgress() < 1.0F;
    }

    public boolean isAdult() {
        return getAgeProgress() >= 1.0F;
    }

    public void spawnChildFromBreeding(ServerWorld world, AnimalEntity mate) {
        if (!(mate instanceof TameableDragon dragonMate)) {
            return;
        }

        RegistryEntry<DragonBreed> parentBreed = getBreedHolder();
        RegistryEntry<DragonBreed> mateBreed = dragonMate.getBreedHolder();

        if (parentBreed == null || mateBreed == null) {
            return;
        }

        // Resolve the parent breed IDs.
        Identifier parentId = Identifier.tryParse(parentBreed.getIdAsString());
        Identifier mateId = Identifier.tryParse(mateBreed.getIdAsString());

        if (parentId == null || mateId == null) {
            return;
        }

        // Check whether these breeds have a special cross-breed.
        Identifier offspringId = CrossBreedingManager.INSTANCE.getCrossBreed(
                parentId,
                mateId
        );

        // Otherwise, inherit one of the parents' breeds.
        if (offspringId == null) {
            offspringId = getRandom().nextBoolean()
                    ? parentId
                    : mateId;
        }

        // Place the hatchable egg.
        BlockPos eggPos = getBlockPos();

        var eggState = ModBlocks.HATCHABLE_EGG
                .getDefaultState()
                .with(HatchableEggBlock.HATCHING, true);

        if (!world.setBlockState(eggPos, eggState, Block.NOTIFY_ALL)) {
            return;
        }

        if (!(world.getBlockEntity(eggPos)
                instanceof HatchableEggBlockEntity egg)) {
            world.removeBlock(eggPos, false);
            return;
        }

        // Assign the offspring breed.
        egg.setBreedId(offspringId);

        // Combine the parents' custom names when both have one.
        if (hasCustomName() && dragonMate.hasCustomName()) {
            String firstName = getCustomName().getString();
            String secondName = dragonMate.getCustomName().getString();

            egg.setCustomName(firstName + " " + secondName);
        }

        // Record reproduction.
        reproductionCount++;
        dragonMate.reproductionCount++;
    }

    @Override
    public boolean isBaby() {
        return !isAdult();
    }

    @Override
    public void setBaby(boolean baby) {
        int growthTime = getBreed() == null
                ? BASE_GROWTH_TIME
                : getBreed().growthTime();

        setBreedingAge(baby ? -growthTime : 0);
        dataTracker.set(DATA_AGE, getBreedingAge());
    }

    @Override
    public void growUp(int age, boolean overGrow) {
        super.growUp(age, overGrow);

        dataTracker.set(DATA_AGE, getBreedingAge());
    }


    public boolean isAdultDragon() {
        return getAgeProgress() >= 1.0F;
    }


    public boolean isSaddled() {
        return dataTracker.get(DATA_SADDLED);
    }

    public void setSaddled(boolean saddled) {
        dataTracker.set(DATA_SADDLED, saddled);
    }

    @Override
    protected void initDataTracker(DataTracker.Builder builder) {
        super.initDataTracker(builder);

        builder.add(DATA_BREED, Optional.empty());
        builder.add(DATA_SADDLED, false);
        builder.add(DATA_AGE, 0);
    }
    
    public int getSyncedAge() {
        return dataTracker.get(DATA_AGE);
    }

    private void setSyncedAge(int age) {
        dataTracker.set(DATA_AGE, age);
    }

    @Override
    @Nullable
    public PassiveEntity createChild(ServerWorld world, PassiveEntity mate) {
        // Dragons reproduce by laying an egg, handled by DragonBreedGoal.
        return null;
    }

    public TameableDragon(
            EntityType<? extends TameableDragon> type,
            World world
    ) {
        super(type, world);

        this.moveControl = new DragonMoveController(this);

        this.flyingNavigation = new BirdNavigation(this, world);
        this.groundNavigation = new MobNavigation(this, world);

        this.flyingNavigation.setCanSwim(true);
        this.groundNavigation.setCanSwim(true);

        this.navigation = groundNavigation;
    }

    // =========================================================
    // ATTRIBUTES
    // =========================================================

    public static DefaultAttributeContainer.Builder createAttributes() {
        return MobEntity.createMobAttributes()
                .add(EntityAttributes.MOVEMENT_SPEED, BASE_SPEED_GROUND)
                .add(EntityAttributes.MAX_HEALTH, BASE_HEALTH)
                .add(EntityAttributes.FOLLOW_RANGE, BASE_FOLLOW_RANGE)
                .add(EntityAttributes.KNOCKBACK_RESISTANCE, BASE_KB_RESISTANCE)
                .add(EntityAttributes.ATTACK_DAMAGE, BASE_DAMAGE)
                .add(EntityAttributes.FLYING_SPEED, BASE_SPEED_FLYING);
    }

    // =========================================================
    // BASIC STATE ACCESSORS
    // =========================================================


    public boolean isFlying() {
        return flying;
    }

    public void setFlying(boolean flying) {
        this.flying = flying;
    }

    public boolean isNearGround() {
        return nearGround;
    }

    public void setNearGround(boolean nearGround) {
        this.nearGround = nearGround;
    }

    public int getReproductionCount() {
        return reproductionCount;
    }

    public void addReproCount() {
        reproductionCount++;
    }

    // =========================================================
    // NAVIGATION SWITCHING
    // =========================================================

    public void setNavigation(boolean flying) {
        this.navigation = flying
                ? flyingNavigation
                : groundNavigation;
    }


}