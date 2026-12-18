package com.hellaverse.net;

import com.hellaverse.entity.TekMissileEntity;
import com.hellaverse.item.TekKnightArmorItem;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.Item;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.network.NetworkEvent;
import java.util.function.Supplier;

/** Cliente -> servidor: o jogador apertou R com a Tek-Knight completa. */
public class FireTekMissilePacket {
    private static final int COOLDOWN_TICKS = 10;

    public FireTekMissilePacket() {}

    public static void encode(FireTekMissilePacket msg, FriendlyByteBuf buf) {}

    public static FireTekMissilePacket decode(FriendlyByteBuf buf) {
        return new FireTekMissilePacket();
    }

    public static void handle(FireTekMissilePacket msg, Supplier<NetworkEvent.Context> ctx) {
        NetworkEvent.Context context = ctx.get();
        ServerPlayer player = context.getSender();
        if (player != null && TekKnightArmorItem.isFullSet(player)) {
            Item marker = player.getItemBySlot(EquipmentSlot.CHEST).getItem();
            if (!player.getCooldowns().isOnCooldown(marker)) {
                player.getCooldowns().addCooldown(marker, COOLDOWN_TICKS);
                Vec3 look = player.getLookAngle();
                Vec3 from = player.getEyePosition().add(look.scale(1.2D));
                player.level().addFreshEntity(new TekMissileEntity(player.level(), player, from, look));
                player.level().playSound(null, player.blockPosition(), SoundEvents.FIREWORK_ROCKET_LAUNCH,
                        SoundSource.PLAYERS, 1.5F, 0.8F);
            }
        }
        context.setPacketHandled(true);
    }
}
