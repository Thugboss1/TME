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
public class WorldGenStalactite extends WorldGenStalagmite
{
    public WorldGenStalactite(final List<WeightedBlock> resource, final List<WeightedBlock> block, final List<WeightedBlock> gblock) {
        super(resource, block, gblock);
    }
    
    @Override
    public boolean func_180709_b(final World world, final Random rand, final BlockPos pos) {
        final int xStart = pos.func_177958_n();
        int yStart = pos.func_177956_o();
        final int zStart = pos.func_177952_p();
        for (int end = world.func_72940_L(); world.func_175623_d(new BlockPos(xStart, yStart, zStart)) && yStart < end; ++yStart) {}
        if (!WorldGen.canGenerateInBlock(world, xStart, yStart--, zStart, this.baseBlock)) {
            return false;
        }
        final int maxHeight = rand.nextInt(this.heightVariance) + this.minHeight;
        final int size = (this.genSize > 0) ? this.genSize : (maxHeight / this.heightMod + rand.nextInt(this.sizeVariance));
        boolean r = false;
        for (int x = -size; x <= size; ++x) {
            for (int z = -size; z <= size; ++z) {
                if (WorldGen.canGenerateInBlock(world, xStart + x, yStart + 1, zStart + z, this.baseBlock)) {
                    for (int height = this.getHeight(x, z, size, rand, maxHeight), y = 0; y < height; ++y) {
                        r |= WorldGen.generateBlock(world, rand, xStart + x, yStart - y, zStart + z, this.genBlock, this.cluster);
                    }
                }
            }
        }
        return r;
    }
}
