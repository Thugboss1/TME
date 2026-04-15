// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.events.handling;

import net.minecraftforge.fml.common.eventhandler.Event;
import crafttweaker.api.player.IPlayer;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.item.IItemStack;
import crafttweaker.api.event.ArrowNockEvent;

public class MCArrowNockEvent implements ArrowNockEvent
{
    private final net.minecraftforge.event.entity.player.ArrowNockEvent event;
    
    public MCArrowNockEvent(final net.minecraftforge.event.entity.player.ArrowNockEvent event) {
        this.event = event;
    }
    
    @Override
    public IItemStack getBow() {
        return CraftTweakerMC.getIItemStack(this.event.getBow());
    }
    
    @Override
    public String getHand() {
        return this.event.getHand().name();
    }
    
    @Override
    public IPlayer getPlayer() {
        return CraftTweakerMC.getIPlayer(this.event.getEntityPlayer());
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
