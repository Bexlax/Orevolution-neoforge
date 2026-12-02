package net.bexla.orevolution.content.types.packets;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;

import static net.bexla.orevolution.Orevolution.lc;

public record AvoidDeathEffectPayload(int entityId, float recoveredHealth) implements CustomPacketPayload {

    public static final Type<AvoidDeathEffectPayload> TYPE =
            new CustomPacketPayload.Type<>(lc("totem_effect"));

    public static final StreamCodec<RegistryFriendlyByteBuf, AvoidDeathEffectPayload> STREAM_CODEC =
            StreamCodec.composite(
                    ByteBufCodecs.VAR_INT,
                    AvoidDeathEffectPayload::entityId,
                    ByteBufCodecs.FLOAT,
                    AvoidDeathEffectPayload::recoveredHealth,
                    AvoidDeathEffectPayload::new
            );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}