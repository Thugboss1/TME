// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.library.smeltery;

import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public interface IFaucetDepth
{
    float getFlowDepth(final World p0, final BlockPos p1, final IBlockState p2);
}
