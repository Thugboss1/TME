// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.events.handling;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import crafttweaker.api.event.ServerTickEvent;

public class MCServerTickEvent implements ServerTickEvent
{
    private final TickEvent.ServerTickEvent event;
    
    public MCServerTickEvent(final TickEvent.ServerTickEvent event) {
        this.event = event;
    }
    
    @Override
    public String getSide() {
        return Side.SERVER.name().toUpperCase();
    }
    
    @Override
    public String getPhase() {
        return this.event.phase.name().toUpperCase();
    }
}
