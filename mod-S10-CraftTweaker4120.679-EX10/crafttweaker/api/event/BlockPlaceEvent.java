// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.event;

import crafttweaker.api.block.IBlockState;
import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.api.player.IPlayer;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.event.BlockPlaceEvent")
@ZenRegister
public interface BlockPlaceEvent extends IBlockEvent, IEventCancelable
{
    @ZenGetter("player")
    IPlayer getPlayer();
    
    @ZenGetter("current")
    IBlockState getCurrent();
    
    @ZenGetter("placedAgainst")
    IBlockState getPlacedAgainst();
    
    @ZenGetter("hand")
    String getHand();
}
