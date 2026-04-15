// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.multiblock;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;

public class MultiblockServerTickHandler
{
    @SubscribeEvent
    public void onWorldTick(final TickEvent.WorldTickEvent event) {
        if (event.phase == TickEvent.Phase.START) {
            MultiblockRegistry.tickStart(event.world);
        }
    }
}
