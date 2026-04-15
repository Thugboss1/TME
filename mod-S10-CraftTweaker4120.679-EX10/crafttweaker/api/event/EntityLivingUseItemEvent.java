// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.event;

import stanhebben.zenscript.annotations.ZenSetter;
import crafttweaker.api.player.IPlayer;
import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.api.item.IItemStack;
import stanhebben.zenscript.annotations.ZenClass;
import crafttweaker.annotations.ZenRegister;

@ZenRegister
@ZenClass("crafttweaker.event.EntityLivingUseItemEvent.All")
public interface EntityLivingUseItemEvent extends IEventCancelable, ILivingEvent
{
    @ZenGetter("item")
    IItemStack getItem();
    
    @ZenGetter
    boolean isPlayer();
    
    @ZenGetter("player")
    IPlayer getPlayer();
    
    @ZenGetter("duration")
    int getDuration();
    
    @ZenSetter("duration")
    void setDuration(final int p0);
    
    @ZenRegister
    @ZenClass("crafttweaker.event.EntityLivingUseItemEvent.Tick")
    public interface Tick extends EntityLivingUseItemEvent
    {
    }
    
    @ZenRegister
    @ZenClass("crafttweaker.event.EntityLivingUseItemEvent.Finish")
    public interface Finish extends EntityLivingUseItemEvent
    {
    }
    
    @ZenRegister
    @ZenClass("crafttweaker.event.EntityLivingUseItemEvent.Stop")
    public interface Stop extends EntityLivingUseItemEvent
    {
    }
    
    @ZenRegister
    @ZenClass("crafttweaker.event.EntityLivingUseItemEvent.Start")
    public interface Start extends EntityLivingUseItemEvent
    {
    }
}
