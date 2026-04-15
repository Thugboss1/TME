// 
// Decompiled by Procyon v0.6.0
// 

package com.n247s.api.eventapi.eventsystem;

import com.n247s.api.eventapi.EventApi;
import java.lang.reflect.Modifier;
import java.util.List;
import java.lang.reflect.Method;
import java.lang.annotation.Annotation;
import java.util.HashMap;
import org.apache.logging.log4j.Logger;

public class EventBus
{
    private static final Logger log;
    protected final HashMap<Class<? extends EventType>, CallHandler> EventList;
    
    public EventBus() {
        this.EventList = new HashMap<Class<? extends EventType>, CallHandler>();
    }
    
    public boolean raiseEvent(final EventType eventType) {
        try {
            final Class eventClass = eventType.getClass();
            if (!this.EventList.containsKey(eventClass)) {
                this.EventList.put(eventClass, new EventApiCallHandler(eventClass));
            }
            return this.EventList.get(eventClass).CallInstances(eventType);
        }
        catch (final Exception e) {
            EventBus.log.catching((Throwable)e);
            return false;
        }
    }
    
    public void bindCallHandler(final CallHandler callHandler) {
        if (this.EventList.containsKey(callHandler.eventType)) {
            this.EventList.remove(callHandler.eventType);
        }
        this.EventList.put(callHandler.eventType, callHandler);
    }
    
    public void RegisterEventListener(final Object listener) {
        Class clazz;
        if (!(listener instanceof Class)) {
            clazz = listener.getClass();
        }
        else {
            clazz = (Class)listener;
        }
        final Method[] methods = clazz.getMethods();
        for (int i = 0; i < methods.length; ++i) {
            final Method currentMethod = methods[i];
            if (currentMethod.isAnnotationPresent(CustomEventSubscribe.class)) {
                if (currentMethod.getParameterTypes().length > 1) {
                    EventBus.log.catching((Throwable)new IllegalArgumentException("An CustomEventSubScribed Method Can't have more than one Parameter!"));
                }
                if (!EventType.class.isAssignableFrom(currentMethod.getParameterTypes()[0])) {
                    EventBus.log.catching((Throwable)new IllegalArgumentException("The Parameter isn't an EventType!"));
                }
                final CustomEventSubscribe annotation = currentMethod.getAnnotation(CustomEventSubscribe.class);
                final Class<? extends EventType> methodEventType = (Class<? extends EventType>)currentMethod.getParameterTypes()[0];
                this.getCallHandlerFromEventType(methodEventType).RegisterEventListener(annotation.eventPriority(), listener, currentMethod);
            }
        }
    }
    
    public void RegisterEventListners(final List<Object> listenersList) {
        for (int i = 0; i < listenersList.size(); ++i) {
            this.RegisterEventListener(listenersList.get(i));
        }
    }
    
    public void removeEventListener(final Object Listener) {
        Class clazz;
        if (!(Listener instanceof Class)) {
            clazz = Listener.getClass();
        }
        else {
            clazz = (Class)Listener;
        }
        final Method[] methodArray = clazz.getMethods();
        for (int i = 0; i < methodArray.length; ++i) {
            final Method currentMethod = methodArray[i];
            if (currentMethod.isAnnotationPresent(CustomEventSubscribe.class)) {
                if (currentMethod.getParameterTypes().length > 1) {
                    EventBus.log.catching((Throwable)new IllegalArgumentException("An CustomEventSubScribed Method Can't have more than one Parameter!"));
                }
                if (Listener instanceof Class && !Modifier.isStatic(currentMethod.getModifiers())) {
                    EventBus.log.catching((Throwable)new IllegalArgumentException("An CustomEventSubScribed Method Can't be non-static if you register an Class Object!"));
                }
                if (!EventType.class.isAssignableFrom(currentMethod.getParameterTypes()[0])) {
                    EventBus.log.catching((Throwable)new IllegalArgumentException("The Parameter of a CustomEventSubscribed method isn't an EventType!"));
                }
                final CustomEventSubscribe annotation = currentMethod.getAnnotation(CustomEventSubscribe.class);
                final Class<? extends EventType> methodEventType = (Class<? extends EventType>)currentMethod.getParameterTypes()[0];
                this.getCallHandlerFromEventType(methodEventType).removeListener(annotation.eventPriority(), Listener);
            }
        }
    }
    
    public void removeEventListeners(final List<Object> listenersList) {
        for (int i = 0; i < listenersList.size(); ++i) {
            this.removeEventListener(listenersList.get(i));
        }
    }
    
    public CallHandler getCallHandlerFromEventType(final Class<? extends EventType> eventTypeClass) {
        if (!this.EventList.containsKey(eventTypeClass)) {
            this.EventList.put(eventTypeClass, new EventApiCallHandler(eventTypeClass));
        }
        return this.EventList.get(eventTypeClass);
    }
    
    static {
        log = EventApi.logger;
    }
}
