// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils;

import java.util.IdentityHashMap;

public class IdentityHashMapWC<K, V> extends IdentityHashMap<K, V>
{
    public final IdentityHashMap<K, V> constants;
    
    public IdentityHashMapWC() {
        this.constants = new IdentityHashMap<K, V>();
    }
    
    public V putConstant(final K k, final V v) {
        return this.constants.put(k, v);
    }
    
    @Override
    public boolean containsKey(final Object key) {
        return super.containsKey(key) || this.constants.containsKey(key);
    }
    
    @Override
    public boolean containsValue(final Object value) {
        return super.containsValue(value) || this.constants.containsValue(value);
    }
    
    @Override
    public V get(final Object key) {
        return this.constants.containsKey(key) ? this.constants.get(key) : super.get(key);
    }
    
    public V getSkipConst(final K key) {
        return super.get(key);
    }
}
