package net.alphaxe.supplementaries.datagen;

import net.alphaxe.supplementaries.Supplementaries;
import net.minecraft.client.data.Model;
import net.minecraft.client.data.Models;
import net.minecraft.client.data.TextureKey;
import net.minecraft.util.Identifier;

import java.util.Optional;

public class ModModels extends Models {
    public static final Model GLASS_DOOR_BOTTOM_LEFT =
            block("parent_glass_door_bottom_left", "_bottom_left",
                    TextureKey.PARTICLE, TextureKey.DOWN,
                    TextureKey.SIDE, TextureKey.BOTTOM);

    public static final Model GLASS_DOOR_BOTTOM_LEFT_OPEN =
            block("parent_glass_door_bottom_left_open", "_bottom_left_open",
                    TextureKey.PARTICLE, TextureKey.DOWN,
                    TextureKey.SIDE, TextureKey.BOTTOM);

    public static final Model GLASS_DOOR_BOTTOM_RIGHT =
            block("parent_glass_door_bottom_right", "_bottom_right",
                    TextureKey.PARTICLE, TextureKey.DOWN,
                    TextureKey.SIDE, TextureKey.BOTTOM);

    public static final Model GLASS_DOOR_BOTTOM_RIGHT_OPEN =
            block("parent_glass_door_bottom_right_open", "_bottom_right_open",
                    TextureKey.PARTICLE, TextureKey.DOWN,
                    TextureKey.SIDE, TextureKey.BOTTOM);

    public static final Model GLASS_DOOR_TOP_LEFT =
            block("parent_glass_door_top_left", "_top_left",
                    TextureKey.PARTICLE, TextureKey.UP,
                    TextureKey.SIDE, TextureKey.TOP);

    public static final Model GLASS_DOOR_TOP_LEFT_OPEN =
            block("parent_glass_door_top_left_open", "_top_left_open",
                    TextureKey.PARTICLE, TextureKey.UP,
                    TextureKey.SIDE, TextureKey.TOP);

    public static final Model GLASS_DOOR_TOP_RIGHT =
            block("parent_glass_door_top_right", "_top_right",
                    TextureKey.PARTICLE, TextureKey.UP,
                    TextureKey.SIDE, TextureKey.TOP);

    public static final Model GLASS_DOOR_TOP_RIGHT_OPEN =
            block("parent_glass_door_top_right_open", "_top_right_open",
                    TextureKey.PARTICLE, TextureKey.UP,
                    TextureKey.SIDE, TextureKey.TOP);

    public static final Model TEMPLATE_GLASS_TRAPDOOR_TOP =
            block("template_glass_trapdoor_top", "_top",
                    TextureKey.TEXTURE, TextureKey.SIDE);

    public static final Model TEMPLATE_GLASS_TRAPDOOR_BOTTOM =
            block("template_glass_trapdoor_bottom", "_bottom",
                    TextureKey.TEXTURE, TextureKey.SIDE);

    public static final Model TEMPLATE_GLASS_TRAPDOOR_OPEN =
            block(
                    "template_glass_trapdoor_open",
                    "_open",
                    TextureKey.TEXTURE,
                    TextureKey.SIDE,
                    TextureKey.UP
            );

    private static Model block(String parent, String variant, TextureKey... requiredTextureKeys) {
        return new Model(Optional.of(Identifier.of(Supplementaries.MOD_ID, "block/" + parent)), Optional.of(variant), requiredTextureKeys);
    }
}
