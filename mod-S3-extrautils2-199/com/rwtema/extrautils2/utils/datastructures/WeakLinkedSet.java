// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.utils.datastructures;

import java.util.NoSuchElementException;
import gnu.trove.set.hash.THashSet;
import java.lang.ref.WeakReference;
import java.lang.ref.Reference;
import gnu.trove.list.TLinkable;
import javax.annotation.Nonnull;
import java.util.Iterator;
import gnu.trove.list.linked.TLinkedList;
import java.lang.ref.ReferenceQueue;
import java.util.AbstractSet;

public class WeakLinkedSet<E> extends AbstractSet<E>
{
    private final ReferenceQueue<E> queue;
    private WeakLinkTHashSet set;
    private TLinkedList<WeakLink<E>> order;
    
    public WeakLinkedSet() {
        this.queue = new ReferenceQueue<E>();
        this.set = new WeakLinkTHashSet();
        this.order = (TLinkedList<WeakLink<E>>)new TLinkedList();
    }
    
    @Nonnull
    @Override
    public Iterator<E> iterator() {
        this.expungeStaleEntries();
        return new Iter();
    }
    
    @Override
    public int size() {
        this.expungeStaleEntries();
        return this.set.size();
    }
    
    @Override
    public void clear() {
        while (this.queue.poll() != null) {}
        this.set.clear();
        this.order.clear();
        while (this.queue.poll() != null) {}
    }
    
    @Override
    public boolean contains(final Object o) {
        this.expungeStaleEntries();
        return this.set.contains(o);
    }
    
    @Override
    public boolean add(final E e) {
        this.expungeStaleEntries();
        if (this.set.contains((Object)e)) {
            return false;
        }
        final WeakLink<E> link = new WeakLink<E>(e, this.queue);
        if (this.set.add((Object)link)) {
            this.order.add((TLinkable)link);
            return true;
        }
        return false;
    }
    
    @Override
    public boolean remove(final Object o) {
        this.expungeStaleEntries();
        final WeakLink weakLink = this.set.removeSpecial(o);
        if (weakLink != null) {
            this.order.remove((Object)weakLink);
            return true;
        }
        return false;
    }
    
    private void expungeStaleEntries() {
        Reference poll;
        while ((poll = this.queue.poll()) != null) {
            synchronized (this.queue) {
                final WeakLink entry = (WeakLink)poll;
                entry.fallbackNext = entry.next;
                this.set.remove((Object)entry);
                this.order.remove((Object)entry);
            }
        }
    }
    
    public static class WeakLink<E> extends WeakReference<E> implements TLinkable<WeakLink<E>>
    {
        final int hash;
        WeakLink<E> next;
        WeakLink<E> previous;
        WeakLink<E> fallbackNext;
        
        public WeakLink(final E referent, final ReferenceQueue<E> queue) {
            super(referent, queue);
            this.hash = System.identityHashCode(referent);
        }
        
        public WeakLink<E> getNext() {
            return this.next;
        }
        
        public void setNext(final WeakLink<E> next) {
            this.next = next;
        }
        
        public WeakLink<E> getPrevious() {
            return this.previous;
        }
        
        public void setPrevious(final WeakLink<E> previous) {
            this.previous = previous;
        }
        
        public int hashCode() {
            return this.hash;
        }
        
        public boolean equals(final Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null) {
                return false;
            }
            final E e1 = this.get();
            if (e1 == null) {
                return false;
            }
            if (e1 == obj) {
                return true;
            }
            if (obj.getClass() == WeakLink.class) {
                final WeakLink<E> other = (WeakLink<E>)obj;
                final E e2 = other.get();
                return e2 != null && e1 == e2;
            }
            return false;
        }
    }
    
    private class WeakLinkTHashSet extends THashSet<WeakLink<E>>
    {
        public WeakLinkTHashSet() {
        }
        
        public WeakLink removeSpecial(final Object obj) {
            final int index = this.index(obj);
            if (index >= 0) {
                final Object o = this._set[index];
                this.removeAt(index);
                return (WeakLink)o;
            }
            return null;
        }
        
        protected int hash(final Object notnull) {
            if (notnull instanceof WeakLink) {
                return notnull.hashCode();
            }
            return System.identityHashCode(notnull);
        }
        
        protected boolean equals(final Object notnull, final Object two) {
            return two != null && two != WeakLinkTHashSet.REMOVED && two.equals(notnull);
        }
    }
    
    private class Iter implements Iterator<E>
    {
        private WeakLink<E> entry;
        private WeakLink<E> lastReturned;
        private E nextKey;
        private E curKey;
        
        private Iter() {
            this.entry = (WeakLink)WeakLinkedSet.this.order.getFirst();
            this.lastReturned = null;
        }
        
        @Override
        public boolean hasNext() {
            while (this.nextKey == null) {
                if (this.entry == null) {
                    this.curKey = null;
                    return false;
                }
                this.nextKey = this.entry.get();
                if (this.nextKey != null) {
                    return true;
                }
                final WeakLink<E> next = this.entry.next;
                if (next == null) {
                    this.entry = this.entry.fallbackNext;
                }
                else {
                    this.entry = next;
                }
            }
            return true;
        }
        
        @Override
        public E next() {
            if (this.nextKey == null && !this.hasNext()) {
                throw new NoSuchElementException();
            }
            this.lastReturned = this.entry;
            this.entry = this.entry.next;
            this.curKey = this.nextKey;
            this.nextKey = null;
            return this.curKey;
        }
        
        @Override
        public void remove() {
            if (this.lastReturned == null) {
                throw new IllegalStateException();
            }
            WeakLinkedSet.this.order.remove((Object)this.lastReturned);
            WeakLinkedSet.this.set.remove((Object)this.lastReturned);
            this.lastReturned = null;
            this.curKey = null;
        }
    }
}
