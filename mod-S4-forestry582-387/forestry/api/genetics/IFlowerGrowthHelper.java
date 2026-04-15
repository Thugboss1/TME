// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.genetics;

import net.minecraft.block.state.IBlockState;
import java.util.Collection;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public interface IFlowerGrowthHelper
{
    @Deprecated
    boolean plantRandomFlower(final String p0, final World p1, final BlockPos p2);
    
    boolean plantRandomFlower(final String p0, final World p1, final BlockPos p2, final Collection<IBlockState> p3);
}
