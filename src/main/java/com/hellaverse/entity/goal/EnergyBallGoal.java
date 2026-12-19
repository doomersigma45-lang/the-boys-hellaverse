package com.hellaverse.entity.goal;

import com.hellaverse.entity.EnergyBallEntity;
import java.util.EnumSet;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.phys.Vec3;

/** Dispara bolas de energia explosivas: uma so ou uma rajada em leque. */
public class EnergyBallGoal extends Goal {
    private final Mob mob;
    private final int count;
    private final double spread;
    private final int cooldown;
    private long nextAllowedTime;

    public EnergyBallGoal(Mob mob, int count, double spread, int cooldown) {
        this.mob = mob;
        this.count = count;
        this.spread = spread;
        this.cooldown = cooldown;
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
        return distance >= 5.0D && distance <= 36.0D;
    }

    @Override
    public boolean canContinueToUse() {
        return false;
    }

    @Override
    public void start() {
        LivingEntity target = mob.getTarget();
        nextAllowedTime = mob.level().getGameTime() + cooldown;
        if (target == null || mob.level().isClientSide) {
            return;
        }
        mob.getLookControl().setLookAt(target, 60.0F, 60.0F);
        Vec3 from = mob.getEyePosition();
        Vec3 base = target.getBoundingBox().getCenter().subtract(from).normalize();
        for (int i = 0; i < count; i++) {
            Vec3 dir = count == 1 ? base : base.add((mob.getRandom().nextDouble() - 0.5D) * spread,
                    (mob.getRandom().nextDouble() - 0.5D) * spread, (mob.getRandom().nextDouble() - 0.5D) * spread).normalize();
            mob.level().addFreshEntity(new EnergyBallEntity(mob.level(), mob, from.add(dir.scale(1.5D)), dir));
        }
        mob.playSound(SoundEvents.GHAST_SHOOT, 2.0F, 1.2F);
    }
}
