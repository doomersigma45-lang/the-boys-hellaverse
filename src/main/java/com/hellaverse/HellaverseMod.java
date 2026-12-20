package com.hellaverse;

import com.hellaverse.registry.ModBlocks;
import com.hellaverse.registry.ModChunkGenerators;
import com.hellaverse.registry.ModCreativeTabs;
import com.hellaverse.registry.ModEntities;
import com.hellaverse.registry.ModFeatures;
import com.hellaverse.registry.ModItems;
import com.hellaverse.net.ModNetwork;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(HellaverseMod.MODID)
public class HellaverseMod {
    public static final String MODID = "hellaverse";

    public HellaverseMod() {
        AttributeLimits.raiseMaxHealthCap(); // bosses com mais de 1024 de vida (Homelander V1, Lucifer, Mammon...)
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
        ModBlocks.BLOCKS.register(bus);
        ModItems.ITEMS.register(bus);
        ModEntities.ENTITY_TYPES.register(bus);
        ModFeatures.FEATURES.register(bus);
        com.hellaverse.registry.ModStructures.STRUCTURE_TYPES.register(bus);
        com.hellaverse.registry.ModStructures.PIECE_TYPES.register(bus);
        ModChunkGenerators.CHUNK_GENERATORS.register(bus);
        ModCreativeTabs.TABS.register(bus);
        bus.addListener((FMLCommonSetupEvent e) -> e.enqueueWork(ModNetwork::register));
    }
}
