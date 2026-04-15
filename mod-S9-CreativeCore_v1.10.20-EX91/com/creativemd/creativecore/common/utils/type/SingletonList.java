// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.utils.type;

import java.util.Spliterator;
import java.util.Comparator;
import java.util.function.UnaryOperator;
import java.util.function.Predicate;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.NoSuchElementException;
import java.util.Iterator;
import java.io.Serializable;
import java.util.RandomAccess;
import java.util.AbstractList;

public class SingletonList<E> extends AbstractList<E> implements RandomAccess, Serializable
{
    private static final long serialVersionUID = 3093736618740652951L;
    private E element;
    
    public SingletonList(final E obj) {
        this.element = obj;
    }
    
    public SingletonList<E> setElement(final E element) {
        this.element = element;
        return this;
    }
    
    @Override
    public Iterator<E> iterator() {
        return new Iterator<E>() {
            private boolean hasNext = true;
            
            @Override
            public boolean hasNext() {
                return this.hasNext;
            }
            
            @Override
            public E next() {
                if (this.hasNext) {
                    this.hasNext = false;
                    return SingletonList.this.element;
                }
                throw new NoSuchElementException();
            }
            
            @Override
            public void remove() {
                throw new UnsupportedOperationException();
            }
            
            @Override
            public void forEachRemaining(final Consumer<? super E> action) {
                Objects.requireNonNull(action);
                if (this.hasNext) {
                    action.accept(SingletonList.this.element);
                    this.hasNext = false;
                }
            }
        };
    }
    
    @Override
    public int size() {
        return 1;
    }
    
    @Override
    public boolean contains(final Object obj) {
        return (this.element == null) ? (obj == null) : this.element.equals(obj);
    }
    
    @Override
    public E get(final int index) {
        if (index != 0) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: 1");
        }
        return this.element;
    }
    
    @Override
    public void forEach(final Consumer<? super E> action) {
        action.accept(this.element);
    }
    
    @Override
    public boolean removeIf(final Predicate<? super E> filter) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void replaceAll(final UnaryOperator<E> operator) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void sort(final Comparator<? super E> c) {
    }
    
    @Override
    public Spliterator<E> spliterator() {
        return new Spliterator<E>() {
            long est = 1L;
            
            @Override
            public Spliterator<E> trySplit() {
                return null;
            }
            
            @Override
            public boolean tryAdvance(final Consumer<? super E> consumer) {
                Objects.requireNonNull(consumer);
                if (this.est > 0L) {
                    --this.est;
                    consumer.accept(SingletonList.this.element);
                    return true;
                }
                return false;
            }
            
            @Override
            public void forEachRemaining(final Consumer<? super E> consumer) {
                this.tryAdvance(consumer);
            }
            
            @Override
            public long estimateSize() {
                return this.est;
            }
            
            @Override
            public int characteristics() {
                final int value = (SingletonList.this.element != null) ? 256 : 0;
                return value | 0x40 | 0x4000 | 0x400 | 0x1 | 0x10;
            }
        };
    }
}
