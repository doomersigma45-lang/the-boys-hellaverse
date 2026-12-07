package com.hellaverse.entity;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

/**
 * A-Train (The Boys). Neutro: revida quem o atacar e ataca mobs hostis. Velocista: efeito speedster V
 * (compound_v:speedster) e velocidade enorme; ao atropelar em corrida qualquer mob (ou o alvo, inclusive jogador), causa 50 de dano.
 */
public class ATrainEntity extends PathfinderMob {
    public static final double MAX_HEALTH = 75.0D;
    public static final double ATTACK_DAMAGE = 20.0D;
    private static final float ROADKILL_DAMAGE = 50.0F;
    /** Velocidade horizontal minima (blocos/tick) para contar como "correndo". */
    private static final double RUN_SPEED = 0.35D;
    private static final int HIT_COOLDOWN_TICKS = 20;

    private final Map<UUID, Integer> lastRoadkill = new HashMap<>();

    public ATrainEntity(EntityType<? extends ATrainEntity> type, Level level) {
        super(type, level);
        setPersistenceRequired();
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, MAX_HEALTH)
                .add(Attributes.ATTACK_DAMAGE, ATTACK_DAMAGE)
                .add(Attributes.MOVEMENT_SPEED, 0.6D)
                .add(Attributes.FOLLOW_RANGE, 48.0D);
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(0, new FloatGoal(this));
        goalSelector.addGoal(2, new MeleeAttackGoal(this, 1.5D, true));
        goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this, 1.0D));
        goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 8.0F));
        goalSelector.addGoal(7, new RandomLookAroundGoal(this));

        targetSelector.addGoal(1, new HurtByTargetGoal(this));
        targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Mob.class, 10, true, false,
                target -> target instanceof Enemy));
    }

    @Override
    protected void customServerAiStep() {
        super.customServerAiStep();
        if (tickCount % 40 == 0) {
            PermanentEffects.grant(this, PermanentEffects.lookup("compound_v", "speedster"), 4); // speedster V
        }
        Vec3 motion = getDeltaMovement();
        double speed = Math.sqrt(motion.x * motion.x + motion.z * motion.z);
        if (speed < RUN_SPEED || !(level() instanceof ServerLevel level)) {
            return;
        }
        level.sendParticles(ParticleTypes.CLOUD, getX(), getY() + 0.1D, getZ(), 2, 0.2D, 0.05D, 0.2D, 0.02D);
        for (LivingEntity victim : level.getEntitiesOfClass(LivingEntity.class,
                getBoundingBox().inflate(0.4D, 0.1D, 0.4D), e -> e != this && e.isAlive()
                        && (e == getTarget() || e instanceof Mob))) {
            Integer last = lastRoadkill.get(victim.getUUID());
            if (last != null && tickCount - last < HIT_COOLDOWN_TICKS) {
                continue;
            }
            lastRoadkill.put(victim.getUUID(), tickCount);
            victim.invulnerableTime = 0;
            if (victim.hurt(damageSources().mobAttack(this), ROADKILL_DAMAGE)) {
                victim.knockback(1.5D, -motion.x, -motion.z);
                level.sendParticles(ParticleTypes.EXPLOSION, victim.getX(), victim.getY() + 1.0D, victim.getZ(),
                        1, 0.0D, 0.0D, 0.0D, 0.0D);
                playSound(SoundEvents.PLAYER_ATTACK_KNOCKBACK, 1.5F, 0.8F);
            }
        }
        if (lastRoadkill.size() > 32) {
            lastRoadkill.entrySet().removeIf(entry -> tickCount - entry.getValue() > HIT_COOLDOWN_TICKS);
        }
    }

    @Override
    public boolean removeWhenFarAway(double distanceToClosestPlayer) {
        return false;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.PLAYER_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return SoundEvents.PLAYER_DEATH;
    }
}
