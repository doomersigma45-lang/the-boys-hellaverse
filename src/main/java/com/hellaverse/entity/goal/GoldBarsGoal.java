package com.hellaverse.entity.goal;

import com.hellaverse.entity.GoldBarEntity;
import java.util.EnumSet;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.phys.Vec3;

/** Rajada de barras/blocos de ouro (6 de dano cada) em direcao ao alvo. */
public class GoldBarsGoal extends Goal {
    private static final double MIN_RANGE = 3.0D;
    private static final double MAX_RANGE = 40.0D;
    private static final int BARS = 7;
    private static final int INTERVAL = 4;
    private static final int COOLDOWN = 70;

    private final Mob mob;
    private long nextAllowedTime;
    private int tick;
    private int fired;

    public GoldBarsGoal(Mob mob) {
        this.mob = mob;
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
        LivingEntity target = mob.getTarget();
        return fired < BARS && target != null && target.isAlive();
    }

    @Override
    public void start() {
        tick = 0;
        fired = 0;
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
        if (++tick % INTERVAL != 0 || mob.level().isClientSide) {
            return;
        }
        Vec3 from = mob.getEyePosition().add(0.0D, -0.3D, 0.0D);
        Vec3 dir = target.getEyePosition().subtract(from).normalize();
        Vec3 spread = new Vec3(mob.getRandom().nextGaussian() * 0.04D, mob.getRandom().nextGaussian() * 0.04D,
                mob.getRandom().nextGaussian() * 0.04D);
        dir = dir.add(spread).normalize();
        Vec3 start = from.add(dir.scale(1.5D));
        mob.level().addFreshEntity(new GoldBarEntity(mob.level(), mob, start, dir));
        mob.playSound(SoundEvents.CHAIN_PLACE, 1.5F, 1.0F);
        fired++;
    }
}
