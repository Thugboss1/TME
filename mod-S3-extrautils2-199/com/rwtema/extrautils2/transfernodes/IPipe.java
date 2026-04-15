// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.transfernodes;

import com.rwtema.extrautils2.utils.CapGetter;
import javax.annotation.Nullable;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;

public interface IPipe
{
    boolean canInput(final IBlockAccess p0, final BlockPos p1, final EnumFacing p2);
    
    boolean canOutput(final IBlockAccess p0, final BlockPos p1, final EnumFacing p2, @Nullable final IBuffer p3);
    
    boolean canOutputTile(final IBlockAccess p0, final BlockPos p1, final EnumFacing p2);
    
     <T> boolean hasCapability(final IBlockAccess p0, final BlockPos p1, final EnumFacing p2, final CapGetter<T> p3);
    
     <T> T getCapability(final IBlockAccess p0, final BlockPos p1, final EnumFacing p2, final CapGetter<T> p3);
    
    boolean shouldTileConnectionShowNozzle(final IBlockAccess p0, final BlockPos p1, final EnumFacing p2);
    
    boolean mayHavePriorities();
    
    GrocketPipeFilter.Priority getPriority(final IBlockAccess p0, final BlockPos p1, final EnumFacing p2);
}
