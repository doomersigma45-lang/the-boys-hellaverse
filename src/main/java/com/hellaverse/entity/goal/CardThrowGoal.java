package com.hellaverse.entity.goal;

import com.hellaverse.entity.CardEntity;
import java.util.EnumSet;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.phys.Vec3;

/** Joga cartas de baralho (projeteis rapidos) no alvo. */
public class CardThrowGoal extends Goal {
    private final Mob mob;
    private final float damage;
    private long nextAllowedTime;

    public CardThrowGoal(Mob mob, float damage) {
        this.mob = mob;
        this.damage = damage;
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
        return distance >= 3.0D && distance <= 30.0D;
    }

    @Override
    public boolean canContinueToUse() {
        return false;
    }

    @Override
    public void start() {
        LivingEntity target = mob.getTarget();
        nextAllowedTime = mob.level().getGameTime() + 20;
        if (target == null || mob.level().isClientSide) {
            return;
        }
        mob.getLookControl().setLookAt(target, 60.0F, 60.0F);
        Vec3 from = mob.getEyePosition().add(0.0D, -0.2D, 0.0D);
        Vec3 dir = target.getEyePosition().subtract(from).normalize();
        mob.level().addFreshEntity(new CardEntity(mob.level(), mob, from.add(dir.scale(0.8D)), dir, damage));
        mob.playSound(SoundEvents.ARROW_SHOOT, 1.0F, 1.6F);
    }
}
