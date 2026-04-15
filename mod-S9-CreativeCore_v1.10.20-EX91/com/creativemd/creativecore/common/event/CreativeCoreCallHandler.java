// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.event;

import java.util.LinkedHashMap;
import com.n247s.api.eventapi.eventsystem.CustomEventSubscribe;
import java.util.HashMap;
import com.n247s.api.eventapi.eventsystem.EventType;
import com.n247s.api.eventapi.eventsystem.EventApiCallHandler;

public class CreativeCoreCallHandler extends EventApiCallHandler
{
    public CreativeCoreCallHandler(final Class<? extends EventType> eventType) {
        super(eventType);
    }
    
    @Override
    protected boolean CallInstances(final EventType eventType) {
        return super.CallInstances(eventType);
    }
    
    public Class<? extends EventType> getEventType() {
        return this.eventType;
    }
    
    public HashMap<CustomEventSubscribe.Priority, LinkedHashMap> getInstanceMap() {
        return this.instanceMap;
    }
}
