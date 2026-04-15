// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.event;

import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.api.container.IContainer;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.event.PlayerCloseContainerEvent")
@ZenRegister
public interface PlayerCloseContainerEvent extends IPlayerEvent
{
    @ZenGetter("container")
    IContainer getContainer();
}
