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

/** Sinner. Neutro: so revida; pecador. */
public class SinnerEntity extends VariantSkinMob {
    private static final boolean[] SLIM = new boolean[] {true, false, true, true, true, true, false};

    public SinnerEntity(EntityType<? extends SinnerEntity> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return baseAttributes(20.0D, 1.5D);
    }

    @Override
    public String skinPrefix() {
        return "sinner";
    }

    @Override
    public boolean[] slimSkins() {
        return SLIM;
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
