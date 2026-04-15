// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.event;

import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.api.item.IItemStack;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.event.PlayerUseItemTickEvent")
@ZenRegister
public interface PlayerUseItemTickEvent extends IEventCancelable, IPlayerEvent
{
    @ZenGetter("item")
    IItemStack getItem();
    
    @ZenGetter("duration")
    int getDuration();
}
