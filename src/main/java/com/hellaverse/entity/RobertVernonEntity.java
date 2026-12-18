package com.hellaverse.entity;

import com.hellaverse.item.TekKnightArmorItem;
import com.hellaverse.registry.ModItems;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.PathfinderMob;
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
import net.minecraft.world.level.Level;

/** Robert Vernon. Neutro: so revida. Abre portas e veste a Tek-Knight em combate; dropa a armadura, esmeraldas e diamantes. */
public class RobertVernonEntity extends PathfinderMob {
    public static final double MAX_HEALTH = 20.0D;
    private static final int UNEQUIP_DELAY_TICKS = 100;
    private int lastCombatTick = -1000;

    public RobertVernonEntity(EntityType<? extends RobertVernonEntity> type, Level level) {
        super(type, level);
        if (getNavigation() instanceof GroundPathNavigation ground) {
            ground.setCanOpenDoors(true);
        }
        for (EquipmentSlot slot : new EquipmentSlot[] {EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET}) {
            setDropChance(slot, 0.0F);
        }
        setPersistenceRequired();
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, MAX_HEALTH)
                .add(Attributes.ATTACK_DAMAGE, 1.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.3D)
                .add(Attributes.FOLLOW_RANGE, 40.0D);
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
    }

    @Override
    protected void customServerAiStep() {
        super.customServerAiStep();
        if (getTarget() != null && getTarget().isAlive()) {
            lastCombatTick = tickCount;
            if (!TekKnightArmorItem.isFullSet(this)) {
                setItemSlot(EquipmentSlot.HEAD, new ItemStack(ModItems.TEK_KNIGHT_HELMET.get()));
                setItemSlot(EquipmentSlot.CHEST, new ItemStack(ModItems.TEK_KNIGHT_CHESTPLATE.get()));
                setItemSlot(EquipmentSlot.LEGS, new ItemStack(ModItems.TEK_KNIGHT_LEGGINGS.get()));
                setItemSlot(EquipmentSlot.FEET, new ItemStack(ModItems.TEK_KNIGHT_BOOTS.get()));
                playSound(SoundEvents.ARMOR_EQUIP_NETHERITE, 1.0F, 1.0F);
            }
        } else if (TekKnightArmorItem.isFullSet(this) && tickCount - lastCombatTick > UNEQUIP_DELAY_TICKS) {
            for (EquipmentSlot slot : new EquipmentSlot[] {EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET}) {
                setItemSlot(slot, ItemStack.EMPTY);
            }
        }
    }

    @Override
    protected void dropCustomDeathLoot(DamageSource source, int looting, boolean recentlyHit) {
        for (EquipmentSlot slot : new EquipmentSlot[] {EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET}) {
            setItemSlot(slot, ItemStack.EMPTY);
        }
        spawnAtLocation(new ItemStack(ModItems.TEK_KNIGHT_HELMET.get()));
        spawnAtLocation(new ItemStack(ModItems.TEK_KNIGHT_CHESTPLATE.get()));
        spawnAtLocation(new ItemStack(ModItems.TEK_KNIGHT_LEGGINGS.get()));
        spawnAtLocation(new ItemStack(ModItems.TEK_KNIGHT_BOOTS.get()));
        spawnAtLocation(new ItemStack(Items.EMERALD_BLOCK, 5));
        spawnAtLocation(new ItemStack(Items.DIAMOND, 7));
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
