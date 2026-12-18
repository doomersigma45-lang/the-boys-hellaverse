package com.hellaverse.entity;

import com.hellaverse.registry.ModEntities;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.AbstractHurtingProjectile;
import net.minecraft.world.entity.projectile.ItemSupplier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3f;

/** Meteoro vermelho do Stolas: cai do ceu, explode em area (20 de dano) sem destruir blocos. */
public class MeteorEntity extends AbstractHurtingProjectile implements ItemSupplier {
    public static final float DAMAGE = 20.0F;
    private static final double RADIUS = 2.5D;
    private static final int MAX_AGE_TICKS = 120;
    private static final DustParticleOptions RED = new DustParticleOptions(new Vector3f(0.9F, 0.05F, 0.05F), 3.0F);

    public MeteorEntity(EntityType<? extends MeteorEntity> type, Level level) {
        super(type, level);
    }

    public MeteorEntity(Level level, LivingEntity shooter, Vec3 from, Vec3 direction) {
        super(ModEntities.METEOR.get(), from.x, from.y, from.z, direction.x, direction.y, direction.z, level);
        setOwner(shooter);
        setDeltaMovement(direction.scale(1.3D));
    }

    /** O meteoro e renderizado como um bloco de magma. */
    @Override
    public ItemStack getItem() {
        return new ItemStack(Items.MAGMA_BLOCK);
    }

    @Override
    protected ParticleOptions getTrailParticle() {
        return ParticleTypes.FLAME;
    }

    @Override
    protected boolean shouldBurn() {
        return false;
    }

    @Override
    public void tick() {
        super.tick();
        if (level() instanceof ServerLevel server) {
            server.sendParticles(RED, getX(), getY(), getZ(), 4, 0.25D, 0.25D, 0.25D, 0.0D);
            server.sendParticles(ParticleTypes.FLAME, getX(), getY(), getZ(), 3, 0.2D, 0.2D, 0.2D, 0.02D);
            if (tickCount > MAX_AGE_TICKS) {
                discard();
            }
        }
    }

    @Override
    protected void onHit(HitResult result) {
        super.onHit(result);
        if (level() instanceof ServerLevel server) {
            DamageSource source = damageSources().thrown(this, getOwner());
            for (LivingEntity e : server.getEntitiesOfClass(LivingEntity.class, getBoundingBox().inflate(RADIUS),
                    e -> e.isAlive() && e != getOwner())) {
                e.invulnerableTime = 0;
                e.hurt(source, DAMAGE);
            }
            server.sendParticles(ParticleTypes.EXPLOSION, getX(), getY(), getZ(), 3, 0.8D, 0.8D, 0.8D, 0.0D);
            server.sendParticles(RED, getX(), getY(), getZ(), 40, 1.2D, 1.0D, 1.2D, 0.0D);
            playSound(SoundEvents.GENERIC_EXPLODE, 2.0F, 0.9F);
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
