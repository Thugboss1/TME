// 
// Decompiled by Procyon v0.6.0
// 

package cofh.cofhworld.world.distribution;

import cofh.cofhworld.data.numbers.world.WorldValueProvider;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import java.util.Random;
import net.minecraft.world.gen.feature.WorldGenerator;
import cofh.cofhworld.data.numbers.INumberProvider;

public class DistributionCave extends Distribution
{
    private static final INumberProvider GROUND_LEVEL;
    private final WorldGenerator worldGen;
    private final INumberProvider count;
    private INumberProvider groundLevel;
    private final boolean ceiling;
    
    public DistributionCave(final String name, final WorldGenerator worldGen, final boolean ceiling, final INumberProvider count, final boolean regen) {
        super(name, regen);
        this.groundLevel = DistributionCave.GROUND_LEVEL;
        this.worldGen = worldGen;
        this.count = count;
        this.ceiling = ceiling;
    }
    
    public void setGroundLevel(final INumberProvider level) {
        this.groundLevel = level;
    }
    
    @Override
    public boolean generateFeature(final Random random, final int blockX, final int blockZ, final World world) {
        final BlockPos pos = new BlockPos(blockX, 64, blockZ);
        final INumberProvider.DataHolder data = new INumberProvider.DataHolder(pos);
        final int count = this.count.intValue(world, random, data);
        this.worldGen.func_175904_e();
        boolean generated = false;
        for (int i = 0; i < count; ++i) {
            final int x = blockX + random.nextInt(16);
            final int z = blockZ + random.nextInt(16);
            if (this.canGenerateInBiome(world, x, z, random)) {
                int seaLevel = this.groundLevel.intValue(world, random, data.setPosition((Vec3i)new BlockPos(x, 64, z)));
                if (seaLevel < 20 && this.groundLevel == DistributionCave.GROUND_LEVEL) {
                    seaLevel = world.func_72800_K();
                }
                int y;
                final int stopY = y = random.nextInt(1 + seaLevel / 2);
                IBlockState state;
                do {
                    state = world.func_180495_p(new BlockPos(x, y, z));
                } while (!state.func_177230_c().isAir(state, (IBlockAccess)world, new BlockPos(x, y, z)) && ++y < seaLevel);
                if (y == seaLevel) {
                    y = 0;
                    do {
                        state = world.func_180495_p(new BlockPos(x, y, z));
                    } while (!state.func_177230_c().isAir(state, (IBlockAccess)world, new BlockPos(x, y, z)) && ++y < stopY);
                    if (y == stopY) {
                        continue;
                    }
                }
                if (this.ceiling) {
                    if (y < stopY) {
                        seaLevel = stopY + 1;
                    }
                    do {
                        ++y;
                        state = world.func_180495_p(new BlockPos(x, y, z));
                    } while (y < seaLevel && state.func_177230_c().isAir(state, (IBlockAccess)world, new BlockPos(x, y, z)));
                    if (y == seaLevel) {
                        continue;
                    }
                }
                else if (state.func_177230_c().isAir(state, (IBlockAccess)world, new BlockPos(x, y - 1, z))) {
                    --y;
                    do {
                        state = world.func_180495_p(new BlockPos(x, y, z));
                    } while (state.func_177230_c().isAir(state, (IBlockAccess)world, new BlockPos(x, y, z)) && y-- > 0);
                    if (y == -1) {
                        continue;
                    }
                }
                generated |= this.worldGen.func_180709_b(world, random, new BlockPos(x, y, z));
            }
        }
        return generated;
    }
    
    static {
        GROUND_LEVEL = new WorldValueProvider("GROUND_LEVEL");
    }
}
