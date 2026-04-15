// 
// Decompiled by Procyon v0.6.0
// 

package com.n247s.api.eventapi.eventsystem;

import com.n247s.api.eventapi.EventApi;
import java.lang.reflect.InvocationTargetException;
import java.util.Collection;
import java.lang.reflect.Modifier;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.LinkedHashMap;
import java.util.Iterator;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.List;
import org.apache.logging.log4j.Logger;

public class EventApiCallHandler extends CallHandler
{
    private static final Logger log;
    
    public EventApiCallHandler(final Class<? extends EventType> eventType) {
        super(eventType);
    }
    
    @Override
    protected boolean CallInstances(final EventType eventType) {
        boolean isCanceled = false;
        try {
            isCanceled = this.CallInstancesInOrder(eventType);
        }
        catch (final Exception e) {
            EventApiCallHandler.log.catching((Throwable)e);
        }
        return isCanceled;
    }
    
    protected boolean CallInstancesWithBlackList(final EventType eventTypeInstance, final List blackList) {
        try {
            for (int i = 0; i < 5; ++i) {
                final HashMap linkedHashMap = this.instanceMap.get(CustomEventSubscribe.Priority.getPriorityInOrder(i));
                if (linkedHashMap != null) {
                    for (final Object originalEntry : linkedHashMap.keySet()) {
                        if (blackList.contains(originalEntry)) {
                            blackList.remove(originalEntry);
                        }
                        else {
                            this.callEventMethod(linkedHashMap.get(originalEntry), originalEntry, eventTypeInstance);
                        }
                    }
                }
            }
            if (blackList.size() > 0) {
                EventApiCallHandler.log.error("Not all Objects from the blackList can be resolved!, report this to the modAuthor!");
            }
        }
        catch (final Exception e) {
            EventApiCallHandler.log.catching((Throwable)e);
        }
        return eventTypeInstance.isCanceled();
    }
    
    protected boolean CallInstancesInOrder(final EventType eventTypeInstance) {
        try {
            for (int i = 0; i < 5; ++i) {
                final LinkedHashMap linkedHashMap = this.instanceMap.get(CustomEventSubscribe.Priority.getPriorityInOrder(i));
                if (linkedHashMap != null) {
                    for (final Object originalEntry : linkedHashMap.keySet()) {
                        this.callEventMethod(linkedHashMap.get(originalEntry), originalEntry, eventTypeInstance);
                    }
                }
            }
        }
        catch (final Exception e) {
            if (!(e instanceof ConcurrentModificationException)) {
                EventApiCallHandler.log.catching((Throwable)e);
            }
        }
        return eventTypeInstance.isCanceled();
    }
    
    protected boolean CallInstancesInOrder(final EventType eventTypeInstance, final List orderList) {
        final List calledInstanceList = new ArrayList();
        if (orderList != null) {
            try {
                boolean containsMethod = false;
                for (int i = 0; i < orderList.size(); ++i) {
                    final Object originalEntry = orderList.get(i);
                    if (this.entryCheckList.contains(originalEntry)) {
                        Class clazz;
                        if (!(originalEntry instanceof Class)) {
                            clazz = originalEntry.getClass();
                        }
                        else {
                            clazz = (Class)originalEntry;
                        }
                        final Method[] methodArray = clazz.getMethods();
                        for (int j = 0; j < methodArray.length; ++j) {
                            final Method currentMethod = methodArray[j];
                            if (currentMethod.isAnnotationPresent(CustomEventSubscribe.class)) {
                                if (currentMethod.getParameterTypes().length > 1) {
                                    EventApiCallHandler.log.catching((Throwable)new IllegalArgumentException("An CustomEventSubScribed Method Can't have more than one Parameter!"));
                                }
                                if (originalEntry instanceof Class && !Modifier.isStatic(currentMethod.getModifiers())) {
                                    EventApiCallHandler.log.catching((Throwable)new IllegalArgumentException("An CustomEventSubScribed Method Can't be non-static if you register an Class Object!"));
                                }
                                if (this.eventType.isAssignableFrom(currentMethod.getParameterTypes()[0])) {
                                    this.callEventMethod(currentMethod, originalEntry, eventTypeInstance);
                                    containsMethod = true;
                                }
                                else {
                                    EventApiCallHandler.log.catching((Throwable)new IllegalArgumentException("The Parameter of a CustomEventSubscribed method isn't an EventType!"));
                                }
                            }
                        }
                        if (containsMethod) {
                            containsMethod = false;
                        }
                        else {
                            EventApiCallHandler.log.catching((Throwable)new IllegalArgumentException("Class " + clazz.getName() + " doesn't contain an eventMethod!"));
                        }
                    }
                }
                calledInstanceList.addAll(orderList);
            }
            catch (final Exception e) {
                EventApiCallHandler.log.catching((Throwable)e);
            }
        }
        else {
            this.CallInstancesInOrder(eventTypeInstance);
        }
        return eventTypeInstance.isCanceled();
    }
    
    protected boolean CallInstancesInOrderWithBlackList(final EventType eventTypeInstance, final List orderList, final List blackList) {
        final List calledInstanceList = new ArrayList();
        for (int i = 0; i < blackList.size(); ++i) {
            final Object current = blackList.get(i);
            if (orderList.contains(current)) {
                orderList.remove(current);
            }
        }
        if (orderList != null) {
            try {
                boolean containsMethod = false;
                for (int j = 0; j < orderList.size(); ++j) {
                    final Object originalEntry = orderList.get(j);
                    if (this.entryCheckList.contains(originalEntry)) {
                        Class clazz;
                        if (!(originalEntry instanceof Class)) {
                            clazz = originalEntry.getClass();
                        }
                        else {
                            clazz = (Class)originalEntry;
                        }
                        final Method[] methodArray = clazz.getMethods();
                        for (int k = 0; k < methodArray.length; ++k) {
                            final Method currentMethod = methodArray[k];
                            if (currentMethod.isAnnotationPresent(CustomEventSubscribe.class)) {
                                if (currentMethod.getParameterTypes().length > 1) {
                                    EventApiCallHandler.log.catching((Throwable)new IllegalArgumentException("An CustomEventSubScribed Method Can't have more than one Parameter!"));
                                }
                                if (originalEntry instanceof Class && !Modifier.isStatic(currentMethod.getModifiers())) {
                                    EventApiCallHandler.log.catching((Throwable)new IllegalArgumentException("An CustomEventSubScribed Method Can't be non-static if you register an Class Object!"));
                                }
                                if (this.eventType.isAssignableFrom(currentMethod.getParameterTypes()[0])) {
                                    this.callEventMethod(currentMethod, originalEntry, eventTypeInstance);
                                    containsMethod = true;
                                }
                                else {
                                    EventApiCallHandler.log.catching((Throwable)new IllegalArgumentException("The Parameter of a CustomEventSubscribed method isn't an EventType!"));
                                }
                            }
                        }
                        if (containsMethod) {
                            containsMethod = false;
                        }
                        else {
                            EventApiCallHandler.log.catching((Throwable)new IllegalArgumentException("Class " + clazz.getName() + " doesn't contain an eventMethod!"));
                        }
                    }
                }
                calledInstanceList.addAll(orderList);
            }
            catch (final Exception e) {
                EventApiCallHandler.log.catching((Throwable)e);
            }
        }
        else {
            this.CallInstancesWithBlackList(eventTypeInstance, blackList);
        }
        if (blackList.size() > 0) {
            calledInstanceList.addAll(blackList);
        }
        return eventTypeInstance.isCanceled();
    }
    
    protected boolean CallInstancesWithWhiteList(final EventType eventTypeInstance, final List whiteList) {
        try {
            boolean containsMethod = false;
            for (int i = 0; i < whiteList.size(); ++i) {
                final Object originalEntry = whiteList.get(i);
                if (this.entryCheckList.contains(originalEntry)) {
                    Class clazz;
                    if (!(originalEntry instanceof Class)) {
                        clazz = originalEntry.getClass();
                    }
                    else {
                        clazz = (Class)originalEntry;
                    }
                    final Method[] methodArray = clazz.getMethods();
                    for (int j = 0; j < methodArray.length; ++j) {
                        final Method currentMethod = methodArray[j];
                        if (currentMethod.isAnnotationPresent(CustomEventSubscribe.class)) {
                            if (currentMethod.getParameterTypes().length > 1) {
                                EventApiCallHandler.log.catching((Throwable)new IllegalArgumentException("An CustomEventSubScribed Method Can't have more than one Parameter!"));
                            }
                            if (originalEntry instanceof Class && !Modifier.isStatic(currentMethod.getModifiers())) {
                                EventApiCallHandler.log.catching((Throwable)new IllegalArgumentException("An CustomEventSubScribed Method Can't be non-static if you register an Class Object!"));
                            }
                            if (this.eventType.isAssignableFrom(currentMethod.getParameterTypes()[0])) {
                                this.callEventMethod(currentMethod, originalEntry, eventTypeInstance);
                                containsMethod = true;
                            }
                            else {
                                EventApiCallHandler.log.catching((Throwable)new IllegalArgumentException("The Parameter of a CustomEventSubscribed method isn't an EventType!"));
                            }
                        }
                    }
                    if (containsMethod) {
                        containsMethod = false;
                    }
                    else {
                        EventApiCallHandler.log.catching((Throwable)new IllegalArgumentException("Class " + clazz.getName() + " doesn't contain an eventMethod!"));
                    }
                }
            }
        }
        catch (final Exception e) {
            EventApiCallHandler.log.catching((Throwable)e);
        }
        return eventTypeInstance.isCanceled();
    }
    
    protected void callEventMethod(final Method method, final Object instance, final Object... methodArguments) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        method.setAccessible(true);
        method.invoke(instance, methodArguments);
    }
    
    static {
        log = EventApi.logger;
    }
}
