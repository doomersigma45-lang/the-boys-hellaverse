package com.hellaverse.entity;

import com.hellaverse.entity.goal.DefendVillagersGoal;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.OpenDoorGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.navigation.GroundPathNavigation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;

/**
 * Super-humano: vida 35-50, dano 6-8, uma das 40 skins e de 1 a 3 efeitos aleatorios do Compound V / Compound V Tweaks.
 * Neutro (so revida) e protege aldeoes e golens.
 */
public class SuperhumanEntity extends PathfinderMob {
    public static final int SKIN_COUNT = 40;
    public static final boolean[] SLIM = new boolean[] {false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, true, false, false, false, false, false};

    /** Efeitos sorteados (so os que fazem sentido em mobs); ids inexistentes sao ignorados. */
    private static final String[][] EFFECT_POOL = {
        {"compound_v", "laser_eyes_basic"}, {"compound_v", "laser_eyes_advanced"}, {"compound_v", "speedster"},
        {"compound_v", "berserker"}, {"compound_v", "leap"}, {"compound_v", "forcefield"},
        {"compound_v", "energy_absorption"}, {"compound_v", "enhanced_regen"}, {"compound_v", "healing"},
        {"compound_v", "lifesteal"}, {"compound_v", "projectile_immunity"}, {"compound_v", "pyrokinesis"},
        {"compound_v", "telekinesis"}, {"compound_v", "teleport"}, {"compound_v", "density"},
        {"compound_v", "cryokinesis"}, {"compound_v", "spider"}, {"compound_v", "night_vision"},
        {"compound_v", "luck"}, {"compound_v", "sonic_scream"}, {"compound_v", "deep"},
        {"compound_v", "magnetism"}, {"compound_v", "stormfront"}, {"compound_v", "generic"},
        {"compound_v_tweaks", "firecracker"}, {"compound_v_tweaks", "lamplighter"}, {"compound_v_tweaks", "starlight"},
        {"compound_v_tweaks", "impact_landing"}, {"compound_v_tweaks", "silk_weaver"}, {"compound_v_tweaks", "bone_spikes"},
        {"compound_v_tweaks", "plasma_threading"}, {"compound_v_tweaks", "swapstep"}, {"compound_v_tweaks", "v_surge"},
        {"compound_v_tweaks", "blood_control"}, {"compound_v_tweaks", "serpent"}, {"compound_v_tweaks", "ore_sight"}
    };

    private static final EntityDataAccessor<Integer> SKIN =
            SynchedEntityData.defineId(SuperhumanEntity.class, EntityDataSerializers.INT);

    public SuperhumanEntity(EntityType<? extends SuperhumanEntity> type, Level level) {
        super(type, level);
        if (getNavigation() instanceof GroundPathNavigation ground) {
            ground.setCanOpenDoors(true);
        }
        setPersistenceRequired();
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 42.0D)
                .add(Attributes.ATTACK_DAMAGE, 7.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.3D)
                .add(Attributes.FOLLOW_RANGE, 40.0D);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(SKIN, 0);
    }

    public int getSkin() {
        return Math.floorMod(entityData.get(SKIN), SKIN_COUNT);
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(0, new FloatGoal(this));
        goalSelector.addGoal(1, new OpenDoorGoal(this, true));
        goalSelector.addGoal(2, new MeleeAttackGoal(this, 1.2D, true));
        goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this, 0.8D));
        goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 8.0F));
        goalSelector.addGoal(7, new RandomLookAroundGoal(this));
        targetSelector.addGoal(1, new HurtByTargetGoal(this));
        targetSelector.addGoal(2, new DefendVillagersGoal(this, SuperhumanEntity.class));
    }

    @Nullable
    @Override
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor level, DifficultyInstance difficulty, MobSpawnType reason,
                                        @Nullable SpawnGroupData data, @Nullable CompoundTag tag) {
        SpawnGroupData result = super.finalizeSpawn(level, difficulty, reason, data, tag);
        entityData.set(SKIN, random.nextInt(SKIN_COUNT));
        double health = 35 + random.nextInt(16); // 35 a 50
        getAttribute(Attributes.MAX_HEALTH).setBaseValue(health);
        setHealth((float) health);
        getAttribute(Attributes.ATTACK_DAMAGE).setBaseValue(6 + random.nextInt(3)); // 6 a 8
        List<MobEffect> pool = new ArrayList<>();
        for (String[] id : EFFECT_POOL) {
            MobEffect effect = PermanentEffects.lookup(id[0], id[1]);
            if (effect != null) {
                pool.add(effect);
            }
        }
        int count = 1 + random.nextInt(3);
        for (int i = 0; i < count && !pool.isEmpty(); i++) {
            PermanentEffects.grant(this, pool.remove(random.nextInt(pool.size())), 0);
        }
        return result;
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("HellaverseSkin", entityData.get(SKIN));
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        entityData.set(SKIN, tag.getInt("HellaverseSkin"));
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
