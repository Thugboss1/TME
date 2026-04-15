// 
// Decompiled by Procyon v0.6.0
// 

package jeresources.profiling;

import javax.annotation.Nullable;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.chunk.EmptyChunk;

public class EmptyChunkJER extends EmptyChunk
{
    public EmptyChunkJER(final World worldIn, final int x, final int z) {
        super(worldIn, x, z);
    }
    
    @Nullable
    public IBlockState func_177436_a(final BlockPos pos, final IBlockState state) {
        return null;
    }
}
