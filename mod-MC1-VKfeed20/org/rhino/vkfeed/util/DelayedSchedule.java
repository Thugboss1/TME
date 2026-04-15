// 
// Decompiled by Procyon v0.6.0
// 

package org.rhino.vkfeed.util;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;

public abstract class DelayedSchedule extends Schedule
{
    private long ticks;
    
    public DelayedSchedule(final long ticks) {
        this.ticks = ticks;
    }
    
    @SubscribeEvent
    @Override
    public void onTick(final TickEvent.ClientTickEvent event) {
        final long ticks = this.ticks - 1L;
        this.ticks = ticks;
        if (ticks <= 0L) {
            super.onTick(event);
        }
    }
}
