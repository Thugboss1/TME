// 
// Decompiled by Procyon v0.6.0
// 

package cofh.cofhworld.util;

import java.util.NoSuchElementException;
import java.util.ListIterator;
import java.io.ObjectInputStream;
import java.io.IOException;
import java.util.ConcurrentModificationException;
import java.io.ObjectOutputStream;
import com.google.common.base.Objects;
import java.util.Iterator;
import java.util.Collection;
import java.io.Serializable;
import java.util.List;
import java.util.AbstractCollection;

public class LinkedHashList<E> extends AbstractCollection<E> implements List<E>, Cloneable, Serializable
{
    private static final long serialVersionUID = -642033533165934945L;
    protected transient Entry head;
    protected transient Entry tail;
    protected transient int size;
    protected transient int mask;
    protected transient Entry[] hashTable;
    protected transient int modCount;
    
    protected static int roundUpToPowerOf2(final int number) {
        return (number >= 1073741824) ? 1073741824 : ((number > 2) ? Integer.highestOneBit(number - 1 << 1) : 2);
    }
    
    public LinkedHashList() {
        this.hashTable = new Entry[8];
        this.mask = 7;
    }
    
    public LinkedHashList(int size) {
        size = roundUpToPowerOf2(size);
        this.hashTable = new Entry[size];
        this.mask = size - 1;
    }
    
    public LinkedHashList(final Collection<E> col) {
        final int size = roundUpToPowerOf2(col.size());
        this.hashTable = new Entry[size];
        this.mask = size - 1;
        this.addAll((Collection<? extends E>)col);
    }
    
    protected int hash(final Object n) {
        int h = (n == null) ? 0 : n.hashCode();
        h ^= (h >>> 20 ^ h >>> 12);
        return h ^ h >>> 7 ^ h >>> 4;
    }
    
    @Override
    public int size() {
        return this.size;
    }
    
    protected synchronized boolean add(final E obj, final int hash) {
        if (this.seek(obj, hash) != null) {
            return false;
        }
        ++this.modCount;
        final Entry e;
        this.insert(e = new Entry(obj, hash));
        this.rehashIfNecessary();
        e.prev = this.tail;
        e.next = null;
        if (this.tail != null) {
            this.tail.next = e;
        }
        else {
            this.head = e;
        }
        this.tail = e;
        return true;
    }
    
    @Override
    public boolean add(final E obj) {
        final int hash = this.hash(obj);
        return this.add(obj, hash);
    }
    
    @Override
    public E set(final int index, final E obj) {
        this.checkElementIndex(index);
        final int hash = this.hash(obj);
        if (this.seek(obj, hash) != null) {
            throw new IllegalArgumentException("Duplicate entries not allowed");
        }
        ++this.modCount;
        final Entry e = this.index(index);
        this.delete(e);
        this.insert(new Entry(obj, hash));
        return (E)e.key;
    }
    
    @Override
    public synchronized void add(final int index, final E obj) {
        this.checkPositionIndex(index);
        final int hash = this.hash(obj);
        if (this.seek(obj, hash) != null) {
            throw new IllegalArgumentException("Duplicate entries not allowed");
        }
        if (index == this.size) {
            this.add(obj, hash);
            return;
        }
        ++this.modCount;
        final Entry e = this.index(index);
        final Entry n = new Entry(obj, hash);
        n.next = e.next;
        n.prev = e;
        e.next = n;
        if (n.next != null) {
            n.next.prev = n;
        }
        this.insert(n);
        this.rehashIfNecessary();
    }
    
    @Override
    public boolean addAll(int index, final Collection<? extends E> c) {
        if (c.size() == 0) {
            return false;
        }
        for (final E e : c) {
            this.add(index++, e);
        }
        return true;
    }
    
    @Override
    public E get(final int index) {
        this.checkElementIndex(index);
        return (E)this.index(index).key;
    }
    
    public E get(final Object index) {
        final Entry v = this.seek(index, this.hash(index));
        return (E)((v == null) ? null : v.key);
    }
    
    @Override
    public int indexOf(final Object o) {
        final Entry v = this.seek(o, this.hash(o));
        if (v == null) {
            return -1;
        }
        Entry n = this.head;
        for (int i = 0; n != this.tail; n = n.next, ++i) {
            if (v == n) {
                return i;
            }
        }
        return this.size;
    }
    
    @Override
    public int lastIndexOf(final Object o) {
        return this.indexOf(o);
    }
    
    public boolean push(final E obj) {
        final int hash = this.hash(obj);
        return this.add(obj, hash);
    }
    
    public E pop() {
        final Entry e = this.tail;
        if (e != null) {
            return this.unlink(e);
        }
        return null;
    }
    
    public E peek() {
        return (E)((this.tail != null) ? this.tail.key : null);
    }
    
    public E poke() {
        return (E)((this.head != null) ? this.head.key : null);
    }
    
    public boolean unshift(final E obj) {
        return this.linkBefore(obj, this.head);
    }
    
    public E shift() {
        final Entry e = this.head;
        if (e != null) {
            return this.unlink(e);
        }
        return null;
    }
    
    @Override
    public boolean contains(final Object obj) {
        return this.seek(obj, this.hash(obj)) != null;
    }
    
    @Override
    public boolean remove(final Object obj) {
        final Entry e = this.seek(obj, this.hash(obj));
        if (e == null) {
            return false;
        }
        this.unlink(e);
        return true;
    }
    
    @Override
    public E remove(final int index) {
        this.checkElementIndex(index);
        final Entry oldValue = this.index(index);
        return this.unlink(oldValue);
    }
    
    protected Entry index(final int index) {
        Entry x;
        if (index < this.size >> 1) {
            x = this.head;
            int i = index;
            while (i-- > 0) {
                x = x.next;
            }
        }
        else {
            x = this.tail;
            int i = this.size - 1;
            while (i-- > index) {
                x = x.prev;
            }
        }
        return x;
    }
    
    protected Entry seek(final Object obj, final int hash) {
        for (Entry entry = this.hashTable[hash & this.mask]; entry != null; entry = entry.nextInBucket) {
            if (hash == entry.hash && Objects.equal(obj, entry.key)) {
                return entry;
            }
        }
        return null;
    }
    
    protected void insert(final Entry entry) {
        synchronized (this.hashTable) {
            final int bucket = entry.hash & this.mask;
            entry.nextInBucket = this.hashTable[bucket];
            this.hashTable[bucket] = entry;
        }
        ++this.size;
    }
    
    protected synchronized boolean linkBefore(final E obj, final Entry succ) {
        final int hash = this.hash(obj);
        if (this.seek(obj, hash) != null) {
            return false;
        }
        final Entry pred = succ.prev;
        final Entry newNode = new Entry(obj, hash);
        ++this.modCount;
        this.insert(newNode);
        this.rehashIfNecessary();
        newNode.next = succ;
        newNode.prev = pred;
        succ.prev = newNode;
        if (pred == null) {
            this.head = newNode;
        }
        else {
            pred.next = newNode;
        }
        return true;
    }
    
    protected void delete(final Entry entry) {
        synchronized (this.hashTable) {
            final int bucket = entry.hash & this.mask;
            Entry prev = null;
            Entry cur = this.hashTable[bucket];
            if (cur == entry) {
                this.hashTable[bucket] = cur.nextInBucket;
            }
            else {
                while (cur != entry) {
                    prev = cur;
                    cur = cur.nextInBucket;
                }
                prev.nextInBucket = entry.nextInBucket;
            }
        }
        --this.size;
    }
    
    protected synchronized E unlink(final Entry x) {
        ++this.modCount;
        final E element = (E)x.key;
        final Entry next = x.next;
        final Entry prev = x.prev;
        if (prev == null) {
            this.head = next;
        }
        else {
            prev.next = next;
            x.prev = null;
        }
        if (next == null) {
            this.tail = prev;
        }
        else {
            next.prev = prev;
            x.next = null;
        }
        this.delete(x);
        return element;
    }
    
    protected void rehashIfNecessary() {
        final Entry[] old = this.hashTable;
        if (this.size > old.length * 2 && old.length < 1073741824) {
            synchronized (this.hashTable) {
                final int newTableSize = old.length * 2;
                final int newMask = newTableSize - 1;
                final Entry[] newTable = new Entry[newTableSize];
                int bucket = old.length;
                while (bucket-- > 0) {
                    Entry nextEntry;
                    for (Entry entry = old[bucket]; entry != null; entry = nextEntry) {
                        nextEntry = entry.nextInBucket;
                        final int keyBucket = entry.hash & newMask;
                        entry.nextInBucket = newTable[keyBucket];
                        newTable[keyBucket] = entry;
                    }
                }
                this.hashTable = newTable;
                this.mask = newMask;
            }
        }
    }
    
    private void writeObject(final ObjectOutputStream s) throws IOException {
        final int expectedModCount = this.modCount;
        s.defaultWriteObject();
        s.writeInt(this.size);
        Entry n = this.head;
        for (int i = 0; i < this.size; ++i) {
            s.writeObject(n.key);
            n = n.next;
        }
        if (this.modCount != expectedModCount) {
            throw new ConcurrentModificationException();
        }
    }
    
    private void readObject(final ObjectInputStream s) throws IOException, ClassNotFoundException {
        final Entry entry = null;
        this.tail = entry;
        this.head = entry;
        this.hashTable = new Entry[8];
        this.mask = 7;
        this.size = 0;
        s.defaultReadObject();
        final int size = s.readInt();
        if (size > 0) {
            for (int i = 0; i < size; ++i) {
                this.add(s.readObject());
            }
        }
    }
    
    public LinkedHashList<E> clone() {
        return new LinkedHashList<E>(this);
    }
    
    @Override
    public List<E> subList(final int fromIndex, final int toIndex) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public Iterator<E> iterator() {
        return this.listIterator();
    }
    
    @Override
    public ListIterator<E> listIterator() {
        return this.listIterator(0);
    }
    
    @Override
    public ListIterator<E> listIterator(final int index) {
        this.checkPositionIndex(index);
        return new ListItr(index);
    }
    
    public Iterator<E> descendingIterator() {
        return new DescendingIterator();
    }
    
    protected boolean isElementIndex(final int index) {
        return index >= 0 && index < this.size;
    }
    
    protected boolean isPositionIndex(final int index) {
        return index >= 0 && index <= this.size;
    }
    
    protected String outOfBoundsMsg(final int index) {
        return "Index: " + index + ", Size: " + this.size;
    }
    
    protected void checkElementIndex(final int index) {
        if (!this.isElementIndex(index)) {
            throw new IndexOutOfBoundsException(this.outOfBoundsMsg(index));
        }
    }
    
    protected void checkPositionIndex(final int index) {
        if (!this.isPositionIndex(index)) {
            throw new IndexOutOfBoundsException(this.outOfBoundsMsg(index));
        }
    }
    
    protected static final class Entry
    {
        Entry next;
        Entry prev;
        final Object key;
        final int hash;
        Entry nextInBucket;
        
        protected Entry(final Object key, final int keyHash) {
            this.key = key;
            this.hash = keyHash;
        }
    }
    
    protected class ListItr implements ListIterator<E>
    {
        protected Entry lastReturned;
        protected Entry next;
        protected int nextIndex;
        protected int expectedModCount;
        
        protected ListItr(final int index) {
            this.lastReturned = null;
            this.expectedModCount = LinkedHashList.this.modCount;
            this.next = ((index == LinkedHashList.this.size) ? null : LinkedHashList.this.index(index));
            this.nextIndex = index;
        }
        
        @Override
        public boolean hasNext() {
            return this.nextIndex < LinkedHashList.this.size;
        }
        
        @Override
        public E next() {
            this.checkForComodification();
            if (!this.hasNext()) {
                throw new NoSuchElementException();
            }
            this.lastReturned = this.next;
            this.next = this.next.next;
            ++this.nextIndex;
            return (E)this.lastReturned.key;
        }
        
        @Override
        public boolean hasPrevious() {
            return this.nextIndex > 0;
        }
        
        @Override
        public E previous() {
            this.checkForComodification();
            if (!this.hasPrevious()) {
                throw new NoSuchElementException();
            }
            final Entry entry = (this.next == null) ? LinkedHashList.this.tail : this.next.prev;
            this.next = entry;
            this.lastReturned = entry;
            --this.nextIndex;
            return (E)this.lastReturned.key;
        }
        
        @Override
        public int nextIndex() {
            return this.nextIndex;
        }
        
        @Override
        public int previousIndex() {
            return this.nextIndex - 1;
        }
        
        @Override
        public void remove() {
            this.checkForComodification();
            if (this.lastReturned == null) {
                throw new IllegalStateException();
            }
            final Entry lastNext = this.lastReturned.next;
            LinkedHashList.this.unlink(this.lastReturned);
            if (this.next == this.lastReturned) {
                this.next = lastNext;
            }
            else {
                --this.nextIndex;
            }
            this.lastReturned = null;
            ++this.expectedModCount;
        }
        
        @Override
        public void set(final E e) {
            this.checkForComodification();
            if (this.lastReturned == null) {
                throw new IllegalStateException();
            }
            LinkedHashList.this.linkBefore(e, this.lastReturned);
            LinkedHashList.this.unlink(this.lastReturned);
            this.lastReturned = ((this.next == null) ? LinkedHashList.this.tail : this.next.prev);
            this.expectedModCount += 2;
        }
        
        @Override
        public void add(final E e) {
            this.checkForComodification();
            this.lastReturned = null;
            if (this.next == null) {
                LinkedHashList.this.push(e);
            }
            else {
                LinkedHashList.this.linkBefore(e, this.next);
            }
            ++this.nextIndex;
            ++this.expectedModCount;
        }
        
        protected final void checkForComodification() {
            if (LinkedHashList.this.modCount != this.expectedModCount) {
                throw new ConcurrentModificationException();
            }
        }
    }
    
    protected class DescendingIterator implements Iterator<E>
    {
        protected final ListItr itr;
        
        protected DescendingIterator() {
            this.itr = new ListItr(LinkedHashList.this.size());
        }
        
        @Override
        public boolean hasNext() {
            return this.itr.hasPrevious();
        }
        
        @Override
        public E next() {
            return this.itr.previous();
        }
        
        @Override
        public void remove() {
            this.itr.remove();
        }
    }
}
