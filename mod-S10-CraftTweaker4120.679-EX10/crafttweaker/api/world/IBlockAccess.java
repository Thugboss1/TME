// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.world;

import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.api.block.IBlockState;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.world.IBlockAccess")
@ZenRegister
public interface IBlockAccess
{
    @ZenMethod
    IBlockState getBlockState(final IBlockPos p0);
    
    @ZenMethod
    boolean isAirBlock(final IBlockPos p0);
    
    @ZenMethod
    int getStrongPower(final IBlockPos p0, final IFacing p1);
    
    Object getInternal();
}
