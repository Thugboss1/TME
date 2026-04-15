// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.lib.zlib.utils;

import java.util.Iterator;
import java.util.function.Function;
import java.util.ArrayList;
import java.util.function.ToIntFunction;
import java.util.List;
import java.util.AbstractList;

public class PriorityList<T> extends AbstractList<T>
{
    private List<T> sorted;
    private ToIntFunction<T> prio;
    
    public PriorityList() {
        this.sorted = new ArrayList<T>();
    }
    
    public void setPriority(final Function<T, Integer> i) {
        this.prio = i::apply;
    }
    
    public void setPriority(final ToIntFunction<T> i) {
        this.prio = i;
    }
    
    @Override
    public boolean add(final T elem) {
        final int p = this.prio.applyAsInt(elem);
        if (this.sorted.isEmpty()) {
            return this.sorted.add(elem);
        }
        for (int i = 0; i < this.sorted.size(); ++i) {
            final int cp = this.prio.applyAsInt(this.sorted.get(i));
            if (p < cp) {
                this.sorted.add(i, elem);
                return true;
            }
        }
        return this.sorted.add(elem);
    }
    
    public PriorityList<T> invert() {
        final PriorityList<T> pl = new PriorityList<T>();
        pl.prio = this.prio;
        for (int i = this.sorted.size() - 1; i >= 0; --i) {
            pl.sorted.add(this.sorted.get(i));
        }
        return pl;
    }
    
    public static <T> PriorityList<T> sort(final List<T> src, final Function<T, Integer> priority) {
        final PriorityList<T> pl = new PriorityList<T>();
        pl.setPriority(priority);
        for (final T i : src) {
            pl.add(i);
        }
        return pl;
    }
    
    @Override
    public T get(final int index) {
        return this.sorted.get(index);
    }
    
    @Override
    public int size() {
        return this.sorted.size();
    }
    
    public static class PriorityHolder<T>
    {
        public final T val;
        public final int prior;
        
        public PriorityHolder(final T value, final int priority) {
            this.val = value;
            this.prior = priority;
        }
        
        public static <K> Function<PriorityHolder<K>, Integer> sorter() {
            return (Function<PriorityHolder<K>, Integer>)(holder -> holder.prior);
        }
    }
}
