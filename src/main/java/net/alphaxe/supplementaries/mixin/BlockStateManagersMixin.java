package net.alphaxe.supplementaries.mixin;


import net.alphaxe.supplementaries.entity.renderer.custom.GlassItemFrameBlockStates;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.client.render.model.BlockStateManagers;
import net.minecraft.state.StateManager;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.function.Function;

@Mixin(BlockStateManagers.class)
public class BlockStateManagersMixin {

    @Inject(
            method = "createIdToManagerMapper",
            at = @At("RETURN"),
            cancellable = true
    )
    private static void supplementaries$addGlassItemFrameStates(
            CallbackInfoReturnable<Function<Identifier, StateManager<Block, BlockState>>> cir
    ) {
        Function<Identifier, StateManager<Block, BlockState>> original = cir.getReturnValue();

        cir.setReturnValue(id -> {
            StateManager<Block, BlockState> custom =
                    GlassItemFrameBlockStates.getStateManager(id);

            return custom != null ? custom : original.apply(id);
        });
    }
}