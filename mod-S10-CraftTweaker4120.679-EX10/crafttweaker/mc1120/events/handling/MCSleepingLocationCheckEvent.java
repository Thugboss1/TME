// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.events.handling;

import crafttweaker.api.player.IPlayer;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.world.IBlockPos;
import net.minecraftforge.fml.common.eventhandler.Event;
import crafttweaker.api.event.SleepingLocationCheckEvent;

public class MCSleepingLocationCheckEvent implements SleepingLocationCheckEvent
{
    private net.minecraftforge.event.entity.player.SleepingLocationCheckEvent event;
    
    public MCSleepingLocationCheckEvent(final net.minecraftforge.event.entity.player.SleepingLocationCheckEvent event) {
        this.event = event;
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
    
    @Override
    public IBlockPos getPosition() {
        return CraftTweakerMC.getIBlockPos(this.event.getSleepingLocation());
    }
    
    @Override
    public IPlayer getPlayer() {
        return CraftTweakerMC.getIPlayer(this.event.getEntityPlayer());
    }
}
