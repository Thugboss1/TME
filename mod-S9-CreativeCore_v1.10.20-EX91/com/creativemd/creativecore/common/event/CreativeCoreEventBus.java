// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.event;

import com.n247s.api.eventapi.eventsystem.CallHandler;
import java.util.Iterator;
import com.creativemd.creativecore.CreativeCore;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.n247s.api.eventapi.eventsystem.EventType;
import java.util.ArrayList;
import com.n247s.api.eventapi.eventsystem.EventBus;

public class CreativeCoreEventBus extends EventBus
{
    public ArrayList<EventType> eventsToRaise;
    private boolean isClient;
    
    public CreativeCoreEventBus(final boolean isClient) {
        this.eventsToRaise = new ArrayList<EventType>();
        this.isClient = isClient;
        if (isClient) {
            this.initClient();
        }
        else {
            this.initServer();
        }
    }
    
    public void initServer() {
        if (CreativeTickHandler.ServerEvents != null) {
            CreativeTickHandler.ServerEvents.add(this);
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void initClient() {
        if (CreativeTickHandler.ClientEvents != null) {
            CreativeTickHandler.ClientEvents.add(this);
        }
    }
    
    public boolean raiseEvent(final EventType event, final boolean force) {
        if (event.isCancelable() || force) {
            if (!this.EventList.containsKey(event.getClass())) {
                this.EventList.put(event.getClass(), new CreativeCoreCallHandler(event.getClass()));
            }
            return this.EventList.get(event.getClass()).CallInstances(event);
        }
        this.eventsToRaise.add(event);
        return false;
    }
    
    @Override
    public boolean raiseEvent(final EventType eventType) {
        try {
            final Class eventClass = eventType.getClass();
            if (!this.EventList.containsKey(eventClass)) {
                this.EventList.put(eventClass, new CreativeCoreCallHandler(eventClass));
            }
            return this.EventList.get(eventClass).CallInstances(eventType);
        }
        catch (final Exception e) {
            CreativeCore.LOGGER.catching((Throwable)e);
            return false;
        }
    }
    
    public void bindCreativeCoreCallHandler(final CreativeCoreCallHandler callHandler) {
        if (this.EventList.containsKey(callHandler.getEventType())) {
            this.EventList.remove(callHandler.getEventType());
        }
        this.EventList.put(callHandler.getEventType(), callHandler);
    }
    
    public void removeAllEventListeners() {
        for (final Object value : this.EventList.values()) {
            ((CreativeCoreCallHandler)value).getInstanceMap().clear();
        }
        this.EventList.clear();
        if (this.isClient) {
            this.removeTickEventClient();
        }
        else {
            this.removeTickEventServer();
        }
    }
    
    public void removeTickEventServer() {
        CreativeTickHandler.ServerEvents.remove(this);
    }
    
    @SideOnly(Side.CLIENT)
    public void removeTickEventClient() {
        CreativeTickHandler.ClientEvents.remove(this);
    }
    
    @Override
    public CallHandler getCallHandlerFromEventType(final Class<? extends EventType> eventTypeClass) {
        if (!this.EventList.containsKey(eventTypeClass)) {
            this.EventList.put(eventTypeClass, new CreativeCoreCallHandler(eventTypeClass));
        }
        return this.EventList.get(eventTypeClass);
    }
}
