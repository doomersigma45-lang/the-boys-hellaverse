package com.hellaverse.entity.goal;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;

/** Congela uma entidade por alguns segundos: imobiliza (lentidao maxima, sem pulo) e aplica o efeito visual de gelo. */
public final class FreezeUtil {
    public static final int FREEZE_TICKS = 80; // 4 segundos

    private FreezeUtil() {}

    public static void freeze(LivingEntity victim) {
        victim.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, FREEZE_TICKS, 9, false, true));
        victim.addEffect(new MobEffectInstance(MobEffects.JUMP, FREEZE_TICKS, 128, false, false));
        victim.setTicksFrozen(Math.max(victim.getTicksFrozen(), victim.getTicksRequiredToFreeze() + FREEZE_TICKS));
        victim.setDeltaMovement(0.0D, Math.min(0.0D, victim.getDeltaMovement().y), 0.0D);
        if (victim.level() instanceof ServerLevel level) {
            level.sendParticles(ParticleTypes.SNOWFLAKE, victim.getX(), victim.getY() + victim.getBbHeight() / 2, victim.getZ(),
                    25, 0.4D, 0.7D, 0.4D, 0.02D);
        }
    }
}
