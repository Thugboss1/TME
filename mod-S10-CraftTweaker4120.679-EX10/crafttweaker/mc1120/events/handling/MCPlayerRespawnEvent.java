// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.events.handling;

import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.player.IPlayer;
import net.minecraftforge.fml.common.gameevent.PlayerEvent;
import crafttweaker.api.event.PlayerRespawnEvent;

public class MCPlayerRespawnEvent implements PlayerRespawnEvent
{
    private final PlayerEvent.PlayerRespawnEvent event;
    
    public MCPlayerRespawnEvent(final PlayerEvent.PlayerRespawnEvent event) {
        this.event = event;
    }
    
    @Override
    public boolean isEndConquered() {
        return this.event.isEndConquered();
    }
    
    @Override
    public IPlayer getPlayer() {
        return CraftTweakerMC.getIPlayer(this.event.player);
    }
}
