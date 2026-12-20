package com.hellaverse.entity;

import com.hellaverse.entity.goal.MobGunGoal;
import com.hellaverse.registry.ModItems;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.trading.Merchant;
import net.minecraft.world.item.trading.MerchantOffer;
import net.minecraft.world.item.trading.MerchantOffers;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;

/**
 * Humano comum. Neutro: so revida. Aleatoriamente e comum, armado (arma de fogo ou espada) ou comerciante
 * (clique direito para trocar).
 */
public class HumanEntity extends VariantSkinMob implements Merchant {
    private static final boolean[] SLIM = {false, true, false, false, false, false, false, false, false, false, false, false, false, false};
    private static final int ROLE_COMMON = 0;
    private static final int ROLE_ARMED = 1;
    private static final int ROLE_TRADER = 2;

    private int role = ROLE_COMMON;
    private boolean gunGoalAdded;
    @Nullable
    private Player tradingPlayer;
    @Nullable
    private MerchantOffers offers;

    public HumanEntity(EntityType<? extends HumanEntity> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return baseAttributes(20.0D, 1.0D);
    }

    @Override
    public String skinPrefix() {
        return "human";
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
        int roll = random.nextInt(10);
        role = roll < 4 ? ROLE_COMMON : roll < 7 ? ROLE_ARMED : ROLE_TRADER;
        if (role == ROLE_ARMED) {
            ItemStack weapon = switch (random.nextInt(5)) {
                case 0 -> new ItemStack(ModItems.REVOLVER.get());
                case 1 -> new ItemStack(ModItems.UZI.get());
                case 2 -> new ItemStack(ModItems.AK47.get());
                case 3 -> new ItemStack(Items.IRON_SWORD);
                default -> new ItemStack(Items.STONE_AXE);
            };
            setItemSlot(EquipmentSlot.MAINHAND, weapon);
            setDropChance(EquipmentSlot.MAINHAND, 0.0F);
            addGunGoalIfNeeded();
        } else if (role == ROLE_TRADER) {
            buildOffers();
        }
        return result;
    }

    private void addGunGoalIfNeeded() {
        if (!gunGoalAdded && getMainHandItem().getItem() instanceof com.hellaverse.item.GunItem) {
            gunGoalAdded = true;
            net.minecraft.world.item.Item gun = getMainHandItem().getItem();
            goalSelector.addGoal(2, new MobGunGoal(this, 3.0D, 30.0D, (shooter, target, distance) -> gun));
        }
    }

    // ------------------------------------------------------------------ comercio

    private void buildOffers() {
        offers = new MerchantOffers();
        List<MerchantOffer> pool = new ArrayList<>();
        pool.add(new MerchantOffer(new ItemStack(Items.COAL, 16), new ItemStack(Items.EMERALD), 12, 0, 0.05F));
        pool.add(new MerchantOffer(new ItemStack(Items.WHEAT, 20), new ItemStack(Items.EMERALD), 12, 0, 0.05F));
        pool.add(new MerchantOffer(new ItemStack(Items.IRON_INGOT, 4), new ItemStack(Items.EMERALD), 12, 0, 0.05F));
        pool.add(new MerchantOffer(new ItemStack(Items.EMERALD), new ItemStack(Items.BREAD, 4), 12, 0, 0.05F));
        pool.add(new MerchantOffer(new ItemStack(Items.EMERALD), new ItemStack(Items.ARROW, 16), 12, 0, 0.05F));
        pool.add(new MerchantOffer(new ItemStack(Items.EMERALD, 2), new ItemStack(Items.COOKED_BEEF, 5), 12, 0, 0.05F));
        pool.add(new MerchantOffer(new ItemStack(Items.EMERALD, 3), new ItemStack(Items.IRON_SWORD), 6, 0, 0.05F));
        pool.add(new MerchantOffer(new ItemStack(Items.GOLD_INGOT, 3), new ItemStack(Items.EMERALD, 2), 12, 0, 0.05F));
        pool.add(new MerchantOffer(new ItemStack(Items.EMERALD, 6), new ItemStack(Items.DIAMOND), 4, 0, 0.05F));
        pool.add(new MerchantOffer(new ItemStack(Items.EMERALD, 4), new ItemStack(ModItems.PISTOL_AMMO.get(), 12), 8, 0, 0.05F));
        int count = 3 + random.nextInt(2);
        for (int i = 0; i < count && !pool.isEmpty(); i++) {
            offers.add(pool.remove(random.nextInt(pool.size())));
        }
    }

    @Override
    public InteractionResult mobInteract(Player player, InteractionHand hand) {
        if (role == ROLE_TRADER && isAlive() && tradingPlayer == null && !player.isSecondaryUseActive()
                && !getOffers().isEmpty()) {
            if (!level().isClientSide) {
                setTradingPlayer(player);
                openTradingScreen(player, getDisplayName(), 1);
            }
            return InteractionResult.sidedSuccess(level().isClientSide);
        }
        return super.mobInteract(player, hand);
    }

    @Override
    public void tick() {
        super.tick();
        if (tradingPlayer != null && !level().isClientSide) {
            getNavigation().stop();
            getLookControl().setLookAt(tradingPlayer);
        }
    }

    @Override
    public void setTradingPlayer(@Nullable Player player) {
        this.tradingPlayer = player;
    }

    @Nullable
    @Override
    public Player getTradingPlayer() {
        return tradingPlayer;
    }

    @Override
    public MerchantOffers getOffers() {
        if (offers == null) {
            offers = new MerchantOffers();
        }
        return offers;
    }

    @Override
    public void overrideOffers(@Nullable MerchantOffers newOffers) {
        this.offers = newOffers;
    }

    @Override
    public void notifyTrade(MerchantOffer offer) {
        offer.increaseUses();
        playSound(SoundEvents.VILLAGER_YES, 1.0F, 1.0F);
    }

    @Override
    public void notifyTradeUpdated(ItemStack stack) {
    }

    @Override
    public int getVillagerXp() {
        return 0;
    }

    @Override
    public void overrideXp(int xp) {
    }

    @Override
    public boolean showProgressBar() {
        return false;
    }

    @Override
    public SoundEvent getNotifyTradeSound() {
        return SoundEvents.VILLAGER_YES;
    }

    @Override
    public boolean isClientSide() {
        return level().isClientSide;
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("HellaverseRole", role);
        if (offers != null && !offers.isEmpty()) {
            tag.put("Offers", offers.createTag());
        }
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        role = tag.getInt("HellaverseRole");
        if (tag.contains("Offers")) {
            offers = new MerchantOffers(tag.getCompound("Offers"));
        }
        if (role == ROLE_ARMED) {
            addGunGoalIfNeeded();
        }
    }
}
