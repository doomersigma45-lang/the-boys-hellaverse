package com.hellaverse.client;

import com.hellaverse.HellaverseMod;
import com.hellaverse.entity.MammonEntity;
import com.hellaverse.entity.ValentinoEntity;
import com.hellaverse.registry.ModEntities;
import com.hellaverse.entity.HellhoundEntity;
import com.hellaverse.entity.HumanEntity;
import com.hellaverse.entity.ImpEntity;
import com.hellaverse.entity.SinnerEntity;
import net.minecraft.client.renderer.entity.NoopRenderer;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.client.event.RegisterDimensionSpecialEffectsEvent;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = HellaverseMod.MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class ClientModEvents {
    private static final boolean ADAM_SLIM = true;
    private static final boolean SOLDIER_BOY_SLIM = false;

    private ClientModEvents() {}

    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(ModEntities.BLACK_NOIR.get(), BlackNoirRenderer::new);
        event.registerEntityRenderer(ModEntities.HOMELANDER.get(),
                context -> new SimpleHumanoidRenderer<>(context, "homelander"));
        event.registerEntityRenderer(ModEntities.HOMELANDER_NEW.get(),
                context -> new SimpleHumanoidRenderer<>(context, "homelander")); // mesma skin do V1
        event.registerEntityRenderer(ModEntities.KIMIKO.get(),
                context -> new SimpleHumanoidRenderer<>(context, "kimiko"));
        event.registerEntityRenderer(ModEntities.ADAM.get(),
                context -> new SimpleHumanoidRenderer<>(context, "adam", ADAM_SLIM));
        event.registerEntityRenderer(ModEntities.SOLDIER_BOY.get(),
                context -> new SimpleHumanoidRenderer<>(context, "soldier_boy", SOLDIER_BOY_SLIM));
        event.registerEntityRenderer(ModEntities.LAMPLIGHTER.get(),
                context -> new SimpleHumanoidRenderer<>(context, "lamplighter", false));
        event.registerEntityRenderer(ModEntities.CHERRI_BOMB.get(),
                context -> new SimpleHumanoidRenderer<>(context, "cherri_bomb", true));
        event.registerEntityRenderer(ModEntities.ALASTOR.get(),
                context -> new SimpleHumanoidRenderer<>(context, "alastor", true));
        event.registerEntityRenderer(ModEntities.SHADOW_DEMON.get(),
                context -> new SimpleHumanoidRenderer<>(context, "shadow_demon").withScale(0.65F));
        event.registerEntityRenderer(ModEntities.FRENCHIE.get(),
                context -> new SimpleHumanoidRenderer<>(context, "frenchie"));
        event.registerEntityRenderer(ModEntities.MOXXIE.get(),
                context -> new SimpleHumanoidRenderer<>(context, "moxxie").withScale(0.78F));
        event.registerEntityRenderer(ModEntities.ASMODEUS.get(), AsmodeusRenderer::new);
        event.registerEntityRenderer(ModEntities.BLUE_FIREBALL.get(), NoopRenderer::new);
        event.registerEntityRenderer(ModEntities.VOX.get(),
                context -> new SimpleHumanoidRenderer<>(context, "vox", true));
        event.registerEntityRenderer(ModEntities.STORMFRONT.get(),
                context -> new SimpleHumanoidRenderer<>(context, "stormfront"));
        event.registerEntityRenderer(ModEntities.BEELZEBUB.get(),
                context -> new SimpleHumanoidRenderer<>(context, "beelzebub"));
        event.registerEntityRenderer(ModEntities.BILLY_BUTCHER.get(),
                context -> new SimpleHumanoidRenderer<>(context, "billy_butcher"));
        event.registerEntityRenderer(ModEntities.BLITZO.get(),
                context -> new SimpleHumanoidRenderer<>(context, "blitzo").withScale(0.86F));
        event.registerEntityRenderer(ModEntities.SATAN.get(),
                context -> new SimpleHumanoidRenderer<>(context, "satan", true).withScale(5.0F));
        event.registerEntityRenderer(ModEntities.BOMBSIGHT.get(),
                context -> new SimpleHumanoidRenderer<>(context, "bombsight"));
        event.registerEntityRenderer(ModEntities.RYAN.get(),
                context -> new SimpleHumanoidRenderer<>(context, "ryan"));
        event.registerEntityRenderer(ModEntities.OCTAVIA.get(),
                context -> new SimpleHumanoidRenderer<>(context, "octavia", true));
        event.registerEntityRenderer(ModEntities.PINK_MAGIC.get(), NoopRenderer::new);
        event.registerEntityRenderer(ModEntities.A_TRAIN.get(),
                context -> new SimpleHumanoidRenderer<>(context, "a_train", true));
        event.registerEntityRenderer(ModEntities.EMBERLYNN_PINKLE.get(),
                context -> new SimpleHumanoidRenderer<>(context, "emberlynn_pinkle", true));
        event.registerEntityRenderer(ModEntities.THE_DEEP.get(),
                context -> new SimpleHumanoidRenderer<>(context, "the_deep"));
        event.registerEntityRenderer(ModEntities.CARMILLA.get(),
                context -> new SimpleHumanoidRenderer<>(context, "carmilla", true));
        event.registerEntityRenderer(ModEntities.VALENTINO.get(),
                context -> new SimpleHumanoidRenderer<>(context, "valentino").withScale(ValentinoEntity.HEIGHT / 1.8F));
        event.registerEntityRenderer(ModEntities.MAMMON.get(),
                context -> new SimpleHumanoidRenderer<>(context, "mammon").withScale(MammonEntity.HEIGHT / 1.8F));
        event.registerEntityRenderer(ModEntities.GOLD_BAR.get(), ThrownItemRenderer::new);
        event.registerEntityRenderer(ModEntities.QUEEN_MAEVE.get(),
                context -> new SimpleHumanoidRenderer<>(context, "queen_maeve", true));
        event.registerEntityRenderer(ModEntities.VELVETTE.get(),
                context -> new SimpleHumanoidRenderer<>(context, "velvette", true));
        event.registerEntityRenderer(ModEntities.FIZZ.get(),
                context -> new SimpleHumanoidRenderer<>(context, "fizz", true));
        event.registerEntityRenderer(ModEntities.FIRECRACKER.get(),
                context -> new SimpleHumanoidRenderer<>(context, "firecracker"));
        event.registerEntityRenderer(ModEntities.JACK_FROM_JUPITER.get(),
                context -> new SimpleHumanoidRenderer<>(context, "jack_from_jupiter", true));
        event.registerEntityRenderer(ModEntities.VAGGIE.get(),
                context -> new SimpleHumanoidRenderer<>(context, "vaggie", true));
        event.registerEntityRenderer(ModEntities.TRANSLUCENT.get(),
                context -> new SimpleHumanoidRenderer<>(context, "translucent", true));
        event.registerEntityRenderer(ModEntities.STARLIGHT.get(),
                context -> new SimpleHumanoidRenderer<>(context, "starlight"));
        event.registerEntityRenderer(ModEntities.MILLIE.get(),
                context -> new SimpleHumanoidRenderer<>(context, "millie").withScale(0.78F));
        event.registerEntityRenderer(ModEntities.LOONA.get(),
                context -> new SimpleHumanoidRenderer<>(context, "loona", true));
        event.registerEntityRenderer(ModEntities.STOLAS.get(),
                context -> new SimpleHumanoidRenderer<>(context, "stolas").withScale(1.3F));
        event.registerEntityRenderer(ModEntities.HUSK.get(),
                context -> new SimpleHumanoidRenderer<>(context, "husk", true));
        event.registerEntityRenderer(ModEntities.BLACK_NOIR_2.get(),
                context -> new SimpleHumanoidRenderer<>(context, "black_noir_2"));
        event.registerEntityRenderer(ModEntities.MOTHERS_MILK.get(),
                context -> new SimpleHumanoidRenderer<>(context, "mothers_milk"));
        event.registerEntityRenderer(ModEntities.METEOR.get(), context -> new ThrownItemRenderer<>(context, 3.0F, true));
        event.registerEntityRenderer(ModEntities.ICE_SHARD.get(), context -> new ThrownItemRenderer<>(context, 2.0F, true));
        event.registerEntityRenderer(ModEntities.ANDREALPHUS.get(),
                context -> new SimpleHumanoidRenderer<>(context, "andrealphus", true));
        event.registerEntityRenderer(ModEntities.VASSAGO.get(),
                context -> new SimpleHumanoidRenderer<>(context, "vassago"));
        event.registerEntityRenderer(ModEntities.ENERGY_BALL.get(), NoopRenderer::new);
        event.registerEntityRenderer(ModEntities.GUNPOWDER.get(),
                context -> new SimpleHumanoidRenderer<>(context, "gunpowder"));
        event.registerEntityRenderer(ModEntities.CRIMSON_COUNTESS.get(),
                context -> new SimpleHumanoidRenderer<>(context, "crimson_countess", true));
        event.registerEntityRenderer(ModEntities.GREAT_WIDE_WONDER.get(),
                context -> new SimpleHumanoidRenderer<>(context, "great_wide_wonder"));
        event.registerEntityRenderer(ModEntities.ZESTIAL.get(),
                context -> new SimpleHumanoidRenderer<>(context, "zestial"));
        event.registerEntityRenderer(ModEntities.SHOCKWAVE.get(),
                context -> new SimpleHumanoidRenderer<>(context, "shockwave", true));
        event.registerEntityRenderer(ModEntities.EAGLE_THE_ARCHER.get(),
                context -> new SimpleHumanoidRenderer<>(context, "eagle_the_archer"));
        event.registerEntityRenderer(ModEntities.STRIKER.get(),
                context -> new SimpleHumanoidRenderer<>(context, "striker", true));
        event.registerEntityRenderer(ModEntities.CRIMSON.get(),
                context -> new SimpleHumanoidRenderer<>(context, "crimson").withScale(0.78F));
        event.registerEntityRenderer(ModEntities.OH_FATHER.get(),
                context -> new SimpleHumanoidRenderer<>(context, "oh_father"));
        event.registerEntityRenderer(ModEntities.SUPERHUMAN.get(), SuperhumanRenderer::new);
        event.registerEntityRenderer(ModEntities.HELLHOUND.get(), context -> new VariantSkinRenderer<HellhoundEntity>(context));
        event.registerEntityRenderer(ModEntities.HUMAN.get(), context -> new VariantSkinRenderer<HumanEntity>(context));
        event.registerEntityRenderer(ModEntities.IMP.get(), context -> new VariantSkinRenderer<ImpEntity>(context).withScale(0.78F));
        event.registerEntityRenderer(ModEntities.SINNER.get(), context -> new VariantSkinRenderer<SinnerEntity>(context));
        event.registerEntityRenderer(ModEntities.TEK_MISSILE.get(), context -> new ThrownItemRenderer<>(context, 1.5F, true));
        event.registerEntityRenderer(ModEntities.ROBERT_VERNON.get(),
                context -> new SimpleHumanoidRenderer<>(context, "robert_vernon"));
        event.registerEntityRenderer(ModEntities.CARD.get(), ThrownItemRenderer::new);
        event.registerEntityRenderer(ModEntities.BILLY_BUTCHER_TEMP_V.get(),
                context -> new SimpleHumanoidRenderer<>(context, "billy_butcher")); // mesma skin do Billy Butcher
        event.registerEntityRenderer(ModEntities.BLACK_NOIR_COMICS.get(),
                context -> new SimpleHumanoidRenderer<>(context, "black_noir_comics"));
        event.registerEntityRenderer(ModEntities.LUCIFER.get(),
                context -> new SimpleHumanoidRenderer<>(context, "lucifer", true));
        event.registerEntityRenderer(ModEntities.HUGHIE.get(),
                context -> new SimpleHumanoidRenderer<>(context, "hughie"));
        event.registerEntityRenderer(ModEntities.LUTE.get(),
                context -> new SimpleHumanoidRenderer<>(context, "lute", true));
        event.registerEntityRenderer(ModEntities.SWATTO.get(),
                context -> new SimpleHumanoidRenderer<>(context, "swatto"));
        event.registerEntityRenderer(ModEntities.ROCKET.get(), ThrownItemRenderer::new);
        event.registerEntityRenderer(ModEntities.WEB_WEAVER.get(),
                context -> new SimpleHumanoidRenderer<>(context, "web_weaver"));
    }

    @SubscribeEvent
    public static void registerDimensionEffects(RegisterDimensionSpecialEffectsEvent event) {
        event.register(PrideSkyEffects.ID, new PrideSkyEffects());
    }

    @SubscribeEvent
    public static void registerKeys(RegisterKeyMappingsEvent event) {
        event.register(ModKeys.TEK_MISSILE);
    }
}
