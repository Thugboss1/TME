// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.api.block;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public interface IBlockPosQuery
{
    boolean matches(final World p0, final BlockPos p1);
}
