package com.hellaverse.entity.goal;

import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3f;

/** Estica o braco (feixe de particulas) ate o alvo: fere e puxa o oponente para perto. */
public class StretchPullGoal extends Goal {
    private static final DustParticleOptions ARM = new DustParticleOptions(new Vector3f(0.75F, 0.35F, 0.85F), 1.2F);
    private static final double MIN_RANGE = 3.0D;
    private static final double MAX_RANGE = 14.0D;

    private final Mob mob;
    private final float damage;
    private long nextAllowedTime;

    public StretchPullGoal(Mob mob, float damage) {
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
        nextAllowedTime = mob.level().getGameTime() + 60;
        if (target == null || !(mob.level() instanceof ServerLevel level)) {
            return;
        }
        mob.swing(InteractionHand.MAIN_HAND);
        mob.playSound(SoundEvents.SLIME_SQUISH, 1.2F, 1.4F);
        Vec3 from = mob.getEyePosition().add(0.0D, -0.4D, 0.0D);
        Vec3 to = target.getEyePosition().add(0.0D, -0.3D, 0.0D);
        Vec3 delta = to.subtract(from);
        double length = delta.length();
        Vec3 step = delta.normalize().scale(0.4D);
        Vec3 p = from;
        for (double d = 0.0D; d < length; d += 0.4D) {
            level.sendParticles(ARM, p.x, p.y, p.z, 1, 0.0D, 0.0D, 0.0D, 0.0D);
            p = p.add(step);
        }
        target.hurt(mob.damageSources().mobAttack(mob), damage);
        Vec3 pull = mob.position().subtract(target.position());
        Vec3 flat = new Vec3(pull.x, 0.0D, pull.z);
        if (flat.lengthSqr() > 1.0E-4D) {
            flat = flat.normalize().scale(Math.min(1.6D, 0.4D + length * 0.1D));
            target.setDeltaMovement(flat.x, 0.25D, flat.z);
            target.hurtMarked = true;
            target.hasImpulse = true;
        }
    }
}
