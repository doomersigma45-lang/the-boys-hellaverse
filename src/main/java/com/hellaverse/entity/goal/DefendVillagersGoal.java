package com.hellaverse.entity.goal;

import java.util.EnumSet;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.target.TargetGoal;
import net.minecraft.world.entity.npc.AbstractVillager;
import net.minecraft.world.entity.animal.IronGolem;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;

/** Protege aldeoes e golens: ataca quem os feriu recentemente (ou quem esta mirando neles). */
public class DefendVillagersGoal extends TargetGoal {
    private static final double RADIUS = 24.0D;
    private static final int RECENT_TICKS = 120;
    private final Class<? extends Mob> allyType;
    private LivingEntity attacker;

    public DefendVillagersGoal(Mob mob, Class<? extends Mob> allyType) {
        super(mob, false);
        this.allyType = allyType;
        setFlags(EnumSet.of(Flag.TARGET));
    }

    @Override
    public boolean canUse() {
        if (mob.getTarget() != null || mob.tickCount % 5 != 0) {
            return false;
        }
        AABB area = mob.getBoundingBox().inflate(RADIUS);
        // 1) alguem que acabou de ferir um aldeao ou golem
        for (Mob ally : mob.level().getEntitiesOfClass(Mob.class, area,
                e -> (e instanceof AbstractVillager || e instanceof IronGolem) && e.isAlive())) {
            LivingEntity culprit = ally.getLastHurtByMob();
            if (isValid(culprit) && ally.tickCount - ally.getLastHurtByMobTimestamp() < RECENT_TICKS) {
                attacker = culprit;
                return true;
            }
        }
        // 2) monstros que estao mirando em um aldeao ou golem
        for (Mob hostile : mob.level().getEntitiesOfClass(Mob.class, area,
                e -> e != mob && e.isAlive() && !allyType.isInstance(e)
                        && (e.getTarget() instanceof AbstractVillager || e.getTarget() instanceof IronGolem))) {
            attacker = hostile;
            return true;
        }
        return false;
    }

    private boolean isValid(LivingEntity e) {
        if (e == null || !e.isAlive() || e == mob || allyType.isInstance(e)
                || e instanceof AbstractVillager || e instanceof IronGolem) {
            return false;
        }
        return !(e instanceof Player p) || (!p.isCreative() && !p.isSpectator());
    }

    @Override
    public void start() {
        mob.setTarget(attacker);
        super.start();
    }
}
