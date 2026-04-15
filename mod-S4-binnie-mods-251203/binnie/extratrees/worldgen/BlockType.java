// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.worldgen;

import java.util.Random;
import net.minecraft.util.math.BlockPos;
import forestry.api.world.ITreeGenData;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;

public class BlockType implements WorldGenBlockType
{
    private final IBlockState blockState;
    
    public BlockType(final IBlockState blockState) {
        this.blockState = blockState;
    }
    
    @Override
    public void setBlock(final World world, final ITreeGenData tree, final BlockPos pos, final Random random) {
        world.func_180501_a(pos, this.blockState, 2);
    }
}
