// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.lib.zlib.utils;

import java.util.Collection;
import java.util.ArrayList;

public class LimitedList<E> extends ArrayList<E>
{
    public final int capacity;
    public final boolean removeIfFull;
    
    public LimitedList(final int capacity, final boolean removeIfFull) {
        this.capacity = capacity;
        this.removeIfFull = removeIfFull;
    }
    
    @Override
    public boolean add(final E e) {
        if (this.size() >= this.capacity) {
            if (!this.removeIfFull) {
                return false;
            }
            this.remove(0);
        }
        return super.add(e);
    }
    
    @Override
    public void add(final int index, final E element) {
        if (this.size() >= this.capacity) {
            if (!this.removeIfFull) {
                return;
            }
            this.remove(0);
        }
        super.add(index, element);
    }
    
    @Override
    public boolean addAll(final Collection<? extends E> c) {
        if (this.removeIfFull && this.size() + c.size() >= this.capacity) {
            this.removeRange(0, this.size() + c.size() - this.capacity + 1);
        }
        final ArrayList<E> nc0 = new ArrayList<E>();
        final ArrayList<E> nc2 = new ArrayList<E>();
        nc2.addAll(c);
        while (this.size() + nc2.size() < this.capacity && !nc2.isEmpty()) {
            nc0.add(nc2.remove(nc2.size() - 1));
        }
        return super.addAll((Collection<? extends E>)nc0);
    }
    
    @Override
    public boolean addAll(final int index, final Collection<? extends E> c) {
        if (this.removeIfFull && this.size() + c.size() >= this.capacity) {
            this.removeRange(0, this.size() + c.size() - this.capacity + 1);
        }
        final ArrayList<E> nc0 = new ArrayList<E>();
        final ArrayList<E> nc2 = new ArrayList<E>();
        nc2.addAll(index, c);
        while (this.size() + nc2.size() < this.capacity && !nc2.isEmpty()) {
            nc0.add(nc2.remove(nc2.size() - 1));
        }
        return super.addAll((Collection<? extends E>)nc0);
    }
}
