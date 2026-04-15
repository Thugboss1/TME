// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.world;

import stanhebben.zenscript.annotations.ZenCaster;
import crafttweaker.api.util.Position3f;
import stanhebben.zenscript.annotations.ZenGetter;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.world.IBlockPos")
@ZenRegister
public interface IBlockPos
{
    @ZenMethod
    @ZenGetter("x")
    int getX();
    
    @ZenMethod
    @ZenGetter("y")
    int getY();
    
    @ZenMethod
    @ZenGetter("z")
    int getZ();
    
    @ZenMethod
    IBlockPos getOffset(final IFacing p0, final int p1);
    
    @ZenCaster
    @ZenMethod
    Position3f asPosition3f();
    
    Object getInternal();
}
