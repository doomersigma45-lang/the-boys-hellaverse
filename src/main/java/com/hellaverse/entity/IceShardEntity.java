package com.hellaverse.entity;

import com.hellaverse.entity.goal.FreezeUtil;
import com.hellaverse.registry.ModEntities;
import net.minecraft.core.particles.BlockParticleOption;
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
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/** Projetil de gelo do Andrealphus (textura do bloco de gelo): causa dano e congela. */
public class IceShardEntity extends AbstractHurtingProjectile implements ItemSupplier {
    private static final int MAX_AGE_TICKS = 70;
    private float damage = 15.0F;

    public IceShardEntity(EntityType<? extends IceShardEntity> type, Level level) {
        super(type, level);
    }

    public IceShardEntity(Level level, LivingEntity shooter, Vec3 from, Vec3 direction, float damage) {
        super(ModEntities.ICE_SHARD.get(), from.x, from.y, from.z, direction.x, direction.y, direction.z, level);
        setOwner(shooter);
        setDeltaMovement(direction.normalize().scale(1.4D));
        this.damage = damage;
    }

    @Override
    public ItemStack getItem() {
        return new ItemStack(Items.ICE);
    }

    @Override
    protected ParticleOptions getTrailParticle() {
        return ParticleTypes.SNOWFLAKE;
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
        if (target == getOwner()) {
            return;
        }
        target.invulnerableTime = 0;
        target.hurt(damageSources().thrown(this, getOwner()), damage);
        if (target instanceof LivingEntity living) {
            FreezeUtil.freeze(living);
        }
    }

    @Override
    protected void onHit(HitResult result) {
        super.onHit(result);
        if (level() instanceof ServerLevel server) {
            server.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, Blocks.ICE.defaultBlockState()),
                    getX(), getY(), getZ(), 20, 0.3D, 0.3D, 0.3D, 0.1D);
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
