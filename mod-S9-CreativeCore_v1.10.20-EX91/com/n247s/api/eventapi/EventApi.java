// 
// Decompiled by Procyon v0.6.0
// 

package com.n247s.api.eventapi;

import org.apache.logging.log4j.LogManager;
import com.n247s.api.eventapi.eventsystem.EventBus;
import org.apache.logging.log4j.Logger;

public class EventApi
{
    public static final Logger logger;
    public static final EventBus defaultEventBusInstance;
    
    static {
        logger = LogManager.getLogger("EventApi");
        defaultEventBusInstance = new EventBus();
    }
}
