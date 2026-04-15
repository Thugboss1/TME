// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.event;

import crafttweaker.api.player.IPlayer;
import stanhebben.zenscript.annotations.ZenSetter;
import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.event.LivingExperienceDropEvent")
@ZenRegister
public interface LivingExperienceDropEvent extends ILivingEvent, IEventCancelable
{
    @ZenGetter("droppedExperience")
    int getDroppedExperience();
    
    @ZenSetter("droppedExperience")
    void setDroppedExperience(final int p0);
    
    @ZenGetter("player")
    IPlayer getPlayer();
    
    @ZenGetter("originalExperience")
    int getOriginalExperience();
}
