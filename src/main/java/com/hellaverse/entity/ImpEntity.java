package com.hellaverse.entity;

import javax.annotation.Nullable;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.nbt.CompoundTag;

/** Imp. Neutro: so revida; imune a fogo; menor que o jogador. */
public class ImpEntity extends VariantSkinMob {
    private static final boolean[] SLIM = new boolean[] {false, false, true, false, false, true, false, false, true, false};

    public ImpEntity(EntityType<? extends ImpEntity> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return baseAttributes(15.0D, 0.5D);
    }

    @Override
    public String skinPrefix() {
        return "imp";
    }

    @Override
    public boolean[] slimSkins() {
        return SLIM;
    }

    @Override
    public boolean fireImmune() {
        return true;
    }

    @Nullable
    @Override
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor level, DifficultyInstance difficulty, MobSpawnType reason,
                                        @Nullable SpawnGroupData data, @Nullable CompoundTag tag) {
        SpawnGroupData result = super.finalizeSpawn(level, difficulty, reason, data, tag);
        randomizeSkin();
        return result;
    }
}
