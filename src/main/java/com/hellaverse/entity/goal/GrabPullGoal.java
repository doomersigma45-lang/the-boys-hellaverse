package com.hellaverse.entity.goal;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.phys.Vec3;

/** Agarra o oponente que se afasta: puxa o alvo para perto e o prende (lentidao forte) por 1 s. */
public class GrabPullGoal extends Goal {
    private static final double MIN_RANGE = 4.0D;
    private static final double MAX_RANGE = 20.0D;

    private final Mob mob;
    private long nextAllowedTime;

    public GrabPullGoal(Mob mob) {
        this.mob = mob;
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
        nextAllowedTime = mob.level().getGameTime() + 80;
        if (target == null) {
            return;
        }
        mob.swing(InteractionHand.MAIN_HAND);
        mob.playSound(SoundEvents.FISHING_BOBBER_RETRIEVE, 1.5F, 0.6F);
        Vec3 pull = mob.position().subtract(target.position());
        Vec3 flat = new Vec3(pull.x, 0.0D, pull.z);
        if (flat.lengthSqr() > 1.0E-4D) {
            double strength = Math.min(2.2D, 0.5D + pull.length() * 0.12D);
            flat = flat.normalize().scale(strength);
            target.setDeltaMovement(flat.x, 0.2D, flat.z);
            target.hurtMarked = true;
            target.hasImpulse = true;
        }
        target.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 20, 4, false, true, true));
        if (mob.level() instanceof ServerLevel level) {
            Vec3 from = mob.getEyePosition();
            Vec3 step = target.getEyePosition().subtract(from).normalize().scale(0.5D);
            Vec3 p = from;
            for (double d = 0.0D; d < from.distanceTo(target.getEyePosition()); d += 0.5D) {
                level.sendParticles(ParticleTypes.SQUID_INK, p.x, p.y, p.z, 1, 0.0D, 0.0D, 0.0D, 0.0D);
                p = p.add(step);
            }
        }
    }
}
