package net.alphaxe.supplementaries.network;

import net.alphaxe.supplementaries.Supplementaries;
import net.minecraft.item.ItemStack;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.util.Identifier;

public record DecorativeArmorSyncPayload(
        int slot,
        ItemStack stack
) implements CustomPayload {

    public static final Id<DecorativeArmorSyncPayload> ID =
            new Id<>(Identifier.of(Supplementaries.MOD_ID, "decorative_armor_sync"));

    public static final PacketCodec<RegistryByteBuf, DecorativeArmorSyncPayload> CODEC =
            PacketCodec.tuple(
                    PacketCodecs.VAR_INT,
                    DecorativeArmorSyncPayload::slot,
                    ItemStack.OPTIONAL_PACKET_CODEC,
                    DecorativeArmorSyncPayload::stack,
                    DecorativeArmorSyncPayload::new
            );

    public DecorativeArmorSyncPayload {
        stack = stack.copy();
    }

    @Override
    public Id<DecorativeArmorSyncPayload> getId() {
        return ID;
    }
}