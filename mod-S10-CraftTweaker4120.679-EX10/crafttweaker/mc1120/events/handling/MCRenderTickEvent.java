// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.events.handling;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import crafttweaker.api.event.RenderTickEvent;

public class MCRenderTickEvent implements RenderTickEvent
{
    private final TickEvent.RenderTickEvent event;
    
    public MCRenderTickEvent(final TickEvent.RenderTickEvent event) {
        this.event = event;
    }
    
    @Override
    public float getRenderTickTime() {
        return this.event.renderTickTime;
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
