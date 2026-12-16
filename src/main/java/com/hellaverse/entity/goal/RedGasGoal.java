package com.hellaverse.entity.goal;

import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.Goal;
import org.joml.Vector3f;

/** Solta uma nuvem de gas vermelho em volta do mob: quem respirar ganha nausea. Nao impede de andar nem atirar. */
public class RedGasGoal extends Goal {
    private static final DustParticleOptions RED = new DustParticleOptions(new Vector3f(0.85F, 0.05F, 0.08F), 2.0F);
    private static final double TRIGGER_RANGE = 10.0D;
    private static final double RADIUS = 5.0D;
    private static final int DURATION = 80;
    private static final int COOLDOWN = 200;

    private final Mob mob;
    private long nextAllowedTime;
    private int ticks;

    public RedGasGoal(Mob mob) {
        this.mob = mob;
    }

    @Override
    public boolean canUse() {
        LivingEntity target = mob.getTarget();
        return target != null && target.isAlive() && mob.level().getGameTime() >= nextAllowedTime
                && mob.distanceToSqr(target) <= TRIGGER_RANGE * TRIGGER_RANGE;
    }

    @Override
    public boolean canContinueToUse() {
        return ticks < DURATION;
    }

    @Override
    public void start() {
        ticks = 0;
        mob.playSound(SoundEvents.FIRE_EXTINGUISH, 1.5F, 0.6F);
    }

    @Override
    public void stop() {
        nextAllowedTime = mob.level().getGameTime() + COOLDOWN;
    }

    @Override
    public boolean requiresUpdateEveryTick() {
        return true;
    }

    @Override
    public void tick() {
        ticks++;
        if (!(mob.level() instanceof ServerLevel level)) {
            return;
        }
        level.sendParticles(RED, mob.getX(), mob.getY() + 1.0D, mob.getZ(), 12, RADIUS * 0.45D, 0.8D, RADIUS * 0.45D, 0.0D);
        if (ticks % 10 == 0) {
            for (LivingEntity e : level.getEntitiesOfClass(LivingEntity.class, mob.getBoundingBox().inflate(RADIUS, 2.0D, RADIUS),
                    e -> e != mob && e.isAlive() && e.getType() != mob.getType())) {
                e.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 200, 0));
            }
        }
    }
}
