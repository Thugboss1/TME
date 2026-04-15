// 
// Decompiled by Procyon v0.6.0
// 

package cofh.cofhworld.world.distribution;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import java.util.Random;
import cofh.cofhworld.data.numbers.INumberProvider;
import net.minecraft.world.gen.feature.WorldGenerator;

public class DistributionLargeVein extends Distribution
{
    private final WorldGenerator worldGen;
    private final INumberProvider count;
    private final INumberProvider minY;
    private INumberProvider veinHeight;
    private INumberProvider veinDiameter;
    private INumberProvider verticalDensity;
    private INumberProvider horizontalDensity;
    
    public DistributionLargeVein(final String name, final WorldGenerator worldGen, final INumberProvider count, final INumberProvider minY, final boolean regen, final INumberProvider height, final INumberProvider diameter, final INumberProvider vDensity, final INumberProvider hDensity) {
        super(name, regen);
        this.worldGen = worldGen;
        this.count = count;
        this.minY = minY;
        this.veinHeight = height;
        this.veinDiameter = diameter;
        this.verticalDensity = vDensity;
        this.horizontalDensity = hDensity;
    }
    
    public int getDensity(final Random rand, final int oreDistance, float oreDensity) {
        oreDensity = oreDensity * 0.01f * (oreDistance >> 1);
        int i = (int)oreDensity;
        if (i == 0) {
            ++i;
        }
        final int rnd = oreDistance / i;
        int r = 0;
        while (i > 0) {
            r += rand.nextInt(rnd);
            --i;
        }
        return r;
    }
    
    @Override
    public boolean generateFeature(final Random random, final int blockX, final int blockZ, final World world) {
        final BlockPos pos = new BlockPos(blockX, 64, blockZ);
        final INumberProvider.DataHolder data = new INumberProvider.DataHolder(pos);
        final int veinDiameter = this.veinDiameter.intValue(world, random, data);
        final int horizontalDensity = this.horizontalDensity.intValue(world, random, data);
        final int veinHeight = this.veinHeight.intValue(world, random, data);
        final int verticalDensity = this.verticalDensity.intValue(world, random, data);
        final int blockY = this.minY.intValue(world, random, data);
        final int count = this.count.intValue(world, random, data);
        final Random dRand = new Random(world.func_72905_C());
        final long l = dRand.nextLong() / 2L * 2L + 1L;
        final long l2 = dRand.nextLong() / 2L * 2L + 1L;
        dRand.setSeed((blockX >> 4) * l + (blockZ >> 4) * l2 ^ world.func_72905_C());
        this.worldGen.func_175904_e();
        boolean generated = false;
        int i = count;
        while (i-- > 0) {
            final int x = blockX + this.getDensity(dRand, veinDiameter, (float)horizontalDensity);
            final int y = blockY + this.getDensity(dRand, veinHeight, (float)verticalDensity);
            final int z = blockZ + this.getDensity(dRand, veinDiameter, (float)horizontalDensity);
            if (!this.canGenerateInBiome(world, x, z, random)) {
                continue;
            }
            generated |= this.worldGen.func_180709_b(world, random, new BlockPos(x, y, z));
        }
        return generated;
    }
}
