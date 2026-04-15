// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.api.utils;

public interface IChangeListener
{
    void update(final int p0);
    
    default void update(final ListenerList list, final int id) {
        if (this.valid()) {
            this.update(id);
        }
    }
    
    boolean valid();
}
