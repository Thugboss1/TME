// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.events.handling;

import crafttweaker.api.player.IPlayer;
import crafttweaker.api.event.PlayerLoggedOutEvent;

public class MCPlayerLoggedOutEvent implements PlayerLoggedOutEvent
{
    private final IPlayer player;
    
    public MCPlayerLoggedOutEvent(final IPlayer player) {
        this.player = player;
    }
    
    @Override
    public IPlayer getPlayer() {
        return this.player;
    }
}
