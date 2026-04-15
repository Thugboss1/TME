// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.event;

import stanhebben.zenscript.annotations.ZenSetter;
import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.api.world.IVector3d;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.event.PlayerInteractBlockEvent")
@ZenRegister
public interface PlayerRightClickBlockEvent extends PlayerInteractEvent, IHasCancellationResult, IEventCancelable
{
    @ZenGetter("hitVector")
    IVector3d getHitVector();
    
    @ZenGetter("useBlock")
    String getUseBlock();
    
    @ZenSetter("useBlock")
    void setUseBlock(final String p0);
    
    @ZenGetter("useItem")
    String getUseItem();
    
    @ZenSetter("useItem")
    void setUseItem(final String p0);
}
