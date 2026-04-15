// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.event;

import stanhebben.zenscript.annotations.ZenGetter;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.event.PlayerAdvancementEvent")
@ZenRegister
public interface PlayerAdvancementEvent extends IPlayerEvent
{
    @ZenMethod
    @ZenGetter("id")
    String getId();
}
