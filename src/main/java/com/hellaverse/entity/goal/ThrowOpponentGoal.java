package com.hellaverse.entity.goal;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.phys.Vec3;

/** Agarra e arremessa o oponente para longe (impulso forte horizontal e para cima). */
public class ThrowOpponentGoal extends Goal {
    private final Mob mob;
    private final float damage;
    private long nextAllowedTime;

    public ThrowOpponentGoal(Mob mob, float damage) {
        this.mob = mob;
        this.damage = damage;
        nextAllowedTime = 100;
    }

    @Override
    public boolean canUse() {
        LivingEntity target = mob.getTarget();
        return target != null && target.isAlive() && mob.level().getGameTime() >= nextAllowedTime
                && mob.distanceToSqr(target) <= 3.5D * 3.5D && mob.hasLineOfSight(target);
    }

    @Override
    public boolean canContinueToUse() {
        return false;
    }

    @Override
    public void start() {
        LivingEntity target = mob.getTarget();
        nextAllowedTime = mob.level().getGameTime() + 180;
        if (target == null) {
            return;
        }
        mob.swing(InteractionHand.MAIN_HAND);
        Vec3 dir = target.position().subtract(mob.position());
        Vec3 flat = new Vec3(dir.x, 0.0D, dir.z);
        flat = flat.lengthSqr() < 1.0E-4D ? mob.getLookAngle().multiply(1.0D, 0.0D, 1.0D) : flat.normalize();
        target.hurt(mob.damageSources().mobAttack(mob), damage);
        target.setDeltaMovement(flat.x * 2.4D, 0.9D, flat.z * 2.4D);
        target.hurtMarked = true;
        target.hasImpulse = true;
    }
}
