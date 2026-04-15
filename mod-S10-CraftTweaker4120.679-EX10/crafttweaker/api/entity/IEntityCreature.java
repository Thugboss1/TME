// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.entity;

import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.api.world.IBlockPos;
import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.entity.IEntityCreature")
@ZenRegister
public interface IEntityCreature extends IEntityLiving
{
    @ZenGetter
    boolean hasPath();
    
    @ZenGetter
    boolean isWithinHomeDistance();
    
    @ZenMethod
    boolean isPositionWithinHomeDistance(final IBlockPos p0);
    
    @ZenMethod
    void setHomePositionAndDistance(final IBlockPos p0, final int p1);
    
    @ZenGetter("homePosition")
    IBlockPos getHomePosition();
    
    @ZenGetter("maximumHomeDistance")
    float getMaximumHomeDistance();
    
    @ZenMethod
    void detachHome();
    
    @ZenGetter
    boolean hasHome();
}
