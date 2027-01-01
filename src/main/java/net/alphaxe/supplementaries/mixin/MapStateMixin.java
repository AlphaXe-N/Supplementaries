package net.alphaxe.supplementaries.mixin;

import net.minecraft.registry.entry.RegistryEntry;
import com.mojang.datafixers.util.Pair;
import net.minecraft.world.WorldAccess;
import net.minecraft.item.map.MapDecorationType;
import net.minecraft.item.map.MapDecorationTypes;
import net.minecraft.item.map.MapState;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(MapState.class)
public abstract class MapStateMixin {

    @Shadow
    private byte getPlayerMarkerRotation(@Nullable WorldAccess world, double rotation) {
        throw new AssertionError();
    }

    @Inject(
            method = "getPlayerMarkerAndRotation",
            at = @At("RETURN"),
            cancellable = true
    )
    private void rotateOffMapMarkers(
            RegistryEntry<MapDecorationType> type,
            @Nullable WorldAccess world,
            double rotation,
            float dx,
            float dz,
            CallbackInfoReturnable<Pair<RegistryEntry<MapDecorationType>, Byte>> cir
    ) {
        Pair<RegistryEntry<MapDecorationType>, Byte> pair = cir.getReturnValue();

        if (pair == null) return;

        RegistryEntry<MapDecorationType> markerType = pair.getFirst();

        if (markerType.matches(MapDecorationTypes.PLAYER_OFF_MAP)
                || markerType.matches(MapDecorationTypes.PLAYER_OFF_LIMITS)) {

            cir.setReturnValue(
                    Pair.of(markerType, this.getPlayerMarkerRotation(world, rotation))
            );
        }
    }
}