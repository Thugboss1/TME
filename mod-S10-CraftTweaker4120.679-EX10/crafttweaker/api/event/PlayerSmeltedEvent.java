// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.event;

import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.api.item.IItemStack;
import stanhebben.zenscript.annotations.ZenClass;
import crafttweaker.annotations.ZenRegister;

@ZenRegister
@ZenClass("crafttweaker.event.PlayerSmeltedEvent")
public interface PlayerSmeltedEvent extends IPlayerEvent
{
    @ZenGetter("output")
    IItemStack getOutput();
}
