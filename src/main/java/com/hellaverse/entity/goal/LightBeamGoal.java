package com.hellaverse.entity.goal;

import java.util.EnumSet;
import java.util.LinkedHashSet;
import java.util.Set;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3f;

/** Feixe de luz: so funciona se houver luz no local do mob (luminosidade >= 8). */
public class LightBeamGoal extends Goal {
    private static final int MIN_LIGHT = 8;
    private static final double MIN_RANGE = 2.0D;
    private static final int FIRE_TICKS = 30;
    private static final int HIT_INTERVAL = 10;
    private static final DustParticleOptions GOLD = new DustParticleOptions(new Vector3f(1.0F, 0.9F, 0.4F), 1.3F);

    private final Mob mob;
    private final float damage;
    private final double maxRange;
    private final int cooldown;
    private long nextAllowedTime;
    private int firing;

    public LightBeamGoal(Mob mob, float damagePerHit, double maxRange, int cooldownTicks) {
        this.mob = mob;
        this.damage = damagePerHit;
        this.maxRange = maxRange;
        this.cooldown = cooldownTicks;
        setFlags(EnumSet.of(Flag.LOOK));
    }

    private boolean hasLight() {
        return mob.level().getMaxLocalRawBrightness(mob.blockPosition()) >= MIN_LIGHT;
    }

    @Override
    public boolean canUse() {
        LivingEntity target = mob.getTarget();
        return target != null && target.isAlive() && hasLight() && mob.level().getGameTime() >= nextAllowedTime
                && inRange(target) && mob.hasLineOfSight(target);
    }

    @Override
    public boolean canContinueToUse() {
        LivingEntity target = mob.getTarget();
        return firing < FIRE_TICKS && hasLight() && target != null && target.isAlive()
                && inRange(target) && mob.hasLineOfSight(target);
    }

    @Override
    public void start() {
        firing = 0;
        mob.playSound(SoundEvents.BEACON_POWER_SELECT, 2.0F, 1.6F);
    }

    @Override
    public void stop() {
        nextAllowedTime = mob.level().getGameTime() + cooldown;
        firing = 0;
    }

    @Override
    public boolean requiresUpdateEveryTick() {
        return true;
    }

    @Override
    public void tick() {
        LivingEntity target = mob.getTarget();
        if (target == null || !(mob.level() instanceof ServerLevel level)) {
            return;
        }
        mob.getLookControl().setLookAt(target, 60.0F, 60.0F);
        firing++;
        Vec3 from = mob.getEyePosition().add(0.0D, -0.2D, 0.0D);
        Vec3 delta = target.getEyePosition().subtract(from);
        double length = delta.length();
        Vec3 step = delta.normalize().scale(0.5D);
        Vec3 point = from;
        boolean pulse = firing % HIT_INTERVAL == 0;
        Set<LivingEntity> hit = new LinkedHashSet<>();
        for (double travelled = 0.0D; travelled < length; travelled += 0.5D) {
            level.sendParticles(GOLD, point.x, point.y, point.z, 2, 0.04D, 0.04D, 0.04D, 0.0D);
            if (travelled % 2.0D == 0.0D) {
                level.sendParticles(ParticleTypes.END_ROD, point.x, point.y, point.z, 1, 0.05D, 0.05D, 0.05D, 0.0D);
            }
            if (pulse && travelled % 1.0D == 0.0D) {
                hit.addAll(level.getEntitiesOfClass(LivingEntity.class,
                        new AABB(point, point).inflate(0.8D), e -> e != mob && e.isAlive()));
            }
            point = point.add(step);
        }
        for (LivingEntity victim : hit) {
            victim.hurt(mob.damageSources().indirectMagic(mob, mob), damage);
        }
    }

    private boolean inRange(LivingEntity target) {
        double distance = mob.distanceTo(target);
        return distance >= MIN_RANGE && distance <= maxRange;
    }
}
