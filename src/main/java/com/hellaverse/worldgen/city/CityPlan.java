package com.hellaverse.worldgen.city;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LadderBlock;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.state.BlockState;

/**
 * Planta deterministica da cidade (so depende da semente): grade de {@link #GRID}x{@link #GRID} quarteiroes separados por ruas.
 * Todas as coordenadas sao locais da cidade (0..SIZE-1); y = 0 e o nivel do chao.
 */
public final class CityPlan {
    public static final int GRID = 4;
    public static final int LOT = 24;
    public static final int ROAD = 9;
    public static final int PITCH = LOT + ROAD;
    public static final int SIZE = GRID * PITCH + ROAD;
    public static final int MAX_BUILD_HEIGHT = 112;

    private static final int TOWER = 0;
    private static final int SKYSCRAPER = 1;
    private static final int BRICK = 2;
    private static final int SHOP = 3;
    private static final int PARK = 4;
    private static final int PLAZA = 5;
    private static final int PARKING = 6;

    private static final BlockState AIR_ASPHALT = Blocks.GRAY_CONCRETE.defaultBlockState();
    private static final BlockState SIDEWALK = Blocks.POLISHED_ANDESITE.defaultBlockState();
    private static final BlockState LINE = Blocks.WHITE_CONCRETE.defaultBlockState();
    private static final BlockState PLAZA_A = Blocks.STONE_BRICKS.defaultBlockState();
    private static final BlockState PLAZA_B = Blocks.POLISHED_ANDESITE.defaultBlockState();
    private static final BlockState POLE = Blocks.COBBLESTONE_WALL.defaultBlockState();
    private static final BlockState LANTERN = Blocks.LANTERN.defaultBlockState();
    private static final BlockState LADDER = Blocks.LADDER.defaultBlockState().setValue(LadderBlock.FACING, Direction.SOUTH);
    private static final BlockState LEAVES = Blocks.OAK_LEAVES.defaultBlockState().setValue(LeavesBlock.PERSISTENT, true);

    private final Lot[][] lots = new Lot[GRID][GRID];
    private final List<int[]> humans = new ArrayList<>();
    private final List<int[]> superhumans = new ArrayList<>();

    public CityPlan(long seed) {
        for (int i = 0; i < GRID; i++) {
            for (int j = 0; j < GRID; j++) {
                RandomSource rng = RandomSource.create(seed * 31L + i * 7L + j * 131L + 17L);
                lots[i][j] = new Lot(rng, i, j);
                Lot lot = lots[i][j];
                int baseX = i * PITCH + ROAD;
                int baseZ = j * PITCH + ROAD;
                int count = 1 + rng.nextInt(3);
                for (int k = 0; k < count; k++) {
                    humans.add(spawnPoint(rng, lot, baseX, baseZ, j));
                }
                if (rng.nextInt(100) < 14) {
                    superhumans.add(spawnPoint(rng, lot, baseX, baseZ, j));
                }
            }
        }
    }

    private static int[] spawnPoint(RandomSource rng, Lot lot, int baseX, int baseZ, int j) {
        if (lot.style == PARK || lot.style == PLAZA) {
            return new int[] {baseX + 3 + rng.nextInt(18), baseZ + 3 + rng.nextInt(18)};
        }
        // calcada da rua ao sul do quarteirao
        return new int[] {baseX + rng.nextInt(LOT), j * PITCH + 7 + rng.nextInt(2)};
    }

    /** Pontos (x, z locais) onde nascem humanos. */
    public List<int[]> humanSpawns() {
        return humans;
    }

    /** Pontos (x, z locais) onde nascem super-humanos. */
    public List<int[]> superhumanSpawns() {
        return superhumans;
    }

    /** Bloco da cidade na coluna (cx, cz) a altura ly (0 = chao). null = ar. */
    public BlockState block(int cx, int cz, int ly) {
        int rx = cx % PITCH;
        int rz = cz % PITCH;
        boolean roadX = rx < ROAD;
        boolean roadZ = rz < ROAD;
        if (roadX || roadZ) {
            return road(cx, cz, rx, rz, roadX, roadZ, ly);
        }
        return lots[cx / PITCH][cz / PITCH].block(rx - ROAD, rz - ROAD, ly);
    }

    private static boolean sidewalkCoord(int r) {
        return r < 2 || r > 6;
    }

    private static BlockState road(int cx, int cz, int rx, int rz, boolean roadX, boolean roadZ, int ly) {
        if (ly == 0) {
            if (roadX && roadZ) {
                return sidewalkCoord(rx) && sidewalkCoord(rz) ? SIDEWALK : AIR_ASPHALT;
            }
            if (roadX) {
                if (sidewalkCoord(rx)) {
                    return SIDEWALK;
                }
                return rx == 4 && cz % 4 < 2 ? LINE : AIR_ASPHALT;
            }
            if (sidewalkCoord(rz)) {
                return SIDEWALK;
            }
            return rz == 4 && cx % 4 < 2 ? LINE : AIR_ASPHALT;
        }
        boolean lampX = roadX && !roadZ && cz % 11 == 5 && (rx == 1 || rx == 7);
        boolean lampZ = roadZ && !roadX && cx % 11 == 5 && (rz == 1 || rz == 7);
        if (lampX || lampZ) {
            if (ly <= 4) {
                return POLE;
            }
            if (ly == 5) {
                return LANTERN;
            }
        }
        return null;
    }

    private static int hash(int a, int b, int c) {
        int h = a * 73856093 ^ b * 19349663 ^ c * 83492791;
        h ^= h >>> 13;
        h *= 0x5bd1e995;
        h ^= h >>> 15;
        return h & 0x7fffffff;
    }

    // ---------------------------------------------------------------------------------------------------- quarteirao

    private static final class Lot {
        final int style;
        final int w;
        final int d;
        final int ox;
        final int oz;
        final int floors;
        final int height;
        final int salt;
        BlockState floor;
        BlockState wall;
        BlockState trim;
        BlockState pillar;
        BlockState glass;
        BlockState awning;
        final int[][] trees = new int[5][2];

        Lot(RandomSource rng, int i, int j) {
            boolean center = i >= 1 && i <= GRID - 2 && j >= 1 && j <= GRID - 2;
            int roll = rng.nextInt(100);
            if (center) {
                style = roll < 50 ? SKYSCRAPER : roll < 85 ? TOWER : roll < 93 ? PARK : PLAZA;
            } else {
                style = roll < 28 ? TOWER : roll < 56 ? BRICK : roll < 80 ? SHOP : roll < 90 ? PARK : roll < 95 ? PLAZA : PARKING;
            }
            w = 14 + rng.nextInt(5);
            d = 14 + rng.nextInt(5);
            ox = 3 + rng.nextInt(LOT - 6 - w + 1);
            oz = 3 + rng.nextInt(LOT - 6 - d + 1);
            salt = rng.nextInt(1 << 20);
            int f;
            switch (style) {
                case SKYSCRAPER -> f = 12 + rng.nextInt(13);
                case TOWER -> f = 6 + rng.nextInt(9);
                case BRICK -> f = 4 + rng.nextInt(3);
                default -> f = 1;
            }
            floors = f;
            height = floors * 4;
            int pal = rng.nextInt(4);
            switch (style) {
                case SKYSCRAPER -> {
                    floor = Blocks.LIGHT_GRAY_CONCRETE.defaultBlockState();
                    trim = (pal % 2 == 0 ? Blocks.GRAY_CONCRETE : Blocks.BLACK_CONCRETE).defaultBlockState();
                    wall = trim;
                    pillar = (pal < 2 ? Blocks.WHITE_CONCRETE : Blocks.LIGHT_GRAY_CONCRETE).defaultBlockState();
                    glass = (pal == 0 ? Blocks.CYAN_STAINED_GLASS : pal == 1 ? Blocks.LIGHT_BLUE_STAINED_GLASS
                            : pal == 2 ? Blocks.BLUE_STAINED_GLASS : Blocks.GRAY_STAINED_GLASS).defaultBlockState();
                }
                case BRICK -> {
                    floor = Blocks.STONE_BRICKS.defaultBlockState();
                    wall = (pal % 2 == 0 ? Blocks.BRICKS : Blocks.RED_NETHER_BRICKS).defaultBlockState();
                    trim = Blocks.STONE_BRICKS.defaultBlockState();
                    pillar = Blocks.STONE_BRICKS.defaultBlockState();
                    glass = Blocks.GLASS.defaultBlockState();
                }
                default -> {
                    floor = Blocks.SMOOTH_QUARTZ.defaultBlockState();
                    wall = (pal == 0 ? Blocks.WHITE_CONCRETE : pal == 1 ? Blocks.SMOOTH_SANDSTONE
                            : pal == 2 ? Blocks.LIGHT_GRAY_CONCRETE : Blocks.WHITE_TERRACOTTA).defaultBlockState();
                    trim = (pal == 1 ? Blocks.WHITE_CONCRETE : Blocks.LIGHT_GRAY_CONCRETE).defaultBlockState();
                    pillar = Blocks.SMOOTH_QUARTZ.defaultBlockState();
                    glass = (pal % 2 == 0 ? Blocks.LIGHT_BLUE_STAINED_GLASS : Blocks.GLASS).defaultBlockState();
                }
            }
            awning = switch (pal) {
                case 0 -> Blocks.RED_WOOL.defaultBlockState();
                case 1 -> Blocks.BLUE_WOOL.defaultBlockState();
                case 2 -> Blocks.GREEN_WOOL.defaultBlockState();
                default -> Blocks.ORANGE_WOOL.defaultBlockState();
            };
            int[][] spots = {{5, 5}, {18, 5}, {5, 18}, {18, 18}, {6, 11}};
            for (int k = 0; k < 5; k++) {
                trees[k][0] = spots[k][0] + rng.nextInt(3) - 1;
                trees[k][1] = spots[k][1] + rng.nextInt(3) - 1;
            }
        }

        BlockState block(int lx, int lz, int ly) {
            return switch (style) {
                case PARK -> park(lx, lz, ly);
                case PLAZA -> plaza(lx, lz, ly);
                case PARKING -> parking(lx, lz, ly);
                default -> building(lx, lz, ly);
            };
        }

        // ------------------------------------------------------------------ predios

        private BlockState building(int lx, int lz, int ly) {
            int bx = lx - ox;
            int bz = lz - oz;
            boolean inside = bx >= 0 && bz >= 0 && bx < w && bz < d;
            if (!inside) {
                return outside(lx, lz, ly, bx, bz);
            }
            if (ly == 0) {
                return floor;
            }
            boolean edge = bx == 0 || bz == 0 || bx == w - 1 || bz == d - 1;
            boolean corner = (bx == 0 || bx == w - 1) && (bz == 0 || bz == d - 1);
            if (ly > height + 1) {
                return null;
            }
            if (ly == height + 1) {
                if (edge) {
                    return trim;
                }
                if (style == SKYSCRAPER && bx == w / 2 && bz == d / 2) {
                    return Blocks.IRON_BARS.defaultBlockState();
                }
                return null;
            }
            if (style == SKYSCRAPER && ly > height + 1 && ly <= height + 7 && bx == w / 2 && bz == d / 2) {
                return Blocks.IRON_BARS.defaultBlockState();
            }
            if (ly % 4 == 0) { // laje
                if (bx == 1 && bz == 1) {
                    return LADDER;
                }
                return edge ? trim : floor;
            }
            if (edge) {
                if (bz == 0 && ly <= 2 && Math.abs(bx - w / 2) <= 1) {
                    return null; // porta
                }
                if (corner || bx % 6 == 0 || bz % 6 == 0) {
                    return pillar;
                }
                int fy = ly % 4;
                if (fy == 3) {
                    return style == SKYSCRAPER ? trim : wall;
                }
                if (style == BRICK && (bx + bz) % 3 == 0) {
                    return wall;
                }
                return glass;
            }
            if (bx == 1 && bz == 1) {
                return LADDER;
            }
            if (ly % 4 == 3 && bx == w / 2 && bz == d / 2) {
                return Blocks.SEA_LANTERN.defaultBlockState();
            }
            return null;
        }

        private BlockState outside(int lx, int lz, int ly, int bx, int bz) {
            if (ly == 0) {
                return ((lx / 3 + lz / 3) % 2 == 0) ? PLAZA_A : PLAZA_B;
            }
            if (style == TOWER && ly >= 4 && ly < height && bz < 0 && bz >= -2 && bx >= 3 && bx <= w - 4
                    && (bx / 5) % 2 == 0) {
                if (ly % 4 == 0) {
                    return Blocks.SMOOTH_STONE_SLAB.defaultBlockState();
                }
                if (ly % 4 == 1 && bz == -2) {
                    return Blocks.IRON_BARS.defaultBlockState();
                }
            }
            if (style == SHOP && ly == 3 && bz < 0 && bz >= -2 && bx >= 2 && bx <= w - 3) {
                return awning;
            }
            if (ly == 1 && (lx < 2 || lz < 2 || lx > LOT - 3 || lz > LOT - 3) && hash(lx, lz, salt) % 17 == 0) {
                return LEAVES;
            }
            return null;
        }

        // ------------------------------------------------------------------ parque / praca / estacionamento

        private BlockState treeBlock(int lx, int lz, int ly) {
            for (int[] t : trees) {
                int dx = lx - t[0];
                int dz = lz - t[1];
                if (dx == 0 && dz == 0 && ly >= 1 && ly <= 5) {
                    return Blocks.OAK_LOG.defaultBlockState();
                }
                int dy = ly - 5;
                if (ly >= 3 && ly <= 7 && dx * dx + dy * dy + dz * dz <= 5) {
                    return LEAVES;
                }
            }
            return null;
        }

        private BlockState park(int lx, int lz, int ly) {
            boolean fountain = lx >= 10 && lx <= 13 && lz >= 10 && lz <= 13;
            if (ly == 0) {
                if (fountain) {
                    return PLAZA_A;
                }
                boolean path = Math.abs(lx - 11.5D) <= 1.5D || Math.abs(lz - 11.5D) <= 1.5D;
                return path ? Blocks.DIRT_PATH.defaultBlockState() : Blocks.GRASS_BLOCK.defaultBlockState();
            }
            if (fountain && ly == 1) {
                boolean ring = lx == 10 || lx == 13 || lz == 10 || lz == 13;
                return ring ? Blocks.STONE_BRICK_SLAB.defaultBlockState() : Blocks.WATER.defaultBlockState();
            }
            BlockState tree = treeBlock(lx, lz, ly);
            if (tree != null) {
                return tree;
            }
            if (ly == 1 && hash(lx, lz, salt) % 19 == 0) {
                return (hash(lz, lx, salt) % 2 == 0 ? Blocks.POPPY : Blocks.DANDELION).defaultBlockState();
            }
            return null;
        }

        private BlockState plaza(int lx, int lz, int ly) {
            boolean corner = (lx < 8 || lx > 15) && (lz < 8 || lz > 15) && lx >= 2 && lx <= LOT - 3 && lz >= 2 && lz <= LOT - 3;
            if (ly == 0) {
                return corner ? Blocks.GRASS_BLOCK.defaultBlockState() : ((lx / 2 + lz / 2) % 2 == 0 ? PLAZA_A : PLAZA_B);
            }
            if (lx >= 9 && lx <= 14 && lz >= 9 && lz <= 14) { // estatua central
                if (ly == 1) {
                    return Blocks.SMOOTH_QUARTZ.defaultBlockState();
                }
                if (lx >= 11 && lx <= 12 && lz >= 11 && lz <= 12) {
                    if (ly <= 7) {
                        return Blocks.QUARTZ_BLOCK.defaultBlockState();
                    }
                    if (ly == 8) {
                        return Blocks.GOLD_BLOCK.defaultBlockState();
                    }
                }
                return null;
            }
            if (corner) {
                BlockState tree = treeBlock(lx, lz, ly);
                return tree;
            }
            return null;
        }

        private BlockState parking(int lx, int lz, int ly) {
            if (ly == 0) {
                boolean line = lx >= 2 && lx <= LOT - 3 && ((lz >= 3 && lz <= 9) || (lz >= 14 && lz <= 20)) && (lx - 2) % 5 == 0;
                return line ? LINE : AIR_ASPHALT;
            }
            if (ly == 1 && (lx == 1 || lx == LOT - 2) && (lz == 1 || lz == LOT - 2)) {
                return LEAVES;
            }
            return null;
        }
    }
}
