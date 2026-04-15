// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.world;

import com.brandon3055.brandonscore.handlers.IProcess;
import com.brandon3055.draconicevolution.entity.EntityGuardianCrystal;
import net.minecraft.block.Block;
import com.brandon3055.draconicevolution.blocks.DraconiumOre;
import com.brandon3055.brandonscore.utils.Utils;
import net.minecraft.entity.Entity;
import com.brandon3055.draconicevolution.entity.EntityChaosGuardian;
import com.brandon3055.draconicevolution.blocks.tileentity.TileChaosCrystal;
import com.brandon3055.brandonscore.registry.ModFeatureParser;
import net.minecraft.init.Blocks;
import com.brandon3055.draconicevolution.DEFeatures;
import net.minecraft.util.math.BlockPos;
import com.brandon3055.brandonscore.utils.SimplexNoise;
import com.brandon3055.draconicevolution.DEConfig;
import java.util.Random;
import com.brandon3055.brandonscore.lib.PairXZ;
import net.minecraft.world.World;

public class ChaosWorldGenHandler
{
    public static void generateChunk(final World world, final int chunkX, final int chunkZ, final PairXZ<Integer, Integer> islandCenter, final Random random) {
        final PairXZ<Integer, Integer> closestSpawn = (islandCenter == null) ? getClosestChaosSpawn(chunkX, chunkZ) : islandCenter;
        if ((int)closestSpawn.x == 0 && (int)closestSpawn.z == 0) {
            return;
        }
        final int posX = chunkX * 16;
        final int posZ = chunkZ * 16;
        final int copyStartDistance = 180;
        if (Math.abs(posX - (int)closestSpawn.x) > copyStartDistance || Math.abs(posZ - (int)closestSpawn.z) > copyStartDistance) {
            return;
        }
        if ((int)closestSpawn.x > posX && (int)closestSpawn.x <= posX + 16 && (int)closestSpawn.z > posZ && (int)closestSpawn.z <= posZ + 16) {
            generateStructures(world, closestSpawn, random);
        }
        if (!DEConfig.chaosIslandVoidMode) {
            for (int trueX = posX; trueX < posX + 16; ++trueX) {
                for (int y = 0; y < 255; ++y) {
                    for (int trueZ = posZ; trueZ < posZ + 16; ++trueZ) {
                        final int x = trueX - (int)closestSpawn.x;
                        final int z = trueZ - (int)closestSpawn.z;
                        final int size = 80;
                        final double dist = Math.sqrt(x * x + (y - 16) * (y - 16) + z * z);
                        final double xd = x / (double)size;
                        final double yd = y / 32.0;
                        final double zd = z / (double)size;
                        double centerFalloff = 1.0 / (dist * 0.05);
                        if (centerFalloff < 0.0) {
                            centerFalloff = 0.0;
                        }
                        double plateauFalloff;
                        if (yd < 0.4) {
                            plateauFalloff = yd * 2.5;
                        }
                        else if (yd <= 0.6) {
                            plateauFalloff = 1.0;
                        }
                        else if (yd > 0.6 && yd < 1.0) {
                            plateauFalloff = 1.0 - (yd - 0.6) * 2.5;
                        }
                        else {
                            plateauFalloff = 0.0;
                        }
                        if (plateauFalloff != 0.0) {
                            if (centerFalloff != 0.0) {
                                double heightMapFalloff = 0.0;
                                for (int octave = 1; octave < 5; ++octave) {
                                    heightMapFalloff += (SimplexNoise.noise(xd * octave + (int)closestSpawn.x, zd * octave + (int)closestSpawn.z) + 1.0) * 0.5 * 0.01 * (octave * 10.0 * 1.0 - dist * 0.001);
                                }
                                if (heightMapFalloff <= 0.0) {
                                    heightMapFalloff = 0.0;
                                }
                                heightMapFalloff += (0.5 - Math.abs(yd - 0.5)) * 0.15;
                                if (heightMapFalloff != 0.0) {
                                    final double density = centerFalloff * plateauFalloff * heightMapFalloff;
                                    final BlockPos pos = new BlockPos(x + (int)closestSpawn.x, y + 64 + DEConfig.chaosIslandYOffset, z + (int)closestSpawn.z);
                                    if (density > 0.1 && world.func_175623_d(pos) && world.func_180495_p(pos).func_177230_c() != DEFeatures.chaosShardAtmos) {
                                        world.func_175656_a(pos, (dist > 60.0 || dist > random.nextInt(60)) ? Blocks.field_150377_bs.func_176223_P() : Blocks.field_150343_Z.func_176223_P());
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
    
    public static void generateStructures(final World world, final PairXZ<Integer, Integer> islandCenter, final Random random) {
        final int outerRadius = 330;
        final int shardY = 80 + DEConfig.chaosIslandYOffset;
        final int coreHeight = 10;
        final int coreWidth = 20;
        for (int y = shardY - coreHeight; y <= shardY + coreHeight; ++y) {
            final int h = Math.abs(y - shardY);
            final int inRadius = h - 3;
            final double yp = (coreHeight - h) / (double)coreHeight;
            int outRadius = (int)(yp * coreWidth);
            outRadius -= outRadius * outRadius / 100;
            genCoreSlice(world, (int)islandCenter.x, y, (int)islandCenter.z, inRadius, shardY, coreWidth, true, random);
            genCoreSlice(world, (int)islandCenter.x, y, (int)islandCenter.z, outRadius, shardY, coreWidth, false, random);
        }
        final BlockPos center = new BlockPos((int)islandCenter.x, shardY, (int)islandCenter.z);
        if (ModFeatureParser.isEnabled((Object)DEFeatures.chaosCrystal)) {
            world.func_175656_a(center, DEFeatures.chaosCrystal.func_176223_P());
            final TileChaosCrystal tileChaosShard = (TileChaosCrystal)world.func_175625_s(center);
            tileChaosShard.setLockPos();
        }
        final EntityChaosGuardian guardian = new EntityChaosGuardian(world);
        guardian.func_70107_b((double)(int)islandCenter.x, (double)shardY, (double)(int)islandCenter.z);
        guardian.homeY = shardY;
        world.func_72838_d((Entity)guardian);
        final int rings = 4;
        final int width = 20;
        final int spacing = 8;
        for (int x = (int)islandCenter.x - outerRadius; x <= (int)islandCenter.x + outerRadius; ++x) {
            for (int z = (int)islandCenter.z - outerRadius; z <= (int)islandCenter.z + outerRadius; ++z) {
                final int dist = (int)Utils.getDistanceAtoB((double)x, (double)z, (double)(int)islandCenter.x, (double)(int)islandCenter.z);
                for (int i = 0; i < rings; ++i) {
                    if (dist < outerRadius - (width + spacing) * i && dist >= outerRadius - width - (width + spacing) * i) {
                        final int y2 = 90 + (int)(((int)islandCenter.x - x) * 0.1) + (random.nextInt(10) - 5);
                        final BlockPos pos = new BlockPos(x, y2 + DEConfig.chaosIslandYOffset, z);
                        if (0.1f > random.nextFloat()) {
                            world.func_175656_a(pos, Blocks.field_150377_bs.func_176223_P());
                        }
                        if (0.001f > random.nextFloat() && !DEConfig.disableOreSpawnEnd) {
                            world.func_175656_a(pos, DraconiumOre.getEnd());
                        }
                    }
                }
            }
        }
        generateObelisks(world, islandCenter, random);
    }
    
    public static void genCoreSlice(final World world, final int xi, final int yi, final int zi, final int ringRadius, final int yc, final int coreRadious, final boolean fillIn, final Random rand) {
        if (DEConfig.chaosIslandVoidMode) {
            return;
        }
        for (int x = xi - coreRadious; x <= xi + coreRadious; ++x) {
            for (int z = zi - coreRadious; z <= zi + coreRadious; ++z) {
                final double dist = Utils.getDistanceAtoB((double)x, (double)yi, (double)z, (double)xi, (double)yc, (double)zi);
                final double oRad = coreRadious - Math.abs(yc - yi) * Math.abs(yc - yi) / 10;
                if (dist <= oRad - 3.0 || rand.nextDouble() * 3.0 >= dist - (oRad - 3.0)) {
                    if (fillIn && (int)Utils.getDistanceAtoB((double)x, (double)z, (double)xi, (double)zi) <= ringRadius) {
                        if ((int)dist < 9) {
                            world.func_175656_a(new BlockPos(x, yi, z), DEFeatures.infusedObsidian.func_176223_P());
                        }
                        else {
                            world.func_175656_a(new BlockPos(x, yi, z), Blocks.field_150343_Z.func_176223_P());
                        }
                    }
                    else if (!fillIn && (int)Utils.getDistanceAtoB((double)x, (double)z, (double)xi, (double)zi) >= ringRadius) {
                        world.func_175656_a(new BlockPos(x, yi, z), Blocks.field_150343_Z.func_176223_P());
                    }
                    else if (!fillIn && (int)Utils.getDistanceAtoB((double)x, (double)z, (double)xi, (double)zi) <= ringRadius) {
                        final Block b = world.func_180495_p(new BlockPos(x, yi, z)).func_177230_c();
                        if (b == Blocks.field_150350_a || b == Blocks.field_150377_bs || b == Blocks.field_150343_Z) {
                            world.func_175656_a(new BlockPos(x, yi, z), DEFeatures.chaosShardAtmos.func_176223_P());
                        }
                    }
                }
            }
        }
    }
    
    public static PairXZ<Integer, Integer> getClosestChaosSpawn(final int chunkX, final int chunkZ) {
        return (PairXZ<Integer, Integer>)new PairXZ((Object)Utils.getNearestMultiple(chunkX * 16, DEConfig.chaosIslandSeparation), (Object)Utils.getNearestMultiple(chunkZ * 16, DEConfig.chaosIslandSeparation));
    }
    
    private static void generateObelisks(final World world, final PairXZ<Integer, Integer> islandCenter, final Random rand) {
        for (int i = 0; i < 7; ++i) {
            final double rotation = i * 0.9;
            final int sX = (int)islandCenter.x + (int)(Math.sin(rotation) * 45.0);
            final int sZ = (int)islandCenter.z + (int)(Math.cos(rotation) * 45.0);
            generateObelisk(world, sX, 90 + DEConfig.chaosIslandYOffset, sZ, false, rand);
        }
        for (int i = 0; i < 14; ++i) {
            final double rotation = i * 0.45;
            final int sX = (int)islandCenter.x + (int)(Math.sin(rotation) * 90.0);
            final int sZ = (int)islandCenter.z + (int)(Math.cos(rotation) * 90.0);
            generateObelisk(world, sX, 90 + DEConfig.chaosIslandYOffset, sZ, true, rand);
        }
    }
    
    private static void generateObelisk(final World world, final int x1, final int y1, final int z1, final boolean outer, final Random rand) {
        if (!outer) {
            world.func_175656_a(new BlockPos(x1, y1 + 20, z1), DEFeatures.infusedObsidian.func_176223_P());
            if (!world.field_72995_K) {
                final EntityGuardianCrystal crystal = new EntityGuardianCrystal(world);
                crystal.func_70107_b(x1 + 0.5, (double)(y1 + 21), z1 + 0.5);
                world.func_72838_d((Entity)crystal);
            }
            if (DEConfig.chaosIslandVoidMode) {
                return;
            }
            for (int y2 = y1; y2 < y1 + 20; ++y2) {
                world.func_175656_a(new BlockPos(x1, y2, z1), Blocks.field_150343_Z.func_176223_P());
                world.func_175656_a(new BlockPos(x1 + 1, y2, z1), Blocks.field_150343_Z.func_176223_P());
                world.func_175656_a(new BlockPos(x1 - 1, y2, z1), Blocks.field_150343_Z.func_176223_P());
                world.func_175656_a(new BlockPos(x1, y2, z1 + 1), Blocks.field_150343_Z.func_176223_P());
                world.func_175656_a(new BlockPos(x1, y2, z1 - 1), Blocks.field_150343_Z.func_176223_P());
                world.func_175656_a(new BlockPos(x1 + 1, y2, z1 + 1), Blocks.field_150343_Z.func_176223_P());
                world.func_175656_a(new BlockPos(x1 - 1, y2, z1 - 1), Blocks.field_150343_Z.func_176223_P());
                world.func_175656_a(new BlockPos(x1 + 1, y2, z1 - 1), Blocks.field_150343_Z.func_176223_P());
                world.func_175656_a(new BlockPos(x1 - 1, y2, z1 + 1), Blocks.field_150343_Z.func_176223_P());
            }
        }
        else {
            world.func_175656_a(new BlockPos(x1, y1 + 40, z1), DEFeatures.infusedObsidian.func_176223_P());
            if (!world.field_72995_K) {
                final EntityGuardianCrystal crystal = new EntityGuardianCrystal(world);
                crystal.func_70107_b(x1 + 0.5, (double)(y1 + 41), z1 + 0.5);
                world.func_72838_d((Entity)crystal);
            }
            if (DEConfig.chaosIslandVoidMode) {
                return;
            }
            int diff = 0;
            for (int y3 = y1 + 20; y3 < y1 + 40; ++y3) {
                final double pct = ++diff / 25.0;
                for (int r = 3, x2 = x1 - r; x2 <= x1 + r; ++x2) {
                    for (int z2 = z1 - r; z2 <= z1 + r; ++z2) {
                        if (Utils.getDistanceAtoB((double)x2, (double)z2, (double)x1, (double)z1) <= r && pct > rand.nextDouble()) {
                            world.func_175656_a(new BlockPos(x2, y3, z2), Blocks.field_150343_Z.func_176223_P());
                        }
                    }
                }
            }
            final int cageS = 2;
            for (int x3 = x1 - cageS; x3 <= x1 + cageS; ++x3) {
                for (int y4 = y1 - cageS; y4 <= y1 + cageS; ++y4) {
                    if (0.8f > rand.nextFloat()) {
                        world.func_175656_a(new BlockPos(x3, y4 + 41, z1 + cageS), Blocks.field_150411_aY.func_176223_P());
                    }
                    if (0.8f > rand.nextFloat()) {
                        world.func_175656_a(new BlockPos(x3, y4 + 41, z1 - cageS), Blocks.field_150411_aY.func_176223_P());
                    }
                }
            }
            for (int z3 = z1 - cageS; z3 <= z1 + cageS; ++z3) {
                for (int y4 = y1 - cageS; y4 <= y1 + cageS; ++y4) {
                    if (0.8f > rand.nextFloat()) {
                        world.func_175656_a(new BlockPos(x1 + cageS, y4 + 41, z3), Blocks.field_150411_aY.func_176223_P());
                    }
                    if (0.8f > rand.nextFloat()) {
                        world.func_175656_a(new BlockPos(x1 - cageS, y4 + 41, z3), Blocks.field_150411_aY.func_176223_P());
                    }
                }
            }
            for (int z3 = z1 - cageS; z3 <= z1 + cageS; ++z3) {
                for (int x4 = x1 - cageS; x4 <= x1 + cageS; ++x4) {
                    if (0.8f > rand.nextFloat()) {
                        world.func_175656_a(new BlockPos(x4, y1 + 44, z3), Blocks.field_150333_U.func_176223_P());
                    }
                }
            }
        }
    }
    
    public static class CrystalRemover implements IProcess
    {
        private boolean dead;
        private Entity entity;
        private int delay;
        
        public CrystalRemover(final Entity entity) {
            this.dead = false;
            this.delay = 2;
            this.entity = entity;
        }
        
        public void updateProcess() {
            if (this.delay > 0) {
                --this.delay;
            }
            else {
                boolean flag = true;
                int y = (int)this.entity.field_70163_u - 1;
                while (flag) {
                    flag = false;
                    for (int x = (int)Math.floor(this.entity.field_70165_t) - 4; x <= (int)Math.floor(this.entity.field_70165_t) + 4; ++x) {
                        for (int z = (int)Math.floor(this.entity.field_70161_v) - 4; z <= (int)Math.floor(this.entity.field_70161_v) + 4; ++z) {
                            final Block block = this.entity.field_70170_p.func_180495_p(new BlockPos(x, y, z)).func_177230_c();
                            if (block == Blocks.field_150357_h || block == Blocks.field_150343_Z) {
                                flag = true;
                                this.entity.field_70170_p.func_175698_g(new BlockPos(x, y, z));
                            }
                        }
                    }
                    if (flag) {
                        --y;
                    }
                }
                this.entity.func_70106_y();
                this.dead = true;
            }
        }
        
        public boolean isDead() {
            return this.dead;
        }
    }
}
