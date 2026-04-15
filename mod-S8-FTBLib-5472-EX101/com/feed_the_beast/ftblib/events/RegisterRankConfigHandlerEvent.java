// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.events;

import com.feed_the_beast.ftblib.lib.config.IRankConfigHandler;
import java.util.function.Consumer;

public class RegisterRankConfigHandlerEvent extends FTBLibEvent
{
    private final Consumer<IRankConfigHandler> callback;
    
    public RegisterRankConfigHandlerEvent(final Consumer<IRankConfigHandler> c) {
        this.callback = c;
    }
    
    public void setHandler(final IRankConfigHandler handler) {
        this.callback.accept(handler);
    }
}
