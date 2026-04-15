// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.event;

import crafttweaker.api.world.IFacing;
import stanhebben.zenscript.annotations.ZenGetter;
import stanhebben.zenscript.annotations.ZenClass;
import crafttweaker.annotations.ZenRegister;

@ZenRegister
@ZenClass("crafttweaker.event.BlockNeighborNotifyEvent")
public interface BlockNeighborNotifyEvent extends IBlockEvent, IEventCancelable
{
    @ZenGetter("forceRedstoneUpdate")
    boolean getForceRedstoneUpdate();
    
    @ZenGetter("notifiedSides")
    IFacing[] notifiedSides();
}
