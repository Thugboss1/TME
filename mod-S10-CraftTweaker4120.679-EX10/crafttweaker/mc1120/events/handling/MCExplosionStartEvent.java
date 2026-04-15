// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.events.handling;

import net.minecraftforge.event.world.ExplosionEvent;
import crafttweaker.api.event.ExplosionStartEvent;

public class MCExplosionStartEvent extends MCExplosionEvent implements ExplosionStartEvent
{
    private ExplosionEvent.Start event;
    
    public MCExplosionStartEvent(final ExplosionEvent.Start event) {
        super((ExplosionEvent)event);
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
}
