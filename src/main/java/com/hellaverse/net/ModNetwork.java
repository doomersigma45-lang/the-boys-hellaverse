package com.hellaverse.net;

import com.hellaverse.HellaverseMod;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.network.NetworkDirection;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.simple.SimpleChannel;

public final class ModNetwork {
    private static final String PROTOCOL = "1";
    public static final SimpleChannel CHANNEL = NetworkRegistry.newSimpleChannel(
            new ResourceLocation(HellaverseMod.MODID, "main"), () -> PROTOCOL, PROTOCOL::equals, PROTOCOL::equals);

    private ModNetwork() {}

    public static void register() {
        CHANNEL.messageBuilder(FireTekMissilePacket.class, 0, NetworkDirection.PLAY_TO_SERVER)
                .encoder(FireTekMissilePacket::encode)
                .decoder(FireTekMissilePacket::decode)
                .consumerMainThread(FireTekMissilePacket::handle)
                .add();
    }
}
