// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.utils.datastructures;

import java.util.Collection;
import java.util.Collections;
import java.util.Set;
import javax.annotation.Nullable;
import java.util.Map;

public class DummyMap<K, V> implements Map<K, V>
{
    @Override
    public int size() {
        return 0;
    }
    
    @Override
    public boolean isEmpty() {
        return true;
    }
    
    @Override
    public boolean containsKey(final Object o) {
        return false;
    }
    
    @Override
    public boolean containsValue(final Object o) {
        return false;
    }
    
    @Nullable
    @Override
    public V get(final Object o) {
        return null;
    }
    
    @Nullable
    @Override
    public V put(final K k, final V v) {
        return null;
    }
    
    @Nullable
    @Override
    public V remove(final Object o) {
        return null;
    }
    
    @Override
    public void putAll(final Map<? extends K, ? extends V> map) {
    }
    
    @Override
    public void clear() {
    }
    
    @Override
    public Set<K> keySet() {
        return Collections.emptySet();
    }
    
    @Override
    public Collection<V> values() {
        return (Collection<V>)Collections.emptySet();
    }
    
    @Override
    public Set<Entry<K, V>> entrySet() {
        return Collections.emptySet();
    }
}
