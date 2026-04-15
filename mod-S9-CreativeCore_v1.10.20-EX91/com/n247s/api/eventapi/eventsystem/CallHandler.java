// 
// Decompiled by Procyon v0.6.0
// 

package com.n247s.api.eventapi.eventsystem;

import com.n247s.api.eventapi.EventApi;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.HashMap;
import java.util.List;
import org.apache.logging.log4j.Logger;

public abstract class CallHandler
{
    private static final Logger log;
    protected final List<Object> entryCheckList;
    protected final HashMap<CustomEventSubscribe.Priority, LinkedHashMap> instanceMap;
    protected final Class<? extends EventType> eventType;
    
    public CallHandler(final Class<? extends EventType> eventType) {
        this.entryCheckList = new ArrayList<Object>();
        this.instanceMap = new HashMap<CustomEventSubscribe.Priority, LinkedHashMap>();
        this.eventType = eventType;
        this.instanceMap.put(CustomEventSubscribe.Priority.Highest, new LinkedHashMap());
        this.instanceMap.put(CustomEventSubscribe.Priority.High, new LinkedHashMap());
        this.instanceMap.put(CustomEventSubscribe.Priority.Normal, new LinkedHashMap());
        this.instanceMap.put(CustomEventSubscribe.Priority.Low, new LinkedHashMap());
        this.instanceMap.put(CustomEventSubscribe.Priority.Lowest, new LinkedHashMap());
    }
    
    protected abstract boolean CallInstances(final EventType p0);
    
    protected final void RegisterEventListener(final CustomEventSubscribe.Priority priority, final Object Listener, final Method method) {
        this.instanceMap.get(priority).put(Listener, method);
        this.entryCheckList.add(Listener);
    }
    
    protected final void removeListener(final CustomEventSubscribe.Priority priority, final Object Listener) {
        final LinkedHashMap currenInstanceMap = this.instanceMap.get(priority);
        if (currenInstanceMap == null) {
            CallHandler.log.catching((Throwable)new NullPointerException("There is no Listner registered for this priority level " + priority.toString() + "!"));
        }
        if (currenInstanceMap.containsKey(Listener)) {
            currenInstanceMap.remove(Listener);
        }
        else {
            CallHandler.log.catching((Throwable)new NullPointerException("Current Listner has either changed its annotation value's or is not registered!"));
        }
    }
    
    static {
        log = EventApi.logger;
    }
}
