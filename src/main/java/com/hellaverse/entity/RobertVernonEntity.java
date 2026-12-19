package com.hellaverse.entity;

import com.hellaverse.item.TekKnightArmorItem;
import com.hellaverse.registry.ModItems;
import java.util.EnumSet;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.phys.Vec3;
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
                .add(Attributes.ATTACK_DAMAGE, 8.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.36D)
                .add(Attributes.FOLLOW_RANGE, 64.0D);
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(0, new FloatGoal(this));
        goalSelector.addGoal(1, new OpenDoorGoal(this, true));
        goalSelector.addGoal(1, new TekCombatGoal(this));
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

    /** Imune as proprias explosoes (os misseis dele). */
    @Override
    public boolean hurt(DamageSource source, float amount) {
        if (source.is(DamageTypeTags.IS_EXPLOSION) && (source.getEntity() == this || source.getDirectEntity() == this)) {
            return false;
        }
        return super.hurt(source, amount);
    }

    /** Com a armadura: voa em volta do alvo e dispara misseis (de vez em quando, rajadas de 3). */
    private static class TekCombatGoal extends Goal {
        private final RobertVernonEntity mob;
        private int cooldown;
        private int shots;

        TekCombatGoal(RobertVernonEntity mob) {
            this.mob = mob;
            setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK));
        }

        @Override
        public boolean canUse() {
            LivingEntity t = mob.getTarget();
            return t != null && t.isAlive() && TekKnightArmorItem.isFullSet(mob);
        }

        @Override
        public boolean canContinueToUse() {
            return canUse();
        }

        @Override
        public void start() {
            mob.getNavigation().stop();
            mob.setNoGravity(true);
            cooldown = 20;
        }

        @Override
        public void stop() {
            mob.setNoGravity(false);
        }

        @Override
        public boolean requiresUpdateEveryTick() {
            return true;
        }

        @Override
        public void tick() {
            LivingEntity target = mob.getTarget();
            if (target == null) {
                return;
            }
            mob.fallDistance = 0.0F;
            mob.getLookControl().setLookAt(target, 60.0F, 60.0F);
            double angle = mob.tickCount * 0.06D;
            Vec3 desired = new Vec3(target.getX() + Math.cos(angle) * 9.0D, target.getY() + 5.0D, target.getZ() + Math.sin(angle) * 9.0D);
            Vec3 to = desired.subtract(mob.position());
            Vec3 want = to.lengthSqr() > 1.0D ? to.normalize().scale(0.55D) : Vec3.ZERO;
            mob.setDeltaMovement(mob.getDeltaMovement().scale(0.8D).add(want.scale(0.2D)));
            if (mob.distanceTo(target) < 4.0D) { // muito perto: mergulha para bater
                Vec3 dive = target.position().subtract(mob.position()).normalize().scale(0.4D);
                mob.setDeltaMovement(dive);
                mob.doHurtTarget(target);
            }
            if (--cooldown <= 0 && mob.hasLineOfSight(target)) {
                shots++;
                int count = shots % 3 == 0 ? 3 : 1;
                Vec3 from = mob.getEyePosition();
                Vec3 base = target.getEyePosition().subtract(from).normalize();
                for (int i = 0; i < count; i++) {
                    Vec3 dir = base.add((mob.getRandom().nextDouble() - 0.5D) * 0.12D * (count - 1),
                            (mob.getRandom().nextDouble() - 0.5D) * 0.12D * (count - 1),
                            (mob.getRandom().nextDouble() - 0.5D) * 0.12D * (count - 1)).normalize();
                    mob.level().addFreshEntity(new TekMissileEntity(mob.level(), mob, from.add(dir.scale(1.2D)), dir));
                }
                mob.playSound(SoundEvents.FIREWORK_ROCKET_LAUNCH, 2.0F, 0.8F);
                cooldown = 35;
            }
        }
    }
}
