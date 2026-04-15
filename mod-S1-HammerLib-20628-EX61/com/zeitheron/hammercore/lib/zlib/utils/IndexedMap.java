// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.lib.zlib.utils;

import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;
import java.io.Serializable;
import java.util.Map;

public class IndexedMap<K, V> implements Map<K, V>, Serializable
{
    private static final long serialVersionUID = 3667362897170201432L;
    private final List<K> keys;
    private final List<V> values;
    
    private IndexedMap(final List<K> keys, final List<V> values) {
        this.keys = keys;
        this.values = values;
    }
    
    public IndexedMap() {
        this((List)new ArrayList(), (List)new ArrayList());
    }
    
    @Override
    public int size() {
        return this.keys.size();
    }
    
    @Override
    public boolean isEmpty() {
        return this.keys.isEmpty();
    }
    
    @Override
    public boolean containsKey(final Object key) {
        return this.keys.contains(key);
    }
    
    @Override
    public boolean containsValue(final Object value) {
        return this.values.contains(value);
    }
    
    @Override
    public V get(final Object key) {
        if (this.containsKey(key)) {
            return this.values.get(this.keys.indexOf(key));
        }
        return null;
    }
    
    public K getKey(final V value) {
        if (this.containsValue(value)) {
            return this.keys.get(this.values.indexOf(value));
        }
        return null;
    }
    
    public K getKey(final int index) {
        if (index < 0 || index >= this.keys.size()) {
            return null;
        }
        return this.keys.get(index);
    }
    
    public V getValue(final int index) {
        if (index < 0 || index >= this.values.size()) {
            return null;
        }
        return this.values.get(index);
    }
    
    public int indexOf(final K key) {
        return this.keys.indexOf(key);
    }
    
    public List<K> getKeys() {
        return this.keys;
    }
    
    public List<V> getValues() {
        return this.values;
    }
    
    @Override
    public V put(final K key, final V value) {
        if (this.containsKey(key)) {
            final int i = this.keys.indexOf(key);
            final V pval = this.values.get(i);
            this.keys.set(i, key);
            this.values.set(i, value);
            return pval;
        }
        this.keys.add(key);
        this.values.add(value);
        return null;
    }
    
    @Override
    public V remove(final Object key) {
        if (this.containsKey(key)) {
            final int i = this.keys.indexOf(key);
            this.keys.remove(i);
            return this.values.remove(i);
        }
        return null;
    }
    
    @Override
    public void putAll(final Map<? extends K, ? extends V> m) {
        for (final K key : m.keySet()) {
            this.put(key, m.get(key));
        }
    }
    
    @Override
    public void clear() {
        this.keys.clear();
        this.values.clear();
    }
    
    @Override
    public Set<K> keySet() {
        return new LinkedHashSet<K>((Collection<? extends K>)this.keys);
    }
    
    @Override
    public Collection<V> values() {
        return this.values;
    }
    
    @Override
    public Set<Entry<K, V>> entrySet() {
        final Set<Entry<K, V>> set = new LinkedHashSet<Entry<K, V>>();
        for (final K key : this.keys) {
            set.add(new ArrayEntry<K, V>(key, this.values.get(this.keys.indexOf(key))));
        }
        return set;
    }
    
    public IndexedMap<V, K> inverseLinked() {
        return (IndexedMap<V, K>)new IndexedMap((List<Object>)this.values, (List<Object>)this.keys);
    }
    
    public static class ArrayEntry<K, V> implements Entry<K, V>
    {
        protected K key;
        protected V value;
        
        public ArrayEntry(final K key, final V value) {
            this.key = key;
            this.value = value;
        }
        
        @Override
        public K getKey() {
            return this.key;
        }
        
        @Override
        public V getValue() {
            return this.value;
        }
        
        @Override
        public V setValue(final V value) {
            return this.value = value;
        }
    }
}
