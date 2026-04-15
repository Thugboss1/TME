// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.event;

import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.api.entity.IEntity;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.event.EntityStruckByLightningEvent")
@ZenRegister
public interface EntityStruckByLightningEvent extends IEventCancelable, IEntityEvent
{
    @ZenGetter("lightning")
    IEntity getLightning();
}
