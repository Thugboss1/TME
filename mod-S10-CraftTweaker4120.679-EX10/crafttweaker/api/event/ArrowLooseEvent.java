// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.event;

import stanhebben.zenscript.annotations.ZenSetter;
import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.api.item.IItemStack;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.event.ArrowLooseEvent")
@ZenRegister
public interface ArrowLooseEvent extends IEventCancelable, IPlayerEvent, IWorldEvent
{
    @ZenGetter("bow")
    IItemStack getBow();
    
    @ZenGetter("charge")
    int getCharge();
    
    @ZenSetter("charge")
    void setCharge(final int p0);
}
