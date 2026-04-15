// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.server.util;

import java.lang.ref.WeakReference;
import java.lang.ref.Reference;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.AbstractSet;
import java.util.Set;
import java.util.Iterator;
import java.util.HashMap;
import java.lang.ref.ReferenceQueue;
import java.util.Map;

public class WeakIdentityHashMap<K, V> implements Map<K, V>
{
    private final ReferenceQueue<K> queue;
    private final Map<IdentityWeakReference, V> delegate;
    
    public WeakIdentityHashMap(final int expectedMaxSize, final float loadFactor) {
        this.queue = new ReferenceQueue<K>();
        this.delegate = new HashMap<IdentityWeakReference, V>(expectedMaxSize, loadFactor);
    }
    
    public WeakIdentityHashMap(final int expectedMaxSize) {
        this.queue = new ReferenceQueue<K>();
        this.delegate = new HashMap<IdentityWeakReference, V>(expectedMaxSize);
    }
    
    public WeakIdentityHashMap() {
        this.queue = new ReferenceQueue<K>();
        this.delegate = new HashMap<IdentityWeakReference, V>();
    }
    
    @Override
    public int size() {
        this.reap();
        return this.delegate.size();
    }
    
    @Override
    public boolean isEmpty() {
        this.reap();
        return this.delegate.isEmpty();
    }
    
    @Override
    public boolean containsKey(final Object key) {
        this.reap();
        return this.delegate.containsKey(new IdentityWeakReference((K)key));
    }
    
    @Override
    public boolean containsValue(final Object value) {
        this.reap();
        return this.delegate.containsValue(value);
    }
    
    @Override
    public V get(final Object key) {
        this.reap();
        return this.delegate.get(new IdentityWeakReference((K)key));
    }
    
    @Override
    public V put(final K key, final V value) {
        return this.delegate.put(new IdentityWeakReference(key), value);
    }
    
    @Override
    public V remove(final Object key) {
        this.reap();
        return this.delegate.remove(new IdentityWeakReference((K)key));
    }
    
    @Override
    public void putAll(final Map<? extends K, ? extends V> m) {
        for (final Entry<? extends K, ? extends V> e : m.entrySet()) {
            this.put(e.getKey(), e.getValue());
        }
    }
    
    @Override
    public void clear() {
        this.delegate.clear();
        this.reap();
    }
    
    @Override
    public Set<K> keySet() {
        this.reap();
        return new AbstractSet<K>() {
            @Override
            public int size() {
                WeakIdentityHashMap.this.reap();
                return WeakIdentityHashMap.this.delegate.size();
            }
            
            @Override
            public Iterator<K> iterator() {
                WeakIdentityHashMap.this.reap();
                final Iterator<IdentityWeakReference> iter = WeakIdentityHashMap.this.delegate.keySet().iterator();
                return new Iterator<K>() {
                    @Override
                    public boolean hasNext() {
                        return iter.hasNext();
                    }
                    
                    @Override
                    public K next() {
                        return iter.next().get();
                    }
                    
                    @Override
                    public void remove() {
                        iter.remove();
                    }
                };
            }
            
            @Override
            public void clear() {
                WeakIdentityHashMap.this.delegate.clear();
                WeakIdentityHashMap.this.reap();
            }
        };
    }
    
    @Override
    public Collection<V> values() {
        return new AbstractCollection<V>() {
            @Override
            public int size() {
                WeakIdentityHashMap.this.reap();
                return WeakIdentityHashMap.this.delegate.size();
            }
            
            @Override
            public boolean contains(final Object o) {
                WeakIdentityHashMap.this.reap();
                return WeakIdentityHashMap.this.containsValue(o);
            }
            
            @Override
            public Iterator<V> iterator() {
                WeakIdentityHashMap.this.reap();
                return WeakIdentityHashMap.this.delegate.values().iterator();
            }
            
            @Override
            public void clear() {
                WeakIdentityHashMap.this.delegate.clear();
                WeakIdentityHashMap.this.reap();
            }
        };
    }
    
    @Override
    public Set<Entry<K, V>> entrySet() {
        this.reap();
        return new AbstractSet<Entry<K, V>>() {
            @Override
            public int size() {
                WeakIdentityHashMap.this.reap();
                return WeakIdentityHashMap.this.delegate.size();
            }
            
            @Override
            public Iterator<Entry<K, V>> iterator() {
                WeakIdentityHashMap.this.reap();
                final Iterator<Entry<IdentityWeakReference, V>> iter = WeakIdentityHashMap.this.delegate.entrySet().iterator();
                return new Iterator<Entry<K, V>>() {
                    @Override
                    public boolean hasNext() {
                        return iter.hasNext();
                    }
                    
                    @Override
                    public Entry<K, V> next() {
                        final Entry<IdentityWeakReference, V> entry = iter.next();
                        return new Entry<K, V>() {
                            @Override
                            public K getKey() {
                                return entry.getKey().get();
                            }
                            
                            @Override
                            public V getValue() {
                                return entry.getValue();
                            }
                            
                            @Override
                            public V setValue(final V value) {
                                return WeakIdentityHashMap.this.delegate.put(entry.getKey(), value);
                            }
                        };
                    }
                    
                    @Override
                    public void remove() {
                        iter.remove();
                    }
                };
            }
            
            @Override
            public void clear() {
                WeakIdentityHashMap.this.delegate.clear();
                WeakIdentityHashMap.this.reap();
            }
        };
    }
    
    @Override
    public String toString() {
        this.reap();
        return this.delegate.toString();
    }
    
    private synchronized void reap() {
        for (Reference<? extends K> zombie = this.queue.poll(); zombie != null; zombie = this.queue.poll()) {
            final IdentityWeakReference victim = (IdentityWeakReference)zombie;
            this.delegate.remove(victim);
        }
    }
    
    private class IdentityWeakReference extends WeakReference<K>
    {
        private final int hash;
        
        public IdentityWeakReference(final K obj) {
            super(obj, WeakIdentityHashMap.this.queue);
            this.hash = System.identityHashCode(obj);
        }
        
        @Override
        public int hashCode() {
            return this.hash;
        }
        
        @Override
        public boolean equals(final Object obj) {
            return this == obj || ((IdentityWeakReference)obj).get() == this.get();
        }
        
        @Override
        public String toString() {
            return String.valueOf(((Reference<Object>)this).get());
        }
    }
}
