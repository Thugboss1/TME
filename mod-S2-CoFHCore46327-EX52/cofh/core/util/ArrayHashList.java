// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.util;

import java.util.NoSuchElementException;
import java.util.ListIterator;
import com.google.common.base.Objects;
import java.io.ObjectInputStream;
import java.io.IOException;
import java.util.ConcurrentModificationException;
import java.io.ObjectOutputStream;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Collection;
import java.io.Serializable;
import java.util.List;
import java.util.AbstractCollection;

public class ArrayHashList<E> extends AbstractCollection<E> implements List<E>, Cloneable, Serializable
{
    private static final long serialVersionUID = 3230581060536180693L;
    private transient Object[] elementData;
    protected transient int size;
    protected transient int mask;
    protected transient Entry[] hashTable;
    protected transient int modCount;
    private static final int MAX_ARRAY_SIZE = 2147483639;
    
    private static int roundUpToPowerOf2(final int number) {
        return (number >= 1073741824) ? 1073741824 : ((number > 2) ? Integer.highestOneBit(number - 1 << 1) : 2);
    }
    
    public ArrayHashList() {
        this.elementData = new Object[10];
        this.hashTable = new Entry[8];
        this.mask = 7;
    }
    
    public ArrayHashList(int size) {
        this.elementData = new Object[size];
        size = roundUpToPowerOf2(size) >> 1;
        this.hashTable = new Entry[size];
        this.mask = size - 1;
    }
    
    public ArrayHashList(final Collection<E> col) {
        int size = col.size();
        this.elementData = new Object[size];
        size = roundUpToPowerOf2(size) >> 1;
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
    
    protected void add(final E obj, final int hash) {
        this.ensureCapacityInternal(this.size + 1);
        this.elementData[this.size++] = obj;
        this.insert(new Entry(obj, hash));
        this.rehashIfNecessary();
    }
    
    @Override
    public boolean add(final E obj) {
        final int hash = this.hash(obj);
        if (this.seek(obj, hash) != null) {
            return false;
        }
        this.add(obj, hash);
        return true;
    }
    
    @Override
    public E set(final int index, final E obj) {
        this.checkElementIndex(index);
        final int hash = this.hash(obj);
        if (this.seek(obj, hash) != null) {
            throw new IllegalArgumentException("Duplicate entries not allowed");
        }
        ++this.modCount;
        final Entry e = this.seek(this.elementData[index], this.hash(this.elementData[index]));
        this.delete(e);
        this.elementData[index] = obj;
        this.insert(new Entry(obj, hash));
        return (E)e.key;
    }
    
    @Override
    public void add(final int index, final E obj) {
        this.checkPositionIndex(index);
        final int hash = this.hash(obj);
        if (this.seek(obj, hash) != null) {
            throw new IllegalArgumentException("Duplicate entries not allowed");
        }
        if (index == this.size) {
            this.add(obj, hash);
            return;
        }
        this.ensureCapacityInternal(++this.size);
        System.arraycopy(this.elementData, index, this.elementData, index + 1, this.size - index - 1);
        this.elementData[index] = obj;
        this.insert(new Entry(obj, hash));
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
        return this.index(index);
    }
    
    public E get(final Object index) {
        final Entry e = this.seek(index, this.hash(index));
        return (E)((e == null) ? null : e.key);
    }
    
    @Override
    public int indexOf(final Object obj) {
        final Entry e = this.seek(obj, this.hash(obj));
        if (e == null) {
            return -1;
        }
        final Object o = e.key;
        final Object[] data = this.elementData;
        int i = this.size;
        while (i-- > 0 && data[i] != o) {}
        return i;
    }
    
    @Override
    public int lastIndexOf(final Object o) {
        return this.indexOf(o);
    }
    
    @Override
    public boolean contains(final Object obj) {
        return this.seek(obj, this.hash(obj)) != null;
    }
    
    @Override
    public E remove(final int index) {
        this.checkElementIndex(index);
        final E oldValue = this.index(index);
        this.delete(this.seek(oldValue, this.hash(oldValue)));
        this.fastRemove(index);
        return oldValue;
    }
    
    @Override
    public boolean remove(final Object obj) {
        final Entry e = this.seek(obj, this.hash(obj));
        if (e == null) {
            return false;
        }
        final Object o = e.key;
        final Object[] data = this.elementData;
        int i = this.size;
        while (i-- > 0) {
            if (data[i] == o) {
                this.fastRemove(i);
                break;
            }
        }
        this.delete(e);
        return true;
    }
    
    private void fastRemove(final int index) {
        ++this.modCount;
        final int numMoved = this.size - index - 1;
        if (numMoved > 0) {
            System.arraycopy(this.elementData, index + 1, this.elementData, index, numMoved);
        }
        this.elementData[--this.size] = null;
    }
    
    @Override
    public void clear() {
        ++this.modCount;
        for (int i = 0; i < this.size; ++i) {
            this.elementData[i] = null;
        }
        int i = this.hashTable.length;
        while (i-- > 0) {
            this.hashTable[i] = null;
        }
        this.size = 0;
    }
    
    public void trimToSize() {
        ++this.modCount;
        if (this.size < this.elementData.length) {
            this.elementData = Arrays.copyOf(this.elementData, this.size);
        }
    }
    
    public void ensureCapacity(final int minCapacity) {
        if (minCapacity > 0) {
            this.ensureCapacityInternal(minCapacity);
        }
    }
    
    private void ensureCapacityInternal(final int minCapacity) {
        ++this.modCount;
        if (minCapacity - this.elementData.length > 0) {
            this.grow(minCapacity);
        }
    }
    
    private void grow(final int minCapacity) {
        final int oldCapacity = this.elementData.length;
        int newCapacity = oldCapacity + (oldCapacity >> 1);
        if (newCapacity - minCapacity < 0) {
            newCapacity = minCapacity;
        }
        if (newCapacity - 2147483639 > 0) {
            newCapacity = hugeCapacity(minCapacity);
        }
        this.elementData = Arrays.copyOf(this.elementData, newCapacity);
    }
    
    private static int hugeCapacity(final int minCapacity) {
        if (minCapacity < 0) {
            throw new OutOfMemoryError();
        }
        return (minCapacity > 2147483639) ? Integer.MAX_VALUE : 2147483639;
    }
    
    private void writeObject(final ObjectOutputStream s) throws IOException {
        final int expectedModCount = this.modCount;
        s.defaultWriteObject();
        s.writeInt(this.size);
        for (int i = 0; i < this.size; ++i) {
            s.writeObject(this.elementData[i]);
        }
        if (this.modCount != expectedModCount) {
            throw new ConcurrentModificationException();
        }
    }
    
    private void readObject(final ObjectInputStream s) throws IOException, ClassNotFoundException {
        this.elementData = new Object[10];
        this.hashTable = new Entry[8];
        this.mask = 7;
        this.size = 0;
        s.defaultReadObject();
        final int size = s.readInt();
        if (size > 0) {
            this.ensureCapacityInternal(size);
            for (int i = 0; i < size; ++i) {
                this.add(s.readObject());
            }
        }
    }
    
    E index(final int index) {
        return (E)this.elementData[index];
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
        final int bucket = entry.hash & this.mask;
        entry.nextInBucket = this.hashTable[bucket];
        this.hashTable[bucket] = entry;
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
    
    public ArrayHashList<E> clone() {
        return new ArrayHashList<E>(this);
    }
    
    @Override
    public List<E> subList(final int fromIndex, final int toIndex) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public Iterator<E> iterator() {
        return new Itr();
    }
    
    @Override
    public ListIterator<E> listIterator() {
        return this.listIterator(0);
    }
    
    @Override
    public ListIterator<E> listIterator(final int index) {
        return new ListItr(index);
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
        final Object key;
        final int hash;
        Entry nextInBucket;
        
        protected Entry(final Object key, final int keyHash) {
            this.key = key;
            this.hash = keyHash;
        }
    }
    
    private class Itr implements Iterator<E>
    {
        int cursor;
        int lastRet;
        int expectedModCount;
        
        private Itr() {
            this.lastRet = -1;
            this.expectedModCount = ArrayHashList.this.modCount;
        }
        
        @Override
        public boolean hasNext() {
            return this.cursor != ArrayHashList.this.size;
        }
        
        @Override
        public E next() {
            this.checkForComodification();
            final int i = this.cursor;
            if (i >= ArrayHashList.this.size) {
                throw new NoSuchElementException();
            }
            final Object[] elementData = ArrayHashList.this.elementData;
            if (i >= elementData.length) {
                throw new ConcurrentModificationException();
            }
            this.cursor = i + 1;
            final Object[] array = elementData;
            final int lastRet = i;
            this.lastRet = lastRet;
            return (E)array[lastRet];
        }
        
        @Override
        public void remove() {
            if (this.lastRet < 0) {
                throw new IllegalStateException();
            }
            this.checkForComodification();
            try {
                ArrayHashList.this.remove(this.lastRet);
                this.cursor = this.lastRet;
                this.lastRet = -1;
                this.expectedModCount = ArrayHashList.this.modCount;
            }
            catch (final IndexOutOfBoundsException ex) {
                throw new ConcurrentModificationException();
            }
        }
        
        final void checkForComodification() {
            if (ArrayHashList.this.modCount != this.expectedModCount) {
                throw new ConcurrentModificationException();
            }
        }
    }
    
    private class ListItr extends Itr implements ListIterator<E>
    {
        ListItr(final int index) {
            this.cursor = index;
        }
        
        @Override
        public boolean hasPrevious() {
            return this.cursor != 0;
        }
        
        @Override
        public int nextIndex() {
            return this.cursor;
        }
        
        @Override
        public int previousIndex() {
            return this.cursor - 1;
        }
        
        @Override
        public E previous() {
            this.checkForComodification();
            final int i = this.cursor - 1;
            if (i < 0) {
                throw new NoSuchElementException();
            }
            final Object[] elementData = ArrayHashList.this.elementData;
            if (i >= elementData.length) {
                throw new ConcurrentModificationException();
            }
            this.cursor = i;
            final Object[] array = elementData;
            final int lastRet = i;
            this.lastRet = lastRet;
            return (E)array[lastRet];
        }
        
        @Override
        public void set(final E e) {
            if (this.lastRet < 0) {
                throw new IllegalStateException();
            }
            this.checkForComodification();
            try {
                ArrayHashList.this.set(this.lastRet, e);
            }
            catch (final IndexOutOfBoundsException ex) {
                throw new ConcurrentModificationException();
            }
        }
        
        @Override
        public void add(final E e) {
            this.checkForComodification();
            try {
                final int i = this.cursor;
                ArrayHashList.this.add(i, e);
                this.cursor = i + 1;
                this.lastRet = -1;
                this.expectedModCount = ArrayHashList.this.modCount;
            }
            catch (final IndexOutOfBoundsException ex) {
                throw new ConcurrentModificationException();
            }
        }
    }
}
