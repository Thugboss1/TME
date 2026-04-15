// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.event;

import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.api.world.IBlockPos;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.event.PlayerSetSpawnEvent")
@ZenRegister
public interface PlayerSetSpawnEvent extends IPlayerEvent, IEventCancelable
{
    @ZenGetter("newSpawn")
    IBlockPos getNewSpawn();
    
    @ZenGetter("isForced")
    boolean getIsForced();
}
