package net.alphaxe.supplementaries.util;

import net.alphaxe.supplementaries.Supplementaries;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Identifier;

public class ModTags {
    public static class Blocks {
        public static final TagKey<Block> CAVE_ROOT_GROWABLE = createTag("cave_root_growable");

        private static TagKey<Block> createTag(String name) {
            return TagKey.of(RegistryKeys.BLOCK, Identifier.of(Supplementaries.MOD_ID, name));
        }
    }

    public static class Items {
        public static final TagKey<Item> ENCHANTABLE_BOOKS = createTag("enchantable_books");
        public static final TagKey<Item> GLASS_DOORS = createTag("glass_doors");
        public static final TagKey<Item> GLASS_TRAPDOORS = createTag("glass_trapdoors");

        private static TagKey<Item> createTag(String name) {
            return TagKey.of(RegistryKeys.ITEM, Identifier.of(Supplementaries.MOD_ID, name));
        }
    }
}