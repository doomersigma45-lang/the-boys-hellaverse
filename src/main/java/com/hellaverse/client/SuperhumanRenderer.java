package com.hellaverse.client;

import com.hellaverse.HellaverseMod;
import com.hellaverse.entity.SuperhumanEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.client.renderer.entity.layers.HumanoidArmorLayer;
import net.minecraft.resources.ResourceLocation;

/** Renderer dos super-humanos: 40 skins, escolhidas por entidade (com modelo classico ou de bracos finos). */
public class SuperhumanRenderer extends HumanoidMobRenderer<SuperhumanEntity, PlayerModel<SuperhumanEntity>> {
    private static final ResourceLocation[] TEXTURES = new ResourceLocation[SuperhumanEntity.SKIN_COUNT];

    static {
        for (int i = 0; i < TEXTURES.length; i++) {
            TEXTURES[i] = new ResourceLocation(HellaverseMod.MODID, String.format("textures/entity/superhuman_%02d.png", i));
        }
    }

    private final PlayerModel<SuperhumanEntity> classic;
    private final PlayerModel<SuperhumanEntity> slim;

    public SuperhumanRenderer(EntityRendererProvider.Context context) {
        super(context, new PlayerModel<>(context.bakeLayer(ModelLayers.PLAYER), false), 0.5F);
        this.classic = this.model;
        this.slim = new PlayerModel<>(context.bakeLayer(ModelLayers.PLAYER_SLIM), true);
        addLayer(new HumanoidArmorLayer<>(this, new HumanoidModel<>(context.bakeLayer(ModelLayers.PLAYER_INNER_ARMOR)),
                new HumanoidModel<>(context.bakeLayer(ModelLayers.PLAYER_OUTER_ARMOR)), context.getModelManager()));
    }

    @Override
    public void render(SuperhumanEntity entity, float yaw, float partialTick, PoseStack poseStack,
                       MultiBufferSource buffer, int packedLight) {
        this.model = SuperhumanEntity.SLIM[entity.getSkin()] ? slim : classic;
        super.render(entity, yaw, partialTick, poseStack, buffer, packedLight);
    }

    @Override
    public ResourceLocation getTextureLocation(SuperhumanEntity entity) {
        return TEXTURES[entity.getSkin()];
    }
}
