// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.events.handling;

import net.minecraftforge.fml.common.eventhandler.Event;
import crafttweaker.api.player.IPlayer;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.entity.IEntityItem;
import net.minecraftforge.event.entity.player.EntityItemPickupEvent;
import crafttweaker.api.event.PlayerPickupItemEvent;

public class MCPlayerPickupItemEvent implements PlayerPickupItemEvent
{
    private final EntityItemPickupEvent event;
    
    public MCPlayerPickupItemEvent(final EntityItemPickupEvent event) {
        this.event = event;
    }
    
    @Override
    public IEntityItem getItem() {
        return CraftTweakerMC.getIEntityItem(this.event.getItem());
    }
    
    @Override
    public IPlayer getPlayer() {
        return CraftTweakerMC.getIPlayer(this.event.getEntityPlayer());
    }
    
    @Override
    public boolean isCanceled() {
        return this.event.isCanceled();
    }
    
    @Override
    public void setCanceled(final boolean canceled) {
        this.event.setCanceled(canceled);
    }
    
    @Override
    public String getResult() {
        return String.valueOf(this.event.getResult());
    }
    
    @Override
    public void setDenied() {
        this.event.setResult(Event.Result.DENY);
    }
    
    @Override
    public void setDefault() {
        this.event.setResult(Event.Result.DEFAULT);
    }
    
    @Override
    public void setAllowed() {
        this.event.setResult(Event.Result.ALLOW);
    }
}
