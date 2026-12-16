package com.hellaverse.entity.goal;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.phys.Vec3;

/** Soco poderoso: dano e arremessa o alvo para tras. */
public class PunchLaunchGoal extends Goal {
    private final Mob mob;
    private final float damage;
    private long nextAllowedTime;

    public PunchLaunchGoal(Mob mob, float damage) {
        this.mob = mob;
        this.damage = damage;
    }

    @Override
    public boolean canUse() {
        LivingEntity target = mob.getTarget();
        return target != null && target.isAlive() && mob.level().getGameTime() >= nextAllowedTime
                && mob.distanceToSqr(target) <= 3.0D * 3.0D && mob.hasLineOfSight(target);
    }

    @Override
    public boolean canContinueToUse() {
        return false;
    }

    @Override
    public void start() {
        LivingEntity target = mob.getTarget();
        nextAllowedTime = mob.level().getGameTime() + 60;
        if (target == null) {
            return;
        }
        mob.swing(InteractionHand.OFF_HAND);
        Vec3 flat = new Vec3(target.getX() - mob.getX(), 0.0D, target.getZ() - mob.getZ());
        flat = flat.lengthSqr() < 1.0E-4D ? mob.getLookAngle().multiply(1.0D, 0.0D, 1.0D) : flat.normalize();
        target.hurt(mob.damageSources().mobAttack(mob), damage);
        target.setDeltaMovement(flat.x * 1.8D, 0.55D, flat.z * 1.8D);
        target.hurtMarked = true;
        target.hasImpulse = true;
    }
}
