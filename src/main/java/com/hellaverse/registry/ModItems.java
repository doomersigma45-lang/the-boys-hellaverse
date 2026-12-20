package com.hellaverse.registry;

import com.hellaverse.HellaverseMod;
import com.hellaverse.Ring;
import com.hellaverse.item.AlastorStaffItem;
import com.hellaverse.item.AngelicSwordItem;
import com.hellaverse.item.CrowbarItem;
import com.hellaverse.item.PlayingCardItem;
import com.hellaverse.item.SpearItem;
import com.hellaverse.item.TekKnightArmorItem;
import net.minecraft.world.item.ArmorItem;
import com.hellaverse.item.GunItem;
import com.hellaverse.item.RingKeyItem;
import com.hellaverse.item.RpgItem;
import com.hellaverse.item.SoldierBoyShieldItem;
import java.util.EnumMap;
import java.util.Map;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.FlintAndSteelItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraftforge.common.ForgeSpawnEggItem;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, HellaverseMod.MODID);

    public static final Map<Ring, RegistryObject<Item>> SOIL_ITEMS = new EnumMap<>(Ring.class);
    public static final Map<Ring, RegistryObject<Item>> KEYS = new EnumMap<>(Ring.class);

    static {
        for (Ring ring : Ring.values()) {
            SOIL_ITEMS.put(ring, ITEMS.register(ring.soilName(),
                    () -> new BlockItem(ModBlocks.SOILS.get(ring).get(), new Item.Properties())));
            KEYS.put(ring, ITEMS.register(ring.keyName(),
                    () -> new RingKeyItem(ring, new Item.Properties().stacksTo(1).rarity(Rarity.EPIC))));
        }
    }

    public static final RegistryObject<Item> ELEVATOR_PAD = ITEMS.register("elevator_pad",
            () -> new BlockItem(ModBlocks.ELEVATOR_PAD.get(), new Item.Properties()));
    public static final RegistryObject<Item> PRESIDENT_CHAIR = ITEMS.register("president_chair",
            () -> new BlockItem(ModBlocks.PRESIDENT_CHAIR.get(), new Item.Properties()));

    public static final RegistryObject<Item> BLACK_NOIR_SPAWN_EGG = ITEMS.register("black_noir_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.BLACK_NOIR, 0x0B0B0F, 0x8E0F1C, new Item.Properties()));

    public static final RegistryObject<Item> HOMELANDER_NEW_SPAWN_EGG = ITEMS.register("homelander_new_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.HOMELANDER_NEW, 0x1C3F94, 0xC8102E, new Item.Properties()));
    public static final RegistryObject<Item> HOMELANDER_SPAWN_EGG = ITEMS.register("homelander_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.HOMELANDER, 0x1C3F94, 0xC8102E, new Item.Properties()));
    public static final RegistryObject<Item> KIMIKO_SPAWN_EGG = ITEMS.register("kimiko_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.KIMIKO, 0xE6A5C0, 0x6B1F3A, new Item.Properties()));

    public static final RegistryObject<Item> WEB_WEAVER_SPAWN_EGG = ITEMS.register("web_weaver_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.WEB_WEAVER, 0x3A3A44, 0xE8E8E8, new Item.Properties()));

    public static final RegistryObject<Item> ADAM_SPAWN_EGG = ITEMS.register("adam_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.ADAM, 0x1F4D2E, 0xC9A227, new Item.Properties()));
    public static final RegistryObject<Item> SOLDIER_BOY_SPAWN_EGG = ITEMS.register("soldier_boy_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.SOLDIER_BOY, 0xE8E8F0, 0xD4A93C, new Item.Properties()));

    public static final RegistryObject<Item> LAMPLIGHTER_SPAWN_EGG = ITEMS.register("lamplighter_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.LAMPLIGHTER, 0x1A1A1A, 0xFF7A18, new Item.Properties()));
    public static final RegistryObject<Item> CHERRI_BOMB_SPAWN_EGG = ITEMS.register("cherri_bomb_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.CHERRI_BOMB, 0xF2A7C3, 0xB3123A, new Item.Properties()));

    public static final RegistryObject<Item> ALASTOR_SPAWN_EGG = ITEMS.register("alastor_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.ALASTOR, 0x0D0D12, 0x2BFF7A, new Item.Properties()));
    public static final RegistryObject<Item> ALASTOR_STAFF = ITEMS.register("alastor_staff",
            () -> new AlastorStaffItem(new Item.Properties().stacksTo(1).durability(256).rarity(Rarity.EPIC)));

    public static final RegistryObject<Item> FRENCHIE_SPAWN_EGG = ITEMS.register("frenchie_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.FRENCHIE, 0x2A5FD6, 0x1B1B1B, new Item.Properties()));
    public static final RegistryObject<Item> MOXXIE_SPAWN_EGG = ITEMS.register("moxxie_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.MOXXIE, 0xC0392B, 0xF1C40F, new Item.Properties()));

    public static final RegistryObject<Item> ASMODEUS_SPAWN_EGG = ITEMS.register("asmodeus_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.ASMODEUS, 0x1E5BFF, 0x9FD8FF, new Item.Properties()));

    public static final RegistryObject<Item> VOX_SPAWN_EGG = ITEMS.register("vox_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.VOX, 0x8E1B2E, 0x22E0FF, new Item.Properties()));
    public static final RegistryObject<Item> STORMFRONT_SPAWN_EGG = ITEMS.register("stormfront_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.STORMFRONT, 0x1A1A1A, 0xC9302C, new Item.Properties()));

    public static final RegistryObject<Item> BEELZEBUB_SPAWN_EGG = ITEMS.register("beelzebub_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.BEELZEBUB, 0xF7C8DC, 0x3FD0E8, new Item.Properties()));

    public static final RegistryObject<Item> BILLY_BUTCHER_SPAWN_EGG = ITEMS.register("billy_butcher_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.BILLY_BUTCHER, 0x1C2B4A, 0x8C1C1C, new Item.Properties()));
    public static final RegistryObject<Item> BLITZO_SPAWN_EGG = ITEMS.register("blitzo_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.BLITZO, 0xD9262C, 0xF5F5F5, new Item.Properties()));

    /** Pe de cabra do Billy Butcher. */
    public static final RegistryObject<Item> CROWBAR = ITEMS.register("crowbar",
            () -> new CrowbarItem(new Item.Properties().stacksTo(1)));

    /** Lanca da Vaggie: 12 de dano, alcance de ~10 blocos. */
    public static final RegistryObject<Item> SPEAR = ITEMS.register("spear",
            () -> new SpearItem(new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> TEK_KNIGHT_HELMET = ITEMS.register("tek_knight_helmet",
            () -> new TekKnightArmorItem(ArmorItem.Type.HELMET));
    public static final RegistryObject<Item> TEK_KNIGHT_CHESTPLATE = ITEMS.register("tek_knight_chestplate",
            () -> new TekKnightArmorItem(ArmorItem.Type.CHESTPLATE));
    public static final RegistryObject<Item> TEK_KNIGHT_LEGGINGS = ITEMS.register("tek_knight_leggings",
            () -> new TekKnightArmorItem(ArmorItem.Type.LEGGINGS));
    public static final RegistryObject<Item> TEK_KNIGHT_BOOTS = ITEMS.register("tek_knight_boots",
            () -> new TekKnightArmorItem(ArmorItem.Type.BOOTS));
    public static final RegistryObject<Item> ROBERT_VERNON_SPAWN_EGG = ITEMS.register("robert_vernon_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.ROBERT_VERNON, 0x101A67, 0x000003, new Item.Properties()));
    public static final RegistryObject<Item> ANDREALPHUS_SPAWN_EGG = ITEMS.register("andrealphus_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.ANDREALPHUS, 0x9FD8F5, 0x3A7BC8, new Item.Properties()));
    public static final RegistryObject<Item> VASSAGO_SPAWN_EGG = ITEMS.register("vassago_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.VASSAGO, 0xB5121B, 0xE8D0D0, new Item.Properties()));
    public static final RegistryObject<Item> GUNPOWDER_SPAWN_EGG = ITEMS.register("gunpowder_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.GUNPOWDER, 0x3A3A3A, 0x8B1A1A, new Item.Properties()));
    public static final RegistryObject<Item> CRIMSON_COUNTESS_SPAWN_EGG = ITEMS.register("crimson_countess_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.CRIMSON_COUNTESS, 0xC4141C, 0xF2D0C0, new Item.Properties()));
    public static final RegistryObject<Item> GREAT_WIDE_WONDER_SPAWN_EGG = ITEMS.register("great_wide_wonder_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.GREAT_WIDE_WONDER, 0x4FA8E8, 0x2A55B0, new Item.Properties()));
    public static final RegistryObject<Item> ZESTIAL_SPAWN_EGG = ITEMS.register("zestial_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.ZESTIAL, 0x181818, 0xAEFF4C, new Item.Properties()));
    public static final RegistryObject<Item> SHOCKWAVE_SPAWN_EGG = ITEMS.register("shockwave_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.SHOCKWAVE, 0x5A3A28, 0xE8A040, new Item.Properties()));
    public static final RegistryObject<Item> EAGLE_THE_ARCHER_SPAWN_EGG = ITEMS.register("eagle_the_archer_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.EAGLE_THE_ARCHER, 0x1A1918, 0x41211C, new Item.Properties()));
    public static final RegistryObject<Item> STRIKER_SPAWN_EGG = ITEMS.register("striker_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.STRIKER, 0x808080, 0xC03030, new Item.Properties()));
    public static final RegistryObject<Item> CRIMSON_SPAWN_EGG = ITEMS.register("crimson_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.CRIMSON, 0xBB464E, 0xF0E0E0, new Item.Properties()));
    public static final RegistryObject<Item> OH_FATHER_SPAWN_EGG = ITEMS.register("oh_father_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.OH_FATHER, 0x5C412B, 0xD8C8A8, new Item.Properties()));
    public static final RegistryObject<Item> SUPERHUMAN_SPAWN_EGG = ITEMS.register("superhuman_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.SUPERHUMAN, 0x2D5BD0, 0xE03030, new Item.Properties()));
    public static final RegistryObject<Item> HELLHOUND_SPAWN_EGG = ITEMS.register("hellhound_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.HELLHOUND, 0x3A1010, 0xFF4A1A, new Item.Properties()));
    public static final RegistryObject<Item> HUMAN_SPAWN_EGG = ITEMS.register("human_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.HUMAN, 0x5B7FBF, 0xE0B890, new Item.Properties()));
    public static final RegistryObject<Item> IMP_SPAWN_EGG = ITEMS.register("imp_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.IMP, 0x8C1B1B, 0xF0D8A0, new Item.Properties()));
    public static final RegistryObject<Item> SINNER_SPAWN_EGG = ITEMS.register("sinner_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.SINNER, 0x6A5A7A, 0xC0A070, new Item.Properties()));
    public static final RegistryObject<Item> JACK_FROM_JUPITER_SPAWN_EGG = ITEMS.register("jack_from_jupiter_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.JACK_FROM_JUPITER, 0xE8651A, 0xB5121B, new Item.Properties()));
    public static final RegistryObject<Item> VAGGIE_SPAWN_EGG = ITEMS.register("vaggie_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.VAGGIE, 0xE8E8E8, 0xC0392B, new Item.Properties()));

    public static final RegistryObject<Item> TRANSLUCENT_SPAWN_EGG = ITEMS.register("translucent_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.TRANSLUCENT, 0xDDE6F2, 0x6A5ACD, new Item.Properties()));
    public static final RegistryObject<Item> STARLIGHT_SPAWN_EGG = ITEMS.register("starlight_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.STARLIGHT, 0xFFD84A, 0xFFF6C8, new Item.Properties()));
    public static final RegistryObject<Item> MILLIE_SPAWN_EGG = ITEMS.register("millie_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.MILLIE, 0xD8D8D8, 0xC0392B, new Item.Properties()));
    public static final RegistryObject<Item> LOONA_SPAWN_EGG = ITEMS.register("loona_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.LOONA, 0xE6E6EE, 0x3A3F5C, new Item.Properties()));

    public static final RegistryObject<Item> STOLAS_SPAWN_EGG = ITEMS.register("stolas_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.STOLAS, 0x3B1A5A, 0xC0392B, new Item.Properties()));
    public static final RegistryObject<Item> HUSK_SPAWN_EGG = ITEMS.register("husk_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.HUSK, 0xC0392B, 0xF4F4F4, new Item.Properties()));
    public static final RegistryObject<Item> BLACK_NOIR_2_SPAWN_EGG = ITEMS.register("black_noir_2_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.BLACK_NOIR_2, 0x101010, 0xA0A0A8, new Item.Properties()));
    public static final RegistryObject<Item> MOTHERS_MILK_SPAWN_EGG = ITEMS.register("mothers_milk_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.MOTHERS_MILK, 0x4A4A4A, 0xE0C080, new Item.Properties()));
    /** Carta de baralho: aparencia do projetil do Husk. */
    public static final RegistryObject<Item> PLAYING_CARD = ITEMS.register("playing_card",
            () -> new PlayingCardItem(new Item.Properties()));

    public static final RegistryObject<Item> BILLY_BUTCHER_TEMP_V_SPAWN_EGG = ITEMS.register("billy_butcher_temp_v_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.BILLY_BUTCHER_TEMP_V, 0x2E3B55, 0xE04A3A, new Item.Properties()));
    public static final RegistryObject<Item> BLACK_NOIR_COMICS_SPAWN_EGG = ITEMS.register("black_noir_comics_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.BLACK_NOIR_COMICS, 0x0B0B0F, 0xD9C7A5, new Item.Properties()));

    public static final RegistryObject<Item> LUCIFER_SPAWN_EGG = ITEMS.register("lucifer_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.LUCIFER, 0xE8E8EE, 0xC0392B, new Item.Properties()));
    public static final RegistryObject<Item> HUGHIE_SPAWN_EGG = ITEMS.register("hughie_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.HUGHIE, 0x2F7D4F, 0xE8D8B0, new Item.Properties()));
    public static final RegistryObject<Item> LUTE_SPAWN_EGG = ITEMS.register("lute_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.LUTE, 0xF2F2F6, 0x7FA7D6, new Item.Properties()));
    public static final RegistryObject<Item> SWATTO_SPAWN_EGG = ITEMS.register("swatto_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.SWATTO, 0x2E2E36, 0xE8A33A, new Item.Properties()));
    /** Espada Angelical da Lute: 16 de dano. */
    public static final RegistryObject<Item> ANGELIC_SWORD = ITEMS.register("angelic_sword",
            () -> new AngelicSwordItem(new Item.Properties().stacksTo(1)));

    public static final RegistryObject<Item> SATAN_SPAWN_EGG = ITEMS.register("satan_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.SATAN, 0xB00000, 0xFFB000, new Item.Properties()));
    public static final RegistryObject<Item> BOMBSIGHT_SPAWN_EGG = ITEMS.register("bombsight_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.BOMBSIGHT, 0x7A4B24, 0xFF8A00, new Item.Properties()));

    public static final RegistryObject<Item> RYAN_SPAWN_EGG = ITEMS.register("ryan_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.RYAN, 0xD01818, 0xF0D8A0, new Item.Properties()));
    public static final RegistryObject<Item> OCTAVIA_SPAWN_EGG = ITEMS.register("octavia_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.OCTAVIA, 0x111114, 0xFF66C4, new Item.Properties()));

    public static final RegistryObject<Item> A_TRAIN_SPAWN_EGG = ITEMS.register("a_train_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.A_TRAIN, 0x2E6FD8, 0xF5F5F5, new Item.Properties()));
    public static final RegistryObject<Item> EMBERLYNN_PINKLE_SPAWN_EGG = ITEMS.register("emberlynn_pinkle_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.EMBERLYNN_PINKLE, 0xF4B6D2, 0xFFD21F, new Item.Properties()));

    public static final RegistryObject<Item> THE_DEEP_SPAWN_EGG = ITEMS.register("the_deep_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.THE_DEEP, 0x1B4F72, 0x76D7C4, new Item.Properties()));
    public static final RegistryObject<Item> CARMILLA_SPAWN_EGG = ITEMS.register("carmilla_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.CARMILLA, 0x4A1520, 0xC0392B, new Item.Properties()));

    public static final RegistryObject<Item> VALENTINO_SPAWN_EGG = ITEMS.register("valentino_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.VALENTINO, 0xB0102A, 0xF2D16B, new Item.Properties()));
    public static final RegistryObject<Item> MAMMON_SPAWN_EGG = ITEMS.register("mammon_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.MAMMON, 0x1F7A3A, 0xFFD700, new Item.Properties()));
    public static final RegistryObject<Item> QUEEN_MAEVE_SPAWN_EGG = ITEMS.register("queen_maeve_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.QUEEN_MAEVE, 0x2B3A8C, 0xE8E8E8, new Item.Properties()));

    public static final RegistryObject<Item> VELVETTE_SPAWN_EGG = ITEMS.register("velvette_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.VELVETTE, 0x7A1E5C, 0xE8A6D8, new Item.Properties()));
    public static final RegistryObject<Item> FIZZ_SPAWN_EGG = ITEMS.register("fizz_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.FIZZ, 0xC0392B, 0xF4E4C1, new Item.Properties()));
    public static final RegistryObject<Item> FIRECRACKER_SPAWN_EGG = ITEMS.register("firecracker_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.FIRECRACKER, 0x8E2A1F, 0xF5C542, new Item.Properties()));

    /** Isqueiro do Lamplighter: funciona como isqueiro de pederneira. */
    public static final RegistryObject<Item> LIGHTER = ITEMS.register("lighter",
            () -> new FlintAndSteelItem(new Item.Properties().stacksTo(1).durability(256)));

    /** Escudo do Soldier Boy: durabilidade acima da netherite, 30 de dano. */
    public static final RegistryObject<Item> SOLDIER_BOY_SHIELD = ITEMS.register("soldier_boy_shield",
            () -> new SoldierBoyShieldItem(new Item.Properties().stacksTo(1).rarity(Rarity.EPIC)));

    // ----------------------------------------------------------------- municao
    public static final RegistryObject<Item> PISTOL_AMMO = ITEMS.register("pistol_ammo", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> SMG_AMMO = ITEMS.register("smg_ammo", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> RIFLE_AMMO = ITEMS.register("rifle_ammo", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> SNIPER_AMMO = ITEMS.register("sniper_ammo", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> ROCKET = ITEMS.register("rpg_rocket", () -> new Item(new Item.Properties()));

    // ----------------------------------------------------------------- armas
    // Stats(dano, intervalo em ticks, dispersao em graus, alcance, automatica, som, tom)
    public static final RegistryObject<Item> REVOLVER = ITEMS.register("revolver", () -> new GunItem(
            new Item.Properties().stacksTo(1), PISTOL_AMMO,
            new GunItem.Stats(12.0F, 14, 0.4F, 64.0D, false, SoundEvents.FIREWORK_ROCKET_BLAST, 0.7F)));
    public static final RegistryObject<Item> UZI = ITEMS.register("uzi", () -> new GunItem(
            new Item.Properties().stacksTo(1), SMG_AMMO,
            new GunItem.Stats(3.5F, 2, 3.0F, 40.0D, true, SoundEvents.FIREWORK_ROCKET_BLAST, 1.7F)));
    public static final RegistryObject<Item> AK47 = ITEMS.register("ak47", () -> new GunItem(
            new Item.Properties().stacksTo(1), RIFLE_AMMO,
            new GunItem.Stats(6.0F, 3, 1.5F, 64.0D, true, SoundEvents.FIREWORK_ROCKET_BLAST, 1.1F)));
    public static final RegistryObject<Item> SNIPER = ITEMS.register("sniper", () -> new GunItem(
            new Item.Properties().stacksTo(1), SNIPER_AMMO,
            new GunItem.Stats(40.0F, 40, 0.0F, 160.0D, false, SoundEvents.GENERIC_EXPLODE, 2.0F)));
    public static final RegistryObject<Item> RPG = ITEMS.register("rpg", () -> new RpgItem(
            new Item.Properties().stacksTo(1), ROCKET,
            new GunItem.Stats(0.0F, 60, 0.0F, 0.0D, false, SoundEvents.FIREWORK_ROCKET_LAUNCH, 0.6F)));

    private ModItems() {}
}
