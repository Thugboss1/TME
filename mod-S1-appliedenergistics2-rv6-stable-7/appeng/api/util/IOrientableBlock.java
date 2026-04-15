// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.util;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;

public interface IOrientableBlock
{
    boolean usesMetadata();
    
    IOrientable getOrientable(final IBlockAccess p0, final BlockPos p1);
}
