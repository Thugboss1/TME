// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.event;

import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.event.PlayerWakeUpEvent")
@ZenRegister
public interface PlayerWakeUpEvent extends IPlayerEvent
{
    @ZenGetter("shouldSetSpawn")
    boolean shouldSetSpawn();
    
    @ZenGetter("shouldUpdateWorld")
    boolean shouldUpdateWorld();
    
    @ZenGetter("shouldWakeImmediately")
    boolean shouldWakeImmediately();
}
