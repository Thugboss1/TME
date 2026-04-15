// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.event;

import crafttweaker.api.item.IItemStack;
import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.api.player.IPlayer;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.event.MinecartInteractEvent")
@ZenRegister
public interface MinecartInteractEvent extends IMinecartEvent, IEventCancelable
{
    @ZenGetter("player")
    IPlayer getPlayer();
    
    @ZenGetter("item")
    IItemStack getItem();
    
    @ZenGetter("hand")
    String getHand();
}
