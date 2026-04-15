// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.collect;

import com.google.common.collect.ImmutableMultimap;
import java.util.Iterator;
import java.util.Set;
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
    
    public boolean remove(final K key, final V value) {
        final T collection = this.map.get(key);
        return collection != null && collection.remove(value);
    }
    
    public boolean containsKey(final K key) {
        return this.map.containsKey(key);
    }
    
    public boolean contains(final K key, final V value) {
        final T collection = this.map.get(key);
        return collection != null && collection.contains(value);
    }
    
    public Set<Map.Entry<K, T>> entrySet() {
        return this.map.entrySet();
    }
    
    public int getTotalSize() {
        int size = 0;
        for (final T value : this.map.values()) {
            size += value.size();
        }
        return size;
    }
    
    public ImmutableMultimap<K, V> toImmutable() {
        final ImmutableMultimap.Builder<K, V> builder = (ImmutableMultimap.Builder<K, V>)ImmutableMultimap.builder();
        for (final Map.Entry<K, T> entry : this.map.entrySet()) {
            final K key = entry.getKey();
            for (final V value : entry.getValue()) {
                builder.put((Object)key, (Object)value);
            }
        }
        return (ImmutableMultimap<K, V>)builder.build();
    }
}
