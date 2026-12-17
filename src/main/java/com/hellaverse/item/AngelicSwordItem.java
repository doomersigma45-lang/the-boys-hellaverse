package com.hellaverse.item;

import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tiers;

/** Espada Angelical: 16 de dano no total (Tiers.DIAMOND +3, +12 de modificador, +1 base). */
public class AngelicSwordItem extends SwordItem {
    public static final double TOTAL_DAMAGE = 16.0D;

    public AngelicSwordItem(Properties properties) {
        super(Tiers.DIAMOND, 12, -2.4F, properties);
    }
}
