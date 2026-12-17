package com.hellaverse.entity;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;

/**
 * "Homelander" (versao nova): igual ao Homelander V1 (mesmas habilidades, efeitos, resistencias, imunidades e skin),
 * mas com 600 de vida e 70 de dano.
 */
public class HomelanderNewEntity extends HomelanderEntity {
    public static final double NEW_MAX_HEALTH = 600.0D;
    public static final double NEW_ATTACK_DAMAGE = 70.0D;

    public HomelanderNewEntity(EntityType<? extends HomelanderNewEntity> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, NEW_MAX_HEALTH)
                .add(Attributes.ATTACK_DAMAGE, NEW_ATTACK_DAMAGE)
                .add(Attributes.MOVEMENT_SPEED, 0.3D)
                .add(Attributes.FLYING_SPEED, 0.05D)
                .add(Attributes.FOLLOW_RANGE, 64.0D);
    }
}
