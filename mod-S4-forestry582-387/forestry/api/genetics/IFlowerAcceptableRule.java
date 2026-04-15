// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.genetics;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;

public interface IFlowerAcceptableRule
{
    boolean isAcceptableFlower(final IBlockState p0, final World p1, final BlockPos p2, final String p3);
}
