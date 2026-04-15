// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.utils.type;

import java.util.Iterator;
import java.util.Map;
import java.util.LinkedHashMap;

public class LinkedHashMapInteger<K> extends LinkedHashMap<K, Integer>
{
    public LinkedHashMapInteger() {
    }
    
    public LinkedHashMapInteger(final Map<? extends K, ? extends Integer> paramMap) {
        super(paramMap);
    }
    
    @Override
    public Integer put(final K paramK, final Integer paramV) {
        Integer value = this.get(paramK);
        if (value != null) {
            value += paramV;
        }
        else {
            value = paramV;
        }
        return super.put(paramK, value);
    }
    
    @Override
    public void putAll(final Map<? extends K, ? extends Integer> paramMap) {
        for (final Map.Entry<? extends K, ? extends Integer> entry : paramMap.entrySet()) {
            this.put(entry.getKey(), (Integer)entry.getValue());
        }
    }
}
