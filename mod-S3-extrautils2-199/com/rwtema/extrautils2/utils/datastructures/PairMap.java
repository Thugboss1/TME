// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.utils.datastructures;

import java.util.HashMap;

public class PairMap<K extends Comparable<K>, V>
{
    HashMap<K, HashMap<K, V>> map;
    
    public PairMap() {
        this.map = new HashMap<K, HashMap<K, V>>();
    }
    
    public V get(final K a, final K b) {
        if (a.compareTo(b) <= 0) {
            return this.doGet(a, b);
        }
        return this.doGet(b, a);
    }
    
    private V doGet(final K low, final K high) {
        final HashMap<K, V> subMap = this.map.get(low);
        if (subMap == null) {
            return null;
        }
        return subMap.get(high);
    }
    
    public V put(final K a, final K b, final V val) {
        if (a.compareTo(b) <= 0) {
            return this.doPut(a, b, val);
        }
        return this.doPut(b, a, val);
    }
    
    private V doPut(final K low, final K high, final V val) {
        return this.map.computeIfAbsent(low, t -> new HashMap()).put(high, val);
    }
}
