package com.hellaverse.entity.goal;

import com.hellaverse.entity.MeteorEntity;
import java.util.EnumSet;
import java.util.function.IntSupplier;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.phys.Vec3;

/** Faz chover meteoros vermelhos em volta do alvo (cada um da 20 de dano em area). */
public class MeteorRainGoal extends Goal {
    private final Mob mob;
    private final IntSupplier count;
    private long nextAllowedTime;

    public MeteorRainGoal(Mob mob, IntSupplier count) {
        this.mob = mob;
        this.count = count;
        setFlags(EnumSet.of(Flag.LOOK));
    }

    @Override
    public boolean canUse() {
        LivingEntity target = mob.getTarget();
        return target != null && target.isAlive() && mob.level().getGameTime() >= nextAllowedTime
                && mob.distanceToSqr(target) <= 40.0D * 40.0D;
    }

    @Override
    public boolean canContinueToUse() {
        return false;
    }

    @Override
    public void start() {
        LivingEntity target = mob.getTarget();
        nextAllowedTime = mob.level().getGameTime() + 160;
        if (target == null || mob.level().isClientSide) {
            return;
        }
        mob.getLookControl().setLookAt(target, 60.0F, 60.0F);
        mob.playSound(SoundEvents.BLAZE_SHOOT, 2.0F, 0.5F);
        for (int i = 0; i < count.getAsInt(); i++) {
            double x = target.getX() + (mob.getRandom().nextDouble() - 0.5D) * 8.0D;
            double z = target.getZ() + (mob.getRandom().nextDouble() - 0.5D) * 8.0D;
            // sobe ate 16 blocos, parando antes de um teto
            int height = 3;
            BlockPos base = BlockPos.containing(x, target.getY() + 1.0D, z);
            while (height < 16 && mob.level().getBlockState(base.above(height + 1)).isAir()) {
                height++;
            }
            Vec3 from = new Vec3(x, target.getY() + height, z);
            Vec3 dir = new Vec3(target.getX() - x, target.getY() - from.y, target.getZ() - z).normalize();
            mob.level().addFreshEntity(new MeteorEntity(mob.level(), mob, from, dir));
        }
    }
}
