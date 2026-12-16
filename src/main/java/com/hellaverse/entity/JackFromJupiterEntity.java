package com.hellaverse.entity;

import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.FlyingMoveControl;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomFlyingGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.navigation.FlyingPathNavigation;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3f;

/**
 * Jack from Jupiter. Neutro: so revida. Voa (compound_v:creative_flight) e, ao ser ferido, cria um campo de forca
 * vermelho que bloqueia todo o dano por 5 s (recarga de 8 s).
 */
public class JackFromJupiterEntity extends PathfinderMob {
    public static final double MAX_HEALTH = 90.0D;
    public static final double ATTACK_DAMAGE = 34.0D;
    private static final int FIELD_TICKS = 100;
    private static final int FIELD_COOLDOWN = 160;
    private static final DustParticleOptions FIELD_PARTICLE =
            new DustParticleOptions(new Vector3f(1.0F, 0.1F, 0.1F), 1.0F);

    private int fieldTicks;
    private long fieldReadyTime;

    public JackFromJupiterEntity(EntityType<? extends JackFromJupiterEntity> type, Level level) {
        super(type, level);
        this.moveControl = new FlyingMoveControl(this, 20, true);
        setPersistenceRequired();
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, MAX_HEALTH)
                .add(Attributes.ATTACK_DAMAGE, ATTACK_DAMAGE)
                .add(Attributes.MOVEMENT_SPEED, 0.3D)
                .add(Attributes.FLYING_SPEED, 0.4D)
                .add(Attributes.FOLLOW_RANGE, 40.0D);
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(2, new MeleeAttackGoal(this, 1.2D, true));
        goalSelector.addGoal(5, new WaterAvoidingRandomFlyingGoal(this, 1.0D));
        goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 8.0F));
        goalSelector.addGoal(7, new RandomLookAroundGoal(this));

        targetSelector.addGoal(1, new HurtByTargetGoal(this));
    }

    // ----------------------------------------------------------------- voo
    @Override
    protected PathNavigation createNavigation(Level level) {
        FlyingPathNavigation navigation = new FlyingPathNavigation(this, level);
        navigation.setCanOpenDoors(false);
        navigation.setCanFloat(true);
        navigation.setCanPassDoors(true);
        return navigation;
    }

    @Override
    public void travel(Vec3 travelVector) {
        if (isControlledByLocalInstance()) {
            if (isInWater()) {
                moveRelative(0.02F, travelVector);
                move(MoverType.SELF, getDeltaMovement());
                setDeltaMovement(getDeltaMovement().scale(0.8D));
            } else if (isInLava()) {
                moveRelative(0.02F, travelVector);
                move(MoverType.SELF, getDeltaMovement());
                setDeltaMovement(getDeltaMovement().scale(0.5D));
            } else {
                moveRelative(getSpeed(), travelVector);
                move(MoverType.SELF, getDeltaMovement());
                setDeltaMovement(getDeltaMovement().scale(0.91D));
            }
        }
        calculateEntityAnimation(false);
    }

    @Override
    public boolean causeFallDamage(float distance, float multiplier, DamageSource source) {
        return false;
    }

    // ----------------------------------------------------------------- campo de forca
    public boolean isFieldUp() {
        return fieldTicks > 0;
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        if (isFieldUp() && !source.is(DamageTypeTags.BYPASSES_INVULNERABILITY)) {
            if (level() instanceof ServerLevel server) {
                server.sendParticles(FIELD_PARTICLE, getX(), getY() + getBbHeight() / 2.0D, getZ(),
                        15, 0.5D, 0.7D, 0.5D, 0.0D);
                playSound(SoundEvents.AMETHYST_BLOCK_HIT, 1.0F, 0.6F);
            }
            return false;
        }
        boolean hurt = super.hurt(source, amount);
        if (hurt && isAlive() && level().getGameTime() >= fieldReadyTime && !isFieldUp()) {
            fieldTicks = FIELD_TICKS;
            playSound(SoundEvents.BEACON_ACTIVATE, 1.5F, 1.5F);
        }
        return hurt;
    }

    @Override
    protected void customServerAiStep() {
        super.customServerAiStep();
        if (tickCount % 40 == 0) {
            PermanentEffects.grant(this, PermanentEffects.lookup("compound_v", "creative_flight"), 0);
        }
        if (fieldTicks > 0) {
            if (--fieldTicks == 0) {
                fieldReadyTime = level().getGameTime() + FIELD_COOLDOWN;
                playSound(SoundEvents.BEACON_DEACTIVATE, 1.5F, 1.5F);
            } else if (level() instanceof ServerLevel server && tickCount % 2 == 0) {
                for (int i = 0; i < 8; i++) {
                    double angle = i * Math.PI / 4.0D + tickCount * 0.15D;
                    for (double h : new double[] {0.3D, 0.9D, 1.5D}) {
                        server.sendParticles(FIELD_PARTICLE, getX() + Math.cos(angle) * 0.9D, getY() + h,
                                getZ() + Math.sin(angle) * 0.9D, 1, 0.0D, 0.0D, 0.0D, 0.0D);
                    }
                }
            }
        }
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("FieldTicks", fieldTicks);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        fieldTicks = tag.getInt("FieldTicks");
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
