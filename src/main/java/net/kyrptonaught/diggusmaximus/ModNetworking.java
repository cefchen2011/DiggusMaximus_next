package net.kyrptonaught.diggusmaximus;

import net.kyrptonaught.diggusmaximus.fabric.ModNetworkingImpl;
import net.kyrptonaught.diggusmaximus.networking.ExcavateFailedPacket;
import net.kyrptonaught.diggusmaximus.networking.ExcavatePacket;
import net.minecraft.server.level.ServerPlayer;

public class ModNetworking {
    public static void sendExcavatePacket(ExcavatePacket packet) {
        ModNetworkingImpl.sendExcavatePacket(packet);
    }

    public static void sendFailedPacket(ServerPlayer player, ExcavateFailedPacket packet) {
        ModNetworkingImpl.sendFailedPacket(player, packet);
    }

    public static void registerPackets() {
        ModNetworkingImpl.registerPackets();
    }
}
