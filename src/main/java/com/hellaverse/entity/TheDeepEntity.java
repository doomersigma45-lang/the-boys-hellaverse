package com.hellaverse.entity;

import java.util.EnumSet;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.animal.Dolphin;
import net.minecraft.world.entity.monster.Drowned;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.pathfinder.BlockPathTypes;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.common.ForgeMod;

/**
 * The Deep (The Boys). Neutro: so revida. Nada rapido, respira debaixo d'agua, tem o efeito compound_v:deep,
 * invoca afogados em combate e monta golfinhos.
 */
public class TheDeepEntity extends PathfinderMob {
    public static final double MAX_HEALTH = 67.0D;
    public static final double ATTACK_DAMAGE = 13.0D;
    private static final String MINION_TAG = "hellaverse_deep_minion";
    private static final int MAX_MINIONS = 6;

    private int summonCooldown = 100;

    public TheDeepEntity(EntityType<? extends TheDeepEntity> type, Level level) {
        super(type, level);
        setPersistenceRequired();
        setPathfindingMalus(BlockPathTypes.WATER, 0.0F);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, MAX_HEALTH)
                .add(Attributes.ATTACK_DAMAGE, ATTACK_DAMAGE)
                .add(Attributes.MOVEMENT_SPEED, 0.3D)
                .add(Attributes.FOLLOW_RANGE, 40.0D)
                .add(ForgeMod.SWIM_SPEED.get(), 2.5D);
    }

    @Override
    public boolean canBreatheUnderwater() {
        return true;
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(1, new MountDolphinGoal(this));
        goalSelector.addGoal(2, new MeleeAttackGoal(this, 1.3D, true));
        goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this, 1.0D));
        goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 8.0F));
        goalSelector.addGoal(7, new RandomLookAroundGoal(this));

        targetSelector.addGoal(1, new HurtByTargetGoal(this));
    }

    @Override
    protected void customServerAiStep() {
        super.customServerAiStep();
        if (tickCount % 40 == 0) {
            PermanentEffects.grant(this, PermanentEffects.lookup("compound_v", "deep"), 0);
        }
        LivingEntity target = getTarget();
        if (target == null || !target.isAlive()) {
            if (getVehicle() instanceof Dolphin dolphin && !dolphin.isInWater()) {
                stopRiding();
            }
            return;
        }
        // Nado direto ate o alvo
        if (isInWater() && !isPassenger() && distanceToSqr(target) > 2.0D) {
            Vec3 dir = target.position().add(0.0D, target.getBbHeight() * 0.5D, 0.0D).subtract(position()).normalize();
            setDeltaMovement(getDeltaMovement().scale(0.9D).add(dir.scale(0.08D)));
        }
        // Golfinho montado persegue o alvo
        if (getVehicle() instanceof Dolphin dolphin) {
            dolphin.getNavigation().moveTo(target, 1.6D);
        }
        // Invoca afogados
        if (--summonCooldown <= 0 && level() instanceof ServerLevel server && distanceToSqr(target) < 32.0D * 32.0D) {
            summonCooldown = 300;
            summonDrowned(server, target);
        }
    }

    private void summonDrowned(ServerLevel server, LivingEntity target) {
        List<Drowned> existing = server.getEntitiesOfClass(Drowned.class, getBoundingBox().inflate(24.0D),
                e -> e.isAlive() && e.getTags().contains(MINION_TAG));
        int toSpawn = Math.min(3, MAX_MINIONS - existing.size());
        for (int i = 0; i < toSpawn; i++) {
            Drowned drowned = EntityType.DROWNED.create(server);
            if (drowned == null) {
                continue;
            }
            double ox = (random.nextDouble() - 0.5D) * 5.0D;
            double oz = (random.nextDouble() - 0.5D) * 5.0D;
            drowned.moveTo(getX() + ox, getY(), getZ() + oz, random.nextFloat() * 360.0F, 0.0F);
            drowned.finalizeSpawn(server, server.getCurrentDifficultyAt(BlockPos.containing(drowned.position())),
                    MobSpawnType.MOB_SUMMONED, null, null);
            drowned.addTag(MINION_TAG);
            drowned.setTarget(target);
            server.addFreshEntity(drowned);
        }
    }

    /** Vai ate um golfinho livre por perto (na agua) e o monta. */
    private static class MountDolphinGoal extends Goal {
        private final TheDeepEntity deep;
        private Dolphin dolphin;
        private int timeout;

        MountDolphinGoal(TheDeepEntity deep) {
            this.deep = deep;
            setFlags(EnumSet.of(Flag.MOVE));
        }

        @Override
        public boolean canUse() {
            if (deep.isPassenger() || !deep.isInWater() || deep.getRandom().nextInt(20) != 0) {
                return false;
            }
            List<Dolphin> list = deep.level().getEntitiesOfClass(Dolphin.class, deep.getBoundingBox().inflate(12.0D),
                    d -> d.isAlive() && d.getPassengers().isEmpty());
            if (list.isEmpty()) {
                return false;
            }
            dolphin = list.get(0);
            return true;
        }

        @Override
        public boolean canContinueToUse() {
            return dolphin != null && dolphin.isAlive() && dolphin.getPassengers().isEmpty() && !deep.isPassenger()
                    && timeout > 0;
        }

        @Override
        public void start() {
            timeout = 200;
        }

        @Override
        public void tick() {
            timeout--;
            deep.getLookControl().setLookAt(dolphin, 30.0F, 30.0F);
            if (deep.distanceToSqr(dolphin) <= 2.5D * 2.5D) {
                deep.startRiding(dolphin, true);
                return;
            }
            deep.getNavigation().moveTo(dolphin, 1.3D);
            Vec3 dir = dolphin.position().subtract(deep.position()).normalize();
            if (deep.isInWater()) {
                deep.setDeltaMovement(deep.getDeltaMovement().scale(0.9D).add(dir.scale(0.08D)));
            }
        }

        @Override
        public void stop() {
            dolphin = null;
        }
    }
}
