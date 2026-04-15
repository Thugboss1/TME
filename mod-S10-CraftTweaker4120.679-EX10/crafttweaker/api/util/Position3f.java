// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.util;

import stanhebben.zenscript.annotations.ZenCaster;
import crafttweaker.api.world.IBlockPos;
import stanhebben.zenscript.annotations.ZenSetter;
import stanhebben.zenscript.annotations.ZenMethod;
import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.util.Position3f")
@ZenRegister
public interface Position3f
{
    @ZenGetter("x")
    @ZenMethod
    float getX();
    
    @ZenGetter("y")
    @ZenMethod
    float getY();
    
    @ZenGetter("z")
    @ZenMethod
    float getZ();
    
    @ZenSetter("x")
    @ZenMethod
    void setX(final float p0);
    
    @ZenSetter("y")
    @ZenMethod
    void setY(final float p0);
    
    @ZenSetter("z")
    @ZenMethod
    void setZ(final float p0);
    
    @ZenMethod
    @ZenCaster
    IBlockPos asBlockPos();
}
