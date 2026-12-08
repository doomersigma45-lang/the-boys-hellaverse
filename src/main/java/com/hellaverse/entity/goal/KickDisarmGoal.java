package com.hellaverse.entity.goal;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;

/** Chute: dano + empurrao, e derruba o item da mao principal do alvo (que pode ser pego de volta apos 2 s). */
public class KickDisarmGoal extends Goal {
    private final Mob mob;
    private final float damage;
    private long nextAllowedTime;

    public KickDisarmGoal(Mob mob, float damage) {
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
        nextAllowedTime = mob.level().getGameTime() + 80;
        if (target == null) {
            return;
        }
        mob.swing(InteractionHand.MAIN_HAND);
        target.hurt(mob.damageSources().mobAttack(mob), damage);
        target.knockback(1.2D, mob.getX() - target.getX(), mob.getZ() - target.getZ());
        ItemStack held = target.getMainHandItem();
        if (!held.isEmpty()) {
            ItemStack dropped = held.copy();
            target.setItemInHand(InteractionHand.MAIN_HAND, ItemStack.EMPTY);
            ItemEntity item = new ItemEntity(target.level(), target.getX(), target.getEyeY() - 0.3D, target.getZ(), dropped);
            item.setPickUpDelay(40);
            item.setDeltaMovement((mob.getRandom().nextDouble() - 0.5D) * 0.4D, 0.3D,
                    (mob.getRandom().nextDouble() - 0.5D) * 0.4D);
            target.level().addFreshEntity(item);
        }
    }
}
