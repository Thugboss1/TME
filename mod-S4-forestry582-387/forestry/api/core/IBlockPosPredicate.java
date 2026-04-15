// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.core;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public interface IBlockPosPredicate
{
    boolean test(final World p0, final BlockPos p1);
}
