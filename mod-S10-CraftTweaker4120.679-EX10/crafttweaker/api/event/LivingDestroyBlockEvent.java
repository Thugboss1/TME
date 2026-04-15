// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.event;

import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.api.block.IBlockState;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.event.LivingDestroyBlockEvent")
@ZenRegister
public interface LivingDestroyBlockEvent extends ILivingEvent, IEventPositionable, IEventCancelable
{
    @ZenGetter("state")
    IBlockState getState();
}
