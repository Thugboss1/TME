// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.event;

import crafttweaker.api.player.IPlayer;
import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.event.PlayerCloneEvent")
@ZenRegister
public interface PlayerCloneEvent extends IPlayerEvent
{
    @ZenGetter("wasDeath")
    boolean wasDeath();
    
    @ZenGetter("originalPlayer")
    IPlayer getOriginal();
}
