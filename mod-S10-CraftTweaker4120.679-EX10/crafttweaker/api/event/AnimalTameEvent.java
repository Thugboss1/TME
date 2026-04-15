// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.event;

import crafttweaker.api.player.IPlayer;
import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.api.entity.IEntityAnimal;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.event.AnimalTameEvent")
@ZenRegister
public interface AnimalTameEvent extends IEventCancelable, IPlayerEvent
{
    @ZenGetter("animal")
    IEntityAnimal getAnimal();
    
    @ZenGetter("tamer")
    IPlayer getPlayer();
}
