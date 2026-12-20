package com.hellaverse.worldgen.city;

import com.hellaverse.registry.ModStructures;
import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import java.util.Arrays;
import java.util.Optional;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructureType;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;

/** Cidade grande e procedural (ruas, predios, parques) com humanos, alguns super-humanos e, em geral, um marco do mod ao lado. */
public class CityStructure extends Structure {
    public static final Codec<CityStructure> CODEC = simpleCodec(CityStructure::new);
    private static final String[] LANDMARKS = {"white_house", "vought_facility"};
    private static final int LANDMARK_GAP = 10;
    private static final int MAX_HEIGHT_VARIATION = 14;

    public CityStructure(Structure.StructureSettings settings) {
        super(settings);
    }

    @Override
    protected Optional<GenerationStub> findGenerationPoint(GenerationContext context) {
        ChunkPos chunk = context.chunkPos();
        var random = context.random();
        // marco opcional (70% das cidades)
        String landmark = "";
        int lmW = 0;
        int lmD = 0;
        int lmH = 0;
        if (random.nextInt(10) < 7) {
            String pick = LANDMARKS[random.nextInt(LANDMARKS.length)];
            Optional<StructureTemplate> template = context.structureTemplateManager().get(new ResourceLocation("hellaverse", pick));
            if (template.isPresent()) {
                landmark = pick;
                lmW = template.get().getSize().getX();
                lmD = template.get().getSize().getZ();
                lmH = template.get().getSize().getY();
            }
        }
        int citySize = CityPlan.SIZE;
        int totalW = citySize + (lmW > 0 ? LANDMARK_GAP + lmW : 0);
        int totalD = Math.max(citySize, lmD);
        // centraliza o conjunto no chunk inicial (referencias de estrutura alcancam so 8 chunks)
        int x0 = chunk.getMiddleBlockX() - totalW / 2;
        int z0 = chunk.getMiddleBlockZ() - totalD / 2;
        int cityZ = z0 + (totalD - citySize) / 2;

        // terreno: precisa ser seco e razoavelmente plano
        int[] heights = new int[36];
        int n = 0;
        int sea = context.chunkGenerator().getSeaLevel();
        for (int i = 0; i < 6; i++) {
            for (int j = 0; j < 6; j++) {
                int sx = x0 + (int) ((totalW - 1) * (i / 5.0D));
                int sz = z0 + (int) ((totalD - 1) * (j / 5.0D));
                heights[n++] = context.chunkGenerator().getFirstOccupiedHeight(sx, sz,
                        Heightmap.Types.WORLD_SURFACE_WG, context.heightAccessor(), context.randomState());
            }
        }
        Arrays.sort(heights);
        if (heights[0] <= sea + 1 || heights[heights.length - 1] - heights[0] > MAX_HEIGHT_VARIATION) {
            return Optional.empty();
        }
        int groundY = heights[heights.length / 2] - 1;
        if (groundY + Math.max(CityPlan.MAX_BUILD_HEIGHT, lmH) + 4 > 315) {
            landmark = "";
            lmW = 0;
        }
        final String landmarkName = landmark;
        final int lmWidth = lmW;
        final int lmDepth = lmD;
        final int lmHeight = lmH;
        final long seed = random.nextLong();
        final int fx0 = x0;
        final int fz0 = z0;
        final int fCityZ = cityZ;
        final int fTotalW = totalW;
        final int fTotalD = totalD;
        final int fGround = groundY;
        BlockPos stubPos = new BlockPos(x0 + citySize / 2, groundY, cityZ + citySize / 2);
        return Optional.of(new GenerationStub(stubPos, Either.left(builder -> {
            int maxY = fGround + Math.max(CityPlan.MAX_BUILD_HEIGHT, lmHeight) + 2;
            BoundingBox box = new BoundingBox(fx0, fGround - 8, fz0, fx0 + fTotalW - 1, maxY, fz0 + fTotalD - 1);
            builder.addPiece(new CityPiece(box, seed, fGround, fx0, fCityZ, landmarkName, lmWidth, lmDepth,
                    fz0 + (fTotalD - lmDepth) / 2));
        })));
    }

    @Override
    public StructureType<?> type() {
        return ModStructures.CITY.get();
    }
}
