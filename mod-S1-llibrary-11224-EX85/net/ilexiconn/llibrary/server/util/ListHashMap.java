// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.server.util;

import java.util.Iterator;
import java.util.Set;
import java.util.Map;
import java.util.LinkedHashMap;

public class ListHashMap<K, V> extends LinkedHashMap<K, V>
{
    public V getValue(final int index) {
        final Map.Entry<K, V> entry = this.getEntry(index);
        if (entry == null) {
            return null;
        }
        return entry.getValue();
    }
    
    public Map.Entry<K, V> getEntry(final int index) {
        final Set<Map.Entry<K, V>> entries = this.entrySet();
        int j = 0;
        for (final Map.Entry<K, V> entry : entries) {
            if (j++ == index) {
                return entry;
            }
        }
        return null;
    }
}
