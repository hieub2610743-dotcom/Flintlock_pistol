package com.sunghoamai.network;

import com.sunghoamai.SungHoaMaiMod;
import com.sunghoamai.item.RepeatingFlintlockPistolItem;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.item.ItemStack;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.Identifier;

public class ModNetworking {
    public static final Identifier C2S_SHOOT   = SungHoaMaiMod.id("pistol_shoot");
    public static final Identifier C2S_RELOAD  = SungHoaMaiMod.id("pistol_reload");
    public static final Identifier C2S_INSPECT = SungHoaMaiMod.id("pistol_inspect");
    public static final Identifier S2C_RECOIL  = SungHoaMaiMod.id("pistol_recoil");

    public static void registerC2SPackets() {
        ServerPlayNetworking.registerGlobalReceiver(C2S_SHOOT, (server, player, handler, buf, responseSender) ->
                server.execute(() -> {
                    ItemStack mainHand = player.getMainHandStack();
                    if (mainHand.getItem() instanceof RepeatingFlintlockPistolItem pistol) {
                        pistol.handleShootInput(player.getServerWorld(), player);
                    }
                })
        );

        ServerPlayNetworking.registerGlobalReceiver(C2S_RELOAD, (server, player, handler, buf, responseSender) ->
                server.execute(() -> {
                    ItemStack mainHand = player.getMainHandStack();
                    if (mainHand.getItem() instanceof RepeatingFlintlockPistolItem pistol) {
                        pistol.handleReloadInput(player.getServerWorld(), player);
                    }
                })
        );

        ServerPlayNetworking.registerGlobalReceiver(C2S_INSPECT, (server, player, handler, buf, responseSender) ->
                server.execute(() -> {
                    ItemStack mainHand = player.getMainHandStack();
                    if (mainHand.getItem() instanceof RepeatingFlintlockPistolItem pistol) {
                        pistol.handleInspectInput(player.getServerWorld(), player);
                    }
                })
        );
    }

    public static void registerS2CPackets() {
        ClientPlayNetworking.registerGlobalReceiver(S2C_RECOIL, (client, handler, buf, responseSender) -> {
            float pitchKick = buf.readFloat();
            float yawKick = buf.readFloat();
            client.execute(() -> {
                if (client.player != null) {
                    client.player.setPitch(client.player.getPitch() - pitchKick);
                    client.player.setYaw(client.player.getYaw() + yawKick);
                }
            });
        });
    }

    public static void sendShootPacket() {
        ClientPlayNetworking.send(C2S_SHOOT, PacketByteBufs.empty());
    }

    public static void sendReloadPacket() {
        ClientPlayNetworking.send(C2S_RELOAD, PacketByteBufs.empty());
    }

    public static void sendInspectPacket() {
        ClientPlayNetworking.send(C2S_INSPECT, PacketByteBufs.empty());
    }

    public static void sendRecoilPacket(ServerPlayerEntity player, float pitchKick, float yawKick) {
        PacketByteBuf buf = PacketByteBufs.create();
        buf.writeFloat(pitchKick);
        buf.writeFloat(yawKick);
        ServerPlayNetworking.send(player, S2C_RECOIL, buf);
    }
}
