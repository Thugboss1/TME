// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.event;

import crafttweaker.api.entity.IEntityLivingBase;
import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.api.player.IPlayer;
import stanhebben.zenscript.annotations.ZenClass;
import crafttweaker.annotations.ZenRegister;

@ZenRegister
@ZenClass("crafttweaker.event.IPlayerEvent")
public interface IPlayerEvent extends ILivingEvent
{
    @ZenGetter("player")
    IPlayer getPlayer();
    
    default IEntityLivingBase getEntityLivingBase() {
        return this.getPlayer();
    }
}
