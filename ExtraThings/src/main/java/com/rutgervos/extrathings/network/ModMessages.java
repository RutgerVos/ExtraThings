package com.rutgervos.extrathings.network;

import com.rutgervos.extrathings.ExtraThings;
import com.rutgervos.extrathings.network.packet.DrinkPotionPouchC2SPacket;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.network.ChannelBuilder;
import net.minecraftforge.network.NetworkDirection;
import net.minecraftforge.network.PacketDistributor;
import net.minecraftforge.network.SimpleChannel;

public class ModMessages {
    private static SimpleChannel INSTANCE;
    private static int packetId = 0;

    private static int id() {
        return packetId++;
    }

    public static void register() {
        SimpleChannel net = ChannelBuilder
                .named(ResourceLocation.fromNamespaceAndPath(ExtraThings.MODID, "messages"))
                .networkProtocolVersion(1)
                .clientAcceptedVersions((status, version) -> true)
                .serverAcceptedVersions((status, version) -> true)
                .simpleChannel();

        INSTANCE = net;

        net.messageBuilder(DrinkPotionPouchC2SPacket.class, id(), NetworkDirection.PLAY_TO_SERVER)
                .decoder(DrinkPotionPouchC2SPacket::new)
                .encoder(DrinkPotionPouchC2SPacket::encode)
                .consumerMainThread(DrinkPotionPouchC2SPacket::handle)
                .add();
    }

    public static <MSG> void sendToServer(MSG message) {
        INSTANCE.send(message, PacketDistributor.SERVER.noArg());
    }
}