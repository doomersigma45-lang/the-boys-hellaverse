package com.hellaverse.entity;

import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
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
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.Level;
import org.joml.Vector3f;

/**
 * Emberlynn Pinkle (The Boys). Neutra: so revida quem a atacar. O colar a protege de projeteis, gerando
 * um campo de forca amarelo (bolha de particulas) no lugar onde o projetil seria detido.
 */
public class EmberlynnPinkleEntity extends PathfinderMob {
    public static final double MAX_HEALTH = 14.0D;
    public static final double ATTACK_DAMAGE = 1.0D;
    private static final DustParticleOptions FIELD =
            new DustParticleOptions(new Vector3f(1.0F, 0.85F, 0.1F), 1.0F);

    public EmberlynnPinkleEntity(EntityType<? extends EmberlynnPinkleEntity> type, Level level) {
        super(type, level);
        setPersistenceRequired();
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, MAX_HEALTH)
                .add(Attributes.ATTACK_DAMAGE, ATTACK_DAMAGE)
                .add(Attributes.MOVEMENT_SPEED, 0.28D)
                .add(Attributes.FOLLOW_RANGE, 24.0D);
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(0, new FloatGoal(this));
        goalSelector.addGoal(2, new MeleeAttackGoal(this, 1.2D, true));
        goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this, 0.8D));
        goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 8.0F));
        goalSelector.addGoal(7, new RandomLookAroundGoal(this));

        targetSelector.addGoal(1, new HurtByTargetGoal(this));
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        if (source.is(DamageTypeTags.IS_PROJECTILE) || source.getDirectEntity() instanceof Projectile) {
            showForceField();
            return false;
        }
        return super.hurt(source, amount);
    }

    /** Bolha amarela: tres aneis de particulas em volta do corpo. */
    private void showForceField() {
        if (!(level() instanceof ServerLevel server)) {
            return;
        }
        double radius = 0.95D;
        for (int ring = 0; ring < 3; ring++) {
            double y = getY() + 0.3D + ring * 0.6D;
            double r = radius * (ring == 1 ? 1.0D : 0.8D);
            for (int i = 0; i < 16; i++) {
                double angle = i * Math.PI / 8.0D;
                server.sendParticles(FIELD, getX() + Math.cos(angle) * r, y, getZ() + Math.sin(angle) * r,
                        1, 0.0D, 0.0D, 0.0D, 0.0D);
            }
        }
        playSound(SoundEvents.AMETHYST_BLOCK_CHIME, 1.2F, 1.4F);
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
