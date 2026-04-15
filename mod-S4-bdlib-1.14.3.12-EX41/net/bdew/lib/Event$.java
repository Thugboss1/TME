// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib;

public final class Event$
{
    public static final Event$ MODULE$;
    
    static {
        new Event$();
    }
    
    public Event0 apply() {
        return new Event0();
    }
    
    public <T> Event1<T> apply() {
        return new Event1<T>();
    }
    
    public <T, R> Event2<T, R> apply() {
        return new Event2<T, R>();
    }
    
    private Event$() {
        MODULE$ = this;
    }
}
