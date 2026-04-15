// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.util;

import cofh.core.util.helpers.MathHelper;
import java.util.ListIterator;
import java.util.Iterator;
import java.util.LinkedList;

public class ListWrapper<T> implements Iterable<T>
{
    public SortType type;
    LinkedList<T> list;
    Object[] array;
    int cursor;
    
    public void setList(final LinkedList<T> list, final SortType type) {
        this.list = list;
        this.array = null;
        this.type = type;
        this.cursor = 0;
    }
    
    @Override
    public Iterator<T> iterator() {
        if (this.list.size() <= 1) {
            return (Iterator<T>)this.list.listIterator();
        }
        if (this.type == SortType.NORMAL) {
            return this.list.iterator();
        }
        if (this.type == SortType.REVERSE) {
            return this.list.descendingIterator();
        }
        if (this.type == SortType.ROUNDROBIN) {
            return new RRobinIter();
        }
        if (this.type == SortType.SHUFFLE) {
            if (this.array == null || this.list.size() != this.array.length) {
                this.array = this.list.toArray();
            }
            return new ShuffleIter();
        }
        return this.list.iterator();
    }
    
    public void advanceCursor() {
        ++this.cursor;
        if (this.cursor >= this.list.size()) {
            this.cursor = 0;
        }
    }
    
    public T peekRR() {
        if (this.cursor + 1 >= this.list.size()) {
            return this.list.get(0);
        }
        return this.list.get(this.cursor + 1);
    }
    
    public int size() {
        return this.list.size();
    }
    
    public enum SortType
    {
        NORMAL, 
        REVERSE, 
        SHUFFLE, 
        ROUNDROBIN;
    }
    
    public class RRobinIter implements Iterator<T>
    {
        final int stopCursor;
        public ListIterator<T> tListIterator;
        
        public RRobinIter() {
            this.stopCursor = ListWrapper.this.cursor - 1;
            this.tListIterator = ListWrapper.this.list.listIterator(ListWrapper.this.cursor);
        }
        
        @Override
        public boolean hasNext() {
            if (!this.tListIterator.hasNext()) {
                if (this.stopCursor < 0) {
                    return false;
                }
                this.tListIterator = ListWrapper.this.list.listIterator(0);
            }
            return this.tListIterator.nextIndex() != this.stopCursor;
        }
        
        @Override
        public T next() {
            return this.tListIterator.next();
        }
        
        @Override
        public void remove() {
        }
    }
    
    private class ShuffleIter implements Iterator<T>
    {
        int i;
        
        public ShuffleIter() {
        }
        
        @Override
        public boolean hasNext() {
            return this.i < ListWrapper.this.array.length;
        }
        
        @Override
        public T next() {
            final Object t = ListWrapper.this.array[this.i];
            final int j = MathHelper.RANDOM.nextInt(ListWrapper.this.array.length - this.i) + this.i;
            ListWrapper.this.array[this.i] = ListWrapper.this.array[j];
            ListWrapper.this.array[j] = t;
            ++this.i;
            return (T)t;
        }
        
        @Override
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }
}
