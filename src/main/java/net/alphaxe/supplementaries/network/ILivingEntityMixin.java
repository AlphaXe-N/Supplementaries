package net.alphaxe.supplementaries.network;

import net.minecraft.world.dimension.DimensionType;

public interface ILivingEntityMixin {

    boolean voidtotem$isFallDamageImmune();

    void voidtotem$setFallDamageImmune(boolean immune);

    long voidtotem$getLastSaveBlockPosAsLong();

    void voidtotem$setLastSaveBlockPosAsLong(long pos);

    DimensionType voidtotem$getLastSaveBlockDim();

    void voidtotem$setLastSaveBlockDim(DimensionType dimensionType);
}