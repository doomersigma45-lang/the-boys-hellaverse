package com.hellaverse.entity;

import com.hellaverse.registry.ModEntities;
import com.hellaverse.registry.ModItems;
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
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/** Carta de baralho do Husk: projetil rapido e reto. */
public class CardEntity extends AbstractHurtingProjectile implements ItemSupplier {
    private static final int MAX_AGE_TICKS = 60;
    private float damage = 7.5F;

    public CardEntity(EntityType<? extends CardEntity> type, Level level) {
        super(type, level);
    }

    public CardEntity(Level level, LivingEntity shooter, Vec3 from, Vec3 direction, float damage) {
        super(ModEntities.CARD.get(), from.x, from.y, from.z, direction.x, direction.y, direction.z, level);
        setOwner(shooter);
        setDeltaMovement(direction.scale(1.6D));
        this.damage = damage;
    }

    @Override
    protected ParticleOptions getTrailParticle() {
        return ParticleTypes.CRIT;
    }

    @Override
    protected boolean shouldBurn() {
        return false;
    }

    @Override
    public void tick() {
        super.tick();
        if (!level().isClientSide && tickCount > MAX_AGE_TICKS) {
            discard();
        }
    }

    @Override
    protected void onHitEntity(EntityHitResult result) {
        super.onHitEntity(result);
        if (level().isClientSide) {
            return;
        }
        Entity target = result.getEntity();
        target.invulnerableTime = 0;
        target.hurt(damageSources().thrown(this, getOwner()), damage);
    }

    @Override
    protected void onHit(HitResult result) {
        super.onHit(result);
        if (level() instanceof ServerLevel server) {
            server.sendParticles(ParticleTypes.CRIT, getX(), getY(), getZ(), 8, 0.2D, 0.2D, 0.2D, 0.1D);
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

    @Override
    public ItemStack getItem() {
        return new ItemStack(ModItems.PLAYING_CARD.get());
    }
}
