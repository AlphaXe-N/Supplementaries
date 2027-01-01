package net.alphaxe.supplementaries.entity.custom;

import net.alphaxe.supplementaries.block.ModBlocks;
import net.alphaxe.supplementaries.sound.ModSounds;
import net.minecraft.advancement.AdvancementEntry;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.FacingBlock;
import net.minecraft.block.entity.PistonBlockEntity;
import net.minecraft.entity.*;
import net.minecraft.entity.ai.goal.*;
import net.minecraft.entity.ai.pathing.PathNodeType;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.entity.passive.PassiveEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.loot.LootTable;
import net.minecraft.loot.context.LootContextParameters;
import net.minecraft.loot.context.LootContextTypes;
import net.minecraft.loot.context.LootWorldContext;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.*;
import net.minecraft.world.biome.Biome;

public class ToretoiseEntity extends AnimalEntity {


    public ToretoiseEntity(EntityType<? extends ToretoiseEntity> type, World world) {
        super(type, world);

        setPathfindingPenalty(PathNodeType.WATER, 1.0F);
    }

    public static final int ORE_TYPES = 5;
    public static final int ANGERY_TIME = 20;
    public static final int REGROWTH_ATTEMPT_INTERVAL = 2400;

    private static final TrackedData<Integer> ORE_TYPE =
            DataTracker.registerData(ToretoiseEntity.class, TrackedDataHandlerRegistry.INTEGER);

    private static final TrackedData<Integer> ANGERY_TICKS =
            DataTracker.registerData(
                    ToretoiseEntity.class,
                    TrackedDataHandlerRegistry.INTEGER
            );

    private static final TrackedData<Boolean> HAS_ORE =
            DataTracker.registerData(
                    ToretoiseEntity.class,
                    TrackedDataHandlerRegistry.BOOLEAN
            );

    @Override
    protected SoundEvent getAmbientSound() {
        return ModSounds.TORETOISE_IDLE;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return ModSounds.TORETOISE_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return ModSounds.TORETOISE_DIE;
    }

    @Override
    public EntityData initialize(
            ServerWorldAccess world,
            LocalDifficulty difficulty,
            SpawnReason spawnReason,
            EntityData entityData
    ) {
        entityData = super.initialize(world, difficulty, spawnReason, entityData);

        if (spawnReason == SpawnReason.NATURAL) {
            // 90% chance to spawn with ore.
            if (random.nextInt(10) < 9) {
                popOre(true);
            }
        }

        return entityData;
    }

    public boolean hasOre() {
        return dataTracker.get(HAS_ORE);
    }

    private void setHasOre(boolean hasOre) {
        dataTracker.set(HAS_ORE, hasOre);
        calculateDimensions();
    }

    private void awardMiningAdvancements(
            ServerWorld world,
            LivingEntity attacker
    ) {
        if (!(attacker instanceof ServerPlayerEntity player)) {
            return;
        }

        AdvancementEntry mineToretoise = world.getServer()
                .getAdvancementLoader()
                .get(Identifier.of(
                        "supplementaries",
                        "content/mine_toretoise"
                ));

        if (mineToretoise != null) {
            player.getAdvancementTracker().grantCriterion(
                    mineToretoise,
                    "mine_toretoise"
            );
        }

        if (isTamed()) {
            AdvancementEntry mineFedToretoise = world.getServer()
                    .getAdvancementLoader()
                    .get(Identifier.of(
                            "supplementaries",
                            "content/mine_fed_toretoise"
                    ));

            if (mineFedToretoise != null) {
                player.getAdvancementTracker().grantCriterion(
                        mineFedToretoise,
                        "mine_fed_toretoise"
                );
            }
        }
    }

    @Override
    protected EntityDimensions getBaseDimensions(EntityPose pose) {
        EntityDimensions dimensions = super.getBaseDimensions(pose);

        if (hasOre()) {
            return EntityDimensions.changing(
                    dimensions.width(),
                    dimensions.height() + 0.4F
            );
        }

        return dimensions;
    }

    private static final String TAG_HAS_ORE = "HasOre";
    private static final String TAG_TAMED = "Tamed";
    private static final String TAG_ORE = "OreType";
    private static final String TAG_COOLDOWN = "EatCooldown";
    private static final String TAG_ANGER = "AngeryTicks";
    private static final String TAG_REGROWTH_TICKS = "RegrowthAttemptTicks";

    public int rideTime;

    private boolean tamed;
    private int eatCooldown;
    private int regrowthAttemptTicks;
    private LivingEntity lastAggressor;

    public static DefaultAttributeContainer.Builder createToretoiseAttributes() {
        return AnimalEntity.createAnimalAttributes()
                .add(EntityAttributes.MAX_HEALTH, 60.0D)
                .add(EntityAttributes.MOVEMENT_SPEED, 0.08D)
                .add(EntityAttributes.KNOCKBACK_RESISTANCE, 1.0D)
                .add(EntityAttributes.STEP_HEIGHT, 1.0D);
    }

    @Override
    protected void initDataTracker(DataTracker.Builder builder) {
        super.initDataTracker(builder);

        builder.add(SLAM_ANIMATION_ID, 0);
        builder.add(ORE_TYPE, 0);
        builder.add(ANGERY_TICKS, 0);
        builder.add(HAS_ORE, false);
    }

    public int getAngeryTicks() {
        return dataTracker.get(ANGERY_TICKS);
    }

    @Override
    public boolean cannotDespawn() {
        return isTamed();
    }

    @Override
    protected float getBaseWaterMovementSpeedMultiplier() {
        return 0.9F;
    }

    @Override
    public boolean isPushedByFluids() {
        return false;
    }

    @Override
    public boolean handleFallDamage(
            double fallDistance,
            float damagePerDistance,
            DamageSource damageSource
    ) {
        return false;
    }



    private void setAngeryTicks(int ticks) {
        dataTracker.set(ANGERY_TICKS, ticks);
    }

    @Override
    protected void initGoals() {
        // Toretoises do not breed, so BreedGoal is intentionally omitted.
        goalSelector.add(0, new TemptGoal(this, 1.25D,
                stack -> isTemptItem(stack), false));
        goalSelector.add(1, new FollowParentGoal(this, 1.25D));
        goalSelector.add(2, new WanderAroundFarGoal(this, 1.0D));
        goalSelector.add(3, new LookAtEntityGoal(this, PlayerEntity.class, 6.0F));
        goalSelector.add(4, new LookAroundGoal(this));
    }

    public boolean isFood(ItemStack stack) {
        Item item = stack.getItem();
        return item == Items.GLOW_BERRIES
                || item == ModBlocks.CAVE_ROOT.asItem();
    }

    public boolean isTemptItem(ItemStack stack) {
        Item item = stack.getItem();
        return item == ModBlocks.CAVE_ROOT.asItem();
    }

    @Override
    public boolean isBreedingItem(ItemStack stack) {
        return false;
    }

    @Override
    public ActionResult interactMob(PlayerEntity player, Hand hand) {
        ItemStack stack = player.getStackInHand(hand);

        if (!isFood(stack)) {
            return super.interactMob(player, hand);
        }

        if (!getEntityWorld().isClient()) {
            if (!player.getAbilities().creativeMode) {
                stack.decrement(1);
            }

            heal(8.0F);

            if (!tamed) {
                tamed = true;
                if (getEntityWorld() instanceof ServerWorld serverWorld) {
                    serverWorld.spawnParticles(
                            ParticleTypes.HEART,
                            getX(), getY() + 0.5D, getZ(),
                            5, 0.4D, 0.4D, 0.4D, 0.0D
                    );
                }
            } else if (eatCooldown == 0 && random.nextInt(3) == 0) {
                popOre(false);
            }

            playSound(
                    eatCooldown == 0
                            ? ModSounds.TORETOISE_EAT
                            : ModSounds.TORETOISE_EAT_SATIATED,
                    0.8F,
                    0.8F + random.nextFloat() * 0.4F
            );
        }

        return ActionResult.SUCCESS;
    }

    private static final TrackedData<Integer> SLAM_ANIMATION_ID =
            DataTracker.registerData(
                    ToretoiseEntity.class,
                    TrackedDataHandlerRegistry.INTEGER
            );


    public int getSlamAnimationId() {
        return this.dataTracker.get(SLAM_ANIMATION_ID);
    }

    private void triggerSlamAnimation() {
        this.dataTracker.set(
                SLAM_ANIMATION_ID,
                this.getSlamAnimationId() + 1
        );
    }

    private int lastSlamAnimationId;
    private int slamAnimationTicks = -1;

    public float getSlamAnimationProgress(float tickProgress) {
        if (slamAnimationTicks < 0) {
            return 0.0F;
        }

        return Math.min(
                1.0F,
                (slamAnimationTicks + tickProgress) / 20.0F
        );
    }


    @Override
    public void tick() {
        super.tick();
        if (getVehicle() != null) {
            rideTime++;
        } else {
            rideTime = 0;
        }

        if (eatCooldown > 0) {
            eatCooldown--;
        }

// Natural ore regrowth
        if (!getEntityWorld().isClient()) {
            if (hasOre()) {
                regrowthAttemptTicks = 0;
            } else if (eatCooldown == 0) {
                regrowthAttemptTicks++;

                if (regrowthAttemptTicks >= REGROWTH_ATTEMPT_INTERVAL) {
                    regrowthAttemptTicks = 0;

                    // 1-in-5 chance of successful regrowth
                    if (random.nextInt(5) == 0) {
                        popOre(true);
                        playSound(ModSounds.TORETOISE_REGROW, 1.0F, 1.0F);
                    }
                }
            }
        }

        if (getEntityWorld().isClient()) {
            int animationId = getSlamAnimationId();

            if (animationId != lastSlamAnimationId) {
                lastSlamAnimationId = animationId;
                slamAnimationTicks = 0;
            } else if (slamAnimationTicks >= 0) {
                slamAnimationTicks++;

                if (slamAnimationTicks > 20) {
                    slamAnimationTicks = -1;
                }
            }
        }

        if (!getEntityWorld().isClient() && getAngeryTicks() > 0 && isAlive()) {
            int ticks = getAngeryTicks() - 1;
            setAngeryTicks(ticks);

            if (ticks == 16) {
                playSound(SoundEvents.ENTITY_RAVAGER_ROAR, 1.0F, 0.6F);
            }

            if (ticks == 1) {
                playSound(ModSounds.TORETOISE_ANGRY, 0.5F, 1.0F);
            }

            if (ticks == 16) {
                triggerSlamAnimation();
            }

            if (ticks == 0 && getEntityWorld() instanceof ServerWorld serverWorld) {
                serverWorld.spawnParticles(
                        ParticleTypes.CLOUD,
                        getX(), getY(), getZ(),
                        40, 1.5D, 0.3D, 1.5D, 0.02D
                );

                Box area = getBoundingBox().expand(3.0D, 1.0D, 3.0D);

                for (LivingEntity target : getEntityWorld().getEntitiesByClass(
                        LivingEntity.class, area,
                        entity -> entity != this && !(entity instanceof ToretoiseEntity))) {

                    target.damage(
                            serverWorld,
                            getDamageSources().mobAttack(this),
                            4.0F
                    );
                }
            }
        }

        if (getEntityWorld() instanceof ServerWorld serverWorld && hasOre()) {
            checkPistonHarvest(serverWorld);
        }
    }

    @Override
    public boolean damage(ServerWorld world, DamageSource source, float amount) {
        if (hasOre()
                && getOreType() != 0
                && source.getAttacker() instanceof LivingEntity attacker
                && attacker.getMainHandStack().isIn(
                net.minecraft.registry.tag.ItemTags.PICKAXES
        )) {
            dropOre(world, attacker);
            return false;
        }

        if (getAngeryTicks() == 0
                && source.getAttacker() instanceof LivingEntity attacker) {
            setAngeryTicks(ANGERY_TIME);
            lastAggressor = attacker;
        }

        return super.damage(world, source, amount);
    }

    private void popOre(boolean natural) {
        if (hasOre()) {
            return;
        }

        // Only assign an identity if this Toretoise has never had one.
        if (getOreType() == 0) {
            int ore = random.nextInt(ORE_TYPES) + 1;
            dataTracker.set(ORE_TYPE, ore);
        }

        setHasOre(true);

        if (!natural) {
            eatCooldown = 12000;

            if (getEntityWorld() instanceof ServerWorld serverWorld) {
                serverWorld.spawnParticles(
                        ParticleTypes.CLOUD,
                        getX(), getY() + 0.5D, getZ(),
                        30, 0.5D, 0.5D, 0.5D, 0.02D
                );
            }

            playSound(
                    SoundEvents.BLOCK_AMETHYST_BLOCK_CHIME,
                    1.0F, 0.7F
            );
        }
    }

    private void dropOre(ServerWorld world, LivingEntity attacker) {
        if (!hasOre()) {
            return;
        }

        String lootName = switch (getOreType()) {
            case 1 -> "coal";
            case 2 -> "iron";
            case 3 -> "redstone";
            case 4 -> "lapis";
            case 5 -> "copper";
            default -> null;
        };

        if (lootName == null) {
            return;
        }

        RegistryKey<LootTable> lootTableKey = RegistryKey.of(
                RegistryKeys.LOOT_TABLE,
                Identifier.of("supplementaries", "toretoise/" + lootName)
        );

        BlockState blockState = switch (getOreType()) {
            case 1 -> Blocks.DEEPSLATE_COAL_ORE.getDefaultState();
            case 2 -> Blocks.DEEPSLATE_IRON_ORE.getDefaultState();
            case 3 -> Blocks.DEEPSLATE_REDSTONE_ORE.getDefaultState();
            case 4 -> Blocks.DEEPSLATE_LAPIS_ORE.getDefaultState();
            case 5 -> Blocks.DEEPSLATE_COPPER_ORE.getDefaultState();
            default -> Blocks.AIR.getDefaultState();
        };

        ItemStack tool = attacker.getMainHandStack();

        LootWorldContext lootContext = new LootWorldContext.Builder(world)
                .add(LootContextParameters.ORIGIN, getEntityPos())
                .add(LootContextParameters.THIS_ENTITY, this)
                .add(LootContextParameters.TOOL, tool)
                .add(LootContextParameters.BLOCK_STATE, blockState)
                .luck(attacker instanceof PlayerEntity player
                        ? player.getLuck()
                        : 0.0F)
                .build(LootContextTypes.BLOCK);

        LootTable lootTable = world.getServer()
                .getReloadableRegistries()
                .getLootTable(lootTableKey);

        for (ItemStack stack : lootTable.generateLoot(lootContext)) {
            dropStack(world, stack);
        }

        awardMiningAdvancements(world, attacker);

        // Preserve permanent ore identity.
        setHasOre(false);

        // Testing cooldown.
        eatCooldown = 12000;
        regrowthAttemptTicks = 0;

        playSound(ModSounds.TORETOISE_HARVEST, 1.0F, 1.0F);
    }

    public static final TagKey<Biome> PREVENTS_SPAWNING =
            TagKey.of(
                    RegistryKeys.BIOME,
                    Identifier.of("supplementaries", "prevents_toretoise_spawns")
            );

    public static final TagKey<Block> BREAKS_TORETOISE_ORE =
            TagKey.of(
                    RegistryKeys.BLOCK,
                    Identifier.of("supplementaries", "breaks_toretoise_ore")
            );

    private void checkPistonHarvest(ServerWorld world) {
        Box box = getBoundingBox();

        BlockPos min = BlockPos.ofFloored(
                Math.round(box.minX),
                Math.round(box.minY),
                Math.round(box.minZ)
        );

        BlockPos max = BlockPos.ofFloored(
                Math.round(box.maxX),
                Math.round(box.maxY),
                Math.round(box.maxZ)
        );

        for (BlockPos pos : BlockPos.iterate(min, max)) {
            if (!world.getBlockState(pos).isOf(Blocks.MOVING_PISTON)) {
                continue;
            }

            if (!(world.getBlockEntity(pos) instanceof PistonBlockEntity piston)) {
                continue;
            }

            if (!piston.isExtending()) {
                continue;
            }

            BlockState pushedState = piston.getPushedBlock();

            if (!pushedState.isIn(BREAKS_TORETOISE_ORE)) {
                continue;
            }

            if (pushedState.contains(FacingBlock.FACING)
                    && pushedState.get(FacingBlock.FACING) != piston.getMovementDirection()) {
                continue;
            }

            dropOreFromPiston(world);
            return;
        }
    }

    private void dropOreFromPiston(ServerWorld world) {
        if (!hasOre()) {
            return;
        }

        String lootName = switch (getOreType()) {
            case 1 -> "coal";
            case 2 -> "iron";
            case 3 -> "redstone";
            case 4 -> "lapis";
            case 5 -> "copper";
            default -> null;
        };

        if (lootName == null) {
            return;
        }

        RegistryKey<LootTable> lootTableKey = RegistryKey.of(
                RegistryKeys.LOOT_TABLE,
                Identifier.of("supplementaries", "toretoise/" + lootName)
        );

        BlockState blockState = switch (getOreType()) {
            case 1 -> Blocks.DEEPSLATE_COAL_ORE.getDefaultState();
            case 2 -> Blocks.DEEPSLATE_IRON_ORE.getDefaultState();
            case 3 -> Blocks.DEEPSLATE_REDSTONE_ORE.getDefaultState();
            case 4 -> Blocks.DEEPSLATE_LAPIS_ORE.getDefaultState();
            case 5 -> Blocks.DEEPSLATE_COPPER_ORE.getDefaultState();
            default -> Blocks.AIR.getDefaultState();
        };

        LootWorldContext lootContext = new LootWorldContext.Builder(world)
                .add(LootContextParameters.ORIGIN, getEntityPos())
                .add(LootContextParameters.THIS_ENTITY, this)
                .add(LootContextParameters.TOOL, new ItemStack(Items.IRON_PICKAXE))
                .add(LootContextParameters.BLOCK_STATE, blockState)
                .luck(0.0F)
                .build(LootContextTypes.BLOCK);

        LootTable lootTable = world.getServer()
                .getReloadableRegistries()
                .getLootTable(lootTableKey);

        for (ItemStack stack : lootTable.generateLoot(lootContext)) {
            dropStack(world, stack);
        }

        setHasOre(false);
        eatCooldown = 12000;
        regrowthAttemptTicks = 0;

        playSound(ModSounds.TORETOISE_HARVEST, 1.0F, 0.6F);
    }


    @Override
    public float getPathfindingFavor(BlockPos pos, WorldView world) {
        BlockState ground = world.getBlockState(pos.down());

        if (ground.isIn(BlockTags.BASE_STONE_OVERWORLD)
                || ground.isOf(Blocks.MOSS_BLOCK)
                || ground.isOf(Blocks.DRIPSTONE_BLOCK)) {
            return 10.0F;
        }

        return super.getPathfindingFavor(pos, world);
    }

    public static boolean canSpawn(
            EntityType<ToretoiseEntity> type,
            ServerWorldAccess world,
            SpawnReason spawnReason,
            BlockPos pos,
            Random random
    ) {
        boolean difficulty = world.getDifficulty() != Difficulty.PEACEFUL;
        boolean height = pos.getY() <= 32;
        boolean light = world.getLightLevel(pos) <= 7;
        boolean biome = !world.getBiome(pos).isIn(PREVENTS_SPAWNING);

        boolean ground =
                world.getBlockState(pos.down()).isIn(BlockTags.BASE_STONE_OVERWORLD)
                        || world.getBlockState(pos.down()).isOf(Blocks.MOSS_BLOCK)
                        || world.getBlockState(pos.down()).isOf(Blocks.DRIPSTONE_BLOCK);

        return difficulty && height && light && biome && ground;
    }

    public int getOreType() {
        return dataTracker.get(ORE_TYPE);
    }

    public int getEatCooldown() {
        return eatCooldown;
    }

    public boolean isTamed() {
        return tamed;
    }

    @Override
    public boolean canBeLeashed() {
        return false;
    }

    @Override
    public boolean canBreatheInWater() {
        return true;
    }

    @Override
    public void jump() {
        // Toretoises cannot jump.
    }

    @Override
    public boolean hasNoGravity() {
        return super.hasNoGravity();
    }

    @Override
    public boolean canFreeze() {
        return false;
    }

    @Override
    public PassiveEntity createChild(ServerWorld world, PassiveEntity entity) {
        return null;
    }

    @Override
    protected void writeCustomData(WriteView view) {
        super.writeCustomData(view);

        view.putInt(TAG_REGROWTH_TICKS, regrowthAttemptTicks);
        view.putBoolean(TAG_HAS_ORE, hasOre());
        view.putInt(TAG_ANGER, getAngeryTicks());
        view.putBoolean(TAG_TAMED, tamed);
        view.putInt(TAG_ORE, getOreType());
        view.putInt(TAG_COOLDOWN, eatCooldown);
    }

    @Override
    protected void readCustomData(ReadView view) {
        super.readCustomData(view);

        dataTracker.set(ORE_TYPE, view.getInt(TAG_ORE, 0));
        setHasOre(view.getBoolean(TAG_HAS_ORE, getOreType() != 0));

        setAngeryTicks(view.getInt(TAG_ANGER, 0));
        tamed = view.getBoolean(TAG_TAMED, false);
        eatCooldown = view.getInt(TAG_COOLDOWN, 0);
        regrowthAttemptTicks = view.getInt(TAG_REGROWTH_TICKS, 0);
    }

    @Override
    public void onSpawnPacket(net.minecraft.network.packet.s2c.play.EntitySpawnS2CPacket packet) {
        super.onSpawnPacket(packet);
    }

    @Override
    public void onTrackedDataSet(TrackedData<?> data) {
        super.onTrackedDataSet(data);
    }

    @Override
    public void onDeath(DamageSource damageSource) {
        super.onDeath(damageSource);
    }
}