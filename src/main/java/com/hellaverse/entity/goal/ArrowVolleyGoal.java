package com.hellaverse.entity.goal;

import java.util.EnumSet;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.entity.projectile.Arrow;

/** Dispara varias flechas de uma vez (leque) no alvo. */
public class ArrowVolleyGoal extends Goal {
    private static final double MIN_RANGE = 4.0D;
    private static final double MAX_RANGE = 32.0D;

    private final Mob mob;
    private final int arrows;
    private final double arrowDamage;
    private final int cooldown;
    private long nextAllowedTime;
    private int charge;

    public ArrowVolleyGoal(Mob mob, int arrows, double arrowDamage, int cooldownTicks) {
        this.mob = mob;
        this.arrows = arrows;
        this.arrowDamage = arrowDamage;
        this.cooldown = cooldownTicks;
        setFlags(EnumSet.of(Flag.LOOK));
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
        return charge < 10 && mob.getTarget() != null && mob.getTarget().isAlive();
    }

    @Override
    public void start() {
        charge = 0;
    }

    @Override
    public void stop() {
        nextAllowedTime = mob.level().getGameTime() + cooldown;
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
        if (++charge < 10 || mob.level().isClientSide) {
            return;
        }
        double dx = target.getX() - mob.getX();
        double dy = target.getY(0.33D) - mob.getEyeY();
        double dz = target.getZ() - mob.getZ();
        double flat = Math.sqrt(dx * dx + dz * dz);
        for (int i = 0; i < arrows; i++) {
            Arrow arrow = new Arrow(mob.level(), mob);
            arrow.setBaseDamage(arrowDamage);
            arrow.pickup = AbstractArrow.Pickup.DISALLOWED;
            arrow.shoot(dx, dy + flat * 0.2D, dz, 1.8F, 8.0F);
            mob.level().addFreshEntity(arrow);
        }
        mob.playSound(SoundEvents.SKELETON_SHOOT, 1.2F, 1.0F);
    }
}
