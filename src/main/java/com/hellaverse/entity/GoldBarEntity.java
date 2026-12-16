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

/** Projetil do Mammon: barra ou bloco de ouro (6 de dano). */
public class GoldBarEntity extends AbstractHurtingProjectile implements ItemSupplier {
    public static final float DAMAGE = 6.0F;
    private static final int MAX_AGE_TICKS = 100;

    public GoldBarEntity(EntityType<? extends GoldBarEntity> type, Level level) {
        super(type, level);
    }

    public GoldBarEntity(Level level, LivingEntity shooter, Vec3 from, Vec3 direction) {
        super(ModEntities.GOLD_BAR.get(), from.x, from.y, from.z, direction.x, direction.y, direction.z, level);
        setOwner(shooter);
        setDeltaMovement(direction.scale(1.0D));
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
        target.invulnerableTime = 0; // permite varios projeteis seguidos
        DamageSource source = damageSources().thrown(this, getOwner());
        target.hurt(source, DAMAGE);
    }

    @Override
    protected void onHit(HitResult result) {
        super.onHit(result);
        if (level() instanceof ServerLevel server) {
            server.sendParticles(ParticleTypes.WAX_ON, getX(), getY(), getZ(), 12, 0.25D, 0.25D, 0.25D, 0.05D);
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
        return new ItemStack(getId() % 2 == 0 ? Items.GOLD_INGOT : Items.GOLD_BLOCK);
    }
}
