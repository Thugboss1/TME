// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.events.universe;

import com.feed_the_beast.ftblib.lib.data.Universe;
import com.feed_the_beast.ftblib.events.FTBLibEvent;

public abstract class UniverseEvent extends FTBLibEvent
{
    private final Universe universe;
    
    public UniverseEvent(final Universe u) {
        this.universe = u;
    }
    
    public Universe getUniverse() {
        return this.universe;
    }
}
