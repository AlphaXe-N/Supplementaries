package net.alphaxe.supplementaries.mixin;


import net.alphaxe.supplementaries.block.ModBlocks;
import net.alphaxe.supplementaries.screen.EnchantmentStatsAccess;
import net.alphaxe.supplementaries.util.ModTags;
import net.minecraft.block.BlockState;
import net.minecraft.block.EnchantingTableBlock;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.EnchantableComponent;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.enchantment.EnchantmentLevelEntry;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.Inventory;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.DynamicRegistryManager;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.entry.RegistryEntryList;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.EnchantmentTags;
import net.minecraft.screen.EnchantmentScreenHandler;
import net.minecraft.screen.Property;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.ScreenHandlerContext;
import net.minecraft.screen.slot.Slot;
import net.minecraft.util.collection.IndexedIterable;
import net.minecraft.util.collection.Weighting;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.*;
import java.util.stream.Stream;

@Mixin(EnchantmentScreenHandler.class)
public abstract class EnchantmentScreenHandlerMixin
        implements EnchantmentStatsAccess {

    @Unique
    private Property supplementaries$eternaProperty;

    @Unique
    private Property supplementaries$quantaProperty;

    @Unique
    private Property supplementaries$arcanaProperty;



    @Shadow @Final
    private Inventory inventory;

    @Shadow @Final
    private ScreenHandlerContext context;

    @Shadow @Final
    private Random random;

    @Shadow @Final
    private Property seed;

    @Shadow @Final
    public int[] enchantmentPower;

    @Shadow @Final
    public int[] enchantmentId;

    @Shadow @Final
    public int[] enchantmentLevel;

    private record ShelfStats(
            int eterna,
            int quanta,
            int arcana
    ) {}

    private static ShelfStats supplementaries$calculateShelfStats(
            World world,
            BlockPos tablePos
    ) {
        int[] counts = new int[6];

        int eterna = 0;
        int quanta = 0;
        int arcana = 0;

        for (BlockPos offset : EnchantingTableBlock.POWER_PROVIDER_OFFSETS) {
            BlockPos shelfPos = tablePos.add(offset);
            BlockState state = world.getBlockState(shelfPos);

            BlockPos transmitterPos = tablePos.add(
                    offset.getX() / 2,
                    offset.getY(),
                    offset.getZ() / 2
            );

            if (!world.getBlockState(transmitterPos)
                    .isIn(BlockTags.ENCHANTMENT_POWER_TRANSMITTER)) {
                continue;
            }

            if (state.isOf(ModBlocks.FIRESHELF) && counts[0] < 10) {
                counts[0]++;
                eterna += 2;
                quanta += 1;
            }
            else if (state.isOf(ModBlocks.INFUSED_FIRESHELF) && counts[1] < 10) {
                counts[1]++;
                eterna += 3;
                quanta += 2;
                arcana += 1;
            }
            else if (state.isOf(ModBlocks.GLOWING_INFUSED_FIRESHELF) && counts[2] < 15) {
                counts[2]++;
                eterna += 4;
                quanta += 3;
                arcana += 2;
            }
            else if (state.isOf(ModBlocks.MARINESHELF) && counts[3] < 10) {
                counts[3]++;
                quanta += 1;
                arcana += 2;
            }
            else if (state.isOf(ModBlocks.INFUSED_MARINESHELF) && counts[4] < 10) {
                counts[4]++;
                eterna += 1;
                quanta += 2;
                arcana += 3;
            }
            else if (state.isOf(ModBlocks.GLOWING_INFUSED_MARINESHELF) && counts[5] < 15) {
                counts[5]++;
                eterna += 2;
                quanta += 3;
                arcana += 4;
            }
        }

        return new ShelfStats(
                Math.min(eterna, 150),
                Math.min(quanta, 150),
                Math.min(arcana, 150)
        );
    }


    @Inject(
            method = "<init>(ILnet/minecraft/entity/player/PlayerInventory;Lnet/minecraft/screen/ScreenHandlerContext;)V",
            at = @At("TAIL")
    )
    private void supplementaries$initializeStats(
            int syncId,
            PlayerInventory playerInventory,
            ScreenHandlerContext context,
            CallbackInfo ci
    ) {

        ScreenHandlerAccessor accessor = (ScreenHandlerAccessor) (Object) this;

        for (int i = 2; i < 38; i++) {
            Slot slot = accessor.supplementaries$getSlots().get(i);

            SlotPositionAccessor slotAccessor =
                    (SlotPositionAccessor) (Object) slot;

            slotAccessor.supplementaries$setY(
                    slotAccessor.supplementaries$getY() + 31
            );
        }

        this.supplementaries$eternaProperty =
                accessor.supplementaries$invokeAddProperty(Property.create());

        this.supplementaries$quantaProperty =
                accessor.supplementaries$invokeAddProperty(Property.create());

        this.supplementaries$arcanaProperty =
                accessor.supplementaries$invokeAddProperty(Property.create());
    }

    @Override
    @Unique
    public int supplementaries$getEterna() {
        return this.supplementaries$eternaProperty.get();
    }

    @Override
    @Unique
    public int supplementaries$getQuanta() {
        return this.supplementaries$quantaProperty.get();
    }

    @Override
    @Unique
    public int supplementaries$getArcana() {
        return this.supplementaries$arcanaProperty.get();
    }

    @Inject(method = "onContentChanged", at = @At("HEAD"), cancellable = true)
    private void supplementaries$updateEnchantments(
            Inventory changedInventory,
            CallbackInfo ci
    ) {
        if (changedInventory != this.inventory) return;

        ci.cancel();

        ItemStack stack = this.inventory.getStack(0);

        if (!stack.isEmpty() && stack.isEnchantable()) {
            this.context.run((world, tablePos) -> {

                ShelfStats stats = supplementaries$calculateShelfStats(
                        world,
                        tablePos
                );

                this.supplementaries$eternaProperty.set(stats.eterna());
                this.supplementaries$quantaProperty.set(stats.quanta());
                this.supplementaries$arcanaProperty.set(stats.arcana());

                Registry<Enchantment> enchantmentRegistry =
                        world.getRegistryManager()
                                .getOrThrow(RegistryKeys.ENCHANTMENT);

                IndexedIterable<RegistryEntry<Enchantment>> enchantments =
                        enchantmentRegistry.getIndexedEntries();

                int vanillaPower = 0;

                for (BlockPos offset : EnchantingTableBlock.POWER_PROVIDER_OFFSETS) {
                    if (EnchantingTableBlock.canAccessPowerProvider(
                            world, tablePos, offset
                    )) {
                        vanillaPower++;
                    }
                }

                int customShelfHalfUnits =
                        supplementaries$getCustomShelfCount(world, tablePos);

                this.random.setSeed((long) this.seed.get());

                for (int slot = 0; slot < 3; slot++) {
                    int actualPower = supplementaries$calculateRequiredLevel(
                            this.random,
                            slot,
                            vanillaPower,
                            customShelfHalfUnits
                    );

                    actualPower = Math.min(actualPower, 90);

                    if (actualPower < slot + 1) {
                        actualPower = 0;
                    }

                    this.enchantmentPower[slot] = actualPower;

                    this.enchantmentId[slot] = -1;
                    this.enchantmentLevel[slot] = -1;
                }

                for (int slot = 0; slot < 3; slot++) {
                    if (this.enchantmentPower[slot] <= 0) continue;

                    int actualPower = this.enchantmentPower[slot];

                    List<EnchantmentLevelEntry> entries =
                            supplementaries$generateEnchantments(
                                    enchantmentRegistry,
                                    stack,
                                    slot,
                                    actualPower,
                                    supplementaries$toProvidedLevel(actualPower)
                            );

                    if (!entries.isEmpty()) {
                        EnchantmentLevelEntry entry =
                                entries.get(this.random.nextInt(entries.size()));

                        this.enchantmentId[slot] =
                                enchantments.getRawId(entry.enchantment());

                        this.enchantmentLevel[slot] = entry.level();
                    }
                }

                ((ScreenHandler) (Object) this).sendContentUpdates();
            });
        } else {
            for (int slot = 0; slot < 3; slot++) {
                this.enchantmentPower[slot] = 0;
                this.enchantmentId[slot] = -1;
                this.enchantmentLevel[slot] = -1;
            }

            this.supplementaries$eternaProperty.set(0);
            this.supplementaries$quantaProperty.set(0);
            this.supplementaries$arcanaProperty.set(0);

            ((ScreenHandler) (Object) this).sendContentUpdates();
        }
    }

    @Inject(method = "onButtonClick", at = @At("HEAD"), cancellable = true)
    private void supplementaries$requireTripleExperienceLevel(
            PlayerEntity player,
            int id,
            CallbackInfoReturnable<Boolean> cir
    ) {
        if (id < 0 || id >= this.enchantmentPower.length) return;

        int requiredLevel = this.enchantmentPower[id];

        if (!player.getAbilities().creativeMode
                && player.experienceLevel < requiredLevel) {
            cir.setReturnValue(false);
        }
    }

    @Unique
    private static int supplementaries$getPowerMaximumCount(int power) {
        if (power <= 13) return 1;
        if (power <= 26) return 2;
        if (power <= 39) return 3;
        if (power <= 52) return 4;
        if (power <= 65) return 5;
        if (power <= 78) return 6;

        return 7;
    }

    private List<EnchantmentLevelEntry> supplementaries$generateWithQuanta(
            Random random,
            ItemStack stack,
            int level,
            int originalPower,
            Stream<RegistryEntry<Enchantment>> possibleEnchantments
    ) {
        List<EnchantmentLevelEntry> entries = new java.util.ArrayList<>();

        EnchantableComponent enchantable =
                stack.get(DataComponentTypes.ENCHANTABLE);

        if (enchantable == null) {
            return entries;
        }

        // Vanilla's enchantment power calculation.
        level += 1
                + random.nextInt(enchantable.value() / 4 + 1)
                + random.nextInt(enchantable.value() / 4 + 1);

        float variance =
                (random.nextFloat() + random.nextFloat() - 1.0F) * 0.15F;

        level = MathHelper.clamp(
                Math.round(level + level * variance),
                1,
                Integer.MAX_VALUE
        );

        List<EnchantmentLevelEntry> possibleEntries =
                EnchantmentHelper.getPossibleEntries(
                        level,
                        stack,
                        possibleEnchantments
                );

        if (possibleEntries.isEmpty()) {
            return entries;
        }

        Map<EnchantmentLevelEntry, Integer> arcanaWeights =
                supplementaries$createArcanaWeights(stack, possibleEntries);

        int quanta = MathHelper.clamp(
                this.supplementaries$getQuanta(),
                0,
                150
        );

        int powerMaximum =
                supplementaries$getPowerMaximumCount(originalPower);

        int quantaMaximum =
                supplementaries$getQuantaMaximumCount(stack);

        int maxEnchantments =
                Math.min(powerMaximum, quantaMaximum);

        // Roll the final target enchantment count.
        int targetEnchantments =
                supplementaries$rollQuantaEnchantCount(
                        random,
                        quanta,
                        maxEnchantments
                );

        // First enchantment uses Arcana-weighted selection.
        Weighting.getRandom(
                random,
                possibleEntries,
                entry -> arcanaWeights.getOrDefault(
                        entry,
                        entry.getWeight()
                )
        ).ifPresent(entry -> entries.add(
                new EnchantmentLevelEntry(
                        entry.enchantment(),
                        supplementaries$rollEternaLevel(
                                random,
                                entry.level())
                )
        ));

        // Select additional enchantments until the target is reached.
        while (entries.size() < targetEnchantments) {

            EnchantmentHelper.removeConflicts(
                    possibleEntries,
                    entries.getLast()
            );

            if (possibleEntries.isEmpty()) {
                break;
            }

            int previousSize = entries.size();

            Weighting.getRandom(
                    random,
                    possibleEntries,
                    entry -> arcanaWeights.getOrDefault(
                            entry,
                            entry.getWeight()
                    )
            ).ifPresent(entry -> entries.add(
                    new EnchantmentLevelEntry(
                            entry.enchantment(),
                            supplementaries$rollEternaLevel(
                                    random,
                                    entry.level())
                    )
            ));

            if (entries.size() == previousSize) {
                break;
            }

            // Diminishing returns for subsequent enchantments.
            level /= 2;
        }

        return entries;
    }



    // Distribution arrays use percentage values.
    // Index 0 is unused; index 1 represents Level I, etc.

    @Unique
    private static final double[][] supplementaries$ETERNA_LOW = {
            {0, 100, 0, 0, 0, 0, 0, 0, 0, 0, 0},
            {0, 99, 1, 0, 0, 0, 0, 0, 0, 0, 0},
            {0, 14, 85, 1, 0, 0, 0, 0, 0, 0, 0},
            {0, 5, 9, 85, 1, 0, 0, 0, 0, 0, 0},
            {0, 2, 5, 7, 85, 1, 0, 0, 0, 0, 0},
            {0, 1, 2, 4, 7, 85, 1, 0, 0, 0, 0},
            {0, 1, 2, 2.5, 4, 4.5, 85, 1, 0, 0, 0},
            {0, 1, 1.5, 2, 2.5, 3, 4, 85, 1, 0, 0},
            {0, 1, 1, 2, 2, 2, 3, 3, 85, 1, 0},
            {0, 1, 1, 1, 1.5, 2, 2, 2.5, 3, 85, 1}
    };

    @Unique
    private static final double[][] supplementaries$ETERNA_HIGH = {
            {0, 100, 0, 0, 0, 0, 0, 0, 0, 0, 0},
            {0, 15, 85, 0, 0, 0, 0, 0, 0, 0, 0},
            {0, 5, 10, 85, 0, 0, 0, 0, 0, 0, 0},
            {0, 2.5, 5, 7.5, 85, 0, 0, 0, 0, 0, 0},
            {0, 1, 2.5, 4, 7.5, 85, 0, 0, 0, 0, 0},
            {0, 1, 2, 3, 4, 5, 85, 0, 0, 0, 0},
            {0, 1, 1.5, 2, 2.5, 3.5, 4.5, 85, 0, 0, 0},
            {0, 1, 1, 2, 2, 2.5, 3, 3.5, 85, 0, 0},
            {0, 1, 1, 1, 2, 2, 2, 3, 3, 85, 0},
            {0, 1, 1, 1, 1, 1.5, 2, 2, 2.5, 3, 85}
    };

    @Unique
    private static double[] supplementaries$getEternaDistribution(
            int maximumLevel,
            boolean high
    ) {
        maximumLevel = MathHelper.clamp(maximumLevel, 1, 10);

        double[] source = high
                ? supplementaries$ETERNA_HIGH[maximumLevel - 1]
                : supplementaries$ETERNA_LOW[maximumLevel - 1];

        return Arrays.copyOf(source, source.length);
    }

    @Unique
    private static double[] supplementaries$createEterna150Distribution(
            int maximumLevel
    ) {
        double[] distribution =
                supplementaries$getEternaDistribution(maximumLevel, true);

        if (maximumLevel <= 1) {
            return distribution;
        }

        // Keep the lower-level probabilities in their original proportions.
        // Their combined chance becomes 10%, while the maximum gets 90%.
        for (int level = 1; level < maximumLevel; level++) {
            distribution[level] *= (10.0 / 15.0);
        }

        distribution[maximumLevel] = 90.0;

        return distribution;
    }

    @Unique
    private int supplementaries$rollEternaLevel(
            Random random,
            int vanillaMaximumLevel
    ) {
        int eterna = MathHelper.clamp(
                this.supplementaries$getEterna(),
                0,
                150
        );

        int tier = supplementaries$getEternaTier(eterna);

        int currentMaximum =
                supplementaries$getEternaMaxLevelForTier(
                        vanillaMaximumLevel,
                        tier
                );

        double[] distribution;

        // Eterna 0: use the High distribution for its limited maximum.
        if (tier == 0) {
            distribution =
                    supplementaries$getEternaDistribution(
                            currentMaximum,
                            true
                    );
        }

        // Eterna 150: use the special 90% maximum-level distribution.
        else if (tier == 4) {
            distribution =
                    supplementaries$createEterna150Distribution(
                            currentMaximum
                    );
        }

        else {
            int previousMaximum =
                    supplementaries$getEternaMaxLevelForTier(
                            vanillaMaximumLevel,
                            tier - 1
                    );

            double[] startDistribution;

            if (currentMaximum > previousMaximum) {
                // A new maximum level was introduced.
                // Start from its Low distribution.
                startDistribution =
                        supplementaries$getEternaDistribution(
                                currentMaximum,
                                false
                        );
            } else {
                // No new maximum level: carry forward the previous endpoint.
                startDistribution =
                        supplementaries$getEternaDistribution(
                                previousMaximum,
                                true
                        );
            }

            double[] targetDistribution =
                    supplementaries$getEternaDistribution(
                            currentMaximum,
                            true
                    );

            int rangeStart = switch (tier) {
                case 1 -> 1;
                case 2 -> 50;
                case 3 -> 100;
                default -> 1;
            };

            int rangeEnd = switch (tier) {
                case 1 -> 49;
                case 2 -> 99;
                case 3 -> 149;
                default -> 1;
            };

            double progress =
                    (double) (eterna - rangeStart)
                            / (rangeEnd - rangeStart);

            progress = MathHelper.clamp(progress, 0.0, 1.0);

            distribution = new double[11];

            for (int level = 1; level <= currentMaximum; level++) {
                distribution[level] =
                        startDistribution[level]
                                + (targetDistribution[level]
                                - startDistribution[level]) * progress;
            }
        }

        // Roll against the percentage distribution.
        double roll = random.nextDouble() * 100.0;
        double cumulative = 0.0;

        for (int level = 1; level <= currentMaximum; level++) {
            cumulative += distribution[level];

            if (roll < cumulative) {
                return level;
            }
        }

        return currentMaximum;
    }



    @Unique
    private static double[] supplementaries$createEternaTargetDistribution(
            int maximumLevel,
            double maximumChance
    ) {
        double[] distribution = new double[maximumLevel + 1];

        // A single possible level must always have 100% probability.
        if (maximumLevel <= 1) {
            distribution[1] = 1.0;
            return distribution;
        }

        double remainingChance = 1.0 - maximumChance;

        // Lower levels receive probability proportional to their level.
        double totalWeight =
                maximumLevel * (maximumLevel - 1) / 2.0;

        for (int level = 1; level < maximumLevel; level++) {
            distribution[level] =
                    remainingChance * level / totalWeight;
        }

        distribution[maximumLevel] = maximumChance;

        return distribution;
    }

    @Unique
    private static void supplementaries$subtractProbabilityFromLowest(
            double[] distribution,
            int maximumLevel,
            double amount
    ) {
        // Remove probability from the lowest levels first.
        for (int level = 1;
             level < maximumLevel && amount > 0.0000001;
             level++) {

            double removed = Math.min(
                    distribution[level],
                    amount
            );

            distribution[level] -= removed;
            amount -= removed;
        }
    }

    @Unique
    private static int supplementaries$chooseEternaLevel(
            Random random,
            double[] distribution,
            int maximumLevel
    ) {
        double roll = random.nextDouble();
        double cumulative = 0.0;

        for (int level = 1; level <= maximumLevel; level++) {
            cumulative += distribution[level];

            if (roll < cumulative) {
                return level;
            }
        }

        // Protect against floating-point rounding.
        return maximumLevel;
    }


    @Unique
    private boolean supplementaries$shouldKeepAllBookEnchantments(
            ItemStack stack
    ) {
        return (stack.isOf(Items.BOOK)
                || stack.isIn(ModTags.Items.ENCHANTABLE_BOOKS))
                && this.supplementaries$getQuanta() >= 150;
    }


    @ModifyVariable(
            method = "generateEnchantments(Lnet/minecraft/registry/DynamicRegistryManager;Lnet/minecraft/item/ItemStack;II)Ljava/util/List;",
            at = @At("HEAD"),
            argsOnly = true,
            index = 4
    )
    private int supplementaries$applyDiminishingReturns(int level) {
        return supplementaries$toProvidedLevel(level);
    }

    private List<EnchantmentLevelEntry> supplementaries$generateEnchantments(
            Registry<Enchantment> registry,
            ItemStack stack,
            int slot,
            int originalPower,
            int level
    ) {
        this.random.setSeed((long) (this.seed.get() + slot));

        Optional<RegistryEntryList.Named<Enchantment>> optional =
                registry.getOptional(
                        EnchantmentTags.IN_ENCHANTING_TABLE
                );

        if (optional.isEmpty()) {
            return List.of();
        }

        List<EnchantmentLevelEntry> entries =
                supplementaries$generateWithQuanta(
                        this.random,
                        stack,
                        level,
                        originalPower,
                        optional.get().stream()
                );

        // Preserve vanilla's book behavior.
        if (stack.isOf(Items.BOOK)
                && entries.size() > 1
                && !supplementaries$shouldKeepAllBookEnchantments(stack)) {
            entries.remove(this.random.nextInt(entries.size()));
        }

        return entries;
    }

    @Redirect(
            method = "generateEnchantments(Lnet/minecraft/registry/DynamicRegistryManager;Lnet/minecraft/item/ItemStack;II)Ljava/util/List;",
            at = @At(
                    value = "INVOKE",
                    target = "Ljava/util/List;remove(I)Ljava/lang/Object;"
            )
    )
    private Object supplementaries$preserveMaximumBookEnchantments(
            List<EnchantmentLevelEntry> entries,
            int index,
            DynamicRegistryManager registryManager,
            ItemStack stack,
            int slot,
            int level
    ) {
        if (supplementaries$shouldKeepAllBookEnchantments(stack)) {
            return null;
        }

        return entries.remove(index);
    }

    @Redirect(
            method = "generateEnchantments(Lnet/minecraft/registry/DynamicRegistryManager;Lnet/minecraft/item/ItemStack;II)Ljava/util/List;",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/enchantment/EnchantmentHelper;generateEnchantments(Lnet/minecraft/util/math/random/Random;Lnet/minecraft/item/ItemStack;ILjava/util/stream/Stream;)Ljava/util/List;"
            )
    )
    private List<EnchantmentLevelEntry> supplementaries$useQuantaForActualEnchantments(
            Random random,
            ItemStack stack,
            int level,
            Stream<RegistryEntry<Enchantment>> possibleEnchantments
    ) {
        return supplementaries$generateWithQuanta(
                random,
                stack,
                level,
                level,
                possibleEnchantments
        );
    }


    @Unique
    private Map<EnchantmentLevelEntry, Integer> supplementaries$createArcanaWeights(
            ItemStack stack,
            List<EnchantmentLevelEntry> possibleEntries
    ) {
        Map<EnchantmentLevelEntry, Integer> weights = new HashMap<>();

        List<EnchantmentLevelEntry> sorted =
                new ArrayList<>(possibleEntries);

        sorted.sort(
                Comparator.comparingInt(EnchantmentLevelEntry::getWeight)
                        .reversed()
        );

        int count = sorted.size();
        int baseSize = count / 3;
        int leftovers = count % 3;

        List<EnchantmentLevelEntry> common = new ArrayList<>();
        List<EnchantmentLevelEntry> uncommon = new ArrayList<>();
        List<EnchantmentLevelEntry> rare = new ArrayList<>();

        common.addAll(sorted.subList(0, baseSize));
        uncommon.addAll(sorted.subList(baseSize, baseSize * 2));
        rare.addAll(sorted.subList(baseSize * 2, count));

        int eterna = this.supplementaries$getEterna();
        int quanta = this.supplementaries$getQuanta();
        int arcana = MathHelper.clamp(
                this.supplementaries$getArcana(),
                0,
                150
        );

        // Equal weights must never be divided between rarity groups.
        boolean changed;

        do {
            changed = false;

            if (supplementaries$moveEqualBoundaryGroup(uncommon, common)) {

                changed = true;
            }

            if (supplementaries$moveEqualBoundaryGroup(rare, uncommon)) {

                changed = true;
            }

            if (uncommon.isEmpty()
                    && supplementaries$moveEqualBoundaryGroup(rare, common)) {

                changed = true;
            }

        } while (changed);


        // Common protection:
        // The highest original weight and one below it remain Common.
        if (!sorted.isEmpty()) {
            int commonThreshold = sorted.getFirst().getWeight() - 1;

            supplementaries$moveWeightsAtLeast(
                    uncommon,
                    common,
                    commonThreshold
            );

            supplementaries$moveWeightsAtLeast(
                    rare,
                    common,
                    commonThreshold
            );

            common.sort(
                    Comparator.comparingInt(EnchantmentLevelEntry::getWeight)
                            .reversed()
            );
        }



        // Uncommon protection:
        // The highest remaining weight and one below it remain Uncommon.
        int highestRemainingWeight = -1;

        if (!uncommon.isEmpty()) {
            highestRemainingWeight = uncommon.getFirst().getWeight();
        }

        if (!rare.isEmpty()) {
            highestRemainingWeight = Math.max(
                    highestRemainingWeight,
                    rare.getFirst().getWeight()
            );
        }

        if (highestRemainingWeight >= 0) {
            int uncommonThreshold = highestRemainingWeight - 1;

            supplementaries$moveWeightsAtLeast(
                    rare,
                    uncommon,
                    uncommonThreshold
            );

            uncommon.sort(
                    Comparator.comparingInt(EnchantmentLevelEntry::getWeight)
                            .reversed()
            );
        }
// Extra Uncommon protection:
// If Uncommon is still empty, move the lowest distinct
// weight group from Common into Uncommon.
        if (uncommon.isEmpty() && !common.isEmpty()) {
            long distinctCommonWeights = common.stream()
                    .map(EnchantmentLevelEntry::getWeight)
                    .distinct()
                    .count();

            if (distinctCommonWeights >= 2) {
                int lowestCommonWeight = common.stream()
                        .mapToInt(EnchantmentLevelEntry::getWeight)
                        .min()
                        .orElse(Integer.MAX_VALUE);

                Iterator<EnchantmentLevelEntry> iterator = common.iterator();

                while (iterator.hasNext()) {
                    EnchantmentLevelEntry entry = iterator.next();

                    if (entry.getWeight() == lowestCommonWeight) {
                        uncommon.add(entry);
                        iterator.remove();
                    }
                }


            }
        }


        // Leftover handling:
        // Move the entire highest-weight tie group from Rare to Uncommon
        // if its size does not exceed the number of initial leftovers.
        if (leftovers > 0 && rare.size() > 3) {
            int highestRareWeight = rare.getFirst().getWeight();

            int tiedCount = 0;

            for (EnchantmentLevelEntry entry : rare) {
                if (entry.getWeight() == highestRareWeight) {
                    tiedCount++;
                } else {
                    break;
                }
            }


            if (tiedCount <= leftovers) {

                for (int i = 0; i < tiedCount; i++) {
                    uncommon.add(rare.removeFirst());
                }
            }
        }

        uncommon.sort(
                Comparator.comparingInt(EnchantmentLevelEntry::getWeight)
                        .reversed()
        );

        rare.sort(
                Comparator.comparingInt(EnchantmentLevelEntry::getWeight)
                        .reversed()
        );

// Original rarity weights for the current Arcana range.
        int commonWeight;
        int uncommonWeight;
        int rareWeight;

        if (arcana >= 150) {
            commonWeight = 1;
            uncommonWeight = 1;
            rareWeight = 1;
        } else if (arcana >= 100) {
            commonWeight = 8;
            uncommonWeight = 7;
            rareWeight = 6;
        } else if (arcana >= 50) {
            commonWeight = 8;
            uncommonWeight = 7;
            rareWeight = 5;
        } else if (arcana > 0) {
            commonWeight = 6;
            uncommonWeight = 3;
            rareWeight = 1;
        } else {
            commonWeight = 4;
            uncommonWeight = 1;
            rareWeight = 0;
        }

// Convert the original weights into base probabilities.
        double baseTotal = commonWeight + uncommonWeight + rareWeight;

        double commonProbability = commonWeight / baseTotal;
        double uncommonProbability = uncommonWeight / baseTotal;
        double rareProbability = rareWeight / baseTotal;

// Calculate the current range's bonus progression.
        double progress = 0.0;
        double rareBonus = 0.0;
        double uncommonBonus = 0.0;

        if (arcana >= 1 && arcana <= 49) {
            progress = (arcana - 1) / 48.0;

            rareBonus = 0.05 * progress;
            uncommonBonus = 0.025 * progress;

        } else if (arcana >= 50 && arcana <= 99) {
            progress = (arcana - 50) / 49.0;

            rareBonus = 0.05 * progress;
            uncommonBonus = 0.025 * progress;

        } else if (arcana >= 100 && arcana <= 149) {
            progress = (arcana - 100) / 49.0;

            rareBonus = 0.03 * progress;
            uncommonBonus = 0.025 * progress;
        }

// Common loses exactly what Uncommon and Rare gain.
        double commonBonus = -(rareBonus + uncommonBonus);

// Apply the bonuses.
        commonProbability += commonBonus;
        uncommonProbability += uncommonBonus;
        rareProbability += rareBonus;

// A group with no candidates, or an original weight of zero,
// cannot receive selection probability.
        if (common.isEmpty() || commonWeight == 0) {
            commonProbability = 0.0;
        }

        if (uncommon.isEmpty() || uncommonWeight == 0) {
            uncommonProbability = 0.0;
        }

        if (rare.isEmpty() || rareWeight == 0) {
            rareProbability = 0.0;
        }

// Renormalize the remaining groups.
// This handles situations where one or more rarity groups are empty.
        double activeTotal =
                commonProbability
                        + uncommonProbability
                        + rareProbability;

        if (activeTotal > 0.0) {
            commonProbability /= activeTotal;
            uncommonProbability /= activeTotal;
            rareProbability /= activeTotal;
        }

// Assign weights so each rarity group receives its intended
// total probability, regardless of how many candidates it contains.
        supplementaries$addArcanaGroupWeights(
                weights, common, commonProbability
        );

        supplementaries$addArcanaGroupWeights(
                weights, uncommon, uncommonProbability
        );

        supplementaries$addArcanaGroupWeights(
                weights, rare, rareProbability
        );


        // Assign ranked weights within each rarity group.
// Each group keeps its existing total Arcana probability.
        supplementaries$addArcanaGroupWeights(
                weights, common, commonProbability
        );

        supplementaries$addArcanaGroupWeights(
                weights, uncommon, uncommonProbability
        );

        supplementaries$addArcanaGroupWeights(
                weights, rare, rareProbability
        );

        return weights;
    }


    @Unique
    private static final double supplementaries$ARCANA_RANKING_BONUS = 0.20;

    @Unique
    private static void supplementaries$addArcanaGroupWeights(
            Map<EnchantmentLevelEntry, Integer> weights,
            List<EnchantmentLevelEntry> group,
            double groupProbability
    ) {
        if (group.isEmpty() || groupProbability <= 0.0) {
            return;
        }

        // One enchantment has no competition, so it gets the entire group chance.
        if (group.size() == 1) {
            weights.put(
                    group.getFirst(),
                    Math.max(1, (int) Math.round(groupProbability * 1_000_000.0))
            );
            return;
        }

        // Sort by original vanilla weight, highest first.
        List<EnchantmentLevelEntry> sorted = new ArrayList<>(group);

        sorted.sort(
                Comparator.comparingInt(EnchantmentLevelEntry::getWeight)
                        .reversed()
        );

        int count = sorted.size();
        double[] rankingScores = new double[count];

        double totalRankingScore = 0.0;

        int index = 0;

        while (index < count) {
            int end = index + 1;
            int originalWeight = sorted.get(index).getWeight();

            // Find all enchantments tied at this original weight.
            while (end < count
                    && sorted.get(end).getWeight() == originalWeight) {
                end++;
            }

            // Tied enchantments share the average rank.
            double averageRank = (index + end - 1) / 2.0;

            double normalizedRank = averageRank / (count - 1);

            // Highest rank: 1 + bonus.
            // Lowest rank: 1 - bonus.
            double score =
                    1.0 + supplementaries$ARCANA_RANKING_BONUS
                            * (1.0 - 2.0 * normalizedRank);

            for (int i = index; i < end; i++) {
                rankingScores[i] = score;
                totalRankingScore += score;
            }

            index = end;
        }

        // Convert ranking scores into actual selection weights.
        for (int i = 0; i < count; i++) {
            double individualProbability =
                    groupProbability
                            * rankingScores[i]
                            / totalRankingScore;

            int assignedWeight = Math.max(
                    1,
                    (int) Math.round(individualProbability * 1_000_000.0)
            );

            weights.put(sorted.get(i), assignedWeight);
        }
    }

    @Unique
    private static boolean supplementaries$moveEqualBoundaryGroup(
            List<EnchantmentLevelEntry> from,
            List<EnchantmentLevelEntry> to
    ) {
        if (from.isEmpty() || to.isEmpty()) {
            return false;
        }

        int boundaryWeight = to.getLast().getWeight();

        if (from.getFirst().getWeight() != boundaryWeight) {
            return false;
        }

        while (!from.isEmpty()
                && from.getFirst().getWeight() == boundaryWeight) {
            to.add(from.removeFirst());
        }

        return true;
    }

    @Unique
    private static void supplementaries$moveWeightsAtLeast(
            List<EnchantmentLevelEntry> from,
            List<EnchantmentLevelEntry> to,
            int minimumWeight
    ) {
        Iterator<EnchantmentLevelEntry> iterator = from.iterator();

        while (iterator.hasNext()) {
            EnchantmentLevelEntry entry = iterator.next();

            if (entry.getWeight() >= minimumWeight) {
                to.add(entry);
                iterator.remove();
            }
        }
    }


    private static int supplementaries$toProvidedLevel(int originalLevel) {
        double providedLevel;

        if (originalLevel <= 30) {
            providedLevel = originalLevel * 0.8;
        } else {
            providedLevel = (30 * 0.8)
                    + ((originalLevel - 30) * 0.6);
        }

        // Minecraft requires an integer level.
        return Math.max(1, (int) Math.round(providedLevel));
    }

    @Unique
    private static final int[][] supplementaries$ETERNA_MAX_LEVELS = {
            // Eterna 0
            {0, 1, 1, 2, 2, 3, 3, 4, 5, 5, 6},

            // Eterna 1–49
            {0, 1, 1, 2, 2, 3, 4, 5, 6, 6, 7},

            // Eterna 50–99
            {0, 1, 2, 2, 3, 4, 4, 5, 6, 7, 8},

            // Eterna 100–149
            {0, 1, 2, 3, 4, 4, 5, 6, 7, 8, 9},

            // Eterna 150
            {0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10}
    };

    @Unique
    private static int supplementaries$getEternaTier(int eterna) {
        if (eterna <= 0) {
            return 0;
        }

        return Math.min(4, (eterna + 50) / 50);
    }


    @Unique
    private static int supplementaries$getEternaMaxLevelForTier(
            int maximumTableLevel,
            int tier
    ) {
        int level = MathHelper.clamp(
                maximumTableLevel,
                1,
                10
        );

        tier = MathHelper.clamp(tier, 0, 4);

        return supplementaries$ETERNA_MAX_LEVELS[tier][level];
    }

    @Unique
    private int supplementaries$getEternaMaxLevel(
            int maximumTableLevel
    ) {
        int eterna = MathHelper.clamp(
                this.supplementaries$getEterna(),
                0,
                150
        );

        return supplementaries$getEternaMaxLevelForTier(
                maximumTableLevel,
                supplementaries$getEternaTier(eterna)
        );
    }


    @Unique
    private int supplementaries$getQuantaMaximumCount(ItemStack stack) {
        int quanta = MathHelper.clamp(this.supplementaries$getQuanta(), 0, 150);

        if (quanta >= 150
                && stack.isIn(ModTags.Items.ENCHANTABLE_BOOKS)) {
            return 7;
        }

        if (quanta >= 100) return 6;
        if (quanta >= 50) return 5;

        return 4;
    }

    @Unique
    private int supplementaries$rollQuantaEnchantCount(
            Random random,
            int quanta,
            int maximumCount
    ) {
        quanta = MathHelper.clamp(quanta, 0, 150);
        maximumCount = MathHelper.clamp(maximumCount, 1, 7);

        // Base distribution: 20%, 30%, 40%, 10%.
        double[] baseDistribution = {
                0.0,
                0.20,
                0.30,
                0.40,
                0.10
        };

        // Quanta 0: use the base distribution.
        if (quanta == 0) {
            return Math.min(
                    supplementaries$chooseQuantaCount(
                            random,
                            baseDistribution
                    ),
                    maximumCount
            );
        }

        double[] start;
        double[] target;
        double progress;

        // Quanta 1–49
        if (quanta <= 49) {
            start = Arrays.copyOf(baseDistribution, baseDistribution.length);

            target = supplementaries$createQuantaTargetDistribution(
                    4, 0.90
            );

            progress = (quanta - 1) / 48.0;
        }

        // Quanta 50–99
        else if (quanta <= 99) {
            start = supplementaries$createQuantaTargetDistribution(
                    4, 0.90
            );

            start = supplementaries$introduceQuantaMaximum(start, 5);

            target = supplementaries$createQuantaTargetDistribution(
                    5, 0.90
            );

            progress = (quanta - 50) / 49.0;
        }

        // Quanta 100–149
        else if (quanta <= 149) {
            start = supplementaries$createQuantaTargetDistribution(
                    5, 0.90
            );

            start = supplementaries$introduceQuantaMaximum(start, 6);

            target = supplementaries$createQuantaTargetDistribution(
                    6, 0.90
            );

            progress = (quanta - 100) / 49.0;
        }

        // Quanta 150
        else {
            double[] distribution =
                    supplementaries$createQuantaTargetDistribution(
                            maximumCount,
                            0.95
                    );

            return Math.min(
                    supplementaries$chooseQuantaCount(
                            random,
                            distribution
                    ),
                    maximumCount
            );
        }

        double[] distribution = new double[target.length];

        for (int i = 1; i < target.length; i++) {
            distribution[i] =
                    start[i]
                            + (target[i] - start[i]) * progress;
        }

        return Math.min(
                supplementaries$chooseQuantaCount(
                        random,
                        distribution
                ),
                maximumCount
        );
    }

    @Unique
    private static double[] supplementaries$createQuantaTargetDistribution(
            int maximumCount,
            double maximumChance
    ) {
        double[] distribution = new double[maximumCount + 1];

        if (maximumCount <= 1) {
            distribution[1] = 1.0;
            return distribution;
        }

        double remainingChance = 1.0 - maximumChance;
        double totalWeight = maximumCount * (maximumCount - 1) / 2.0;

        for (int count = 1; count < maximumCount; count++) {
            distribution[count] =
                    remainingChance * count / totalWeight;
        }

        distribution[maximumCount] = maximumChance;

        return distribution;
    }

    @Unique
    private static double[] supplementaries$introduceQuantaMaximum(
            double[] previousDistribution,
            int newMaximum
    ) {
        double[] distribution = new double[newMaximum + 1];

        System.arraycopy(
                previousDistribution,
                0,
                distribution,
                0,
                previousDistribution.length
        );

        distribution[newMaximum] = 0.01;

        double remaining = 0.01;

        for (int count = 1; count < newMaximum && remaining > 0.0; count++) {
            double removed = Math.min(distribution[count], remaining);
            distribution[count] -= removed;
            remaining -= removed;
        }

        return distribution;
    }

    @Unique
    private static int supplementaries$chooseQuantaCount(
            Random random,
            double[] distribution
    ) {
        double roll = random.nextDouble();
        double cumulative = 0.0;

        for (int count = 1; count < distribution.length; count++) {
            cumulative += distribution[count];

            if (roll < cumulative) {
                return count;
            }
        }

        return distribution.length - 1;
    }


    private static int supplementaries$getCustomShelfCount(
            World world,
            BlockPos tablePos
    ) {
        int[] counts = new int[6];
        int halfUnits = 0;

        for (BlockPos offset : EnchantingTableBlock.POWER_PROVIDER_OFFSETS) {
            BlockPos shelfPos = tablePos.add(offset);
            BlockState state = world.getBlockState(shelfPos);

            BlockPos transmitterPos = tablePos.add(
                    offset.getX() / 2,
                    offset.getY(),
                    offset.getZ() / 2
            );

            if (!world.getBlockState(transmitterPos)
                    .isIn(BlockTags.ENCHANTMENT_POWER_TRANSMITTER)) {
                continue;
            }

            if (state.isOf(ModBlocks.FIRESHELF) && counts[0] < 10) {
                counts[0]++;
                halfUnits += 2;
            } else if (state.isOf(ModBlocks.INFUSED_FIRESHELF) && counts[1] < 10) {
                counts[1]++;
                halfUnits += 2;
            } else if (state.isOf(ModBlocks.MARINESHELF) && counts[2] < 10) {
                counts[2]++;
                halfUnits += 2;
            } else if (state.isOf(ModBlocks.INFUSED_MARINESHELF) && counts[3] < 10) {
                counts[3]++;
                halfUnits += 2;
            } else if (state.isOf(ModBlocks.GLOWING_INFUSED_MARINESHELF) && counts[4] < 15) {
                counts[4]++;
                halfUnits += 3;
            } else if (state.isOf(ModBlocks.GLOWING_INFUSED_FIRESHELF) && counts[5] < 15) {
                counts[5]++;
                halfUnits += 3;
            }
        }

        return halfUnits;
    }

    private static int supplementaries$calculateRequiredLevel(
            Random random,
            int slot,
            int vanillaBookshelves,
            int customShelfHalfUnits
    ) {
        int halfUnits = Math.min(vanillaBookshelves, 15) * 2
                + customShelfHalfUnits;

        // Equivalent to vanilla's bookshelfCount >> 1
        int bonus = halfUnits / 4;

        // Preserve vanilla's random calculation when the count is whole.
        int randomBonus;

        if (halfUnits % 2 == 0) {
            randomBonus = random.nextInt(halfUnits / 2 + 1);
        } else {
            double effectiveCount = halfUnits / 2.0;
            randomBonus = (int) Math.floor(
                    random.nextDouble() * (effectiveCount + 1.0)
            );
        }

        int level = random.nextInt(8) + 1 + bonus + randomBonus;

        return switch (slot) {
            case 0 -> Math.max(level / 3, 1);
            case 1 -> level * 2 / 3 + 1;
            case 2 -> Math.max(level, halfUnits);
            default -> 0;
        };
    }
}