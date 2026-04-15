// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.events.handling;

import net.minecraftforge.fml.common.gameevent.TickEvent;
import crafttweaker.api.event.ITickEvent;

public class MCTickEvent implements ITickEvent
{
    private final TickEvent event;
    
    public MCTickEvent(final TickEvent event) {
        this.event = event;
    }
    
    @Override
    public String getPhase() {
        return this.event.phase.toString().toUpperCase();
    }
    
    @Override
    public String getSide() {
        return this.event.side.toString().toUpperCase();
    }
}
