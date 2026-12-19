package com.hellaverse.registry;

import com.hellaverse.HellaverseMod;
import com.hellaverse.Ring;
import java.util.EnumMap;
import java.util.Map;
import com.hellaverse.block.ElevatorPadBlock;
import com.hellaverse.block.PresidentChairBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, HellaverseMod.MODID);

    /** Um bloco de "terra" por anel. E o bloco-base do terreno daquela dimensao. */
    public static final Map<Ring, RegistryObject<Block>> SOILS = new EnumMap<>(Ring.class);

    static {
        for (Ring ring : Ring.values()) {
            SOILS.put(ring, BLOCKS.register(ring.soilName(), () -> new Block(
                    BlockBehaviour.Properties.of()
                            .mapColor(ring.mapColor)
                            .strength(0.6F)
                            .sound(SoundType.GRAVEL))));
        }
    }

    public static final RegistryObject<Block> ELEVATOR_PAD = BLOCKS.register("elevator_pad",
            () -> new ElevatorPadBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.METAL)
                    .strength(3.0F, 6.0F)
                    .sound(SoundType.METAL)));

    public static final RegistryObject<Block> PRESIDENT_CHAIR = BLOCKS.register("president_chair",
            () -> new PresidentChairBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_BROWN)
                    .strength(2.0F, 3.0F)
                    .noOcclusion()
                    .sound(SoundType.WOOD)));

    private ModBlocks() {}
}
