package com.hellaverse.entity.goal;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.phys.Vec3;

/** Estocada de lanca de longe (ate ~9,5 blocos): dano direto no alvo com linha de visao. */
public class SpearPokeGoal extends Goal {
    private static final double MIN_RANGE = 3.0D;
    private static final double MAX_RANGE = 9.5D;

    private final Mob mob;
    private final float damage;
    private long nextAllowedTime;

    public SpearPokeGoal(Mob mob, float damage) {
        this.mob = mob;
        this.damage = damage;
    }

    @Override
    public boolean canUse() {
        LivingEntity target = mob.getTarget();
        if (target == null || !target.isAlive() || mob.level().getGameTime() < nextAllowedTime
                || !mob.hasLineOfSight(target)) {
            return false;
        }
        double distance = mob.distanceTo(target);
        return distance >= MIN_RANGE && distance <= MAX_RANGE;
    }

    @Override
    public boolean canContinueToUse() {
        return false;
    }

    @Override
    public void start() {
        LivingEntity target = mob.getTarget();
        nextAllowedTime = mob.level().getGameTime() + 30;
        if (target == null) {
            return;
        }
        mob.getLookControl().setLookAt(target, 60.0F, 60.0F);
        mob.swing(InteractionHand.MAIN_HAND);
        mob.playSound(SoundEvents.PLAYER_ATTACK_SWEEP, 1.0F, 1.2F);
        if (mob.level() instanceof ServerLevel level) {
            Vec3 from = mob.getEyePosition().add(0.0D, -0.3D, 0.0D);
            Vec3 delta = target.getEyePosition().subtract(from);
            Vec3 step = delta.normalize().scale(0.5D);
            Vec3 p = from;
            for (double d = 0.0D; d < delta.length(); d += 0.5D) {
                level.sendParticles(ParticleTypes.CRIT, p.x, p.y, p.z, 1, 0.0D, 0.0D, 0.0D, 0.0D);
                p = p.add(step);
            }
        }
        target.hurt(mob.damageSources().mobAttack(mob), damage);
    }
}
