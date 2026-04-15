// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.event;

import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.api.item.IItemStack;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.event.ArrowNockEvent")
@ZenRegister
public interface ArrowNockEvent extends IPlayerEvent, IEventHasResult
{
    @ZenGetter("bow")
    IItemStack getBow();
    
    @ZenGetter("hand")
    String getHand();
}
