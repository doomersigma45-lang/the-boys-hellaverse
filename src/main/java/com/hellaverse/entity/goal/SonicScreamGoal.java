package com.hellaverse.entity.goal;

import java.util.EnumSet;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.common.Tags;

/** Grito sonico: onda a frente do mob que quebra vidro, empurra para longe e causa dano. */
public class SonicScreamGoal extends Goal {
    private static final double MAX_RANGE = 12.0D;
    private final Mob mob;
    private final float damage;
    private final int cooldown;
    private long nextAllowedTime;

    public SonicScreamGoal(Mob mob, float damage, int cooldown) {
        this.mob = mob;
        this.damage = damage;
        this.cooldown = cooldown;
        setFlags(EnumSet.of(Flag.LOOK));
    }

    @Override
    public boolean canUse() {
        LivingEntity target = mob.getTarget();
        return target != null && target.isAlive() && mob.level().getGameTime() >= nextAllowedTime
                && mob.distanceTo(target) <= MAX_RANGE && mob.hasLineOfSight(target);
    }

    @Override
    public boolean canContinueToUse() {
        return false;
    }

    @Override
    public void start() {
        nextAllowedTime = mob.level().getGameTime() + cooldown;
        LivingEntity target = mob.getTarget();
        if (target == null || !(mob.level() instanceof ServerLevel level)) {
            return;
        }
        mob.getLookControl().setLookAt(target, 60.0F, 60.0F);
        Vec3 from = mob.getEyePosition();
        Vec3 dir = target.getBoundingBox().getCenter().subtract(from).normalize();
        mob.playSound(SoundEvents.WARDEN_SONIC_BOOM, 2.5F, 1.2F);
        boolean grief = level.getGameRules().getBoolean(GameRules.RULE_MOBGRIEFING);
        for (double d = 1.0D; d <= MAX_RANGE; d += 1.0D) {
            Vec3 p = from.add(dir.scale(d));
            level.sendParticles(ParticleTypes.SONIC_BOOM, p.x, p.y, p.z, 1, 0.0D, 0.0D, 0.0D, 0.0D);
            if (grief) {
                for (int dx = -1; dx <= 1; dx++) {
                    for (int dy = -1; dy <= 1; dy++) {
                        for (int dz = -1; dz <= 1; dz++) {
                            BlockPos pos = BlockPos.containing(p).offset(dx, dy, dz);
                            BlockState state = level.getBlockState(pos);
                            if (state.is(Tags.Blocks.GLASS) || state.is(Tags.Blocks.GLASS_PANES)) {
                                level.destroyBlock(pos, false, mob);
                            }
                        }
                    }
                }
            }
        }
        for (LivingEntity victim : level.getEntitiesOfClass(LivingEntity.class,
                mob.getBoundingBox().inflate(MAX_RANGE), e -> e != mob && e.isAlive())) {
            Vec3 to = victim.getBoundingBox().getCenter().subtract(from);
            if (to.lengthSqr() > MAX_RANGE * MAX_RANGE || to.normalize().dot(dir) < 0.6D) {
                continue;
            }
            victim.hurt(mob.damageSources().sonicBoom(mob), damage);
            Vec3 push = to.normalize().scale(2.2D);
            victim.setDeltaMovement(push.x, 0.6D, push.z);
            victim.hurtMarked = true;
        }
    }
}
