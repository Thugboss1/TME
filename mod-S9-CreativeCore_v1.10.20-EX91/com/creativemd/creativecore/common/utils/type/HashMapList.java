// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.utils.type;

import java.util.Arrays;
import java.util.List;
import java.util.Collection;
import java.util.Set;
import java.util.Iterator;
import java.util.Map;
import java.util.ArrayList;
import java.util.LinkedHashMap;

public class HashMapList<K, V>
{
    private LinkedHashMap<K, ArrayList<V>> keys;
    
    public HashMapList() {
        this.keys = new LinkedHashMap<K, ArrayList<V>>();
    }
    
    public HashMapList(final HashMapList<K, V> object) {
        this();
        this.addAll(object);
    }
    
    public ArrayList<V> getValues(final K key) {
        return this.keys.get(key);
    }
    
    public K getKey(final V search) {
        for (final Map.Entry<K, ArrayList<V>> entry : this.keys.entrySet()) {
            if (entry.getValue().contains(search)) {
                return entry.getKey();
            }
        }
        return null;
    }
    
    public Set<K> keySet() {
        return this.keys.keySet();
    }
    
    public Collection<ArrayList<V>> values() {
        return this.keys.values();
    }
    
    public Set<Map.Entry<K, ArrayList<V>>> entrySet() {
        return this.keys.entrySet();
    }
    
    public boolean contains(final V value) {
        for (final ArrayList<V> type : this.values()) {
            if (type.contains(value)) {
                return true;
            }
        }
        return false;
    }
    
    public boolean contains(final K key, final V value) {
        final ArrayList<V> list = this.getValues(key);
        return list != null && list.contains(value);
    }
    
    public void addAll(final HashMapList<K, V> map) {
        for (final Map.Entry<K, ArrayList<V>> entry : map.entrySet()) {
            this.add(entry.getKey(), entry.getValue());
        }
    }
    
    public void add(final K key, final V[] values) {
        this.add(key, new ArrayList<V>((Collection<? extends V>)Arrays.asList(values)));
    }
    
    public void add(final K key, final List<V> values) {
        final ArrayList<V> list = this.getValues(key);
        if (list == null) {
            this.keys.put(key, new ArrayList<V>((Collection<? extends V>)values));
        }
        else {
            list.addAll((Collection<? extends V>)values);
        }
    }
    
    public void add(final K key, final V value) {
        ArrayList<V> list = this.getValues(key);
        if (list == null) {
            list = new ArrayList<V>();
            list.add(value);
            this.keys.put(key, list);
        }
        else {
            list.add(value);
        }
    }
    
    public boolean removeKey(final K key) {
        return this.keys.remove(key) != null;
    }
    
    public boolean removeValue(final K key, final V value) {
        final ArrayList<V> values = this.getValues(key);
        if (values != null && values.remove(value)) {
            if (values.isEmpty()) {
                this.removeKey(key);
            }
            return true;
        }
        return false;
    }
    
    public boolean removeValue(final V value) {
        final Iterator<ArrayList<V>> iterator = this.keys.values().iterator();
        while (iterator.hasNext()) {
            final ArrayList<V> values = iterator.next();
            if (values.remove(value)) {
                if (values.isEmpty()) {
                    iterator.remove();
                }
                return true;
            }
        }
        return false;
    }
    
    public int sizeOfValues() {
        int size = 0;
        for (final ArrayList<V> values : this.keys.values()) {
            size += values.size();
        }
        return size;
    }
    
    public int size() {
        return this.keys.size();
    }
    
    public void clear() {
        this.keys.clear();
    }
    
    @Override
    public String toString() {
        return this.keys.toString();
    }
    
    public boolean isEmpty() {
        return this.sizeOfValues() == 0;
    }
    
    public V getFirst() {
        if (this.size() > 0) {
            for (final ArrayList<V> list : this.values()) {
                if (list.size() > 0) {
                    return list.get(0);
                }
            }
        }
        return null;
    }
    
    public Iterator<V> iterator() {
        return new Iterator<V>() {
            int index = 0;
            Iterator<ArrayList<V>> iterator = HashMapList.this.values().iterator();
            ArrayList<V> currentList;
            
            @Override
            public boolean hasNext() {
                while (this.currentList == null || this.currentList.size() <= this.index) {
                    if (!this.iterator.hasNext()) {
                        return false;
                    }
                    this.currentList = this.iterator.next();
                    this.index = 0;
                }
                return true;
            }
            
            @Override
            public V next() {
                final V value = this.currentList.get(this.index);
                ++this.index;
                return value;
            }
            
            @Override
            public void remove() {
                this.currentList.remove(this.index - 1);
            }
        };
    }
}
