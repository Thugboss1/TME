// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.pcollections;

import java.util.Iterator;
import java.util.NoSuchElementException;

final class ConsPStack<E> implements Iterable<E>
{
    private static final ConsPStack<Object> EMPTY;
    final E first;
    final ConsPStack<E> rest;
    private final int size;
    
    public static <E> ConsPStack<E> empty() {
        return (ConsPStack<E>)ConsPStack.EMPTY;
    }
    
    private ConsPStack() {
        this.size = 0;
        this.first = null;
        this.rest = null;
    }
    
    private ConsPStack(final E first, final ConsPStack<E> rest) {
        this.first = first;
        this.rest = rest;
        this.size = 1 + rest.size;
    }
    
    public E get(final int index) {
        if (index < 0 || index > this.size) {
            throw new IndexOutOfBoundsException();
        }
        try {
            return this.iterator(index).next();
        }
        catch (final NoSuchElementException e) {
            throw new IndexOutOfBoundsException("Index: " + index);
        }
    }
    
    @Override
    public Iterator<E> iterator() {
        return this.iterator(0);
    }
    
    public int size() {
        return this.size;
    }
    
    private Iterator<E> iterator(final int index) {
        return new Itr<E>(this.subList(index));
    }
    
    public ConsPStack<E> plus(final E e) {
        return new ConsPStack<E>(e, this);
    }
    
    private ConsPStack<E> minus(final Object e) {
        if (this.size == 0) {
            return this;
        }
        if (this.first.equals(e)) {
            return this.rest;
        }
        final ConsPStack<E> newRest = this.rest.minus(e);
        if (newRest == this.rest) {
            return this;
        }
        return new ConsPStack<E>(this.first, newRest);
    }
    
    public ConsPStack<E> minus(final int i) {
        return this.minus(this.get(i));
    }
    
    private ConsPStack<E> subList(final int start) {
        if (start < 0 || start > this.size) {
            throw new IndexOutOfBoundsException();
        }
        if (start == 0) {
            return this;
        }
        return this.rest.subList(start - 1);
    }
    
    static {
        EMPTY = new ConsPStack<Object>();
    }
    
    private static class Itr<E> implements Iterator<E>
    {
        private ConsPStack<E> next;
        
        public Itr(final ConsPStack<E> first) {
            this.next = first;
        }
        
        @Override
        public boolean hasNext() {
            return ((ConsPStack<Object>)this.next).size > 0;
        }
        
        @Override
        public E next() {
            final E e = this.next.first;
            this.next = this.next.rest;
            return e;
        }
        
        @Override
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }
}
