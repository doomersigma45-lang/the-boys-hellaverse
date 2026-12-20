package com.hellaverse.client;

import com.hellaverse.HellaverseMod;
import com.hellaverse.entity.VariantSkinMob;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.client.renderer.entity.layers.HumanoidArmorLayer;
import net.minecraft.resources.ResourceLocation;

/** Renderer de mobs com varias skins (modelo classico ou de bracos finos conforme a skin). */
public class VariantSkinRenderer<T extends VariantSkinMob> extends HumanoidMobRenderer<T, PlayerModel<T>> {
    private final PlayerModel<T> classic;
    private final PlayerModel<T> slim;
    private final Map<String, ResourceLocation> cache = new HashMap<>();
    private float scale = 1.0F;

    public VariantSkinRenderer(EntityRendererProvider.Context context) {
        super(context, new PlayerModel<>(context.bakeLayer(ModelLayers.PLAYER), false), 0.5F);
        this.classic = this.model;
        this.slim = new PlayerModel<>(context.bakeLayer(ModelLayers.PLAYER_SLIM), true);
        addLayer(new HumanoidArmorLayer<>(this, new HumanoidModel<>(context.bakeLayer(ModelLayers.PLAYER_INNER_ARMOR)),
                new HumanoidModel<>(context.bakeLayer(ModelLayers.PLAYER_OUTER_ARMOR)), context.getModelManager()));
    }

    public VariantSkinRenderer<T> withScale(float scale) {
        this.scale = scale;
        return this;
    }

    @Override
    protected void scale(T entity, PoseStack poseStack, float partialTick) {
        poseStack.scale(scale, scale, scale);
    }

    @Override
    public void render(T entity, float yaw, float partialTick, PoseStack poseStack, MultiBufferSource buffer, int light) {
        this.model = entity.slimSkins()[entity.getSkin()] ? slim : classic;
        super.render(entity, yaw, partialTick, poseStack, buffer, light);
    }

    @Override
    public ResourceLocation getTextureLocation(T entity) {
        String name = String.format("textures/entity/%s_%02d.png", entity.skinPrefix(), entity.getSkin());
        return cache.computeIfAbsent(name, n -> new ResourceLocation(HellaverseMod.MODID, n));
    }
}
