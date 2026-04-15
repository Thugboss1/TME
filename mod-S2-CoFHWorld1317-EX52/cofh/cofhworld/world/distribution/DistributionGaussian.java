// 
// Decompiled by Procyon v0.6.0
// 

package cofh.cofhworld.world.distribution;

import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import java.util.Random;
import cofh.cofhworld.data.numbers.INumberProvider;
import net.minecraft.world.gen.feature.WorldGenerator;

public class DistributionGaussian extends Distribution
{
    private final WorldGenerator worldGen;
    private final INumberProvider count;
    private final INumberProvider rolls;
    private final INumberProvider meanY;
    private final INumberProvider maxVar;
    
    public DistributionGaussian(final String name, final WorldGenerator worldGen, final INumberProvider count, final INumberProvider smoothness, final INumberProvider meanY, final INumberProvider maxVar, final boolean regen) {
        super(name, regen);
        this.worldGen = worldGen;
        this.count = count;
        this.rolls = smoothness;
        this.meanY = meanY;
        this.maxVar = maxVar;
    }
    
    @Override
    public boolean generateFeature(final Random random, final int blockX, final int blockZ, final World world) {
        BlockPos pos = new BlockPos(blockX, 64, blockZ);
        final INumberProvider.DataHolder data = new INumberProvider.DataHolder(pos);
        final int count = this.count.intValue(world, random, data);
        this.worldGen.func_175904_e();
        boolean generated = false;
        for (int i = 0; i < count; ++i) {
            final int x = blockX + random.nextInt(16);
            final int z = blockZ + random.nextInt(16);
            pos = new BlockPos(x, 64, z);
            int y = this.meanY.intValue(world, random, data.setPosition((Vec3i)pos));
            pos = pos.func_177982_a(0, y - pos.func_177956_o(), 0);
            final int maxVar = this.maxVar.intValue(world, random, data.setPosition((Vec3i)pos));
            if (maxVar > 1) {
                final int rolls = this.rolls.intValue(world, random, data);
                for (int v = 0; v < rolls; ++v) {
                    y += random.nextInt(maxVar);
                }
                y = Math.round(y - maxVar * (rolls * 0.5f));
            }
            if (this.canGenerateInBiome(world, x, z, random)) {
                generated |= this.worldGen.func_180709_b(world, random, new BlockPos(x, y, z));
            }
        }
        return generated;
    }
}
