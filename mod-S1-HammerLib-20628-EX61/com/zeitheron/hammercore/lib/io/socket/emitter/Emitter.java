// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.lib.io.socket.emitter;

import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ConcurrentMap;

public class Emitter
{
    private ConcurrentMap<String, ConcurrentLinkedQueue<Listener>> callbacks;
    
    public Emitter() {
        this.callbacks = new ConcurrentHashMap<String, ConcurrentLinkedQueue<Listener>>();
    }
    
    public Emitter on(final String event, final Listener fn) {
        ConcurrentLinkedQueue<Listener> callbacks = this.callbacks.get(event);
        if (callbacks == null) {
            callbacks = new ConcurrentLinkedQueue<Listener>();
            final ConcurrentLinkedQueue<Listener> tempCallbacks = this.callbacks.putIfAbsent(event, callbacks);
            if (tempCallbacks != null) {
                callbacks = tempCallbacks;
            }
        }
        callbacks.add(fn);
        return this;
    }
    
    public Emitter once(final String event, final Listener fn) {
        this.on(event, new OnceListener(event, fn));
        return this;
    }
    
    public Emitter off() {
        this.callbacks.clear();
        return this;
    }
    
    public Emitter off(final String event) {
        this.callbacks.remove(event);
        return this;
    }
    
    public Emitter off(final String event, final Listener fn) {
        final ConcurrentLinkedQueue<Listener> callbacks = this.callbacks.get(event);
        if (callbacks != null) {
            final Iterator<Listener> it = callbacks.iterator();
            while (it.hasNext()) {
                final Listener internal = it.next();
                if (sameAs(fn, internal)) {
                    it.remove();
                    break;
                }
            }
        }
        return this;
    }
    
    private static boolean sameAs(final Listener fn, final Listener internal) {
        return fn.equals(internal) || (internal instanceof OnceListener && fn.equals(((OnceListener)internal).fn));
    }
    
    public Emitter emit(final String event, final Object... args) {
        final ConcurrentLinkedQueue<Listener> callbacks = this.callbacks.get(event);
        if (callbacks != null) {
            for (final Listener fn : callbacks) {
                fn.call(args);
            }
        }
        return this;
    }
    
    public List<Listener> listeners(final String event) {
        final ConcurrentLinkedQueue<Listener> callbacks = this.callbacks.get(event);
        return (callbacks != null) ? new ArrayList<Listener>(callbacks) : new ArrayList<Listener>(0);
    }
    
    public boolean hasListeners(final String event) {
        final ConcurrentLinkedQueue<Listener> callbacks = this.callbacks.get(event);
        return callbacks != null && !callbacks.isEmpty();
    }
    
    private class OnceListener implements Listener
    {
        public final String event;
        public final Listener fn;
        
        public OnceListener(final String event, final Listener fn) {
            this.event = event;
            this.fn = fn;
        }
        
        @Override
        public void call(final Object... args) {
            Emitter.this.off(this.event, this);
            this.fn.call(args);
        }
    }
    
    public interface Listener
    {
        void call(final Object... p0);
    }
}
