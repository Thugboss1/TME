// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.events.handling;

import crafttweaker.api.player.IPlayer;
import crafttweaker.api.event.PlayerLoggedInEvent;

public class MCPlayerLoggedInEvent implements PlayerLoggedInEvent
{
    private final IPlayer player;
    
    public MCPlayerLoggedInEvent(final IPlayer player) {
        this.player = player;
    }
    
    @Override
    public IPlayer getPlayer() {
        return this.player;
    }
}
