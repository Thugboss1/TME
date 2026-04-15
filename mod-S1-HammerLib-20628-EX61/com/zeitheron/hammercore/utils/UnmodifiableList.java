// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils;

import java.util.ListIterator;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

public class UnmodifiableList<E> implements List<E>
{
    private final List<E> parent;
    
    public UnmodifiableList(final List<E> parent) {
        this.parent = parent;
    }
    
    @Override
    public int size() {
        return this.parent.size();
    }
    
    @Override
    public boolean isEmpty() {
        return this.parent.isEmpty();
    }
    
    @Override
    public boolean contains(final Object o) {
        return this.parent.contains(o);
    }
    
    @Override
    public Iterator<E> iterator() {
        return this.parent.iterator();
    }
    
    @Override
    public E[] toArray() {
        return this.parent.toArray(new Object[0]);
    }
    
    @Override
    public <T> T[] toArray(final T[] a) {
        return this.parent.toArray(a);
    }
    
    @Override
    public boolean add(final E e) {
        throw new UnsupportedOperationException("Unable to modify an unmodifiable list!");
    }
    
    @Override
    public boolean remove(final Object o) {
        throw new UnsupportedOperationException("Unable to modify an unmodifiable list!");
    }
    
    @Override
    public boolean containsAll(final Collection<?> c) {
        return this.parent.containsAll(c);
    }
    
    @Override
    public boolean addAll(final Collection<? extends E> c) {
        throw new UnsupportedOperationException("Unable to modify an unmodifiable list!");
    }
    
    @Override
    public boolean addAll(final int index, final Collection<? extends E> c) {
        throw new UnsupportedOperationException("Unable to modify an unmodifiable list!");
    }
    
    @Override
    public boolean removeAll(final Collection<?> c) {
        throw new UnsupportedOperationException("Unable to modify an unmodifiable list!");
    }
    
    @Override
    public boolean retainAll(final Collection<?> c) {
        throw new UnsupportedOperationException("Unable to modify an unmodifiable list!");
    }
    
    @Override
    public void clear() {
        throw new UnsupportedOperationException("Unable to modify an unmodifiable list!");
    }
    
    @Override
    public E get(final int index) {
        return this.parent.get(index);
    }
    
    @Override
    public E set(final int index, final E element) {
        throw new UnsupportedOperationException("Unable to modify an unmodifiable list!");
    }
    
    @Override
    public void add(final int index, final E element) {
        throw new UnsupportedOperationException("Unable to modify an unmodifiable list!");
    }
    
    @Override
    public E remove(final int index) {
        throw new UnsupportedOperationException("Unable to modify an unmodifiable list!");
    }
    
    @Override
    public int indexOf(final Object o) {
        return this.parent.indexOf(o);
    }
    
    @Override
    public int lastIndexOf(final Object o) {
        return this.parent.lastIndexOf(o);
    }
    
    @Override
    public ListIterator<E> listIterator() {
        return this.parent.listIterator();
    }
    
    @Override
    public ListIterator<E> listIterator(final int index) {
        return this.parent.listIterator(index);
    }
    
    @Override
    public List<E> subList(final int fromIndex, final int toIndex) {
        return this.parent.subList(fromIndex, toIndex);
    }
    
    @Override
    public String toString() {
        return this.parent + "";
    }
}
