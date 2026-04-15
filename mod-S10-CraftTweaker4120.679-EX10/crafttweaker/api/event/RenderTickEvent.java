// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.event;

import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.event.RenderTickEvent")
@ZenRegister
public interface RenderTickEvent extends ITickEvent
{
    @ZenGetter("renderTickTime")
    float getRenderTickTime();
}
