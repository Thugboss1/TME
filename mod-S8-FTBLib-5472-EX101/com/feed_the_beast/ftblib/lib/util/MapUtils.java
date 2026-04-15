// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.util;

import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;
import java.util.Comparator;
import java.util.Iterator;
import java.util.HashMap;
import java.util.Map;

public class MapUtils
{
    public static <K, V> Map<V, K> inverse(final Map<K, V> map) {
        final Map<V, K> map2 = new HashMap<V, K>();
        for (final Map.Entry<K, V> e : map.entrySet()) {
            map2.put(e.getValue(), e.getKey());
        }
        return map2;
    }
    
    public static <K, V> List<Map.Entry<K, V>> sortedEntryList(final Map<K, V> map, @Nullable Comparator<Map.Entry<K, V>> c) {
        if (c == null) {
            c = ((o1, o2) -> o1.getKey().compareTo(o2.getKey()));
        }
        final List<Map.Entry<K, V>> list = new ArrayList<Map.Entry<K, V>>(map.entrySet());
        list.sort(c);
        return list;
    }
    
    public static <K, V> List<V> values(final Map<K, V> map, final Comparator<Map.Entry<K, V>> c) {
        final List<V> list = new ArrayList<V>();
        for (final Map.Entry<?, V> entry : sortedEntryList((Map<Object, Object>)map, (Comparator<Map.Entry<Object, Object>>)c)) {
            list.add(entry.getValue());
        }
        return list;
    }
    
    public static <K, V> Comparator<Map.Entry<K, V>> byKeyNames(final boolean ignoreCase) {
        return (o1, o2) -> {
            if (ignoreCase) {
                return String.valueOf(o1.getKey()).compareToIgnoreCase(String.valueOf(o2.getKey()));
            }
            else {
                return String.valueOf(o1.getKey()).compareTo(String.valueOf(o2.getKey()));
            }
        };
    }
    
    public static <K, V> void sortMap(final Map<K, V> map, final Comparator<Map.Entry<K, V>> comparator) {
        if (!map.isEmpty()) {
            final List<Map.Entry<K, V>> list = new ArrayList<Map.Entry<K, V>>();
            list.addAll(map.entrySet());
            list.sort(comparator);
            map.clear();
            for (final Map.Entry<K, V> e : list) {
                map.put(e.getKey(), e.getValue());
            }
        }
    }
}
