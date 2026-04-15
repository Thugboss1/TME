// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.configurate.util;

import java.util.Collection;
import com.google.common.collect.ImmutableSet;
import java.util.Set;
import com.google.common.base.Objects;
import java.util.Map;
import java.util.LinkedHashMap;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.Comparator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

public class MapFactories
{
    private MapFactories() {
    }
    
    public static MapFactory unordered() {
        return new EqualsSupplier() {
            @Override
            public <K, V> ConcurrentMap<K, V> create() {
                return new ConcurrentHashMap<K, V>();
            }
        };
    }
    
    public static MapFactory sorted(final Comparator<Object> comparator) {
        return new EqualsSupplier() {
            @Override
            public <K, V> ConcurrentMap<K, V> create() {
                return new ConcurrentSkipListMap<K, V>(comparator);
            }
        };
    }
    
    public static MapFactory sortedNatural() {
        return new EqualsSupplier() {
            @Override
            public <K, V> ConcurrentMap<K, V> create() {
                return new ConcurrentSkipListMap<K, V>();
            }
        };
    }
    
    public static MapFactory insertionOrdered() {
        return new EqualsSupplier() {
            @Override
            public <K, V> ConcurrentMap<K, V> create() {
                return new SynchronizedWrapper<K, V>((Map)new LinkedHashMap());
            }
        };
    }
    
    private static class SynchronizedWrapper<K, V> implements ConcurrentMap<K, V>
    {
        private final Map<K, V> wrapped;
        
        private SynchronizedWrapper(final Map<K, V> wrapped) {
            this.wrapped = wrapped;
        }
        
        @Override
        public V putIfAbsent(final K k, final V v) {
            synchronized (this.wrapped) {
                if (this.wrapped.containsKey(k)) {
                    return this.wrapped.get(k);
                }
                this.wrapped.put(k, v);
            }
            return null;
        }
        
        @Override
        public boolean remove(final Object key, final Object expected) {
            synchronized (this.wrapped) {
                if (Objects.equal(expected, (Object)this.wrapped.get(key))) {
                    return this.wrapped.remove(key) != null;
                }
            }
            return false;
        }
        
        @Override
        public boolean replace(final K key, final V old, final V replace) {
            synchronized (this.wrapped) {
                if (Objects.equal((Object)old, (Object)this.wrapped.get(key))) {
                    this.wrapped.put(key, replace);
                    return true;
                }
            }
            return false;
        }
        
        @Override
        public V replace(final K k, final V v) {
            synchronized (this.wrapped) {
                if (this.wrapped.containsKey(k)) {
                    return this.wrapped.put(k, v);
                }
            }
            return null;
        }
        
        @Override
        public int size() {
            synchronized (this.wrapped) {
                return this.wrapped.size();
            }
        }
        
        @Override
        public boolean isEmpty() {
            synchronized (this.wrapped) {
                return this.wrapped.isEmpty();
            }
        }
        
        @Override
        public boolean containsKey(final Object o) {
            synchronized (this.wrapped) {
                return this.wrapped.containsKey(o);
            }
        }
        
        @Override
        public boolean containsValue(final Object o) {
            synchronized (this.wrapped) {
                return this.wrapped.containsKey(o);
            }
        }
        
        @Override
        public V get(final Object o) {
            synchronized (this.wrapped) {
                return this.wrapped.get(o);
            }
        }
        
        @Override
        public V put(final K k, final V v) {
            synchronized (this.wrapped) {
                return this.wrapped.put(k, v);
            }
        }
        
        @Override
        public V remove(final Object o) {
            synchronized (this.wrapped) {
                return this.wrapped.remove(o);
            }
        }
        
        @Override
        public void putAll(final Map<? extends K, ? extends V> map) {
            synchronized (this.wrapped) {
                this.wrapped.putAll(map);
            }
        }
        
        @Override
        public void clear() {
            synchronized (this.wrapped) {
                this.wrapped.clear();
            }
        }
        
        @Override
        public Set<K> keySet() {
            synchronized (this.wrapped) {
                return (Set<K>)ImmutableSet.copyOf((Collection)this.wrapped.keySet());
            }
        }
        
        @Override
        public Collection<V> values() {
            synchronized (this.wrapped) {
                return (Collection<V>)ImmutableSet.copyOf((Collection)this.wrapped.values());
            }
        }
        
        @Override
        public Set<Map.Entry<K, V>> entrySet() {
            synchronized (this.wrapped) {
                return (Set<Map.Entry<K, V>>)ImmutableSet.copyOf((Collection)this.wrapped.entrySet());
            }
        }
    }
    
    private abstract static class EqualsSupplier implements MapFactory
    {
        @Override
        public boolean equals(final Object o) {
            return o.getClass().equals(this.getClass());
        }
    }
}
