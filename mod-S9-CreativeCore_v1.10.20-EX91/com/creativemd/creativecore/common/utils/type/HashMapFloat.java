// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.utils.type;

import java.util.Iterator;
import java.util.Map;
import java.util.HashMap;

public class HashMapFloat<K> extends HashMap<K, Float>
{
    public HashMapFloat() {
    }
    
    public HashMapFloat(final Map<? extends K, ? extends Float> paramMap) {
        super(paramMap);
    }
    
    @Override
    public Float put(final K paramK, final Float paramV) {
        Float value = this.get(paramK);
        if (value != null) {
            value += paramV;
        }
        else {
            value = paramV;
        }
        return super.put(paramK, value);
    }
    
    @Override
    public void putAll(final Map<? extends K, ? extends Float> paramMap) {
        for (final Map.Entry<? extends K, ? extends Float> entry : paramMap.entrySet()) {
            this.put(entry.getKey(), (Float)entry.getValue());
        }
    }
}
