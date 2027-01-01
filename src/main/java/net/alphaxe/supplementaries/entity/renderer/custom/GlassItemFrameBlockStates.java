package net.alphaxe.supplementaries.entity.renderer.custom;

import net.alphaxe.supplementaries.Supplementaries;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.Properties;
import net.minecraft.util.Identifier;

public class GlassItemFrameBlockStates {

    private static final StateManager<Block, BlockState> GLASS_ITEM_FRAME =
            createStateManager();

    private static final StateManager<Block, BlockState> GLOW_GLASS_ITEM_FRAME =
            createStateManager();

    private static StateManager<Block, BlockState> createStateManager() {
        return new StateManager.Builder<Block, BlockState>(Blocks.AIR)
                .add(Properties.MAP)
                .build(Block::getDefaultState, BlockState::new);
    }

    public static BlockState getStateForItemFrame(boolean glow, boolean hasMap) {
        return (glow ? GLOW_GLASS_ITEM_FRAME : GLASS_ITEM_FRAME)
                .getDefaultState()
                .with(Properties.MAP, hasMap);
    }

    public static StateManager<Block, BlockState> getStateManager(Identifier id) {
        if (id.equals(Identifier.of(Supplementaries.MOD_ID, "glass_item_frame"))) {
            return GLASS_ITEM_FRAME;
        }

        if (id.equals(Identifier.of(Supplementaries.MOD_ID, "glow_glass_item_frame"))) {
            return GLOW_GLASS_ITEM_FRAME;
        }

        return null;
    }
}