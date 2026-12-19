package com.hellaverse.entity.goal;

import com.hellaverse.entity.IceShardEntity;
import java.util.EnumSet;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.phys.Vec3;

/** Lanca projeteis de gelo no alvo: um so (count=1) ou varios em leque. */
public class IceShardGoal extends Goal {
    private final Mob mob;
    private final float damage;
    private final int count;
    private final double spread;
    private final int cooldown;
    private long nextAllowedTime;

    public IceShardGoal(Mob mob, float damage, int count, double spread, int cooldown) {
        this.mob = mob;
        this.damage = damage;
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
        return distance >= 3.0D && distance <= 28.0D;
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
        Vec3 from = mob.getEyePosition().add(0.0D, -0.2D, 0.0D);
        Vec3 base = target.getEyePosition().subtract(from).normalize();
        for (int i = 0; i < count; i++) {
            Vec3 dir = count == 1 ? base : base.add((mob.getRandom().nextDouble() - 0.5D) * spread,
                    (mob.getRandom().nextDouble() - 0.5D) * spread, (mob.getRandom().nextDouble() - 0.5D) * spread).normalize();
            mob.level().addFreshEntity(new IceShardEntity(mob.level(), mob, from.add(dir.scale(0.8D)), dir, damage));
        }
        mob.playSound(SoundEvents.GLASS_BREAK, 1.2F, 1.5F);
    }
}
