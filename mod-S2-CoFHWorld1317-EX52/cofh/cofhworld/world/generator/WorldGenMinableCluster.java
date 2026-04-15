// 
// Decompiled by Procyon v0.6.0
// 

package cofh.cofhworld.world.generator;

import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.BlockPos;
import java.util.Random;
import net.minecraft.world.World;
import cofh.cofhworld.data.numbers.ConstantProvider;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import cofh.cofhworld.data.numbers.INumberProvider;
import cofh.cofhworld.util.random.WeightedBlock;
import java.util.List;

public class WorldGenMinableCluster extends WorldGen
{
    private final List<WeightedBlock> cluster;
    private final INumberProvider genClusterSize;
    private final WeightedBlock[] genBlock;
    
    public WorldGenMinableCluster(final ItemStack ore, final int clusterSize) {
        this(new WeightedBlock(ore), clusterSize);
    }
    
    public WorldGenMinableCluster(final WeightedBlock resource, final int clusterSize) {
        this(WorldGen.fabricateList(resource), clusterSize);
    }
    
    public WorldGenMinableCluster(final List<WeightedBlock> resource, final int clusterSize) {
        this(resource, clusterSize, Blocks.field_150348_b);
    }
    
    public WorldGenMinableCluster(final ItemStack ore, final int clusterSize, final Block block) {
        this(new WeightedBlock(ore, 1), clusterSize, block);
    }
    
    public WorldGenMinableCluster(final WeightedBlock resource, final int clusterSize, final Block block) {
        this(WorldGen.fabricateList(resource), clusterSize, block);
    }
    
    public WorldGenMinableCluster(final List<WeightedBlock> resource, final int clusterSize, final Block block) {
        this(resource, clusterSize, WorldGen.fabricateList(block));
    }
    
    public WorldGenMinableCluster(final List<WeightedBlock> resource, final int clusterSize, final List<WeightedBlock> block) {
        this(resource, new ConstantProvider(clusterSize), block);
    }
    
    public WorldGenMinableCluster(final List<WeightedBlock> resource, final INumberProvider clusterSize, final List<WeightedBlock> block) {
        this.cluster = resource;
        this.genClusterSize = clusterSize;
        this.genBlock = block.toArray(new WeightedBlock[block.size()]);
    }
    
    @Override
    public boolean func_180709_b(final World world, final Random rand, final BlockPos pos) {
        final int x = pos.func_177958_n();
        final int y = pos.func_177956_o();
        final int z = pos.func_177952_p();
        final int blocks = MathHelper.func_76125_a(this.genClusterSize.intValue(world, rand, new INumberProvider.DataHolder(pos)), 1, 42);
        if (blocks < 4) {
            return this.generateTiny(world, rand, blocks, x, y, z);
        }
        final float f = rand.nextFloat() * 3.1415927f;
        final float xMin = x + MathHelper.func_76126_a(f) * blocks / 8.0f;
        float xMax = x - MathHelper.func_76126_a(f) * blocks / 8.0f;
        final float zMin = z + MathHelper.func_76134_b(f) * blocks / 8.0f;
        float zMax = z - MathHelper.func_76134_b(f) * blocks / 8.0f;
        final float yMin = (float)(y + rand.nextInt(3) - 2);
        float yMax = (float)(y + rand.nextInt(3) - 2);
        xMax -= xMin;
        yMax -= yMin;
        zMax -= zMin;
        boolean r = false;
        for (int i = 0; i <= blocks; ++i) {
            final float xCenter = xMin + xMax * i / blocks;
            final float yCenter = yMin + yMax * i / blocks;
            final float zCenter = zMin + zMax * i / blocks;
            final float size = (float)rand.nextDouble() * blocks / 16.0f;
            final float hMod = ((MathHelper.func_76126_a(i * 3.1415927f / blocks) + 1.0f) * size + 1.0f) * 0.5f;
            final float vMod = ((MathHelper.func_76126_a(i * 3.1415927f / blocks) + 1.0f) * size + 1.0f) * 0.5f;
            final int xStart = MathHelper.func_76141_d(xCenter - hMod);
            final int yStart = MathHelper.func_76141_d(yCenter - vMod);
            final int zStart = MathHelper.func_76141_d(zCenter - hMod);
            final int xStop = MathHelper.func_76141_d(xCenter + hMod);
            final int yStop = MathHelper.func_76141_d(yCenter + vMod);
            final int zStop = MathHelper.func_76141_d(zCenter + hMod);
            for (int blockX = xStart; blockX <= xStop; ++blockX) {
                float xDistSq = (blockX + 0.5f - xCenter) / hMod;
                xDistSq *= xDistSq;
                if (xDistSq < 1.0f) {
                    for (int blockY = yStart; blockY <= yStop; ++blockY) {
                        float yDistSq = (blockY + 0.5f - yCenter) / vMod;
                        yDistSq *= yDistSq;
                        final float xyDistSq = yDistSq + xDistSq;
                        if (xyDistSq < 1.0f) {
                            for (int blockZ = zStart; blockZ <= zStop; ++blockZ) {
                                float zDistSq = (blockZ + 0.5f - zCenter) / hMod;
                                zDistSq *= zDistSq;
                                if (zDistSq + xyDistSq < 1.0f) {
                                    r |= WorldGen.generateBlock(world, rand, blockX, blockY, blockZ, this.genBlock, this.cluster);
                                }
                            }
                        }
                    }
                }
            }
        }
        return r;
    }
    
    public boolean generateTiny(final World world, final Random random, final int clusterSize, final int x, final int y, final int z) {
        boolean r = WorldGen.generateBlock(world, random, x, y, z, this.genBlock, this.cluster);
        for (int i = 1; i < clusterSize; ++i) {
            final int d0 = x + random.nextInt(2);
            final int d2 = y + random.nextInt(2);
            final int d3 = z + random.nextInt(2);
            r |= WorldGen.generateBlock(world, random, d0, d2, d3, this.genBlock, this.cluster);
        }
        return r;
    }
}
