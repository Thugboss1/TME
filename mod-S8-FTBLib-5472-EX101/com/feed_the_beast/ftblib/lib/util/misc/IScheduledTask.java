// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.util.misc;

import com.feed_the_beast.ftblib.lib.data.Universe;

@FunctionalInterface
public interface IScheduledTask
{
    default boolean isComplete(final Universe universe, final TimeType type, final long time) {
        return ((type == TimeType.TICKS) ? universe.ticks.ticks() : System.currentTimeMillis()) >= time;
    }
    
    void execute(final Universe p0);
}
