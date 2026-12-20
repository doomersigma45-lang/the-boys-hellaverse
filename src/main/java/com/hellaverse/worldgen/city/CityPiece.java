package com.hellaverse.worldgen.city;

import com.hellaverse.registry.ModEntities;
import com.hellaverse.registry.ModStructures;
import java.util.Optional;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.StructurePiece;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceSerializationContext;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import net.minecraft.world.level.StructureManager;

/** Peca unica da cidade: nivela o terreno, constroi ruas e predios e coloca habitantes e o marco ao lado. */
public class CityPiece extends StructurePiece {
    private static final int LANDMARK_GAP = 10;
    private static final BlockState AIR = Blocks.AIR.defaultBlockState();
    private static final BlockState DIRT = Blocks.DIRT.defaultBlockState();
    private static final BlockState GRASS = Blocks.GRASS_BLOCK.defaultBlockState();

    private final long seed;
    private final int groundY;
    private final int cityX;
    private final int cityZ;
    private final String landmark;
    private final int landmarkW;
    private final int landmarkD;
    private final int landmarkZ;
    private CityPlan plan;

    public CityPiece(BoundingBox box, long seed, int groundY, int cityX, int cityZ, String landmark, int landmarkW,
                     int landmarkD, int landmarkZ) {
        super(ModStructures.CITY_PIECE.get(), 0, box);
        this.seed = seed;
        this.groundY = groundY;
        this.cityX = cityX;
        this.cityZ = cityZ;
        this.landmark = landmark;
        this.landmarkW = landmarkW;
        this.landmarkD = landmarkD;
        this.landmarkZ = landmarkZ;
    }

    public CityPiece(CompoundTag tag) {
        super(ModStructures.CITY_PIECE.get(), tag);
        this.seed = tag.getLong("Seed");
        this.groundY = tag.getInt("GroundY");
        this.cityX = tag.getInt("CityX");
        this.cityZ = tag.getInt("CityZ");
        this.landmark = tag.getString("Landmark");
        this.landmarkW = tag.getInt("LandmarkW");
        this.landmarkD = tag.getInt("LandmarkD");
        this.landmarkZ = tag.getInt("LandmarkZ");
    }

    @Override
    protected void addAdditionalSaveData(StructurePieceSerializationContext context, CompoundTag tag) {
        tag.putLong("Seed", seed);
        tag.putInt("GroundY", groundY);
        tag.putInt("CityX", cityX);
        tag.putInt("CityZ", cityZ);
        tag.putString("Landmark", landmark);
        tag.putInt("LandmarkW", landmarkW);
        tag.putInt("LandmarkD", landmarkD);
        tag.putInt("LandmarkZ", landmarkZ);
    }

    private CityPlan plan() {
        if (plan == null) {
            plan = new CityPlan(seed);
        }
        return plan;
    }

    @Override
    public void postProcess(WorldGenLevel level, StructureManager structureManager, ChunkGenerator generator,
                            RandomSource random, BoundingBox box, ChunkPos chunkPos, BlockPos pivot) {
        CityPlan plan = plan();
        int minX = Math.max(box.minX(), boundingBox.minX());
        int maxX = Math.min(box.maxX(), boundingBox.maxX());
        int minZ = Math.max(box.minZ(), boundingBox.minZ());
        int maxZ = Math.min(box.maxZ(), boundingBox.maxZ());
        BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();
        for (int x = minX; x <= maxX; x++) {
            for (int z = minZ; z <= maxZ; z++) {
                int top = level.getHeight(Heightmap.Types.WORLD_SURFACE_WG, x, z); // primeiro ar acima do terreno
                for (int y = groundY + 1; y < top; y++) {
                    level.setBlock(pos.set(x, y, z), AIR, 2);
                }
                for (int y = top; y < groundY; y++) {
                    level.setBlock(pos.set(x, y, z), DIRT, 2);
                }
                int cx = x - cityX;
                int cz = z - cityZ;
                boolean inCity = cx >= 0 && cz >= 0 && cx < CityPlan.SIZE && cz < CityPlan.SIZE;
                if (inCity) {
                    for (int ly = 0; ly <= CityPlan.MAX_BUILD_HEIGHT; ly++) {
                        BlockState state = plan.block(cx, cz, ly);
                        if (state != null) {
                            level.setBlock(pos.set(x, groundY + ly, z), state, 2);
                        }
                    }
                } else {
                    level.setBlock(pos.set(x, groundY, z), GRASS, 2);
                }
            }
        }
        placeLandmark(level, random, box);
        spawnInhabitants(level, box, plan);
    }

    private void placeLandmark(WorldGenLevel level, RandomSource random, BoundingBox box) {
        if (landmark.isEmpty()) {
            return;
        }
        int lx = cityX + CityPlan.SIZE + LANDMARK_GAP;
        BoundingBox area = new BoundingBox(lx, groundY, landmarkZ, lx + landmarkW - 1, boundingBox.maxY(), landmarkZ + landmarkD - 1);
        if (!area.intersects(box)) {
            return;
        }
        Optional<StructureTemplate> template = level.getLevel().getServer().getStructureManager()
                .get(new ResourceLocation("hellaverse", landmark));
        if (template.isEmpty()) {
            return;
        }
        BlockPos origin = new BlockPos(lx, groundY + 1, landmarkZ);
        StructurePlaceSettings settings = new StructurePlaceSettings().setBoundingBox(box).setRandom(random);
        template.get().placeInWorld(level, origin, origin, settings, random, 2);
    }

    private void spawnInhabitants(WorldGenLevel level, BoundingBox box, CityPlan plan) {
        for (int[] p : plan.humanSpawns()) {
            spawn(level, box, ModEntities.HUMAN.get(), cityX + p[0], cityZ + p[1]);
        }
        for (int[] p : plan.superhumanSpawns()) {
            spawn(level, box, ModEntities.SUPERHUMAN.get(), cityX + p[0], cityZ + p[1]);
        }
    }

    private void spawn(WorldGenLevel level, BoundingBox box, EntityType<? extends Mob> type, int x, int z) {
        BlockPos pos = new BlockPos(x, groundY + 1, z);
        if (!box.isInside(pos)) {
            return;
        }
        Mob mob = type.create(level.getLevel());
        if (mob == null) {
            return;
        }
        mob.moveTo(x + 0.5D, groundY + 1, z + 0.5D, (float) ((x * 31 + z * 17) % 360), 0.0F);
        mob.finalizeSpawn(level, level.getCurrentDifficultyAt(pos), MobSpawnType.STRUCTURE, null, null);
        level.addFreshEntityWithPassengers(mob);
    }
}
