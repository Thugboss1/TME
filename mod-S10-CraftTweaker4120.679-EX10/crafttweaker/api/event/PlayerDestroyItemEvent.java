// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.event;

import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.api.item.IItemStack;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.event.PlayerDestroyItemEvent")
@ZenRegister
public interface PlayerDestroyItemEvent extends IPlayerEvent
{
    @ZenGetter("originalItem")
    IItemStack getOriginalItem();
    
    @ZenGetter("hand")
    String getHand();
}
