// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.util;

import java.util.Objects;
import java.util.function.Predicate;
import java.util.HashMap;

public class DefaultedHashMap<K, V> extends HashMap<K, V>
{
    private V defaultValue;
    private Predicate<V> useDefaultPredicate;
    
    public DefaultedHashMap(final V defaultValue) {
        this(defaultValue, Objects::isNull);
    }
    
    public DefaultedHashMap(final V defaultValue, final Predicate<V> useDefaultPredicate) {
        this.defaultValue = defaultValue;
        this.useDefaultPredicate = useDefaultPredicate;
    }
    
    @Override
    public V get(final Object key) {
        final V value = super.get(key);
        return this.useDefaultPredicate.test(value) ? this.defaultValue : value;
    }
}
