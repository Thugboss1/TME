// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.world;

import stanhebben.zenscript.annotations.ZenMethod;
import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.world.IVector3d")
@ZenRegister
public interface IVector3d
{
    @ZenGetter("x")
    double getX();
    
    @ZenGetter("y")
    double getY();
    
    @ZenGetter("z")
    double getZ();
    
    @ZenGetter("normalized")
    IVector3d getNormalized();
    
    @ZenMethod
    double dotProduct(final IVector3d p0);
    
    @ZenMethod
    IVector3d crossProduct(final IVector3d p0);
    
    @ZenMethod
    IVector3d subtract(final IVector3d p0);
    
    @ZenMethod
    default IVector3d subtractReverse(final IVector3d other) {
        return null;
    }
    
    @ZenMethod
    IVector3d add(final IVector3d p0);
    
    @ZenMethod
    double distanceTo(final IVector3d p0);
    
    @ZenMethod
    IVector3d scale(final double p0);
    
    Object getInternal();
}
