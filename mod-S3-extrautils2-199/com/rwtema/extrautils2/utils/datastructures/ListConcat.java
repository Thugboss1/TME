// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.utils.datastructures;

import javax.annotation.Nonnull;
import java.util.stream.Stream;
import java.util.function.Function;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.AbstractList;

public class ListConcat<E> extends AbstractList<E>
{
    final List<List<E>> subLists;
    
    public ListConcat(final List<List<E>> subLists) {
        this.subLists = subLists;
    }
    
    @Override
    public E get(int index) {
        for (int i = 0; i < 2; ++i) {
            for (final List<E> subList : this.subLists) {
                final int size = subList.size();
                if (index < size) {
                    return subList.get(index);
                }
                index -= size;
            }
        }
        return null;
    }
    
    @Override
    public int size() {
        return this.subLists.stream().mapToInt(List::size).sum();
    }
    
    @Nonnull
    @Override
    public Iterator<E> iterator() {
        return (Iterator<E>)this.subLists.stream().flatMap((Function<? super Object, ? extends Stream<?>>)Collection::stream).iterator();
    }
}
