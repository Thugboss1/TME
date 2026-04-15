// 
// Decompiled by Procyon v0.6.0
// 

package cofh.cofhworld.world.distribution;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import java.util.Random;
import cofh.cofhworld.data.numbers.INumberProvider;
import net.minecraft.world.gen.feature.WorldGenerator;

public class DistributionUniform extends Distribution
{
    private final WorldGenerator worldGen;
    private final INumberProvider count;
    private final INumberProvider minY;
    private final INumberProvider maxY;
    
    public DistributionUniform(final String name, final WorldGenerator worldGen, final INumberProvider count, final INumberProvider minY, final INumberProvider maxY, final boolean regen) {
        super(name, regen);
        this.worldGen = worldGen;
        this.count = count;
        this.minY = minY;
        this.maxY = maxY;
    }
    
    @Override
    public boolean generateFeature(final Random random, final int blockX, final int blockZ, final World world) {
        final BlockPos pos = new BlockPos(blockX, 64, blockZ);
        final INumberProvider.DataHolder data = new INumberProvider.DataHolder(pos);
        final int count = this.count.intValue(world, random, data);
        final int minY = Math.max(this.minY.intValue(world, random, data), 0);
        final int maxY = this.maxY.intValue(world, random, data);
        if (minY > maxY) {
            return false;
        }
        this.worldGen.func_175904_e();
        boolean generated = false;
        for (int i = 0; i < count; ++i) {
            final int x = blockX + random.nextInt(16);
            final int y = minY + ((minY != maxY) ? random.nextInt(maxY - minY) : 0);
            final int z = blockZ + random.nextInt(16);
            if (this.canGenerateInBiome(world, x, z, random)) {
                generated |= this.worldGen.func_180709_b(world, random, new BlockPos(x, y, z));
            }
        }
        return generated;
    }
}
