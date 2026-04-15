// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.api.utils;

import java.util.stream.Stream;
import java.util.ArrayList;

public class ListenerList<T> extends ArrayList<IChangeListener> implements IChangeListener
{
    public final T holder;
    
    public ListenerList(final T holder) {
        this.holder = holder;
    }
    
    @Override
    public Stream<IChangeListener> stream() {
        this.validate();
        return super.stream();
    }
    
    public void validate() {
        this.removeIf(l -> !l.valid());
    }
    
    public void addListener(final IChangeListener listener) {
        if (!this.contains(listener)) {
            this.add(listener);
        }
    }
    
    @Override
    public boolean contains(final Object o) {
        return this == o || super.contains(o);
    }
    
    @Override
    public void update(final int id) {
        this.validate();
        this.forEach(l -> l.update(this, id));
    }
    
    @Override
    public boolean valid() {
        return false;
    }
}
