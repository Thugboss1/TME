// 
// Decompiled by Procyon v0.6.0
// 

package com.n247s.api.eventapi.eventsystem;

public abstract class EventType
{
    private boolean isCancelable;
    private boolean isCanceled;
    
    public EventType() {
        this.isCancelable = this.isCancelable();
        this.isCanceled = false;
    }
    
    public abstract boolean isCancelable();
    
    public final boolean getIsCancelable() {
        return this.isCancelable;
    }
    
    public final void CancelEvent() {
        if (this.isCancelable) {
            this.isCanceled = true;
        }
    }
    
    public final boolean isCanceled() {
        return this.isCanceled;
    }
    
    public final void unCancelEvent() {
        this.isCanceled = false;
    }
}
