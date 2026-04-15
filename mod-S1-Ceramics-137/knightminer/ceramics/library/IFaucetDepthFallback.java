// 
// Decompiled by Procyon v0.6.0
// 

package knightminer.ceramics.library;

import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public interface IFaucetDepthFallback
{
    float getFlowDepth(final World p0, final BlockPos p1, final IBlockState p2);
}
