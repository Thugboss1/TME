// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.world.feature;

import thecodex6824.thaumicaugmentation.api.TABlocks;
import java.util.Random;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.gen.feature.WorldGenerator;

public class WorldGenTaintFlower extends WorldGenerator
{
    protected void func_175903_a(final World world, final BlockPos pos, final IBlockState state) {
        world.func_180501_a(pos, state, 18);
    }
    
    public boolean func_180709_b(final World world, final Random rand, final BlockPos position) {
        for (int i = 0; i < 64; ++i) {
            final BlockPos blockpos = position.func_177982_a(rand.nextInt(8) - rand.nextInt(8), rand.nextInt(4) - rand.nextInt(4), rand.nextInt(8) - rand.nextInt(8));
            if (world.func_175623_d(blockpos) && TABlocks.TAINT_FLOWER.func_176196_c(world, blockpos)) {
                this.func_175903_a(world, blockpos, TABlocks.TAINT_FLOWER.func_176223_P());
            }
        }
        return true;
    }
}
