// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.event;

import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.api.entity.IEntityItem;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.event.PlayerPickupItemEvent")
@ZenRegister
public interface PlayerPickupItemEvent extends IPlayerEvent, IEventHasResult, IEventCancelable
{
    @ZenGetter("item")
    IEntityItem getItem();
}
