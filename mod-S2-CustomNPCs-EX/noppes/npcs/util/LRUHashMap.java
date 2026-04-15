// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.util;

import java.util.Map;
import java.util.LinkedHashMap;

public class LRUHashMap<K, V> extends LinkedHashMap<K, V>
{
    private final int maxSize;
    
    public LRUHashMap(final int size) {
        super(size, 0.75f, true);
        this.maxSize = size;
    }
    
    @Override
    protected boolean removeEldestEntry(final Map.Entry<K, V> eldest) {
        return this.size() > this.maxSize;
    }
}
