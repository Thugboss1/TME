// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.utils.type;

import javax.annotation.Nullable;
import com.google.common.collect.ImmutableList;
import java.util.Comparator;
import java.util.function.Predicate;
import java.util.Iterator;
import java.util.Objects;
import java.util.Collection;
import java.util.List;
import java.util.HashMap;
import java.util.ArrayList;

public class PairList<K, V> extends ArrayList<Pair<K, V>>
{
    protected HashMap<K, Integer> keyIndex;
    protected List<V> values;
    
    public PairList() {
        this.keyIndex = new HashMap<K, Integer>();
        this.values = new ArrayList<V>();
    }
    
    public PairList(final List<Pair<K, V>> list) {
        super(list);
        this.keyIndex = new HashMap<K, Integer>();
        this.values = new ArrayList<V>();
        this.updateEntireMap();
    }
    
    protected void updateEntireMap() {
        this.keyIndex.clear();
        this.values.clear();
        for (int i = 0; i < this.size(); ++i) {
            this.keyIndex.put((K)this.get(i).key, i);
            this.values.add((V)this.get(i).value);
        }
    }
    
    @Override
    public boolean add(final Pair<K, V> e) {
        Objects.requireNonNull(e);
        if (this.keyIndex.containsKey(e.key)) {
            throw new IllegalArgumentException("Duplicates are not allowed key: " + e.key);
        }
        if (super.add(e)) {
            this.keyIndex.put(e.key, this.size() - 1);
            this.values.add(e.value);
            return true;
        }
        return false;
    }
    
    @Override
    public void add(final int index, final Pair<K, V> element) {
        Objects.requireNonNull(element);
        if (this.keyIndex.containsKey(element.key)) {
            throw new IllegalArgumentException("Duplicates are not allowed key: " + element.key);
        }
        super.add(index, element);
        this.updateEntireMap();
    }
    
    @Override
    public boolean addAll(final Collection<? extends Pair<K, V>> c) {
        Objects.requireNonNull(c);
        for (final Pair<K, V> pair : c) {
            Objects.requireNonNull(pair);
            if (this.keyIndex.containsKey(pair.key)) {
                throw new IllegalArgumentException("Duplicates are not allowed key: " + pair.key);
            }
        }
        final int sizeBefore = this.size();
        if (super.addAll(c)) {
            for (int i = 0; i < c.size(); ++i) {
                final int index = sizeBefore + i;
                this.keyIndex.put((K)this.get(index).key, index);
                this.values.add((V)this.get(index).value);
            }
            return true;
        }
        return false;
    }
    
    @Override
    public boolean addAll(final int index, final Collection<? extends Pair<K, V>> c) {
        Objects.requireNonNull(c);
        for (final Pair<K, V> pair : c) {
            Objects.requireNonNull(pair);
            if (this.keyIndex.containsKey(pair.key)) {
                throw new IllegalArgumentException("Duplicates are not allowed key: " + pair.key);
            }
        }
        if (super.addAll(index, c)) {
            this.updateEntireMap();
            return true;
        }
        return false;
    }
    
    public boolean add(final K key, final V value) {
        return this.add(new Pair<K, V>(key, value));
    }
    
    public void set(final K key, final V value) {
        final Pair<K, V> pair = this.getPair(key);
        if (pair != null) {
            pair.value = value;
        }
    }
    
    @Override
    public Pair<K, V> remove(final int index) {
        final Pair<K, V> pair;
        if ((pair = super.remove(index)) != null) {
            this.updateEntireMap();
            return pair;
        }
        return null;
    }
    
    @Override
    public boolean remove(final Object o) {
        if (super.remove(o)) {
            this.updateEntireMap();
            return true;
        }
        return false;
    }
    
    @Override
    public boolean removeAll(final Collection<?> c) {
        if (super.removeAll(c)) {
            this.updateEntireMap();
            return true;
        }
        return false;
    }
    
    @Override
    public boolean removeIf(final Predicate<? super Pair<K, V>> filter) {
        if (super.removeIf(filter)) {
            this.updateEntireMap();
            return true;
        }
        return false;
    }
    
    @Override
    public boolean retainAll(final Collection<?> c) {
        if (super.retainAll(c)) {
            this.updateEntireMap();
            return true;
        }
        return false;
    }
    
    @Override
    public void clear() {
        super.clear();
        this.keyIndex.clear();
        this.values.clear();
    }
    
    @Override
    public Pair<K, V> set(final int index, final Pair<K, V> element) {
        Objects.requireNonNull(element);
        final Integer exisiting = this.keyIndex.get(element.key);
        if (exisiting != null && exisiting != index) {
            throw new IllegalArgumentException("Duplicates are not allowed key: " + element.key);
        }
        final Pair<K, V> old = super.set(index, element);
        if (old != null) {
            this.keyIndex.remove(old.key);
            this.keyIndex.put(element.key, index);
            this.values.set(index, element.value);
        }
        return old;
    }
    
    @Override
    public void sort(final Comparator<? super Pair<K, V>> c) {
        super.sort(c);
        this.updateEntireMap();
    }
    
    public boolean containsKey(final K key) {
        return this.keyIndex.containsKey(key);
    }
    
    public int indexOfKey(final K key) {
        return this.keyIndex.getOrDefault(key, -1);
    }
    
    public boolean removeKey(final K key) {
        final Integer index = this.keyIndex.get(key);
        return index != null && this.remove((int)index) != null;
    }
    
    public List<V> values() {
        return (List<V>)ImmutableList.copyOf((Collection)this.values);
    }
    
    public List<K> keys() {
        final List<K> keys = new ArrayList<K>(this.size());
        for (int i = 0; i < this.size(); ++i) {
            keys.add((K)this.get(i).key);
        }
        return (List<K>)ImmutableList.copyOf((Collection)keys);
    }
    
    public Pair<K, V> getFirst() {
        if (this.isEmpty()) {
            return null;
        }
        return this.get(0);
    }
    
    public Pair<K, V> getLast() {
        if (this.isEmpty()) {
            return null;
        }
        return this.get(this.size() - 1);
    }
    
    @Nullable
    public V getValue(final K key) {
        final Integer index = this.keyIndex.get(key);
        if (index != null) {
            return (V)this.get(index).value;
        }
        return null;
    }
    
    @Nullable
    public Pair<K, V> getPair(final K key) {
        final Integer index = this.keyIndex.get(key);
        if (index != null) {
            return this.get(index);
        }
        return null;
    }
}
