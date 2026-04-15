// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.event;

import crafttweaker.api.entity.IEntityItem;
import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.api.player.IPlayer;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.event.ItemTossEvent")
@ZenRegister
public interface ItemTossEvent extends IEntityEvent, IEventCancelable
{
    @ZenGetter("player")
    IPlayer getPlayer();
    
    @ZenGetter("item")
    IEntityItem getItem();
}
