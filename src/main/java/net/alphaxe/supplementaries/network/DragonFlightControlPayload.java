package net.alphaxe.supplementaries.network;

import net.alphaxe.supplementaries.Supplementaries;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.util.Identifier;

public record DragonFlightControlPayload(boolean descending)
        implements CustomPayload {

    public static final Id<DragonFlightControlPayload> ID =
            new Id<>(Identifier.of(
                    Supplementaries.MOD_ID,
                    "dragon_flight_control"
            ));

    public static final PacketCodec<RegistryByteBuf, DragonFlightControlPayload> CODEC =
            PacketCodec.tuple(
                    PacketCodecs.BOOLEAN,
                    DragonFlightControlPayload::descending,
                    DragonFlightControlPayload::new
            );

    @Override
    public Id<DragonFlightControlPayload> getId() {
        return ID;
    }
}