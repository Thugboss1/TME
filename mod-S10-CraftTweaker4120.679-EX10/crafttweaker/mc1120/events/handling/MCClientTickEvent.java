// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.events.handling;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import crafttweaker.api.event.ClientTickEvent;

public class MCClientTickEvent implements ClientTickEvent
{
    private final TickEvent.ClientTickEvent event;
    
    public MCClientTickEvent(final TickEvent.ClientTickEvent event) {
        this.event = event;
    }
    
    @Override
    public String getSide() {
        return Side.CLIENT.name().toUpperCase();
    }
    
    @Override
    public String getPhase() {
        return this.event.phase.name().toUpperCase();
    }
}
