// 
// Decompiled by Procyon v0.6.0
// 

package cofh.cofhworld.world.generator;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import java.util.Random;
import cofh.cofhworld.util.random.WeightedBlock;
import java.util.List;

@Deprecated
public class WorldGenStalagmite extends WorldGen
{
    protected final List<WeightedBlock> cluster;
    protected final WeightedBlock[] baseBlock;
    protected final WeightedBlock[] genBlock;
    public int minHeight;
    public int heightVariance;
    public int sizeVariance;
    public int heightMod;
    public int genSize;
    public boolean smooth;
    public boolean fat;
    public boolean altSinc;
    
    public WorldGenStalagmite(final List<WeightedBlock> resource, final List<WeightedBlock> block, final List<WeightedBlock> gblock) {
        this.minHeight = 7;
        this.heightVariance = 4;
        this.sizeVariance = 2;
        this.heightMod = 5;
        this.genSize = 0;
        this.smooth = false;
        this.fat = true;
        this.altSinc = false;
        this.cluster = resource;
        this.baseBlock = block.toArray(new WeightedBlock[block.size()]);
        this.genBlock = gblock.toArray(new WeightedBlock[gblock.size()]);
    }
    
    protected int getHeight(final int x, final int z, final int size, final Random rand, final int height) {
        if (this.smooth) {
            if ((x * x + z * z) * 4 >= size * size * 5) {
                return 0;
            }
            final double lim = (this.altSinc ? 600.0f : ((this.fat ? 1.0f : 0.5f) * 400.0f)) / size;
            final double pi = 3.141592653589793;
            double r = Math.sqrt((r = x * lim / 3.141592653589793) * r + (r = z * lim / 3.141592653589793) * r) * 3.141592653589793 / 180.0;
            if (this.altSinc && r < 1.0) {
                r = Math.sqrt(size * 2 * lim / 3.141592653589793) * 3.141592653589793 / 180.0;
            }
            if (r == 0.0) {
                return height;
            }
            if (!this.altSinc) {
                return (int)Math.round(height * (this.fat ? (Math.sin(r) / r) : (Math.sin(r *= 3.141592653589793) / r)));
            }
            final double sinc = Math.sin(r) / r;
            return (int)Math.round(height * (sinc * 2.0 + Math.sin(r *= 12.566370614359172) / r) / 2.0 + rand.nextGaussian() * 0.75);
        }
        else {
            final int absx = (x < 0) ? (-x) : x;
            final int absz = (z < 0) ? (-z) : z;
            final int dist = this.fat ? ((absx < absz) ? (absz + absx / 2) : (absx + absz / 2)) : (absx + absz);
            if (dist == 0) {
                return height;
            }
            final int v = 1 + height / dist;
            return (v > 1) ? rand.nextInt(v) : 0;
        }
    }
    
    @Override
    public boolean func_180709_b(final World world, final Random rand, final BlockPos pos) {
        int xStart;
        int yStart;
        int zStart;
        for (xStart = pos.func_177958_n(), yStart = pos.func_177956_o(), zStart = pos.func_177952_p(); world.func_175623_d(new BlockPos(xStart, yStart, zStart)) && yStart > 0; --yStart) {}
        if (!WorldGen.canGenerateInBlock(world, xStart, yStart++, zStart, this.baseBlock)) {
            return false;
        }
        final int maxHeight = ((this.heightVariance > 0) ? rand.nextInt(this.heightVariance) : 0) + this.minHeight;
        int size = (this.genSize > 0) ? this.genSize : (maxHeight / this.heightMod);
        if (this.sizeVariance > 0) {
            size += rand.nextInt(this.sizeVariance);
        }
        boolean r = false;
        for (int x = -size; x <= size; ++x) {
            for (int z = -size; z <= size; ++z) {
                if (WorldGen.canGenerateInBlock(world, xStart + x, yStart - 1, zStart + z, this.baseBlock)) {
                    for (int height = this.getHeight(x, z, size, rand, maxHeight), y = 0; y < height; ++y) {
                        r |= WorldGen.generateBlock(world, rand, xStart + x, yStart + y, zStart + z, this.genBlock, this.cluster);
                    }
                }
            }
        }
        return r;
    }
}
