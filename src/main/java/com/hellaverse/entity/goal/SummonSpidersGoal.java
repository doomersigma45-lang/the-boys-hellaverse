package com.hellaverse.entity.goal;

import java.util.EnumSet;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.monster.Spider;
import net.minecraft.world.phys.AABB;

/** Invoca aranhas ao redor do mob durante o combate (no maximo {@code max} vivas ao mesmo tempo). */
public class SummonSpidersGoal extends Goal {
    public static final String TAG = "hellaverse_summoned_spider";
    private final Mob mob;
    private final int perCast;
    private final int max;
    private final int cooldown;
    private long nextAllowedTime;

    public SummonSpidersGoal(Mob mob, int perCast, int max, int cooldown) {
        this.mob = mob;
        this.perCast = perCast;
        this.max = max;
        this.cooldown = cooldown;
        setFlags(EnumSet.noneOf(Flag.class));
    }

    @Override
    public boolean canUse() {
        LivingEntity target = mob.getTarget();
        return target != null && target.isAlive() && mob.level().getGameTime() >= nextAllowedTime
                && mob.level() instanceof ServerLevel;
    }

    @Override
    public boolean canContinueToUse() {
        return false;
    }

    @Override
    public void start() {
        nextAllowedTime = mob.level().getGameTime() + cooldown;
        if (!(mob.level() instanceof ServerLevel level)) {
            return;
        }
        int alive = level.getEntitiesOfClass(Spider.class, new AABB(mob.blockPosition()).inflate(40.0D),
                s -> s.isAlive() && s.getTags().contains(TAG)).size();
        LivingEntity target = mob.getTarget();
        for (int i = 0; i < perCast && alive + i < max; i++) {
            Spider spider = EntityType.SPIDER.create(level);
            if (spider == null) {
                continue;
            }
            BlockPos base = mob.blockPosition();
            spider.moveTo(base.getX() + 0.5D + (mob.getRandom().nextDouble() - 0.5D) * 4.0D, base.getY(),
                    base.getZ() + 0.5D + (mob.getRandom().nextDouble() - 0.5D) * 4.0D,
                    mob.getRandom().nextFloat() * 360.0F, 0.0F);
            spider.addTag(TAG);
            spider.setTarget(target);
            level.addFreshEntity(spider);
        }
        mob.playSound(SoundEvents.SPIDER_AMBIENT, 2.0F, 0.6F);
    }
}
