// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.event;

import crafttweaker.api.world.IWorld;
import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.event.PlayerChangedDimensionEvent")
@ZenRegister
public interface PlayerChangedDimensionEvent extends IPlayerEvent
{
    @ZenGetter("from")
    int getFrom();
    
    @ZenGetter("to")
    int getTo();
    
    @ZenGetter("fromWorld")
    IWorld getFromWorld();
    
    @ZenGetter("toWorld")
    IWorld getToWorld();
}
