// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.util.collection;

import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;

public class CollectionUtils
{
    public static <K, V> Map<K, V> newMapOrEnumMap(final Class<K> keyClass) {
        return (Map<K, V>)(keyClass.isEnum() ? newEnumMapUnchecked((Class<Object>)keyClass) : new HashMap<Object, Object>());
    }
    
    private static <K, V, E extends Enum<E>> Map<K, V> newEnumMapUnchecked(final Class<K> keyClass) {
        return new EnumMap<K, V>(keyClass);
    }
}
