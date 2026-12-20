package com.hellaverse.registry;

import com.hellaverse.HellaverseMod;
import com.hellaverse.entity.ATrainEntity;
import com.hellaverse.entity.AdamEntity;
import com.hellaverse.entity.CarmillaEntity;
import com.hellaverse.entity.FirecrackerEntity;
import com.hellaverse.entity.FizzEntity;
import com.hellaverse.entity.BlackNoir2Entity;
import com.hellaverse.entity.CardEntity;
import com.hellaverse.entity.GoldBarEntity;
import com.hellaverse.entity.HuskEntity;
import com.hellaverse.entity.MeteorEntity;
import com.hellaverse.entity.MothersMilkEntity;
import com.hellaverse.entity.StolasEntity;
import com.hellaverse.entity.JackFromJupiterEntity;
import com.hellaverse.entity.LoonaEntity;
import com.hellaverse.entity.MillieEntity;
import com.hellaverse.entity.StarlightEntity;
import com.hellaverse.entity.TranslucentEntity;
import com.hellaverse.entity.VaggieEntity;
import com.hellaverse.entity.VelvetteEntity;
import com.hellaverse.entity.MammonEntity;
import com.hellaverse.entity.QueenMaeveEntity;
import com.hellaverse.entity.ValentinoEntity;
import com.hellaverse.entity.TheDeepEntity;
import com.hellaverse.entity.EmberlynnPinkleEntity;
import com.hellaverse.entity.AlastorEntity;
import com.hellaverse.entity.AsmodeusEntity;
import com.hellaverse.entity.BeelzebubEntity;
import com.hellaverse.entity.BillyButcherEntity;
import com.hellaverse.entity.BillyButcherTempVEntity;
import com.hellaverse.entity.BlackNoirComicsEntity;
import com.hellaverse.entity.BlackNoirEntity;
import com.hellaverse.entity.OctaviaEntity;
import com.hellaverse.entity.PinkMagicEntity;
import com.hellaverse.entity.RyanEntity;
import com.hellaverse.entity.BombsightEntity;
import com.hellaverse.entity.SatanEntity;
import com.hellaverse.entity.BlitzoEntity;
import com.hellaverse.entity.BlueFireballEntity;
import com.hellaverse.entity.CherriBombEntity;
import com.hellaverse.entity.FrenchieEntity;
import com.hellaverse.entity.HomelanderEntity;
import com.hellaverse.entity.HughieEntity;
import com.hellaverse.entity.HellhoundEntity;
import com.hellaverse.entity.HumanEntity;
import com.hellaverse.entity.ImpEntity;
import com.hellaverse.entity.SinnerEntity;
import com.hellaverse.entity.SuperhumanEntity;
import com.hellaverse.entity.EagleTheArcherEntity;
import com.hellaverse.entity.StrikerEntity;
import com.hellaverse.entity.CrimsonEntity;
import com.hellaverse.entity.OhFatherEntity;
import com.hellaverse.entity.GreatWideWonderEntity;
import com.hellaverse.entity.ZestialEntity;
import com.hellaverse.entity.ShockwaveEntity;
import com.hellaverse.entity.GunpowderEntity;
import com.hellaverse.entity.CrimsonCountessEntity;
import com.hellaverse.entity.EnergyBallEntity;
import com.hellaverse.entity.AndrealphusEntity;
import com.hellaverse.entity.VassagoEntity;
import com.hellaverse.entity.IceShardEntity;
import com.hellaverse.entity.RobertVernonEntity;
import com.hellaverse.entity.TekMissileEntity;
import com.hellaverse.entity.LuciferEntity;
import com.hellaverse.entity.LuteEntity;
import com.hellaverse.entity.SwattoEntity;
import com.hellaverse.entity.HomelanderNewEntity;
import com.hellaverse.entity.KimikoEntity;
import com.hellaverse.entity.LamplighterEntity;
import com.hellaverse.entity.MoxxieEntity;
import com.hellaverse.entity.RocketEntity;
import com.hellaverse.entity.ShadowDemonEntity;
import com.hellaverse.entity.SoldierBoyEntity;
import com.hellaverse.entity.StormfrontEntity;
import com.hellaverse.entity.VoxEntity;
import com.hellaverse.entity.WebWeaverEntity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

@Mod.EventBusSubscriber(modid = HellaverseMod.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public final class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, HellaverseMod.MODID);

    public static final RegistryObject<EntityType<BlackNoirEntity>> BLACK_NOIR = ENTITY_TYPES.register("black_noir",
            () -> EntityType.Builder.of(BlackNoirEntity::new, MobCategory.CREATURE)
                    .sized(0.6F, 1.8F)
                    .clientTrackingRange(10)
                    .build(HellaverseMod.MODID + ":black_noir"));

    public static final RegistryObject<EntityType<HomelanderEntity>> HOMELANDER = ENTITY_TYPES.register("homelander",
            () -> EntityType.Builder.of(HomelanderEntity::new, MobCategory.CREATURE)
                    .sized(0.6F, 1.8F)
                    .clientTrackingRange(16)
                    .build(HellaverseMod.MODID + ":homelander"));

    /** "Homelander" (versao nova): 600 de vida e 70 de dano; o antigo passou a ser o "Homelander V1". */
    public static final RegistryObject<EntityType<HomelanderNewEntity>> HOMELANDER_NEW = ENTITY_TYPES.register("homelander_new",
            () -> EntityType.Builder.of(HomelanderNewEntity::new, MobCategory.CREATURE)
                    .sized(0.6F, 1.8F)
                    .clientTrackingRange(16)
                    .build(HellaverseMod.MODID + ":homelander_new"));

    public static final RegistryObject<EntityType<KimikoEntity>> KIMIKO = ENTITY_TYPES.register("kimiko",
            () -> EntityType.Builder.of(KimikoEntity::new, MobCategory.CREATURE)
                    .sized(0.6F, 1.8F)
                    .clientTrackingRange(10)
                    .build(HellaverseMod.MODID + ":kimiko"));

    public static final RegistryObject<EntityType<WebWeaverEntity>> WEB_WEAVER = ENTITY_TYPES.register("web_weaver",
            () -> EntityType.Builder.of(WebWeaverEntity::new, MobCategory.CREATURE)
                    .sized(0.6F, 1.8F)
                    .clientTrackingRange(10)
                    .build(HellaverseMod.MODID + ":web_weaver"));

    public static final RegistryObject<EntityType<AdamEntity>> ADAM = ENTITY_TYPES.register("adam",
            () -> EntityType.Builder.of(AdamEntity::new, MobCategory.MONSTER)
                    .sized(0.6F, 1.8F)
                    .clientTrackingRange(16)
                    .build(HellaverseMod.MODID + ":adam"));

    public static final RegistryObject<EntityType<SoldierBoyEntity>> SOLDIER_BOY = ENTITY_TYPES.register("soldier_boy",
            () -> EntityType.Builder.of(SoldierBoyEntity::new, MobCategory.MONSTER)
                    .sized(0.6F, 1.8F)
                    .clientTrackingRange(16)
                    .build(HellaverseMod.MODID + ":soldier_boy"));

    public static final RegistryObject<EntityType<LamplighterEntity>> LAMPLIGHTER = ENTITY_TYPES.register("lamplighter",
            () -> EntityType.Builder.of(LamplighterEntity::new, MobCategory.MONSTER)
                    .sized(0.6F, 1.8F)
                    .clientTrackingRange(10)
                    .build(HellaverseMod.MODID + ":lamplighter"));

    public static final RegistryObject<EntityType<CherriBombEntity>> CHERRI_BOMB = ENTITY_TYPES.register("cherri_bomb",
            () -> EntityType.Builder.of(CherriBombEntity::new, MobCategory.MONSTER)
                    .sized(0.6F, 1.8F)
                    .clientTrackingRange(10)
                    .build(HellaverseMod.MODID + ":cherri_bomb"));

    public static final RegistryObject<EntityType<AlastorEntity>> ALASTOR = ENTITY_TYPES.register("alastor",
            () -> EntityType.Builder.of(AlastorEntity::new, MobCategory.MONSTER)
                    .sized(0.6F, 1.8F)
                    .clientTrackingRange(16)
                    .build(HellaverseMod.MODID + ":alastor"));

    public static final RegistryObject<EntityType<ShadowDemonEntity>> SHADOW_DEMON = ENTITY_TYPES.register("shadow_demon",
            () -> EntityType.Builder.of(ShadowDemonEntity::new, MobCategory.MISC)
                    .sized(0.4F, 1.2F)
                    .clientTrackingRange(10)
                    .build(HellaverseMod.MODID + ":shadow_demon"));

    public static final RegistryObject<EntityType<FrenchieEntity>> FRENCHIE = ENTITY_TYPES.register("frenchie",
            () -> EntityType.Builder.of(FrenchieEntity::new, MobCategory.CREATURE)
                    .sized(0.6F, 1.8F)
                    .clientTrackingRange(10)
                    .build(HellaverseMod.MODID + ":frenchie"));

    public static final RegistryObject<EntityType<MoxxieEntity>> MOXXIE = ENTITY_TYPES.register("moxxie",
            () -> EntityType.Builder.of(MoxxieEntity::new, MobCategory.CREATURE)
                    .sized(0.5F, 1.4F)
                    .clientTrackingRange(10)
                    .build(HellaverseMod.MODID + ":moxxie"));

    public static final RegistryObject<EntityType<AsmodeusEntity>> ASMODEUS = ENTITY_TYPES.register("asmodeus",
            () -> EntityType.Builder.of(AsmodeusEntity::new, MobCategory.MONSTER)
                    .sized(1.5F, AsmodeusEntity.STANDING_HEIGHT)
                    .clientTrackingRange(16)
                    .build(HellaverseMod.MODID + ":asmodeus"));

    public static final RegistryObject<EntityType<BlueFireballEntity>> BLUE_FIREBALL = ENTITY_TYPES.register("blue_fireball",
            () -> EntityType.Builder.<BlueFireballEntity>of(BlueFireballEntity::new, MobCategory.MISC)
                    .sized(0.5F, 0.5F)
                    .clientTrackingRange(4)
                    .updateInterval(10)
                    .build(HellaverseMod.MODID + ":blue_fireball"));

    public static final RegistryObject<EntityType<VoxEntity>> VOX = ENTITY_TYPES.register("vox",
            () -> EntityType.Builder.of(VoxEntity::new, MobCategory.MONSTER)
                    .sized(0.6F, 1.8F)
                    .clientTrackingRange(16)
                    .build(HellaverseMod.MODID + ":vox"));

    public static final RegistryObject<EntityType<StormfrontEntity>> STORMFRONT = ENTITY_TYPES.register("stormfront",
            () -> EntityType.Builder.of(StormfrontEntity::new, MobCategory.MONSTER)
                    .sized(0.6F, 1.8F)
                    .clientTrackingRange(16)
                    .build(HellaverseMod.MODID + ":stormfront"));

    public static final RegistryObject<EntityType<BeelzebubEntity>> BEELZEBUB = ENTITY_TYPES.register("beelzebub",
            () -> EntityType.Builder.of(BeelzebubEntity::new, MobCategory.MONSTER)
                    .sized(0.6F, 1.8F)
                    .clientTrackingRange(16)
                    .build(HellaverseMod.MODID + ":beelzebub"));

    public static final RegistryObject<EntityType<BillyButcherEntity>> BILLY_BUTCHER = ENTITY_TYPES.register("billy_butcher",
            () -> EntityType.Builder.of(BillyButcherEntity::new, MobCategory.CREATURE)
                    .sized(0.6F, 1.8F)
                    .clientTrackingRange(10)
                    .build(HellaverseMod.MODID + ":billy_butcher"));

    public static final RegistryObject<EntityType<BlitzoEntity>> BLITZO = ENTITY_TYPES.register("blitzo",
            () -> EntityType.Builder.of(BlitzoEntity::new, MobCategory.MONSTER)
                    .sized(0.55F, 1.55F)
                    .clientTrackingRange(10)
                    .build(HellaverseMod.MODID + ":blitzo"));

    public static final RegistryObject<EntityType<SatanEntity>> SATAN = ENTITY_TYPES.register("satan",
            () -> EntityType.Builder.of(SatanEntity::new, MobCategory.MONSTER)
                    .sized(2.5F, SatanEntity.HEIGHT)
                    .clientTrackingRange(32)
                    .fireImmune()
                    .build(HellaverseMod.MODID + ":satan"));

    public static final RegistryObject<EntityType<BombsightEntity>> BOMBSIGHT = ENTITY_TYPES.register("bombsight",
            () -> EntityType.Builder.of(BombsightEntity::new, MobCategory.MONSTER)
                    .sized(0.6F, 1.8F)
                    .clientTrackingRange(16)
                    .build(HellaverseMod.MODID + ":bombsight"));

    public static final RegistryObject<EntityType<RyanEntity>> RYAN = ENTITY_TYPES.register("ryan",
            () -> EntityType.Builder.of(RyanEntity::new, MobCategory.CREATURE)
                    .sized(0.6F, 1.8F)
                    .clientTrackingRange(16)
                    .build(HellaverseMod.MODID + ":ryan"));

    public static final RegistryObject<EntityType<OctaviaEntity>> OCTAVIA = ENTITY_TYPES.register("octavia",
            () -> EntityType.Builder.of(OctaviaEntity::new, MobCategory.CREATURE)
                    .sized(0.6F, 1.8F)
                    .clientTrackingRange(10)
                    .build(HellaverseMod.MODID + ":octavia"));

    public static final RegistryObject<EntityType<PinkMagicEntity>> PINK_MAGIC = ENTITY_TYPES.register("pink_magic",
            () -> EntityType.Builder.<PinkMagicEntity>of(PinkMagicEntity::new, MobCategory.MISC)
                    .sized(0.5F, 0.5F)
                    .clientTrackingRange(4)
                    .updateInterval(10)
                    .build(HellaverseMod.MODID + ":pink_magic"));

    public static final RegistryObject<EntityType<ATrainEntity>> A_TRAIN = ENTITY_TYPES.register("a_train",
            () -> EntityType.Builder.of(ATrainEntity::new, MobCategory.CREATURE)
                    .sized(0.6F, 1.8F)
                    .clientTrackingRange(16)
                    .build(HellaverseMod.MODID + ":a_train"));

    public static final RegistryObject<EntityType<EmberlynnPinkleEntity>> EMBERLYNN_PINKLE = ENTITY_TYPES.register("emberlynn_pinkle",
            () -> EntityType.Builder.of(EmberlynnPinkleEntity::new, MobCategory.CREATURE)
                    .sized(0.6F, 1.8F)
                    .clientTrackingRange(10)
                    .build(HellaverseMod.MODID + ":emberlynn_pinkle"));

    public static final RegistryObject<EntityType<TheDeepEntity>> THE_DEEP = ENTITY_TYPES.register("the_deep",
            () -> EntityType.Builder.of(TheDeepEntity::new, MobCategory.CREATURE)
                    .sized(0.6F, 1.8F)
                    .clientTrackingRange(16)
                    .build(HellaverseMod.MODID + ":the_deep"));

    public static final RegistryObject<EntityType<CarmillaEntity>> CARMILLA = ENTITY_TYPES.register("carmilla",
            () -> EntityType.Builder.of(CarmillaEntity::new, MobCategory.CREATURE)
                    .sized(0.6F, 1.8F)
                    .clientTrackingRange(16)
                    .build(HellaverseMod.MODID + ":carmilla"));

    public static final RegistryObject<EntityType<ValentinoEntity>> VALENTINO = ENTITY_TYPES.register("valentino",
            () -> EntityType.Builder.of(ValentinoEntity::new, MobCategory.CREATURE)
                    .sized(0.6F, ValentinoEntity.HEIGHT)
                    .clientTrackingRange(16)
                    .build(HellaverseMod.MODID + ":valentino"));

    public static final RegistryObject<EntityType<MammonEntity>> MAMMON = ENTITY_TYPES.register("mammon",
            () -> EntityType.Builder.of(MammonEntity::new, MobCategory.MONSTER)
                    .sized(1.2F, MammonEntity.HEIGHT)
                    .clientTrackingRange(16)
                    .build(HellaverseMod.MODID + ":mammon"));

    public static final RegistryObject<EntityType<GoldBarEntity>> GOLD_BAR = ENTITY_TYPES.register("gold_bar",
            () -> EntityType.Builder.<GoldBarEntity>of(GoldBarEntity::new, MobCategory.MISC)
                    .sized(0.5F, 0.5F)
                    .clientTrackingRange(4)
                    .updateInterval(10)
                    .build(HellaverseMod.MODID + ":gold_bar"));

    public static final RegistryObject<EntityType<QueenMaeveEntity>> QUEEN_MAEVE = ENTITY_TYPES.register("queen_maeve",
            () -> EntityType.Builder.of(QueenMaeveEntity::new, MobCategory.CREATURE)
                    .sized(0.6F, 1.8F)
                    .clientTrackingRange(16)
                    .build(HellaverseMod.MODID + ":queen_maeve"));

    public static final RegistryObject<EntityType<VelvetteEntity>> VELVETTE = ENTITY_TYPES.register("velvette",
            () -> EntityType.Builder.of(VelvetteEntity::new, MobCategory.CREATURE)
                    .sized(0.6F, 1.8F)
                    .clientTrackingRange(16)
                    .build(HellaverseMod.MODID + ":velvette"));

    public static final RegistryObject<EntityType<FizzEntity>> FIZZ = ENTITY_TYPES.register("fizz",
            () -> EntityType.Builder.of(FizzEntity::new, MobCategory.CREATURE)
                    .sized(0.6F, 1.8F)
                    .clientTrackingRange(16)
                    .build(HellaverseMod.MODID + ":fizz"));

    public static final RegistryObject<EntityType<FirecrackerEntity>> FIRECRACKER = ENTITY_TYPES.register("firecracker",
            () -> EntityType.Builder.of(FirecrackerEntity::new, MobCategory.CREATURE)
                    .sized(0.6F, 1.8F)
                    .clientTrackingRange(16)
                    .build(HellaverseMod.MODID + ":firecracker"));

    public static final RegistryObject<EntityType<JackFromJupiterEntity>> JACK_FROM_JUPITER = ENTITY_TYPES.register("jack_from_jupiter",
            () -> EntityType.Builder.of(JackFromJupiterEntity::new, MobCategory.CREATURE)
                    .sized(0.6F, 1.8F)
                    .clientTrackingRange(16)
                    .build(HellaverseMod.MODID + ":jack_from_jupiter"));

    public static final RegistryObject<EntityType<VaggieEntity>> VAGGIE = ENTITY_TYPES.register("vaggie",
            () -> EntityType.Builder.of(VaggieEntity::new, MobCategory.CREATURE)
                    .sized(0.6F, 1.8F)
                    .clientTrackingRange(16)
                    .build(HellaverseMod.MODID + ":vaggie"));

    public static final RegistryObject<EntityType<TranslucentEntity>> TRANSLUCENT = ENTITY_TYPES.register("translucent",
            () -> EntityType.Builder.of(TranslucentEntity::new, MobCategory.CREATURE)
                    .sized(0.6F, 1.8F)
                    .clientTrackingRange(16)
                    .build(HellaverseMod.MODID + ":translucent"));

    public static final RegistryObject<EntityType<StarlightEntity>> STARLIGHT = ENTITY_TYPES.register("starlight",
            () -> EntityType.Builder.of(StarlightEntity::new, MobCategory.CREATURE)
                    .sized(0.6F, 1.8F)
                    .clientTrackingRange(16)
                    .build(HellaverseMod.MODID + ":starlight"));

    public static final RegistryObject<EntityType<MillieEntity>> MILLIE = ENTITY_TYPES.register("millie",
            () -> EntityType.Builder.of(MillieEntity::new, MobCategory.CREATURE)
                    .sized(0.5F, 1.4F)
                    .clientTrackingRange(16)
                    .build(HellaverseMod.MODID + ":millie"));

    public static final RegistryObject<EntityType<LoonaEntity>> LOONA = ENTITY_TYPES.register("loona",
            () -> EntityType.Builder.of(LoonaEntity::new, MobCategory.CREATURE)
                    .sized(0.6F, 1.8F)
                    .clientTrackingRange(16)
                    .build(HellaverseMod.MODID + ":loona"));

    public static final RegistryObject<EntityType<StolasEntity>> STOLAS = ENTITY_TYPES.register("stolas",
            () -> EntityType.Builder.of(StolasEntity::new, MobCategory.MONSTER)
                    .sized(0.9F, 2.4F)
                    .clientTrackingRange(16)
                    .build(HellaverseMod.MODID + ":stolas"));

    public static final RegistryObject<EntityType<HuskEntity>> HUSK = ENTITY_TYPES.register("husk",
            () -> EntityType.Builder.of(HuskEntity::new, MobCategory.CREATURE)
                    .sized(0.6F, 1.8F)
                    .clientTrackingRange(16)
                    .build(HellaverseMod.MODID + ":husk"));

    public static final RegistryObject<EntityType<BlackNoir2Entity>> BLACK_NOIR_2 = ENTITY_TYPES.register("black_noir_2",
            () -> EntityType.Builder.of(BlackNoir2Entity::new, MobCategory.CREATURE)
                    .sized(0.6F, 1.8F)
                    .clientTrackingRange(16)
                    .build(HellaverseMod.MODID + ":black_noir_2"));

    public static final RegistryObject<EntityType<MothersMilkEntity>> MOTHERS_MILK = ENTITY_TYPES.register("mothers_milk",
            () -> EntityType.Builder.of(MothersMilkEntity::new, MobCategory.CREATURE)
                    .sized(0.6F, 1.8F)
                    .clientTrackingRange(16)
                    .build(HellaverseMod.MODID + ":mothers_milk"));

    public static final RegistryObject<EntityType<MeteorEntity>> METEOR = ENTITY_TYPES.register("meteor",
            () -> EntityType.Builder.<MeteorEntity>of(MeteorEntity::new, MobCategory.MISC)
                    .sized(0.5F, 0.5F)
                    .clientTrackingRange(4)
                    .updateInterval(10)
                    .build(HellaverseMod.MODID + ":meteor"));

    public static final RegistryObject<EntityType<TekMissileEntity>> TEK_MISSILE = ENTITY_TYPES.register("tek_missile",
            () -> EntityType.Builder.<TekMissileEntity>of(TekMissileEntity::new, MobCategory.MISC)
                    .sized(0.5F, 0.5F)
                    .clientTrackingRange(8)
                    .updateInterval(2)
                    .build(HellaverseMod.MODID + ":tek_missile"));

    public static final RegistryObject<EntityType<RobertVernonEntity>> ROBERT_VERNON = ENTITY_TYPES.register("robert_vernon",
            () -> EntityType.Builder.of(RobertVernonEntity::new, MobCategory.CREATURE)
                    .sized(0.6F, 1.8F)
                    .clientTrackingRange(16)
                    .build(HellaverseMod.MODID + ":robert_vernon"));

    public static final RegistryObject<EntityType<IceShardEntity>> ICE_SHARD = ENTITY_TYPES.register("ice_shard",
            () -> EntityType.Builder.<IceShardEntity>of(IceShardEntity::new, MobCategory.MISC)
                    .sized(0.5F, 0.5F)
                    .clientTrackingRange(4)
                    .updateInterval(10)
                    .build(HellaverseMod.MODID + ":ice_shard"));

    public static final RegistryObject<EntityType<AndrealphusEntity>> ANDREALPHUS = ENTITY_TYPES.register("andrealphus",
            () -> EntityType.Builder.of(AndrealphusEntity::new, MobCategory.CREATURE)
                    .sized(0.6F, 1.8F)
                    .clientTrackingRange(16)
                    .build(HellaverseMod.MODID + ":andrealphus"));

    public static final RegistryObject<EntityType<VassagoEntity>> VASSAGO = ENTITY_TYPES.register("vassago",
            () -> EntityType.Builder.of(VassagoEntity::new, MobCategory.CREATURE)
                    .sized(0.6F, 1.8F)
                    .clientTrackingRange(16)
                    .build(HellaverseMod.MODID + ":vassago"));

    public static final RegistryObject<EntityType<EnergyBallEntity>> ENERGY_BALL = ENTITY_TYPES.register("energy_ball",
            () -> EntityType.Builder.<EnergyBallEntity>of(EnergyBallEntity::new, MobCategory.MISC)
                    .sized(0.5F, 0.5F)
                    .clientTrackingRange(4)
                    .updateInterval(10)
                    .build(HellaverseMod.MODID + ":energy_ball"));

    public static final RegistryObject<EntityType<GunpowderEntity>> GUNPOWDER = ENTITY_TYPES.register("gunpowder",
            () -> EntityType.Builder.of(GunpowderEntity::new, MobCategory.CREATURE)
                    .sized(0.6F, 1.8F)
                    .clientTrackingRange(16)
                    .build(HellaverseMod.MODID + ":gunpowder"));

    public static final RegistryObject<EntityType<CrimsonCountessEntity>> CRIMSON_COUNTESS = ENTITY_TYPES.register("crimson_countess",
            () -> EntityType.Builder.of(CrimsonCountessEntity::new, MobCategory.CREATURE)
                    .sized(0.6F, 1.8F)
                    .clientTrackingRange(16)
                    .build(HellaverseMod.MODID + ":crimson_countess"));

    public static final RegistryObject<EntityType<GreatWideWonderEntity>> GREAT_WIDE_WONDER = ENTITY_TYPES.register("great_wide_wonder",
            () -> EntityType.Builder.of(GreatWideWonderEntity::new, MobCategory.CREATURE)
                    .sized(0.6F, 1.8F)
                    .clientTrackingRange(16)
                    .build(HellaverseMod.MODID + ":great_wide_wonder"));

    public static final RegistryObject<EntityType<ZestialEntity>> ZESTIAL = ENTITY_TYPES.register("zestial",
            () -> EntityType.Builder.of(ZestialEntity::new, MobCategory.CREATURE)
                    .sized(0.6F, 1.8F)
                    .clientTrackingRange(16)
                    .build(HellaverseMod.MODID + ":zestial"));

    public static final RegistryObject<EntityType<ShockwaveEntity>> SHOCKWAVE = ENTITY_TYPES.register("shockwave",
            () -> EntityType.Builder.of(ShockwaveEntity::new, MobCategory.CREATURE)
                    .sized(0.6F, 1.8F)
                    .clientTrackingRange(16)
                    .build(HellaverseMod.MODID + ":shockwave"));

    public static final RegistryObject<EntityType<EagleTheArcherEntity>> EAGLE_THE_ARCHER = ENTITY_TYPES.register("eagle_the_archer",
            () -> EntityType.Builder.of(EagleTheArcherEntity::new, MobCategory.CREATURE)
                    .sized(0.6F, 1.8F)
                    .clientTrackingRange(16)
                    .build(HellaverseMod.MODID + ":eagle_the_archer"));

    public static final RegistryObject<EntityType<StrikerEntity>> STRIKER = ENTITY_TYPES.register("striker",
            () -> EntityType.Builder.of(StrikerEntity::new, MobCategory.CREATURE)
                    .sized(0.6F, 1.8F)
                    .clientTrackingRange(16)
                    .build(HellaverseMod.MODID + ":striker"));

    public static final RegistryObject<EntityType<CrimsonEntity>> CRIMSON = ENTITY_TYPES.register("crimson",
            () -> EntityType.Builder.of(CrimsonEntity::new, MobCategory.CREATURE)
                    .sized(0.5F, 1.4F)
                    .clientTrackingRange(16)
                    .build(HellaverseMod.MODID + ":crimson"));

    public static final RegistryObject<EntityType<OhFatherEntity>> OH_FATHER = ENTITY_TYPES.register("oh_father",
            () -> EntityType.Builder.of(OhFatherEntity::new, MobCategory.CREATURE)
                    .sized(0.6F, 1.8F)
                    .clientTrackingRange(16)
                    .build(HellaverseMod.MODID + ":oh_father"));

    public static final RegistryObject<EntityType<SuperhumanEntity>> SUPERHUMAN = ENTITY_TYPES.register("superhuman",
            () -> EntityType.Builder.of(SuperhumanEntity::new, MobCategory.CREATURE)
                    .sized(0.6F, 1.8F)
                    .clientTrackingRange(16)
                    .build(HellaverseMod.MODID + ":superhuman"));

    public static final RegistryObject<EntityType<HellhoundEntity>> HELLHOUND = ENTITY_TYPES.register("hellhound",
            () -> EntityType.Builder.of(HellhoundEntity::new, MobCategory.CREATURE)
                    .sized(0.6F, 1.8F)
                    .clientTrackingRange(16)
                    .build(HellaverseMod.MODID + ":hellhound"));

    public static final RegistryObject<EntityType<HumanEntity>> HUMAN = ENTITY_TYPES.register("human",
            () -> EntityType.Builder.of(HumanEntity::new, MobCategory.CREATURE)
                    .sized(0.6F, 1.8F)
                    .clientTrackingRange(16)
                    .build(HellaverseMod.MODID + ":human"));

    public static final RegistryObject<EntityType<ImpEntity>> IMP = ENTITY_TYPES.register("imp",
            () -> EntityType.Builder.of(ImpEntity::new, MobCategory.CREATURE)
                    .sized(0.5F, 1.4F)
                    .clientTrackingRange(16)
                    .build(HellaverseMod.MODID + ":imp"));

    public static final RegistryObject<EntityType<SinnerEntity>> SINNER = ENTITY_TYPES.register("sinner",
            () -> EntityType.Builder.of(SinnerEntity::new, MobCategory.CREATURE)
                    .sized(0.6F, 1.8F)
                    .clientTrackingRange(16)
                    .build(HellaverseMod.MODID + ":sinner"));

    public static final RegistryObject<EntityType<CardEntity>> CARD = ENTITY_TYPES.register("card",
            () -> EntityType.Builder.<CardEntity>of(CardEntity::new, MobCategory.MISC)
                    .sized(0.5F, 0.5F)
                    .clientTrackingRange(4)
                    .updateInterval(10)
                    .build(HellaverseMod.MODID + ":card"));

    public static final RegistryObject<EntityType<BillyButcherTempVEntity>> BILLY_BUTCHER_TEMP_V = ENTITY_TYPES.register("billy_butcher_temp_v",
            () -> EntityType.Builder.of(BillyButcherTempVEntity::new, MobCategory.CREATURE)
                    .sized(0.6F, 1.8F)
                    .clientTrackingRange(16)
                    .build(HellaverseMod.MODID + ":billy_butcher_temp_v"));

    public static final RegistryObject<EntityType<BlackNoirComicsEntity>> BLACK_NOIR_COMICS = ENTITY_TYPES.register("black_noir_comics",
            () -> EntityType.Builder.of(BlackNoirComicsEntity::new, MobCategory.CREATURE)
                    .sized(0.6F, 1.8F)
                    .clientTrackingRange(16)
                    .build(HellaverseMod.MODID + ":black_noir_comics"));

    public static final RegistryObject<EntityType<LuciferEntity>> LUCIFER = ENTITY_TYPES.register("lucifer",
            () -> EntityType.Builder.of(LuciferEntity::new, MobCategory.CREATURE)
                    .sized(0.6F, 1.8F)
                    .clientTrackingRange(16)
                    .build(HellaverseMod.MODID + ":lucifer"));

    public static final RegistryObject<EntityType<HughieEntity>> HUGHIE = ENTITY_TYPES.register("hughie",
            () -> EntityType.Builder.of(HughieEntity::new, MobCategory.CREATURE)
                    .sized(0.6F, 1.8F)
                    .clientTrackingRange(16)
                    .build(HellaverseMod.MODID + ":hughie"));

    public static final RegistryObject<EntityType<LuteEntity>> LUTE = ENTITY_TYPES.register("lute",
            () -> EntityType.Builder.of(LuteEntity::new, MobCategory.CREATURE)
                    .sized(0.6F, 1.8F)
                    .clientTrackingRange(16)
                    .build(HellaverseMod.MODID + ":lute"));

    public static final RegistryObject<EntityType<SwattoEntity>> SWATTO = ENTITY_TYPES.register("swatto",
            () -> EntityType.Builder.of(SwattoEntity::new, MobCategory.CREATURE)
                    .sized(0.6F, 1.8F)
                    .clientTrackingRange(16)
                    .build(HellaverseMod.MODID + ":swatto"));

    public static final RegistryObject<EntityType<RocketEntity>> ROCKET = ENTITY_TYPES.register("rocket",
            () -> EntityType.Builder.<RocketEntity>of(RocketEntity::new, MobCategory.MISC)
                    .sized(0.4F, 0.4F)
                    .clientTrackingRange(4)
                    .updateInterval(10)
                    .build(HellaverseMod.MODID + ":rocket"));

    private ModEntities() {}

    @SubscribeEvent
    public static void registerAttributes(EntityAttributeCreationEvent event) {
        event.put(BLACK_NOIR.get(), BlackNoirEntity.createAttributes().build());
        event.put(HOMELANDER.get(), HomelanderEntity.createAttributes().build());
        event.put(HOMELANDER_NEW.get(), HomelanderNewEntity.createAttributes().build());
        event.put(KIMIKO.get(), KimikoEntity.createAttributes().build());
        event.put(WEB_WEAVER.get(), WebWeaverEntity.createAttributes().build());
        event.put(LAMPLIGHTER.get(), LamplighterEntity.createAttributes().build());
        event.put(CHERRI_BOMB.get(), CherriBombEntity.createAttributes().build());
        event.put(ALASTOR.get(), AlastorEntity.createAttributes().build());
        event.put(SHADOW_DEMON.get(), ShadowDemonEntity.createAttributes().build());
        event.put(FRENCHIE.get(), FrenchieEntity.createAttributes().build());
        event.put(MOXXIE.get(), MoxxieEntity.createAttributes().build());
        event.put(ASMODEUS.get(), AsmodeusEntity.createAttributes().build());
        event.put(VOX.get(), VoxEntity.createAttributes().build());
        event.put(STORMFRONT.get(), StormfrontEntity.createAttributes().build());
        event.put(BEELZEBUB.get(), BeelzebubEntity.createAttributes().build());
        event.put(BILLY_BUTCHER_TEMP_V.get(), BillyButcherTempVEntity.createAttributes().build());
        event.put(BLACK_NOIR_COMICS.get(), BlackNoirComicsEntity.createAttributes().build());
        event.put(LUCIFER.get(), LuciferEntity.createAttributes().build());
        event.put(ROBERT_VERNON.get(), RobertVernonEntity.createAttributes().build());
        event.put(ANDREALPHUS.get(), AndrealphusEntity.createAttributes().build());
        event.put(VASSAGO.get(), VassagoEntity.createAttributes().build());
        event.put(GUNPOWDER.get(), GunpowderEntity.createAttributes().build());
        event.put(CRIMSON_COUNTESS.get(), CrimsonCountessEntity.createAttributes().build());
        event.put(GREAT_WIDE_WONDER.get(), GreatWideWonderEntity.createAttributes().build());
        event.put(ZESTIAL.get(), ZestialEntity.createAttributes().build());
        event.put(SHOCKWAVE.get(), ShockwaveEntity.createAttributes().build());
        event.put(EAGLE_THE_ARCHER.get(), EagleTheArcherEntity.createAttributes().build());
        event.put(STRIKER.get(), StrikerEntity.createAttributes().build());
        event.put(CRIMSON.get(), CrimsonEntity.createAttributes().build());
        event.put(OH_FATHER.get(), OhFatherEntity.createAttributes().build());
        event.put(SUPERHUMAN.get(), SuperhumanEntity.createAttributes().build());
        event.put(HELLHOUND.get(), HellhoundEntity.createAttributes().build());
        event.put(HUMAN.get(), HumanEntity.createAttributes().build());
        event.put(IMP.get(), ImpEntity.createAttributes().build());
        event.put(SINNER.get(), SinnerEntity.createAttributes().build());
        event.put(HUGHIE.get(), HughieEntity.createAttributes().build());
        event.put(LUTE.get(), LuteEntity.createAttributes().build());
        event.put(SWATTO.get(), SwattoEntity.createAttributes().build());
        event.put(BILLY_BUTCHER.get(), BillyButcherEntity.createAttributes().build());
        event.put(BLITZO.get(), BlitzoEntity.createAttributes().build());
        event.put(SATAN.get(), SatanEntity.createAttributes().build());
        event.put(BOMBSIGHT.get(), BombsightEntity.createAttributes().build());
        event.put(RYAN.get(), RyanEntity.createAttributes().build());
        event.put(OCTAVIA.get(), OctaviaEntity.createAttributes().build());
        event.put(A_TRAIN.get(), ATrainEntity.createAttributes().build());
        event.put(EMBERLYNN_PINKLE.get(), EmberlynnPinkleEntity.createAttributes().build());
        event.put(THE_DEEP.get(), TheDeepEntity.createAttributes().build());
        event.put(CARMILLA.get(), CarmillaEntity.createAttributes().build());
        event.put(VALENTINO.get(), ValentinoEntity.createAttributes().build());
        event.put(MAMMON.get(), MammonEntity.createAttributes().build());
        event.put(QUEEN_MAEVE.get(), QueenMaeveEntity.createAttributes().build());
        event.put(VELVETTE.get(), VelvetteEntity.createAttributes().build());
        event.put(FIZZ.get(), FizzEntity.createAttributes().build());
        event.put(FIRECRACKER.get(), FirecrackerEntity.createAttributes().build());
        event.put(JACK_FROM_JUPITER.get(), JackFromJupiterEntity.createAttributes().build());
        event.put(VAGGIE.get(), VaggieEntity.createAttributes().build());
        event.put(TRANSLUCENT.get(), TranslucentEntity.createAttributes().build());
        event.put(STARLIGHT.get(), StarlightEntity.createAttributes().build());
        event.put(MILLIE.get(), MillieEntity.createAttributes().build());
        event.put(LOONA.get(), LoonaEntity.createAttributes().build());
        event.put(STOLAS.get(), StolasEntity.createAttributes().build());
        event.put(HUSK.get(), HuskEntity.createAttributes().build());
        event.put(BLACK_NOIR_2.get(), BlackNoir2Entity.createAttributes().build());
        event.put(MOTHERS_MILK.get(), MothersMilkEntity.createAttributes().build());
        event.put(ADAM.get(), AdamEntity.createAttributes().build());
        event.put(SOLDIER_BOY.get(), SoldierBoyEntity.createAttributes().build());
    }
}
