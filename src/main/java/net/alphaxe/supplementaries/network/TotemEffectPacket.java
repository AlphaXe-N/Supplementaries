package net.alphaxe.supplementaries.network;

import net.alphaxe.supplementaries.Supplementaries;
import net.minecraft.item.ItemStack;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.util.Identifier;

public record TotemEffectPacket(ItemStack itemStack, int entityId)
        implements CustomPayload {

    public static final Id<TotemEffectPacket> ID =
            new Id<>(Identifier.of(Supplementaries.MOD_ID, "totem_effect_packet"));

    public static final PacketCodec<RegistryByteBuf, TotemEffectPacket> CODEC =
            PacketCodec.tuple(
                    ItemStack.PACKET_CODEC,
                    TotemEffectPacket::itemStack,
                    PacketCodecs.VAR_INT,
                    TotemEffectPacket::entityId,
                    TotemEffectPacket::new
            );

    @Override
    public Id<? extends CustomPayload> getId() {
        return ID;
    }
}