// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.events.handling;

import net.minecraftforge.event.brewing.PotionBrewEvent;
import crafttweaker.api.event.PotionBrewPostEvent;

public class MCPotionBrewPostEvent extends MCPotionBrewEvent implements PotionBrewPostEvent
{
    public MCPotionBrewPostEvent(final PotionBrewEvent.Post event) {
        super((PotionBrewEvent)event);
    }
}
