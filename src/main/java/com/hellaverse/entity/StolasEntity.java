package com.hellaverse.entity;

import com.hellaverse.entity.goal.FireLaserGoal;
import com.hellaverse.entity.goal.GreenLaserGoal;
import com.hellaverse.entity.goal.MeteorRainGoal;
import java.util.UUID;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.BossEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.OpenDoorGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.ai.navigation.GroundPathNavigation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.Level;
import org.joml.Vector3f;

/**
 * Stolas (boss). Hostil a jogadores: meteoros vermelhos (20 de dano), feixes de magia roxa escura, feixes de fogo,
 * campo de forca que o deixa invulneravel por 5 s e, com metade da vida, uma segunda forma mais forte.
 */
public class StolasEntity extends AbstractBossEntity {
    public static final double MAX_HEALTH = 666.0D;
    public static final double ATTACK_DAMAGE = 45.0D;
    private static final UUID PHASE2_DAMAGE_ID = UUID.fromString("7c2f0b1e-4a9d-4e53-8b6a-1d3e5f7a9c01");
    private static final UUID PHASE2_SPEED_ID = UUID.fromString("7c2f0b1e-4a9d-4e53-8b6a-1d3e5f7a9c02");
    /** Todo dano recebido e multiplicado por isto (-15%). */
    private static final float DAMAGE_TAKEN_FACTOR = 0.85F;
    private static final int FIELD_TICKS = 100;
    private static final int FIELD_COOLDOWN = 300;
    private static final DustParticleOptions MAGIC = new DustParticleOptions(new Vector3f(0.3F, 0.03F, 0.45F), 1.6F);
    private static final DustParticleOptions FIELD = new DustParticleOptions(new Vector3f(0.55F, 0.1F, 0.85F), 1.0F);

    private int fieldTicks;
    private long fieldReadyTime;

    public StolasEntity(EntityType<? extends StolasEntity> type, Level level) {
        super(type, level, BossEvent.BossBarColor.PURPLE);
        if (getNavigation() instanceof GroundPathNavigation ground) {
            ground.setCanOpenDoors(true);
        }
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, MAX_HEALTH)
                .add(Attributes.ATTACK_DAMAGE, ATTACK_DAMAGE)
                .add(Attributes.MOVEMENT_SPEED, 0.3D)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.6D)
                .add(Attributes.FOLLOW_RANGE, 48.0D);
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(0, new FloatGoal(this));
        goalSelector.addGoal(1, new OpenDoorGoal(this, true));
        goalSelector.addGoal(2, new MeteorRainGoal(this, () -> isPhaseTwo() ? 6 : 3));
        goalSelector.addGoal(3, new GreenLaserGoal(this, 12.0F, 36.0D, 110, MAGIC, ParticleTypes.WITCH));
        goalSelector.addGoal(3, new FireLaserGoal(this, 8.0F, 28.0D, 130));
        goalSelector.addGoal(4, new MeleeAttackGoal(this, 1.1D, true));
        goalSelector.addGoal(6, new WaterAvoidingRandomStrollGoal(this, 0.8D));
        goalSelector.addGoal(7, new LookAtPlayerGoal(this, Player.class, 16.0F));
        goalSelector.addGoal(8, new RandomLookAroundGoal(this));

        targetSelector.addGoal(1, new HurtByTargetGoal(this));
        targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
    }

    // ----------------------------------------------------------------- segunda forma
    public boolean isPhaseTwo() {
        AttributeInstance damage = getAttribute(Attributes.ATTACK_DAMAGE);
        return damage != null && damage.getModifier(PHASE2_DAMAGE_ID) != null;
    }

    private void enterPhaseTwo() {
        AttributeInstance damage = getAttribute(Attributes.ATTACK_DAMAGE);
        AttributeInstance speed = getAttribute(Attributes.MOVEMENT_SPEED);
        if (damage != null) {
            damage.addTransientModifier(new AttributeModifier(PHASE2_DAMAGE_ID, "Stolas phase two",
                    0.5D, AttributeModifier.Operation.MULTIPLY_TOTAL)); // 45 -> 67,5
        }
        if (speed != null) {
            speed.addTransientModifier(new AttributeModifier(PHASE2_SPEED_ID, "Stolas phase two",
                    0.3D, AttributeModifier.Operation.MULTIPLY_TOTAL));
        }
        setBossBarColor(BossEvent.BossBarColor.RED);
        fieldTicks = FIELD_TICKS; // aparece de campo de forca
        playSound(SoundEvents.ENDER_DRAGON_GROWL, 3.0F, 0.8F);
        if (level() instanceof ServerLevel server) {
            server.sendParticles(ParticleTypes.EXPLOSION_EMITTER, getX(), getY() + 1.0D, getZ(), 1, 0.0D, 0.0D, 0.0D, 0.0D);
        }
    }

    // ----------------------------------------------------------------- campo de forca
    public boolean isFieldUp() {
        return fieldTicks > 0;
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        if (isFieldUp() && !source.is(DamageTypeTags.BYPASSES_INVULNERABILITY)) {
            if (level() instanceof ServerLevel server) {
                server.sendParticles(FIELD, getX(), getY() + getBbHeight() / 2.0D, getZ(), 15, 0.6D, 0.9D, 0.6D, 0.0D);
                playSound(SoundEvents.AMETHYST_BLOCK_HIT, 1.0F, 0.5F);
            }
            return false;
        }
        if (!source.is(DamageTypeTags.BYPASSES_INVULNERABILITY)) {
            if (source.is(DamageTypeTags.IS_PROJECTILE) || source.is(DamageTypeTags.IS_EXPLOSION)
                    || source.getDirectEntity() instanceof Projectile) {
                // Imune a projeteis e explosoes; quem atirou vira alvo.
                if (source.getEntity() instanceof LivingEntity attacker && attacker != this
                        && !(attacker instanceof Player p && (p.isCreative() || p.isSpectator()))) {
                    setTarget(attacker);
                }
                return false;
            }
            amount *= DAMAGE_TAKEN_FACTOR;
        }
        boolean hurt = super.hurt(source, amount);
        if (hurt && isAlive() && level().getGameTime() >= fieldReadyTime && !isFieldUp()) {
            fieldTicks = FIELD_TICKS;
            playSound(SoundEvents.BEACON_ACTIVATE, 1.5F, 0.6F);
        }
        return hurt;
    }

    @Override
    protected void customServerAiStep() {
        super.customServerAiStep();
        if (tickCount % 40 == 0) {
            PermanentEffects.grant(this, MobEffects.DAMAGE_RESISTANCE, 2); // Resistencia III
        }
        if (!isPhaseTwo() && getHealth() <= getMaxHealth() / 2.0F) {
            enterPhaseTwo();
        }
        if (fieldTicks > 0) {
            if (--fieldTicks == 0) {
                fieldReadyTime = level().getGameTime() + FIELD_COOLDOWN;
                playSound(SoundEvents.BEACON_DEACTIVATE, 1.5F, 0.6F);
            } else if (level() instanceof ServerLevel server && tickCount % 2 == 0) {
                for (int i = 0; i < 10; i++) {
                    double angle = i * Math.PI / 5.0D + tickCount * 0.15D;
                    for (double h : new double[] {0.3D, 1.0D, 1.7D, 2.3D}) {
                        server.sendParticles(FIELD, getX() + Math.cos(angle) * 1.1D, getY() + h,
                                getZ() + Math.sin(angle) * 1.1D, 1, 0.0D, 0.0D, 0.0D, 0.0D);
                    }
                }
            }
        }
        if (isPhaseTwo() && level() instanceof ServerLevel server && tickCount % 4 == 0) {
            server.sendParticles(ParticleTypes.SOUL_FIRE_FLAME, getX(), getY() + 1.0D, getZ(), 3, 0.4D, 0.9D, 0.4D, 0.01D);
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
}
