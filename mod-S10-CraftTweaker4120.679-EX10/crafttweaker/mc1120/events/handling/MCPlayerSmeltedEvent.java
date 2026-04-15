// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.events.handling;

import crafttweaker.api.item.IItemStack;
import crafttweaker.api.player.IPlayer;
import crafttweaker.api.event.PlayerSmeltedEvent;

public class MCPlayerSmeltedEvent implements PlayerSmeltedEvent
{
    private final IPlayer player;
    private final IItemStack output;
    
    public MCPlayerSmeltedEvent(final IPlayer player, final IItemStack output) {
        this.player = player;
        this.output = output;
    }
    
    @Override
    public IPlayer getPlayer() {
        return this.player;
    }
    
    @Override
    public IItemStack getOutput() {
        return this.output;
    }
}
