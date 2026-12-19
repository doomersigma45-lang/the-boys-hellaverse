package com.hellaverse.entity;

import com.hellaverse.registry.ModEntities;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.AbstractHurtingProjectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3f;

/** Bola de energia vermelha da Crimson Countess: invisivel (so particulas), explode ao tocar algo. */
public class EnergyBallEntity extends AbstractHurtingProjectile {
    public static final float DAMAGE = 15.0F;
    public static final float EXPLOSION_POWER = 2.5F;
    private static final int MAX_AGE_TICKS = 100;
    private static final DustParticleOptions RED = new DustParticleOptions(new Vector3f(1.0F, 0.1F, 0.15F), 2.0F);

    public EnergyBallEntity(EntityType<? extends EnergyBallEntity> type, Level level) {
        super(type, level);
    }

    public EnergyBallEntity(Level level, LivingEntity shooter, Vec3 from, Vec3 direction) {
        super(ModEntities.ENERGY_BALL.get(), from.x, from.y, from.z, direction.x, direction.y, direction.z, level);
        setOwner(shooter);
        setDeltaMovement(direction.normalize().scale(1.2D));
    }

    @Override
    protected ParticleOptions getTrailParticle() {
        return ParticleTypes.CRIMSON_SPORE;
    }

    @Override
    protected boolean shouldBurn() {
        return false;
    }

    @Override
    public void tick() {
        super.tick();
        if (level() instanceof ServerLevel server) {
            server.sendParticles(RED, getX(), getY(), getZ(), 6, 0.15D, 0.15D, 0.15D, 0.0D);
            server.sendParticles(ParticleTypes.END_ROD, getX(), getY(), getZ(), 1, 0.05D, 0.05D, 0.05D, 0.0D);
            if (tickCount > MAX_AGE_TICKS) {
                discard();
            }
        }
    }

    @Override
    protected void onHitEntity(EntityHitResult result) {
        super.onHitEntity(result);
        if (level().isClientSide) {
            return;
        }
        Entity target = result.getEntity();
        if (target != getOwner()) {
            target.invulnerableTime = 0;
            target.hurt(damageSources().indirectMagic(this, getOwner()), DAMAGE);
        }
    }

    @Override
    protected void onHit(HitResult result) {
        super.onHit(result);
        if (level() instanceof ServerLevel server) {
            server.explode(getOwner() != null ? getOwner() : this, getX(), getY(), getZ(),
                    EXPLOSION_POWER, Level.ExplosionInteraction.MOB);
            discard();
        }
    }

    @Override
    public boolean isPickable() {
        return false;
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        return false;
    }
}
