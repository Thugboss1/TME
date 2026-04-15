// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common;

import javax.annotation.Nonnull;
import java.util.Iterator;
import java.util.Collection;
import java.util.ArrayList;

public class HashList<T> implements Iterable<T>
{
    private ArrayList<T> list;
    
    private HashList(final ArrayList<T> newList) {
        this.list = new ArrayList<T>(256);
        this.list = newList;
    }
    
    public HashList() {
        this.list = new ArrayList<T>(256);
    }
    
    public boolean contains(final T obj) {
        return this.list.contains(obj);
    }
    
    public void clear() {
        this.list.clear();
    }
    
    public T get(final int index) {
        if (index > this.size() - 1) {
            return null;
        }
        return this.list.get(index);
    }
    
    public void add(final T obj) {
        if (!this.list.contains(obj)) {
            this.list.add(obj);
        }
    }
    
    public void add(final int index, final T obj) {
        if (!this.list.contains(obj)) {
            if (index > this.size()) {
                for (int i = this.size(); i <= index - 1; ++i) {
                    this.list.add(i, null);
                }
            }
            this.list.add(index, obj);
        }
    }
    
    public boolean isEmpty() {
        return this.list.isEmpty();
    }
    
    public void remove(final int index) {
        if (this.isEmpty() || index > this.size() - 1) {
            return;
        }
        this.list.remove(index);
    }
    
    public void replace(final int index, final T obj) {
        if (this.get(index) != null) {
            this.remove(index);
        }
        this.add(index, obj);
    }
    
    public void remove(final T obj) {
        this.list.remove(obj);
    }
    
    public int indexOf(final T obj) {
        return this.list.indexOf(obj);
    }
    
    public int size() {
        return this.list.size();
    }
    
    public HashList<T> clone() {
        return new HashList<T>(new ArrayList<T>((Collection<? extends T>)this.list));
    }
    
    public void swap(final int source, final int target) {
        if (source == target) {
            return;
        }
        if (source < 0 || target < 0) {
            return;
        }
        if (source >= this.list.size() || target >= this.list.size()) {
            return;
        }
        final T temp = this.list.get(source);
        this.list.set(source, this.list.get(target));
        this.list.set(target, temp);
    }
    
    @Override
    public int hashCode() {
        return this.list.hashCode();
    }
    
    @Override
    public boolean equals(final Object obj) {
        return this.list.equals(obj);
    }
    
    @Nonnull
    @Override
    public Iterator<T> iterator() {
        return this.list.iterator();
    }
}
