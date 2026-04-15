// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.events.handling;

import crafttweaker.api.player.IPlayer;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.container.IContainer;
import net.minecraftforge.event.entity.player.PlayerContainerEvent;
import crafttweaker.api.event.PlayerOpenContainerEvent;

public class MCPlayerOpenContainerEvent implements PlayerOpenContainerEvent
{
    private final PlayerContainerEvent.Open event;
    
    public MCPlayerOpenContainerEvent(final PlayerContainerEvent.Open event) {
        this.event = event;
    }
    
    @Override
    public IContainer getContainer() {
        return CraftTweakerMC.getIContainer(this.event.getContainer());
    }
    
    @Override
    public IPlayer getPlayer() {
        return CraftTweakerMC.getIPlayer(this.event.getEntityPlayer());
    }
}
