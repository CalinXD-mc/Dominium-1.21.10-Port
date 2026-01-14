package dev.cxd.dominium.network;

import dev.cxd.dominium.client.ScreenShakeManager;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.Identifier;

public record ScreenShakeS2CPacket(float intensity, int duration) implements CustomPayload {

    public static final CustomPayload.Id<ScreenShakeS2CPacket> ID =
            new CustomPayload.Id<>(Identifier.of("dominium", "screen_shake"));

    public static final PacketCodec<RegistryByteBuf, ScreenShakeS2CPacket> CODEC =
            PacketCodec.tuple(
                    PacketCodecs.FLOAT, ScreenShakeS2CPacket::intensity,
                    PacketCodecs.VAR_INT, ScreenShakeS2CPacket::duration,
                    ScreenShakeS2CPacket::new
            );

    @Override
    public Id<? extends CustomPayload> getId() {
        return ID;
    }

    /**
     * Send screen shake to a specific player
     */
    public static void send(ServerPlayerEntity player, float intensity, int duration) {
        ServerPlayNetworking.send(player, new ScreenShakeS2CPacket(intensity, duration));
    }

    /**
     * Send screen shake to all players near a position
     */
    public static void sendToNearby(ServerPlayerEntity sourcePlayer, double range, float intensity, int duration) {
        for (ServerPlayerEntity player : sourcePlayer.getEntityWorld().getPlayers()) {
            if (player.squaredDistanceTo(sourcePlayer) <= range * range) {
                send(player, intensity, duration);
            }
        }
    }

    /**
     * Register the client-side packet handler
     */
    public static void registerClient() {
        ClientPlayNetworking.registerGlobalReceiver(ID, (payload, context) -> {
            context.client().execute(() -> {
                ScreenShakeManager.shake(payload.intensity, payload.duration);
            });
        });
    }

    public static void register() {
        net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry.playS2C().register(ID, CODEC);
    }
}