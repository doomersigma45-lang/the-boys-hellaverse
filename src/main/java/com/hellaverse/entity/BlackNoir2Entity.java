package com.hellaverse.entity;

import com.hellaverse.entity.goal.BreakBlocksToTargetGoal;
import java.util.UUID;
import javax.annotation.Nullable;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.RandomSource;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.SpawnGroupData;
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
import net.minecraft.world.entity.ai.navigation.GroundPathNavigation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;

/**
 * Black Noir 2. Neutro: so revida. Espada de netherite com Afiacao 7 (8 de dano no total), quebra blocos no caminho
 * e, de vez em quando durante o combate, fica paralisado por 3 s.
 */
public class BlackNoir2Entity extends PathfinderMob {
    public static final double MAX_HEALTH = 45.0D;
    public static final double TOTAL_ATTACK_DAMAGE = 8.0D;
    private static final int SHARPNESS_LEVEL = 7;
    /** Espada de netherite (+7) e Afiacao 7 (+4): o atributo base e ajustado para fechar 8 por golpe. */
    private static final double ADJUST = TOTAL_ATTACK_DAMAGE - 7.0D - (1.0D + (SHARPNESS_LEVEL - 1) * 0.5D);
    private static final UUID ADJUST_ID = UUID.fromString("3e8a1d52-6b7c-4f09-a1b2-9c4d5e6f7a01");
    private static final int PARALYSIS_TICKS = 60;

    private int paralysisTicks;

    public BlackNoir2Entity(EntityType<? extends BlackNoir2Entity> type, Level level) {
        super(type, level);
        if (getNavigation() instanceof GroundPathNavigation ground) {
            ground.setCanOpenDoors(true);
        }
        AttributeInstance damage = getAttribute(Attributes.ATTACK_DAMAGE);
        if (damage != null && damage.getModifier(ADJUST_ID) == null) {
            damage.addTransientModifier(new AttributeModifier(ADJUST_ID, "Black Noir 2 adjust", ADJUST,
                    AttributeModifier.Operation.ADDITION));
        }
        setPersistenceRequired();
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, MAX_HEALTH)
                .add(Attributes.ATTACK_DAMAGE, 0.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.3D)
                .add(Attributes.FOLLOW_RANGE, 40.0D);
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(0, new FloatGoal(this));
        goalSelector.addGoal(1, new OpenDoorGoal(this, true));
        goalSelector.addGoal(1, new BreakBlocksToTargetGoal(this));
        goalSelector.addGoal(2, new MeleeAttackGoal(this, 1.25D, true));
        goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this, 0.8D));
        goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 8.0F));
        goalSelector.addGoal(7, new RandomLookAroundGoal(this));

        targetSelector.addGoal(1, new HurtByTargetGoal(this));
    }

    // ----------------------------------------------------------------- paralisia
    @Override
    protected boolean isImmobile() {
        return paralysisTicks > 0 || super.isImmobile();
    }

    @Override
    public void tick() {
        super.tick();
        if (level().isClientSide) {
            return;
        }
        if (paralysisTicks > 0) {
            paralysisTicks--;
            if (level() instanceof ServerLevel server && tickCount % 4 == 0) {
                server.sendParticles(ParticleTypes.ELECTRIC_SPARK, getX(), getY() + 1.0D, getZ(), 4, 0.3D, 0.8D, 0.3D, 0.05D);
            }
        } else if (getTarget() != null && tickCount % 100 == 0 && random.nextInt(4) == 0) {
            paralysisTicks = PARALYSIS_TICKS;
            getNavigation().stop();
            playSound(SoundEvents.BEACON_DEACTIVATE, 1.0F, 1.5F);
        }
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("ParalysisTicks", paralysisTicks);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        paralysisTicks = tag.getInt("ParalysisTicks");
    }

    // ----------------------------------------------------------------- equipamento
    @Nullable
    @Override
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor level, DifficultyInstance difficulty,
                                        MobSpawnType reason, @Nullable SpawnGroupData spawnData,
                                        @Nullable CompoundTag tag) {
        SpawnGroupData data = super.finalizeSpawn(level, difficulty, reason, spawnData, tag);
        populateDefaultEquipmentSlots(level.getRandom(), difficulty);
        return data;
    }

    @Override
    protected void populateDefaultEquipmentSlots(RandomSource random, DifficultyInstance difficulty) {
        ItemStack sword = new ItemStack(Items.NETHERITE_SWORD);
        sword.enchant(Enchantments.SHARPNESS, SHARPNESS_LEVEL);
        setItemSlot(EquipmentSlot.MAINHAND, sword);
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
