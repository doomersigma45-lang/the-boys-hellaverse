package com.hellaverse.entity.goal;

import java.util.EnumSet;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.phys.Vec3;

/** Segura o oponente a sua frente e desfere uma sequencia de golpes (8 golpes em 2 s), terminando com um arremesso. */
public class GrabBarrageGoal extends Goal {
    private static final double TRIGGER_RANGE = 6.0D;
    private static final int HITS = 8;
    private static final int HIT_INTERVAL = 5;
    private static final int COOLDOWN = 200;

    private final Mob mob;
    private final float damagePerHit;
    private long nextAllowedTime;
    private int ticks;
    private int hits;

    public GrabBarrageGoal(Mob mob, float damagePerHit) {
        this.mob = mob;
        this.damagePerHit = damagePerHit;
        setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK));
    }

    @Override
    public boolean canUse() {
        LivingEntity target = mob.getTarget();
        return target != null && target.isAlive() && mob.level().getGameTime() >= nextAllowedTime
                && mob.distanceToSqr(target) <= TRIGGER_RANGE * TRIGGER_RANGE && mob.hasLineOfSight(target);
    }

    @Override
    public boolean canContinueToUse() {
        LivingEntity target = mob.getTarget();
        return hits < HITS && target != null && target.isAlive() && mob.distanceToSqr(target) <= 12.0D * 12.0D;
    }

    @Override
    public void start() {
        ticks = 0;
        hits = 0;
        mob.getNavigation().stop();
        mob.playSound(SoundEvents.ENDER_DRAGON_GROWL, 1.5F, 1.2F);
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
        LivingEntity target = mob.getTarget();
        if (target == null) {
            return;
        }
        mob.getLookControl().setLookAt(target, 60.0F, 60.0F);
        mob.setDeltaMovement(mob.getDeltaMovement().scale(0.5D));
        // Mantem o alvo preso a frente do mob
        Vec3 hold = mob.position().add(mob.getLookAngle().multiply(1.0D, 0.0D, 1.0D).normalize().scale(1.6D));
        Vec3 pull = hold.subtract(target.position());
        target.setDeltaMovement(pull.x * 0.5D, Math.max(-0.1D, Math.min(0.2D, pull.y * 0.3D)), pull.z * 0.5D);
        target.hurtMarked = true;
        target.fallDistance = 0.0F;

        if (++ticks % HIT_INTERVAL == 0) {
            hits++;
            mob.swing(hits % 2 == 0 ? InteractionHand.MAIN_HAND : InteractionHand.OFF_HAND);
            target.invulnerableTime = 0;
            target.hurt(mob.damageSources().mobAttack(mob), damagePerHit);
            if (mob.level() instanceof ServerLevel level) {
                level.sendParticles(ParticleTypes.CRIT, target.getX(), target.getY() + 1.0D, target.getZ(), 10, 0.3D, 0.4D, 0.3D, 0.2D);
            }
            if (hits >= HITS) { // golpe final: arremessa
                Vec3 away = target.position().subtract(mob.position());
                Vec3 flat = new Vec3(away.x, 0.0D, away.z);
                flat = flat.lengthSqr() < 1.0E-4D ? mob.getLookAngle() : flat.normalize();
                target.setDeltaMovement(flat.x * 2.0D, 0.6D, flat.z * 2.0D);
                target.hurtMarked = true;
                target.hasImpulse = true;
            }
        }
    }
}
