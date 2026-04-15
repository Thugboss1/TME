// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils.base;

import com.zeitheron.hammercore.utils.ReflectionUtil;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.fml.common.eventhandler.EventBus;

public class EvtBus
{
    public static EnumEventState postSafe(final EventBus bus, final Event evt) {
        try {
            return post(bus, evt);
        }
        catch (final Throwable err) {
            err.printStackTrace();
            return EnumEventState.ERRORED;
        }
    }
    
    public static EnumEventState post(final EventBus bus, final Event evt) {
        return bus.post(evt) ? EnumEventState.CLOSED : EnumEventState.DISPATCHED;
    }
    
    public static void setShutdownState(final EventBus bus, final boolean shutdown) {
        try {
            ReflectionUtil.getField(EventBus.class, "shutdown").setBoolean(bus, shutdown);
        }
        catch (final IllegalArgumentException | IllegalAccessException e) {
            e.printStackTrace();
        }
    }
    
    public enum EnumEventState
    {
        CLOSED, 
        DISPATCHED, 
        ERRORED, 
        UNHANDLED;
        
        public boolean isClosed() {
            return this == EnumEventState.CLOSED;
        }
        
        public boolean isOpen() {
            return this == EnumEventState.DISPATCHED;
        }
        
        public boolean hasErrored() {
            return this == EnumEventState.ERRORED;
        }
    }
}
