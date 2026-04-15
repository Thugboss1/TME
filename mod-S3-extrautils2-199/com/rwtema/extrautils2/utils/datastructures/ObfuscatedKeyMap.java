// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.utils.datastructures;

import javax.annotation.Nullable;
import java.util.Iterator;
import java.util.Map;
import gnu.trove.map.hash.TIntObjectHashMap;

public class ObfuscatedKeyMap<V>
{
    private final int seed;
    private final int max_search;
    private final TIntObjectHashMap<SubEntry<V>> map;
    
    public ObfuscatedKeyMap(final int seed, final int max_search, final TIntObjectHashMap<SubEntry<V>> map) {
        this.seed = seed;
        this.max_search = max_search;
        this.map = map;
    }
    
    public static <V> ObfuscatedKeyMap<V> compile(final Map<String, V> map, final int seed) {
        final TIntObjectHashMap<SubEntry<V>> hashMap = (TIntObjectHashMap<SubEntry<V>>)new TIntObjectHashMap();
        int max_len = 1;
        if (map.containsKey("")) {
            hashMap.put(0, (Object)new SubEntry(map.get(""), (byte)0, 0));
        }
        for (final Map.Entry<String, V> entry : map.entrySet()) {
            final String key = entry.getKey();
            int potentialHash = seed;
            int p = 0;
            int i = 0;
            while (true) {
                potentialHash = potentialHash * 63 + p * 31 + key.charAt(i);
                if (!hashMap.containsKey(potentialHash)) {
                    break;
                }
                if (++i >= key.length()) {
                    i = 0;
                }
                ++p;
            }
            hashMap.put(potentialHash, (Object)new SubEntry(entry.getKey(), entry.getValue()));
            max_len = Math.max(max_len, p + 1);
        }
        return new ObfuscatedKeyMap<V>(seed, max_len, hashMap);
    }
    
    @Nullable
    public V get(final String key) {
        if (!key.isEmpty()) {
            final int hash = key.hashCode();
            int potentialHash = this.seed;
            final byte length = (byte)key.length();
            int p = 0;
            int i = 0;
            while (p < this.max_search) {
                potentialHash = potentialHash * 63 + p * 31 + key.charAt(i);
                final SubEntry<V> v = (SubEntry<V>)this.map.get(potentialHash);
                if (v == null) {
                    return null;
                }
                if (length == v.length && hash == v.altHash) {
                    return v.value;
                }
                if (++i >= key.length()) {
                    i = 0;
                }
                ++p;
            }
            return null;
        }
        final SubEntry<V> subEntry = (SubEntry<V>)this.map.get(0);
        if (subEntry.length == 0 && subEntry.altHash == 0) {
            return subEntry.value;
        }
        return null;
    }
    
    private static class SubEntry<T>
    {
        T value;
        byte length;
        int altHash;
        
        public SubEntry(final String key, final T value) {
            this(value, (byte)key.length(), key.hashCode());
        }
        
        public SubEntry(final T value, final byte length, final int altHash) {
            this.value = value;
            this.length = length;
            this.altHash = altHash;
        }
    }
}
