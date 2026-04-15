// 
// Decompiled by Procyon v0.6.0
// 

package cofh.cofhworld.world.distribution;

import net.minecraft.block.state.IBlockState;
import cofh.cofhworld.world.generator.WorldGen;
import net.minecraft.world.IBlockAccess;
import cofh.cofhworld.util.Utils;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import java.util.Random;
import java.util.List;
import cofh.cofhworld.util.random.WeightedBlock;
import cofh.cofhworld.data.numbers.INumberProvider;
import net.minecraft.world.gen.feature.WorldGenerator;

public class DistributionSurface extends Distribution
{
    private final WorldGenerator worldGen;
    private final INumberProvider count;
    private final WeightedBlock[] matList;
    
    public DistributionSurface(final String name, final WorldGenerator worldGen, final List<WeightedBlock> matList, final INumberProvider count, final boolean regen) {
        super(name, regen);
        this.worldGen = worldGen;
        this.count = count;
        this.matList = matList.toArray(new WeightedBlock[matList.size()]);
    }
    
    @Override
    public boolean generateFeature(final Random random, final int blockX, final int blockZ, final World world) {
        final BlockPos pos = new BlockPos(blockX, 64, blockZ);
        final int count = this.count.intValue(world, random, new INumberProvider.DataHolder(pos));
        this.worldGen.func_175904_e();
        boolean generated = false;
        for (int i = 0; i < count; ++i) {
            final int x = blockX + random.nextInt(16);
            final int z = blockZ + random.nextInt(16);
            if (this.canGenerateInBiome(world, x, z, random)) {
                final int y = Utils.getSurfaceBlockY(world, x, z);
                final IBlockState state = world.func_180495_p(new BlockPos(x, y, z));
                if (!state.func_177230_c().isAir(state, (IBlockAccess)world, new BlockPos(x, y, z)) && WorldGen.canGenerateInBlock(world, x, y, z, this.matList)) {
                    generated |= this.worldGen.func_180709_b(world, random, new BlockPos(x, y + 1, z));
                }
            }
        }
        return generated;
    }
}
