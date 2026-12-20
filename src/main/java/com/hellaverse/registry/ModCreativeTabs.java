package com.hellaverse.registry;

import com.hellaverse.HellaverseMod;
import com.hellaverse.Ring;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public final class ModCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, HellaverseMod.MODID);

    public static final RegistryObject<CreativeModeTab> MAIN = TABS.register("main", () ->
            CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup." + HellaverseMod.MODID))
                    .icon(() -> new ItemStack(ModItems.KEYS.get(Ring.ORGULHO).get()))
                    .displayItems((params, output) -> {
                        for (Ring ring : Ring.values()) {
                            output.accept(ModItems.KEYS.get(ring).get());
                        }
                        for (Ring ring : Ring.values()) {
                            output.accept(ModItems.SOIL_ITEMS.get(ring).get());
                        }
                        output.accept(ModItems.BLACK_NOIR_SPAWN_EGG.get());
                        output.accept(ModItems.HOMELANDER_NEW_SPAWN_EGG.get());
                        output.accept(ModItems.HOMELANDER_SPAWN_EGG.get());
                        output.accept(ModItems.KIMIKO_SPAWN_EGG.get());
                        output.accept(ModItems.WEB_WEAVER_SPAWN_EGG.get());
                        output.accept(ModItems.ADAM_SPAWN_EGG.get());
                        output.accept(ModItems.SOLDIER_BOY_SPAWN_EGG.get());
                        output.accept(ModItems.SOLDIER_BOY_SHIELD.get());
                        output.accept(ModItems.LAMPLIGHTER_SPAWN_EGG.get());
                        output.accept(ModItems.CHERRI_BOMB_SPAWN_EGG.get());
                        output.accept(ModItems.LIGHTER.get());
                        output.accept(ModItems.FRENCHIE_SPAWN_EGG.get());
                        output.accept(ModItems.MOXXIE_SPAWN_EGG.get());
                        output.accept(ModItems.ASMODEUS_SPAWN_EGG.get());
                        output.accept(ModItems.VOX_SPAWN_EGG.get());
                        output.accept(ModItems.STORMFRONT_SPAWN_EGG.get());
                        output.accept(ModItems.BEELZEBUB_SPAWN_EGG.get());
                        output.accept(ModItems.BILLY_BUTCHER_SPAWN_EGG.get());
                        output.accept(ModItems.BLITZO_SPAWN_EGG.get());
                        output.accept(ModItems.CROWBAR.get());
                        output.accept(ModItems.SATAN_SPAWN_EGG.get());
                        output.accept(ModItems.BOMBSIGHT_SPAWN_EGG.get());
                        output.accept(ModItems.RYAN_SPAWN_EGG.get());
                        output.accept(ModItems.OCTAVIA_SPAWN_EGG.get());
                        output.accept(ModItems.A_TRAIN_SPAWN_EGG.get());
                        output.accept(ModItems.EMBERLYNN_PINKLE_SPAWN_EGG.get());
                        output.accept(ModItems.THE_DEEP_SPAWN_EGG.get());
                        output.accept(ModItems.CARMILLA_SPAWN_EGG.get());
                        output.accept(ModItems.VALENTINO_SPAWN_EGG.get());
                        output.accept(ModItems.MAMMON_SPAWN_EGG.get());
                        output.accept(ModItems.QUEEN_MAEVE_SPAWN_EGG.get());
                        output.accept(ModItems.VELVETTE_SPAWN_EGG.get());
                        output.accept(ModItems.FIZZ_SPAWN_EGG.get());
                        output.accept(ModItems.FIRECRACKER_SPAWN_EGG.get());
                        output.accept(ModItems.JACK_FROM_JUPITER_SPAWN_EGG.get());
                        output.accept(ModItems.VAGGIE_SPAWN_EGG.get());
                        output.accept(ModItems.SPEAR.get());
                        output.accept(ModItems.TRANSLUCENT_SPAWN_EGG.get());
                        output.accept(ModItems.STARLIGHT_SPAWN_EGG.get());
                        output.accept(ModItems.MILLIE_SPAWN_EGG.get());
                        output.accept(ModItems.LOONA_SPAWN_EGG.get());
                        output.accept(ModItems.STOLAS_SPAWN_EGG.get());
                        output.accept(ModItems.HUSK_SPAWN_EGG.get());
                        output.accept(ModItems.BLACK_NOIR_2_SPAWN_EGG.get());
                        output.accept(ModItems.MOTHERS_MILK_SPAWN_EGG.get());
                        output.accept(ModItems.PLAYING_CARD.get());
                        output.accept(ModItems.BILLY_BUTCHER_TEMP_V_SPAWN_EGG.get());
                        output.accept(ModItems.BLACK_NOIR_COMICS_SPAWN_EGG.get());
                        output.accept(ModItems.LUCIFER_SPAWN_EGG.get());
                        output.accept(ModItems.HUGHIE_SPAWN_EGG.get());
                        output.accept(ModItems.ELEVATOR_PAD.get());
                        output.accept(ModItems.PRESIDENT_CHAIR.get());
                        output.accept(ModItems.ROBERT_VERNON_SPAWN_EGG.get());
                        output.accept(ModItems.SUPERHUMAN_SPAWN_EGG.get());
                        output.accept(ModItems.HELLHOUND_SPAWN_EGG.get());
                        output.accept(ModItems.HUMAN_SPAWN_EGG.get());
                        output.accept(ModItems.IMP_SPAWN_EGG.get());
                        output.accept(ModItems.SINNER_SPAWN_EGG.get());
                        output.accept(ModItems.ANDREALPHUS_SPAWN_EGG.get());
                        output.accept(ModItems.VASSAGO_SPAWN_EGG.get());
                        output.accept(ModItems.GUNPOWDER_SPAWN_EGG.get());
                        output.accept(ModItems.CRIMSON_COUNTESS_SPAWN_EGG.get());
                        output.accept(ModItems.GREAT_WIDE_WONDER_SPAWN_EGG.get());
                        output.accept(ModItems.ZESTIAL_SPAWN_EGG.get());
                        output.accept(ModItems.SHOCKWAVE_SPAWN_EGG.get());
                        output.accept(ModItems.EAGLE_THE_ARCHER_SPAWN_EGG.get());
                        output.accept(ModItems.STRIKER_SPAWN_EGG.get());
                        output.accept(ModItems.CRIMSON_SPAWN_EGG.get());
                        output.accept(ModItems.OH_FATHER_SPAWN_EGG.get());
                        output.accept(ModItems.TEK_KNIGHT_HELMET.get());
                        output.accept(ModItems.TEK_KNIGHT_CHESTPLATE.get());
                        output.accept(ModItems.TEK_KNIGHT_LEGGINGS.get());
                        output.accept(ModItems.TEK_KNIGHT_BOOTS.get());
                        output.accept(ModItems.LUTE_SPAWN_EGG.get());
                        output.accept(ModItems.SWATTO_SPAWN_EGG.get());
                        output.accept(ModItems.ANGELIC_SWORD.get());
                        output.accept(ModItems.ALASTOR_SPAWN_EGG.get());
                        output.accept(ModItems.ALASTOR_STAFF.get());
                        for (var weapon : new net.minecraft.world.item.Item[] {
                                ModItems.REVOLVER.get(), ModItems.UZI.get(), ModItems.AK47.get(),
                                ModItems.SNIPER.get(), ModItems.RPG.get(),
                                ModItems.PISTOL_AMMO.get(), ModItems.SMG_AMMO.get(), ModItems.RIFLE_AMMO.get(),
                                ModItems.SNIPER_AMMO.get(), ModItems.ROCKET.get()}) {
                            output.accept(weapon);
                        }
                    })
                    .build());

    private ModCreativeTabs() {}
}
