// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.events;

import java.util.function.Consumer;

public class SyncGamerulesEvent extends FTBLibEvent
{
    private final Consumer<String> callback;
    
    public SyncGamerulesEvent(final Consumer<String> c) {
        this.callback = c;
    }
    
    public void sync(final String gamerule) {
        this.callback.accept(gamerule);
    }
}
