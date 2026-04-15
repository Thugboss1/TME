// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.event;

import stanhebben.zenscript.annotations.ZenGetter;
import stanhebben.zenscript.annotations.ZenClass;
import crafttweaker.annotations.ZenRegister;

@ZenRegister
@ZenClass("crafttweaker.event.PortalSpawnEvent")
public interface PortalSpawnEvent extends IBlockEvent, IEventCancelable
{
    @ZenGetter("valid")
    boolean isValid();
    
    @ZenGetter("height")
    int getHeight();
    
    @ZenGetter("width")
    int getWidth();
}
