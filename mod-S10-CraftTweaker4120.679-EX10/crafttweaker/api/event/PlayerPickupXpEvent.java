// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.event;

import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.api.entity.IEntityXp;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.event.PlayerPickupXpEvent")
@ZenRegister
public interface PlayerPickupXpEvent extends IEventCancelable, IPlayerEvent
{
    @ZenGetter("entityXp")
    IEntityXp getEntityXp();
    
    @ZenGetter("xp")
    float getXp();
}
