// 
// Decompiled by Procyon v0.6.0
// 

package cofh.cofhworld.world.generator;

import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.BlockPos;
import java.util.Random;
import net.minecraft.world.World;
import cofh.cofhworld.util.random.WeightedBlock;
import java.util.List;

@Deprecated
public class WorldGenSpike extends WorldGen
{
    private final List<WeightedBlock> cluster;
    private final WeightedBlock[] genBlock;
    public boolean largeSpikes;
    public int largeSpikeChance;
    public int minHeight;
    public int heightVariance;
    public int sizeVariance;
    public int positionVariance;
    public int minLargeSpikeHeightGain;
    public int largeSpikeHeightVariance;
    public int largeSpikeFillerSize;
    
    public WorldGenSpike(final List<WeightedBlock> resource, final List<WeightedBlock> block) {
        this.largeSpikes = true;
        this.largeSpikeChance = 60;
        this.minHeight = 7;
        this.heightVariance = 4;
        this.sizeVariance = 2;
        this.positionVariance = 3;
        this.minLargeSpikeHeightGain = 10;
        this.largeSpikeHeightVariance = 30;
        this.largeSpikeFillerSize = 1;
        this.cluster = resource;
        this.genBlock = block.toArray(new WeightedBlock[block.size()]);
    }
    
    @Override
    public boolean func_180709_b(final World world, final Random rand, final BlockPos pos) {
        int xStart;
        int yStart;
        int zStart;
        for (xStart = pos.func_177958_n(), yStart = pos.func_177956_o(), zStart = pos.func_177952_p(); world.func_175623_d(new BlockPos(xStart, yStart, zStart)) && yStart > 2; --yStart) {}
        if (!WorldGen.canGenerateInBlock(world, xStart, yStart, zStart, this.genBlock)) {
            return false;
        }
        final int originalHeight;
        int height = originalHeight = rand.nextInt(this.heightVariance) + this.minHeight;
        final int size = height / (this.minHeight / 2) + rand.nextInt(this.sizeVariance);
        if (size > 1 && this.positionVariance > 0) {
            yStart += rand.nextInt(this.positionVariance + 1) - 1;
        }
        if (this.largeSpikes && size > 1 && (this.largeSpikeChance <= 0 || rand.nextInt(this.largeSpikeChance) == 0)) {
            height += this.minLargeSpikeHeightGain + rand.nextInt(this.largeSpikeHeightVariance);
        }
        final int offsetHeight = height - originalHeight;
        for (int y = 0; y < height; ++y) {
            float layerSize;
            if (y >= offsetHeight) {
                layerSize = (1.0f - (y - offsetHeight) / (float)originalHeight) * size;
            }
            else {
                layerSize = (float)this.largeSpikeFillerSize;
            }
            for (int width = MathHelper.func_76123_f(layerSize), x = -width; x <= width; ++x) {
                final float xDist = MathHelper.func_76130_a(x) - 0.25f;
                for (int z = -width; z <= width; ++z) {
                    final float zDist = MathHelper.func_76130_a(z) - 0.25f;
                    if (((x == 0 && z == 0) || xDist * xDist + zDist * zDist <= layerSize * layerSize) && ((x != -width && x != width && z != -width && z != width) || rand.nextFloat() <= 0.75f)) {
                        WorldGen.generateBlock(world, rand, xStart + x, yStart + y, zStart + z, this.genBlock, this.cluster);
                        if (y != 0 && width > 1) {
                            WorldGen.generateBlock(world, rand, xStart + x, yStart - y + offsetHeight, zStart + z, this.genBlock, this.cluster);
                        }
                    }
                }
            }
        }
        return true;
    }
}
