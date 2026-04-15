// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.utils.type;

import java.util.Map;

public class Pair<K, V> implements Map.Entry<K, V>
{
    public final K key;
    public V value;
    
    public Pair(final K key, final V value) {
        this.key = key;
        this.value = value;
    }
    
    @Override
    public K getKey() {
        return this.key;
    }
    
    @Override
    public V getValue() {
        return this.value;
    }
    
    @Override
    public V setValue(final V value) {
        return this.value = value;
    }
    
    @Override
    public int hashCode() {
        return this.key.hashCode();
    }
    
    public boolean is(final K key) {
        if (this.key != null) {
            return this.key.equals(key);
        }
        return this.key == key;
    }
    
    @Override
    public boolean equals(final Object obj) {
        return obj instanceof Pair && this.key.equals(((Pair)obj).key);
    }
    
    @Override
    public String toString() {
        return "[" + this.key + "=" + this.value + "]";
    }
}
