package net.alphaxe.supplementaries.network;

import net.alphaxe.supplementaries.Supplementaries;
import net.minecraft.item.ItemStack;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.util.Identifier;

public record DecorativeArmorUpdatePayload(
        int entityId,
        int slot,
        ItemStack stack
) implements CustomPayload {

    public static final Id<DecorativeArmorUpdatePayload> ID =
            new Id<>(
                    Identifier.of(
                            Supplementaries.MOD_ID,
                            "decorative_armor_update"
                    )
            );
    public static final PacketCodec<RegistryByteBuf, DecorativeArmorUpdatePayload> CODEC =
            PacketCodec.tuple(
                    PacketCodecs.VAR_INT,
                    DecorativeArmorUpdatePayload::entityId,
                    PacketCodecs.VAR_INT,
                    DecorativeArmorUpdatePayload::slot,
                    ItemStack.OPTIONAL_PACKET_CODEC,
                    DecorativeArmorUpdatePayload::stack,
                    DecorativeArmorUpdatePayload::new
            );

    public DecorativeArmorUpdatePayload {
        stack = stack.copy();
    }

    @Override
    public Id<DecorativeArmorUpdatePayload> getId() {
        return ID;
    }
}