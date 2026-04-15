// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.events.handling;

import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.player.IPlayer;
import crafttweaker.api.event.PlayerWakeUpEvent;

public class MCPlayerWakeUpEvent implements PlayerWakeUpEvent
{
    private final net.minecraftforge.event.entity.player.PlayerWakeUpEvent event;
    
    public MCPlayerWakeUpEvent(final net.minecraftforge.event.entity.player.PlayerWakeUpEvent event) {
        this.event = event;
    }
    
    @Override
    public IPlayer getPlayer() {
        return CraftTweakerMC.getIPlayer(this.event.getEntityPlayer());
    }
    
    @Override
    public boolean shouldSetSpawn() {
        return this.event.shouldSetSpawn();
    }
    
    @Override
    public boolean shouldUpdateWorld() {
        return this.event.updateWorld();
    }
    
    @Override
    public boolean shouldWakeImmediately() {
        return this.event.wakeImmediately();
    }
}
