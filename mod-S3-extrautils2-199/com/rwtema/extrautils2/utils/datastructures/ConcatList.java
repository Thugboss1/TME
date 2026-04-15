// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.utils.datastructures;

import com.google.common.collect.Iterables;
import java.util.Iterator;
import javax.annotation.Nonnull;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import java.util.AbstractList;

public class ConcatList<T> extends AbstractList<T>
{
    public final List<List<T>> subLists;
    public final List<T> modifiableList;
    
    public ConcatList() {
        this.subLists = new ArrayList<List<T>>();
        this.modifiableList = new ArrayList<T>();
        this.subLists.add(this.modifiableList);
    }
    
    public void appendList(final List<T> list) {
        this.subLists.add(list);
    }
    
    @Override
    public boolean add(final T t) {
        return this.modifiableList.add(t);
    }
    
    @Override
    public boolean addAll(@Nonnull final Collection<? extends T> c) {
        if (c instanceof List) {
            return this.subLists.add((List)c);
        }
        return super.addAll(c);
    }
    
    @Override
    public T get(int index) {
        for (final List<T> list : this.subLists) {
            final int size = list.size();
            if (index < size) {
                return list.get(index);
            }
            index -= size;
        }
        return null;
    }
    
    @Override
    public int size() {
        int size = 0;
        for (final List<T> list : this.subLists) {
            size += list.size();
        }
        return size;
    }
    
    @Nonnull
    @Override
    public Iterator<T> iterator() {
        return Iterables.concat((Iterable)this.subLists).iterator();
    }
}
