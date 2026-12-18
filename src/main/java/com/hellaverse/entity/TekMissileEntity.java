package com.hellaverse.entity;

import com.hellaverse.registry.ModEntities;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.AbstractHurtingProjectile;
import net.minecraft.world.entity.projectile.ItemSupplier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/** Missil da armadura Tek-Knight: 50 de dano direto + explosao 3x a de um creeper (poder 9). */
public class TekMissileEntity extends AbstractHurtingProjectile implements ItemSupplier {
    public static final float DAMAGE = 50.0F;
    public static final float EXPLOSION_POWER = 9.0F;
    private static final int MAX_AGE_TICKS = 100;

    public TekMissileEntity(EntityType<? extends TekMissileEntity> type, Level level) {
        super(type, level);
    }

    public TekMissileEntity(Level level, LivingEntity shooter, Vec3 from, Vec3 direction) {
        super(ModEntities.TEK_MISSILE.get(), from.x, from.y, from.z, direction.x, direction.y, direction.z, level);
        setOwner(shooter);
        setDeltaMovement(direction.normalize().scale(1.6D));
    }

    @Override
    public ItemStack getItem() {
        return new ItemStack(Items.FIREWORK_ROCKET);
    }

    @Override
    protected ParticleOptions getTrailParticle() {
        return ParticleTypes.SMOKE;
    }

    @Override
    protected boolean shouldBurn() {
        return false;
    }

    @Override
    public void tick() {
        super.tick();
        if (level() instanceof ServerLevel server) {
            server.sendParticles(ParticleTypes.FLAME, getX(), getY(), getZ(), 3, 0.05D, 0.05D, 0.05D, 0.01D);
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
        if (target == getOwner()) {
            return;
        }
        target.invulnerableTime = 0;
        target.hurt(damageSources().thrown(this, getOwner()), DAMAGE);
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
