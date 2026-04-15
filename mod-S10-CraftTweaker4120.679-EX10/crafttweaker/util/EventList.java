// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.util;

import crafttweaker.CraftTweakerAPI;
import crafttweaker.api.event.IEventHandle;

public class EventList<T>
{
    private EventNode first;
    private EventNode last;
    
    public EventList() {
        this.first = null;
        this.last = null;
    }
    
    public void clear() {
        final EventNode eventNode = null;
        this.last = eventNode;
        this.first = eventNode;
    }
    
    public IEventHandle add(final IEventHandler<T> handler) {
        final EventNode node = new EventNode(handler, this.last, null);
        synchronized (this) {
            if (this.first == null) {
                this.first = node;
            }
            if (this.last != null) {
                this.last.next = node;
            }
            this.last = node;
        }
        return node;
    }
    
    public boolean hasHandlers() {
        return this.first != null;
    }
    
    public boolean isEmpty() {
        return this.first == null;
    }
    
    public void publish(final T event) {
        EventNode current;
        synchronized (this) {
            current = this.first;
        }
        while (current != null) {
            try {
                current.handler.handle(event);
            }
            catch (final Throwable ex) {
                CraftTweakerAPI.logError(ex.getMessage(), ex);
            }
            synchronized (this) {
                current = current.next;
            }
        }
    }
    
    private class EventNode implements IEventHandle
    {
        private final IEventHandler<T> handler;
        private EventNode next;
        private EventNode prev;
        
        public EventNode(final IEventHandler<T> handler, final EventNode prev, final EventNode next) {
            this.handler = handler;
            this.prev = prev;
            this.next = next;
        }
        
        @Override
        public void close() {
            synchronized (EventList.this) {
                if (this.prev == null) {
                    EventList.this.first = this.next;
                }
                else {
                    this.prev.next = this.next;
                }
                if (this.next == null) {
                    EventList.this.last = this.prev;
                }
                else {
                    this.next.prev = this.prev;
                }
            }
        }
    }
}
