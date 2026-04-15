// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.world.generator.tree;

import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import java.util.Random;
import biomesoplenty.common.util.biome.GeneratorUtils;
import net.minecraft.block.state.IBlockState;
import biomesoplenty.api.block.IBlockPosQuery;

public abstract class GeneratorHugeTree extends GeneratorTreeBase
{
    protected GeneratorHugeTree(final float amountPerChunk, final IBlockPosQuery placeOn, final IBlockPosQuery replace, final IBlockState log, final IBlockState leaves, final IBlockState vine, final IBlockState hanging, final IBlockState trunkFruit, final IBlockState altLeaves, final int minHeight, final int maxHeight, final GeneratorUtils.ScatterYMethod scatterYMethod) {
        super(amountPerChunk, placeOn, replace, log, leaves, vine, hanging, trunkFruit, altLeaves, minHeight, maxHeight, scatterYMethod);
    }
    
    protected int chooseHeight(final Random rand) {
        return GeneratorUtils.nextIntBetween(rand, this.minHeight, this.maxHeight);
    }
    
    private boolean checkEnoughSpace(final World worldIn, final BlockPos pos, final int height) {
        for (int y = 0; y <= 1 + height; ++y) {
            for (int radius = (y == 0) ? 1 : 2, x = -radius; x <= radius; ++x) {
                for (int z = -radius; z <= radius; ++z) {
                    final BlockPos pos2 = pos.func_177982_a(x, y, z);
                    if (pos2.func_177956_o() >= 255 || !this.replace.matches(worldIn, pos2)) {
                        return false;
                    }
                }
            }
        }
        return true;
    }
    
    private boolean checkSoil(final BlockPos pos, final World worldIn) {
        final BlockPos soilPos = pos.func_177977_b();
        if (!this.placeOn.matches(worldIn, soilPos)) {
            return false;
        }
        final Block block = worldIn.func_180495_p(soilPos).func_177230_c();
        this.onPlantGrow(worldIn, soilPos, pos);
        this.onPlantGrow(worldIn, soilPos.func_177974_f(), pos);
        this.onPlantGrow(worldIn, soilPos.func_177968_d(), pos);
        this.onPlantGrow(worldIn, soilPos.func_177968_d().func_177974_f(), pos);
        return true;
    }
    
    protected boolean canGrowHere(final World worldIn, final Random rand, final BlockPos pos, final int height) {
        return this.checkEnoughSpace(worldIn, pos, height) && this.checkSoil(pos, worldIn);
    }
    
    protected void addWideLeafLayer(final World worldIn, final BlockPos pos, final int radius) {
        final int rSquared = radius * radius;
        for (int x = -radius; x <= radius + 1; ++x) {
            for (int z = -radius; z <= radius + 1; ++z) {
                final int x1East = x - 1;
                final int z1North = z - 1;
                if (x * x + z * z <= rSquared || x1East * x1East + z1North * z1North <= rSquared || x * x + z1North * z1North <= rSquared || x1East * x1East + z * z <= rSquared) {
                    this.setLeaves(worldIn, pos.func_177982_a(x, 0, z));
                }
            }
        }
    }
    
    protected void addLeafLayer(final World worldIn, final BlockPos pos, final int radius) {
        final int rSquared = radius * radius;
        for (int x = -radius; x <= radius; ++x) {
            for (int z = -radius; z <= radius; ++z) {
                if (x * x + z * z <= rSquared) {
                    this.setLeaves(worldIn, pos.func_177982_a(x, 0, z));
                }
            }
        }
    }
    
    private void onPlantGrow(final World world, final BlockPos pos, final BlockPos source) {
        world.func_180495_p(pos).func_177230_c().onPlantGrow(world.func_180495_p(pos), world, pos, source);
    }
}
