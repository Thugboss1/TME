// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.events.handling;

import net.minecraftforge.event.world.BlockEvent;
import crafttweaker.api.event.PortalSpawnEvent;

public class MCPortalSpawnEvent extends MCBlockEvent implements PortalSpawnEvent
{
    private final BlockEvent.PortalSpawnEvent event;
    
    public MCPortalSpawnEvent(final BlockEvent.PortalSpawnEvent event) {
        super((BlockEvent)event);
        this.event = event;
    }
    
    @Override
    public boolean isCanceled() {
        return this.event.isCanceled();
    }
    
    @Override
    public void setCanceled(final boolean canceled) {
        this.event.setCanceled(canceled);
    }
    
    @Override
    public boolean isValid() {
        return this.event.getPortalSize().func_150860_b();
    }
    
    @Override
    public int getHeight() {
        return this.event.getPortalSize().func_181100_a();
    }
    
    @Override
    public int getWidth() {
        return this.event.getPortalSize().func_181101_b();
    }
}
