package com.hellaverse.item;

import com.hellaverse.HellaverseMod;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.entity.living.LivingAttackEvent;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/** Efeitos da armadura Tek-Knight completa: voo, forca 3, haste 5, resistencia 3, imunidade a projeteis. */
@Mod.EventBusSubscriber(modid = HellaverseMod.MODID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public final class TekKnightEvents {
    private static final String FLIGHT_TAG = "hellaverse_tek_flight";

    private TekKnightEvents() {}

    @SubscribeEvent
    public static void onTick(LivingEvent.LivingTickEvent event) {
        LivingEntity entity = event.getEntity();
        if (entity.level().isClientSide) {
            return;
        }
        boolean full = TekKnightArmorItem.isFullSet(entity);
        if (full && entity.tickCount % 20 == 0) {
            entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 60, 2, true, false));
            entity.addEffect(new MobEffectInstance(MobEffects.DIG_SPEED, 60, 4, true, false));
            entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 60, 2, true, false));
        }
        if (full && entity.level() instanceof ServerLevel server && !entity.onGround()
                && (entity.getDeltaMovement().lengthSqr() > 0.01D || entity instanceof ServerPlayer p && p.getAbilities().flying)) {
            double yaw = Math.toRadians(entity.yBodyRot);
            Vec3 back = new Vec3(Math.sin(yaw), 0.0D, -Math.cos(yaw)).scale(0.35D);
            double x = entity.getX() + back.x;
            double y = entity.getY() + entity.getBbHeight() * 0.65D;
            double z = entity.getZ() + back.z;
            server.sendParticles(ParticleTypes.FLAME, x, y, z, 4, 0.12D, 0.1D, 0.12D, 0.02D);
            server.sendParticles(ParticleTypes.SMOKE, x, y, z, 1, 0.1D, 0.1D, 0.1D, 0.01D);
        }
        if (entity instanceof ServerPlayer player) {
            CompoundTag data = player.getPersistentData();
            boolean spectatorOrCreative = player.isCreative() || player.isSpectator();
            if (full) {
                if (!player.getAbilities().mayfly) {
                    player.getAbilities().mayfly = true;
                    data.putBoolean(FLIGHT_TAG, true);
                    player.onUpdateAbilities();
                }
            } else if (data.getBoolean(FLIGHT_TAG)) {
                data.putBoolean(FLIGHT_TAG, false);
                if (!spectatorOrCreative) {
                    player.getAbilities().mayfly = false;
                    player.getAbilities().flying = false;
                    player.onUpdateAbilities();
                }
            }
        }
    }

    @SubscribeEvent
    public static void onAttack(LivingAttackEvent event) {
        LivingEntity victim = event.getEntity();
        if (TekKnightArmorItem.isFullSet(victim)
                && (event.getSource().is(DamageTypeTags.IS_PROJECTILE) || event.getSource().getDirectEntity() instanceof Projectile)) {
            event.setCanceled(true);
        }
    }
}
