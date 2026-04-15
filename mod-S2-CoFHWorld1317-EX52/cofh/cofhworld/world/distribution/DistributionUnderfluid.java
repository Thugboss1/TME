// 
// Decompiled by Procyon v0.6.0
// 

package cofh.cofhworld.world.distribution;

import java.util.Iterator;
import net.minecraftforge.fluids.Fluid;
import net.minecraft.block.state.IBlockState;
import com.google.common.base.Predicate;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.pattern.BlockMatcher;
import java.util.Arrays;
import net.minecraft.block.material.Material;
import cofh.cofhworld.util.Utils;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import java.util.Random;
import cofh.cofhworld.util.random.WeightedBlock;
import java.util.List;
import cofh.cofhworld.data.numbers.INumberProvider;
import net.minecraft.world.gen.feature.WorldGenerator;

public class DistributionUnderfluid extends Distribution
{
    private final boolean water;
    private final WorldGenerator worldGen;
    private final INumberProvider count;
    private final List<WeightedBlock> matList;
    private final String[] fluidList;
    
    public DistributionUnderfluid(final String name, final WorldGenerator worldGen, final List<WeightedBlock> matList, final INumberProvider count, final boolean regen) {
        super(name, regen);
        this.worldGen = worldGen;
        this.count = count;
        this.matList = matList;
        this.water = true;
        this.fluidList = null;
    }
    
    public DistributionUnderfluid(final String name, final WorldGenerator worldGen, final List<WeightedBlock> matList, final String[] fluidList, final INumberProvider count, final boolean regen) {
        super(name, regen);
        this.worldGen = worldGen;
        this.count = count;
        this.matList = matList;
        this.water = false;
        this.fluidList = fluidList;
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
                int y = Utils.getSurfaceBlockY(world, x, z);
            Label_0355:
                do {
                    final IBlockState state = world.func_180495_p(new BlockPos(x, y, z));
                    if (this.water) {
                        if (state.func_185904_a() == Material.field_151586_h) {
                            continue;
                        }
                        if (world.func_180495_p(new BlockPos(x, y + 1, z)).func_185904_a() != Material.field_151586_h) {
                            continue;
                        }
                    }
                    else {
                        Fluid fluid = Utils.lookupFluidForBlock(state.func_177230_c());
                        if (fluid != null && Arrays.binarySearch(this.fluidList, fluid.getName()) >= 0) {
                            continue;
                        }
                        fluid = Utils.lookupFluidForBlock(world.func_180495_p(new BlockPos(x, y + 1, z)).func_177230_c());
                        if (fluid == null) {
                            continue;
                        }
                        if (Arrays.binarySearch(this.fluidList, fluid.getName()) < 0) {
                            continue;
                        }
                    }
                    for (final WeightedBlock mat : this.matList) {
                        if (state.func_177230_c().isReplaceableOreGen(state, (IBlockAccess)world, new BlockPos(x, y, z), (Predicate)BlockMatcher.func_177642_a(mat.block))) {
                            break Label_0355;
                        }
                    }
                } while (y-- > 1);
                if (y > 0) {
                    generated |= this.worldGen.func_180709_b(world, random, new BlockPos(x, y, z));
                }
            }
        }
        return generated;
    }
}
