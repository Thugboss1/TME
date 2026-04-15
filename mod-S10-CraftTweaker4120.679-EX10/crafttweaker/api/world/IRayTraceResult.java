// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.world;

import crafttweaker.api.entity.IEntity;
import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.world.IRayTraceResult")
@ZenRegister
public interface IRayTraceResult
{
    @ZenGetter
    boolean isMiss();
    
    @ZenGetter
    boolean isEntity();
    
    @ZenGetter
    boolean isBlock();
    
    @ZenGetter("entity")
    IEntity getEntity();
    
    @ZenGetter("blockPos")
    IBlockPos getBlockPos();
    
    @ZenGetter("sideHit")
    IFacing getSideHit();
    
    Object getInternal();
}
