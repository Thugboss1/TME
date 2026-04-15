// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.utils.datastructures;

import java.util.WeakHashMap;
import java.util.Map;
import com.google.common.collect.ForwardingMap;

public abstract class InitMap<K, V> extends ForwardingMap<K, V>
{
    final Map<K, V> base;
    
    public InitMap(final Map base) {
        this.base = base;
    }
    
    public InitMap() {
        this(new WeakHashMap());
    }
    
    protected Map<K, V> delegate() {
        return this.base;
    }
    
    protected abstract V initValue(final K p0);
    
    public V get(final Object key) {
        V v = (V)super.get(key);
        if (v == null) {
            final K k = (K)key;
            v = this.initValue(k);
            this.put((Object)k, (Object)v);
        }
        return v;
    }
}
