// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.event;

import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.api.container.IContainer;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.event.PlayerOpenContainerEvent")
@ZenRegister
public interface PlayerOpenContainerEvent extends IPlayerEvent
{
    @ZenGetter("container")
    IContainer getContainer();
}
