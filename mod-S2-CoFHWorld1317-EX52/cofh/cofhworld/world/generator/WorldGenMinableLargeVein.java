// 
// Decompiled by Procyon v0.6.0
// 

package cofh.cofhworld.world.generator;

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

public class WorldGenMinableLargeVein extends WorldGen
{
    private final List<WeightedBlock> cluster;
    private final WeightedBlock[] genBlock;
    private final INumberProvider genVeinSize;
    private final boolean sparse;
    private boolean spindly;
    
    public WorldGenMinableLargeVein(final ItemStack ore, final int clusterSize) {
        this(new WeightedBlock(ore), clusterSize);
    }
    
    public WorldGenMinableLargeVein(final WeightedBlock resource, final int clusterSize) {
        this(WorldGen.fabricateList(resource), clusterSize);
    }
    
    public WorldGenMinableLargeVein(final List<WeightedBlock> resource, final int clusterSize) {
        this(resource, clusterSize, Blocks.field_150348_b);
    }
    
    public WorldGenMinableLargeVein(final ItemStack ore, final int clusterSize, final Block block) {
        this(new WeightedBlock(ore, 1), clusterSize, block);
    }
    
    public WorldGenMinableLargeVein(final WeightedBlock resource, final int clusterSize, final Block block) {
        this(WorldGen.fabricateList(resource), clusterSize, block);
    }
    
    public WorldGenMinableLargeVein(final List<WeightedBlock> resource, final int clusterSize, final Block block) {
        this(resource, clusterSize, WorldGen.fabricateList(block));
    }
    
    public WorldGenMinableLargeVein(final List<WeightedBlock> resource, final int clusterSize, final List<WeightedBlock> block) {
        this(resource, clusterSize, block, true);
    }
    
    public WorldGenMinableLargeVein(final List<WeightedBlock> resource, final int clusterSize, final List<WeightedBlock> block, final boolean sparze) {
        this(resource, new ConstantProvider(clusterSize), block, sparze);
    }
    
    public WorldGenMinableLargeVein(final List<WeightedBlock> resource, final INumberProvider clusterSize, final List<WeightedBlock> block, final boolean sparze) {
        this.cluster = resource;
        this.genVeinSize = clusterSize;
        this.genBlock = block.toArray(new WeightedBlock[block.size()]);
        this.sparse = sparze;
    }
    
    public WorldGenMinableLargeVein setSpindly(final boolean spindly) {
        this.spindly = spindly;
        return this;
    }
    
    @Override
    public boolean func_180709_b(final World world, final Random rand, final BlockPos pos) {
        int x = pos.func_177958_n();
        int y = pos.func_177956_o();
        int z = pos.func_177952_p();
        final int veinSize = this.genVeinSize.intValue(world, rand, new INumberProvider.DataHolder(pos));
        final int branchSize = 1 + veinSize / 30;
        final int subBranchSize = 1 + branchSize / 5;
        boolean r = false;
        for (int blocksVein = 0; blocksVein <= veinSize; ++blocksVein) {
            int posX = x;
            int posY = y;
            int posZ = z;
            final int directionChange = rand.nextInt(6);
            int directionX1 = -rand.nextInt(2);
            int directionY1 = -rand.nextInt(2);
            int directionZ1 = -rand.nextInt(2);
            directionX1 += ~directionX1 >>> 31;
            directionY1 += ~directionY1 >>> 31;
            directionZ1 += ~directionZ1 >>> 31;
            for (int blocksBranch = 0; blocksBranch <= branchSize; ++blocksBranch) {
                if (directionChange != 1) {
                    posX += rand.nextInt(2) * directionX1;
                }
                if (directionChange != 2) {
                    posY += rand.nextInt(2) * directionY1;
                }
                if (directionChange != 3) {
                    posZ += rand.nextInt(2) * directionZ1;
                }
                if (rand.nextInt(3) == 0) {
                    int posX2 = posX;
                    int posY2 = posY;
                    int posZ2 = posZ;
                    final int directionChange2 = rand.nextInt(6);
                    int directionX2 = -rand.nextInt(2);
                    int directionY2 = -rand.nextInt(2);
                    int directionZ2 = -rand.nextInt(2);
                    directionX2 += ~directionX2 >>> 31;
                    directionY2 += ~directionY2 >>> 31;
                    directionZ2 += ~directionZ2 >>> 31;
                    for (int blocksSubBranch = 0; blocksSubBranch <= subBranchSize; ++blocksSubBranch) {
                        if (directionChange2 != 0) {
                            posX2 += rand.nextInt(2) * directionX2;
                        }
                        if (directionChange2 != 1) {
                            posY2 += rand.nextInt(2) * directionY2;
                        }
                        if (directionChange2 != 2) {
                            posZ2 += rand.nextInt(2) * directionZ2;
                        }
                        r |= WorldGen.generateBlock(world, rand, posX2, posY2, posZ2, this.genBlock, this.cluster);
                        if (this.sparse) {
                            ++blocksVein;
                            ++blocksBranch;
                        }
                    }
                }
                r |= WorldGen.generateBlock(world, rand, posX, posY, posZ, this.genBlock, this.cluster);
                if (this.spindly) {
                    ++blocksVein;
                }
            }
            x += rand.nextInt(3) - 1;
            y += rand.nextInt(3) - 1;
            z += rand.nextInt(3) - 1;
            if (!this.spindly) {}
        }
        return r;
    }
}
