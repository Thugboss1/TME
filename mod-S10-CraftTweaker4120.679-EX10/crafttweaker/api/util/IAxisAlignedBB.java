// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.util;

import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.api.world.IVector3d;
import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.util.IAxisAlignedBB")
@ZenRegister
public interface IAxisAlignedBB
{
    Object getInternal();
    
    @ZenGetter("minX")
    double getMinX();
    
    @ZenGetter("minY")
    double getMinY();
    
    @ZenGetter("minZ")
    double getMinZ();
    
    @ZenGetter("maxX")
    double getMaxX();
    
    @ZenGetter("maxY")
    double getMaxY();
    
    @ZenGetter("maxZ")
    double getMaxZ();
    
    @ZenGetter("center")
    IVector3d getCenter();
    
    @ZenMethod
    IAxisAlignedBB contract(final double p0, final double p1, final double p2);
    
    @ZenMethod
    IAxisAlignedBB expand(final double p0, final double p1, final double p2);
    
    @ZenMethod
    IAxisAlignedBB grow(final double p0);
    
    @ZenMethod
    IAxisAlignedBB grow(final double p0, final double p1, final double p2);
    
    @ZenMethod
    IAxisAlignedBB shrink(final double p0);
    
    @ZenMethod
    IAxisAlignedBB intersect(final IAxisAlignedBB p0);
    
    @ZenMethod
    boolean intersects(final IAxisAlignedBB p0);
    
    @ZenMethod
    boolean contains(final IVector3d p0);
    
    @ZenMethod
    IAxisAlignedBB union(final IAxisAlignedBB p0);
}
