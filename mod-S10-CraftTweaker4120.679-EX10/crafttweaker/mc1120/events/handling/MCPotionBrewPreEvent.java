// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.events.handling;

import net.minecraftforge.event.brewing.PotionBrewEvent;
import crafttweaker.api.event.PotionBrewPreEvent;

public class MCPotionBrewPreEvent extends MCPotionBrewEvent implements PotionBrewPreEvent
{
    private final PotionBrewEvent.Pre event;
    
    public MCPotionBrewPreEvent(final PotionBrewEvent.Pre event) {
        super((PotionBrewEvent)event);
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
