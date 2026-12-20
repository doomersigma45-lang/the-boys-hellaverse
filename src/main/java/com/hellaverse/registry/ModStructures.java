package com.hellaverse.registry;

import com.hellaverse.HellaverseMod;
import com.hellaverse.worldgen.city.CityPiece;
import com.hellaverse.worldgen.city.CityStructure;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceType;
import net.minecraft.world.level.levelgen.structure.StructureType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public final class ModStructures {
    public static final DeferredRegister<StructureType<?>> STRUCTURE_TYPES =
            DeferredRegister.create(Registries.STRUCTURE_TYPE, HellaverseMod.MODID);
    public static final DeferredRegister<StructurePieceType> PIECE_TYPES =
            DeferredRegister.create(Registries.STRUCTURE_PIECE, HellaverseMod.MODID);

    public static final RegistryObject<StructureType<CityStructure>> CITY =
            STRUCTURE_TYPES.register("city", () -> () -> CityStructure.CODEC);
    public static final RegistryObject<StructurePieceType> CITY_PIECE =
            PIECE_TYPES.register("city", () -> (StructurePieceType.ContextlessType) CityPiece::new);

    private ModStructures() {}
}
