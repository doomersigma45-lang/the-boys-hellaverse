package com.hellaverse.item;

import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.Item;

public class TekKnightArmorItem extends ArmorItem {
    public TekKnightArmorItem(ArmorItem.Type type) {
        super(TekKnightMaterial.INSTANCE, type, new Item.Properties().fireResistant());
    }

    /** True se a entidade veste as 4 pecas da Tek-Knight. */
    public static boolean isFullSet(LivingEntity entity) {
        for (EquipmentSlot slot : new EquipmentSlot[] {EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET}) {
            if (!(entity.getItemBySlot(slot).getItem() instanceof TekKnightArmorItem)) {
                return false;
            }
        }
        return true;
    }
}
