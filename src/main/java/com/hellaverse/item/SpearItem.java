package com.hellaverse.item;

import com.google.common.collect.ImmutableMultimap;
import com.google.common.collect.Multimap;
import java.util.UUID;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.Item;
import net.minecraftforge.common.ForgeMod;

/** Lanca: 12 de dano e alcance de ~10 blocos (alcance base 3 + 7). */
public class SpearItem extends Item {
    public static final double TOTAL_DAMAGE = 12.0D;
    public static final double REACH_BONUS = 7.0D;
    private static final UUID REACH_UUID = UUID.fromString("5b1e9c44-2a3d-4c6e-9f10-7d2a8e5b6c31");

    private final Multimap<Attribute, AttributeModifier> mainHandModifiers;

    public SpearItem(Properties properties) {
        super(properties.durability(500));
        ImmutableMultimap.Builder<Attribute, AttributeModifier> builder = ImmutableMultimap.builder();
        builder.put(Attributes.ATTACK_DAMAGE, new AttributeModifier(BASE_ATTACK_DAMAGE_UUID,
                "Weapon modifier", TOTAL_DAMAGE - 1.0D, AttributeModifier.Operation.ADDITION));
        builder.put(Attributes.ATTACK_SPEED, new AttributeModifier(BASE_ATTACK_SPEED_UUID,
                "Weapon modifier", -2.6D, AttributeModifier.Operation.ADDITION));
        builder.put(ForgeMod.ENTITY_REACH.get(), new AttributeModifier(REACH_UUID,
                "Spear reach", REACH_BONUS, AttributeModifier.Operation.ADDITION));
        this.mainHandModifiers = builder.build();
    }

    @Override
    public Multimap<Attribute, AttributeModifier> getDefaultAttributeModifiers(EquipmentSlot slot) {
        return slot == EquipmentSlot.MAINHAND ? mainHandModifiers : super.getDefaultAttributeModifiers(slot);
    }
}
