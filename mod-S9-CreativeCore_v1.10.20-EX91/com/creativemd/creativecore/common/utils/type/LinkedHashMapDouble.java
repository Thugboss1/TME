// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.utils.type;

import java.util.Iterator;
import java.util.Map;
import java.util.LinkedHashMap;

public class LinkedHashMapDouble<K> extends LinkedHashMap<K, Double>
{
    public LinkedHashMapDouble() {
    }
    
    public LinkedHashMapDouble(final Map<? extends K, ? extends Double> paramMap) {
        super(paramMap);
    }
    
    @Override
    public Double put(final K paramK, final Double paramV) {
        Double value = this.get(paramK);
        if (value != null) {
            value += paramV;
        }
        else {
            value = paramV;
        }
        return super.put(paramK, value);
    }
    
    @Override
    public void putAll(final Map<? extends K, ? extends Double> paramMap) {
        for (final Map.Entry<? extends K, ? extends Double> entry : paramMap.entrySet()) {
            this.put(entry.getKey(), (Double)entry.getValue());
        }
    }
}
