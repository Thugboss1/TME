// 
// Decompiled by Procyon v0.6.0
// 

package cofh.cofhworld.world.generator;

import net.minecraft.util.math.BlockPos;
import java.util.Random;
import net.minecraft.world.World;
import cofh.cofhworld.util.random.WeightedBlock;
import java.util.List;

@Deprecated
public class WorldGenBoulder extends WorldGen
{
    private final List<WeightedBlock> cluster;
    private final WeightedBlock[] genBlock;
    private final int size;
    public int sizeVariance;
    public int clusters;
    public int clusterVariance;
    public boolean hollow;
    public float hollowAmt;
    public float hollowVar;
    
    public WorldGenBoulder(final List<WeightedBlock> resource, final int minSize, final List<WeightedBlock> block) {
        this.sizeVariance = 2;
        this.clusters = 3;
        this.clusterVariance = 0;
        this.hollow = false;
        this.hollowAmt = 0.1665f;
        this.hollowVar = 0.0f;
        this.cluster = resource;
        this.size = minSize;
        this.genBlock = block.toArray(new WeightedBlock[block.size()]);
    }
    
    @Override
    public boolean func_180709_b(final World world, final Random rand, final BlockPos pos) {
        int xCenter = pos.func_177958_n();
        int yCenter = pos.func_177956_o();
        int zCenter = pos.func_177952_p();
        final int minSize = this.size;
        final int var = this.sizeVariance;
        boolean r = false;
        int i = (this.clusterVariance > 0) ? (this.clusters + rand.nextInt(this.clusterVariance + 1)) : this.clusters;
        while (i-- > 0) {
            while (yCenter > minSize && world.func_175623_d(new BlockPos(xCenter, yCenter - 1, zCenter))) {
                --yCenter;
            }
            if (yCenter <= minSize + var + 1) {
                return false;
            }
            if (WorldGen.canGenerateInBlock(world, xCenter, yCenter - 1, zCenter, this.genBlock)) {
                final int xWidth = minSize + ((var > 1) ? rand.nextInt(var) : 0);
                final int yWidth = minSize + ((var > 1) ? rand.nextInt(var) : 0);
                final int zWidth = minSize + ((var > 1) ? rand.nextInt(var) : 0);
                float maxDist = (xWidth + yWidth + zWidth) * 0.333f + 0.5f;
                maxDist *= maxDist;
                float minDist = this.hollow ? ((xWidth + yWidth + zWidth) * (this.hollowAmt * (1.0f - rand.nextFloat() * this.hollowVar))) : 0.0f;
                minDist *= minDist;
                for (int x = -xWidth; x <= xWidth; ++x) {
                    final int xDist = x * x;
                    for (int z = -zWidth; z <= zWidth; ++z) {
                        final int xzDist = xDist + z * z;
                        for (int y = -yWidth; y <= yWidth; ++y) {
                            final int dist = xzDist + y * y;
                            if (dist <= maxDist) {
                                if (dist >= minDist) {
                                    r |= WorldGen.generateBlock(world, rand, xCenter + x, yCenter + y, zCenter + z, this.cluster);
                                }
                                else {
                                    r |= world.func_175698_g(new BlockPos(xCenter + x, yCenter + y, zCenter + z));
                                }
                            }
                        }
                    }
                }
            }
            xCenter += rand.nextInt(var + minSize * 2) - (minSize + var / 2);
            zCenter += rand.nextInt(var + minSize * 2) - (minSize + var / 2);
            yCenter += rand.nextInt((var + 1) * 3) - (var + 1);
        }
        return r;
    }
}
