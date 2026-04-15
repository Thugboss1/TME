// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.event;

import stanhebben.zenscript.annotations.ZenSetter;
import crafttweaker.api.player.IPlayer;
import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.event.BlockBreakEvent")
@ZenRegister
public interface BlockBreakEvent extends IBlockEvent, IEventCancelable
{
    @ZenGetter("isPlayer")
    boolean getIsPlayer();
    
    @ZenGetter("player")
    IPlayer getPlayer();
    
    @ZenGetter("experience")
    int getExperience();
    
    @ZenSetter("experience")
    void setExperience(final int p0);
}
