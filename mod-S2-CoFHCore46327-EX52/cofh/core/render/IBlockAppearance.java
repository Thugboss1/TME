// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.render;

import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;

public interface IBlockAppearance
{
    IBlockState getVisualState(final IBlockAccess p0, final BlockPos p1, final EnumFacing p2);
    
    boolean supportsVisualConnections();
}
