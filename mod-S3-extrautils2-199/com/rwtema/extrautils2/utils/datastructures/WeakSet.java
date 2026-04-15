// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.utils.datastructures;

import javax.annotation.Nonnull;
import java.util.Iterator;
import java.util.WeakHashMap;
import java.util.Map;
import java.util.Set;
import java.util.AbstractSet;

public class WeakSet<E> extends AbstractSet<E> implements Set<E>
{
    private static final Object PRESENT;
    private final transient Map<E, Object> map;
    
    public WeakSet() {
        this((WeakHashMap)new WeakHashMap());
    }
    
    public WeakSet(final WeakHashMap<E, Object> baseMap) {
        this.map = baseMap;
    }
    
    @Nonnull
    @Override
    public Iterator<E> iterator() {
        return this.map.keySet().iterator();
    }
    
    @Override
    public int size() {
        return this.map.size();
    }
    
    @Override
    public boolean isEmpty() {
        return this.map.isEmpty();
    }
    
    @Override
    public boolean contains(final Object o) {
        return this.map.containsKey(o);
    }
    
    @Override
    public boolean add(final E e) {
        return this.map.put(e, WeakSet.PRESENT) == null;
    }
    
    @Override
    public boolean remove(final Object o) {
        return this.map.remove(o) == WeakSet.PRESENT;
    }
    
    @Override
    public void clear() {
        this.map.clear();
    }
    
    static {
        PRESENT = new Object();
    }
}
