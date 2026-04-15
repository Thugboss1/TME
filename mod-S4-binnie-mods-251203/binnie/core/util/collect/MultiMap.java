// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.util.collect;

import java.util.Iterator;
import java.util.HashMap;
import java.util.function.Supplier;
import java.util.function.Function;
import java.util.Map;
import java.util.Collection;

public class MultiMap<K, V, T extends Collection<V>>
{
    protected final Map<K, T> map;
    private final Function<K, T> collectionMappingFunction;
    
    public MultiMap(final Supplier<T> collectionSupplier) {
        this((Map)new HashMap(), collectionSupplier);
    }
    
    public MultiMap(final Map<K, T> map, final Supplier<T> collectionSupplier) {
        this.map = map;
        this.collectionMappingFunction = (Function<K, T>)(k -> collectionSupplier.get());
    }
    
    public T get(final K key) {
        return this.map.computeIfAbsent(key, (Function<? super K, ? extends T>)this.collectionMappingFunction);
    }
    
    public boolean put(final K key, final V value) {
        return this.get(key).add(value);
    }
    
    public boolean contains(final K key, final V value) {
        return this.get(key).contains(value);
    }
    
    public void clear() {
        this.map.clear();
    }
    
    public boolean isEmpty() {
        for (final Collection<V> values : this.map.values()) {
            if (!values.isEmpty()) {
                return false;
            }
        }
        return true;
    }
}
