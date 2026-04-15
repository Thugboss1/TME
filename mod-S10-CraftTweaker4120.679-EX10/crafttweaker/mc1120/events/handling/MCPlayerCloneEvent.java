// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.events.handling;

import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.player.IPlayer;
import net.minecraftforge.event.entity.player.PlayerEvent;
import crafttweaker.api.event.PlayerCloneEvent;

public class MCPlayerCloneEvent implements PlayerCloneEvent
{
    private final PlayerEvent.Clone event;
    
    public MCPlayerCloneEvent(final PlayerEvent.Clone event) {
        this.event = event;
    }
    
    @Override
    public IPlayer getPlayer() {
        return CraftTweakerMC.getIPlayer(this.event.getEntityPlayer());
    }
    
    @Override
    public boolean wasDeath() {
        return this.event.isWasDeath();
    }
    
    @Override
    public IPlayer getOriginal() {
        return CraftTweakerMC.getIPlayer(this.event.getOriginal());
    }
}
