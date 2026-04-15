// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.utils;

import java.util.ConcurrentModificationException;
import java.util.NoSuchElementException;
import java.util.Arrays;
import java.lang.reflect.Array;
import org.jetbrains.annotations.NotNull;
import java.util.Iterator;
import java.util.RandomAccess;
import java.util.AbstractList;

public class SmartList<E> extends AbstractList<E> implements RandomAccess
{
    private int mySize;
    private Object myElem;
    
    @Override
    public E get(final int index) {
        if (index < 0 || index >= this.mySize) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + this.mySize);
        }
        if (this.mySize == 1) {
            return (E)this.myElem;
        }
        return (E)((Object[])this.myElem)[index];
    }
    
    @Override
    public boolean add(final E e) {
        if (this.mySize == 0) {
            this.myElem = e;
        }
        else if (this.mySize == 1) {
            final Object[] array = { this.myElem, e };
            this.myElem = array;
        }
        else {
            Object[] array = (Object[])this.myElem;
            final int oldCapacity = array.length;
            if (this.mySize >= oldCapacity) {
                int newCapacity = oldCapacity * 3 / 2 + 1;
                final int minCapacity = this.mySize + 1;
                if (newCapacity < minCapacity) {
                    newCapacity = minCapacity;
                }
                final Object[] oldArray = array;
                array = (Object[])(this.myElem = new Object[newCapacity]);
                System.arraycopy(oldArray, 0, array, 0, oldCapacity);
            }
            array[this.mySize] = e;
        }
        ++this.mySize;
        ++this.modCount;
        return true;
    }
    
    @Override
    public void add(final int index, final E e) {
        if (index < 0 || index > this.mySize) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + this.mySize);
        }
        if (this.mySize == 0) {
            this.myElem = e;
        }
        else if (this.mySize == 1 && index == 0) {
            final Object[] array = { e, this.myElem };
            this.myElem = array;
        }
        else {
            final Object[] array = new Object[this.mySize + 1];
            if (this.mySize == 1) {
                array[0] = this.myElem;
            }
            else {
                final Object[] oldArray = (Object[])this.myElem;
                System.arraycopy(oldArray, 0, array, 0, index);
                System.arraycopy(oldArray, index, array, index + 1, this.mySize - index);
            }
            array[index] = e;
            this.myElem = array;
        }
        ++this.mySize;
        ++this.modCount;
    }
    
    @Override
    public int size() {
        return this.mySize;
    }
    
    @Override
    public void clear() {
        this.myElem = null;
        this.mySize = 0;
        ++this.modCount;
    }
    
    @Override
    public E set(final int index, final E element) {
        if (index < 0 || index >= this.mySize) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + this.mySize);
        }
        E oldValue;
        if (this.mySize == 1) {
            oldValue = (E)this.myElem;
            this.myElem = element;
        }
        else {
            final Object[] array = (Object[])this.myElem;
            oldValue = (E)array[index];
            array[index] = element;
        }
        return oldValue;
    }
    
    @Override
    public E remove(final int index) {
        if (index < 0 || index >= this.mySize) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + this.mySize);
        }
        E oldValue;
        if (this.mySize == 1) {
            oldValue = (E)this.myElem;
            this.myElem = null;
        }
        else {
            final Object[] array = (Object[])this.myElem;
            oldValue = (E)array[index];
            if (this.mySize == 2) {
                this.myElem = array[1 - index];
            }
            else {
                final int numMoved = this.mySize - index - 1;
                if (numMoved > 0) {
                    System.arraycopy(array, index + 1, array, index, numMoved);
                }
                array[this.mySize - 1] = null;
            }
        }
        --this.mySize;
        ++this.modCount;
        return oldValue;
    }
    
    @NotNull
    @Override
    public Iterator<E> iterator() {
        if (this.mySize == 0) {
            final EmptyIterator<Object> instance = EmptyIterator.getInstance();
            if (instance == null) {
                $$$reportNull$$$0(2);
            }
            return (Iterator<E>)instance;
        }
        if (this.mySize == 1) {
            return new SingletonIterator();
        }
        final Iterator<E> iterator = super.iterator();
        if (iterator == null) {
            $$$reportNull$$$0(3);
        }
        return iterator;
    }
    
    @NotNull
    @Override
    public <T> T[] toArray(@NotNull final T[] a) {
        if (a == null) {
            $$$reportNull$$$0(4);
        }
        final int aLength = a.length;
        if (this.mySize == 1) {
            if (aLength == 0) {
                final T[] r = (T[])Array.newInstance(a.getClass().getComponentType(), 1);
                r[0] = (T)this.myElem;
                final T[] array = r;
                if (array == null) {
                    $$$reportNull$$$0(5);
                }
                return array;
            }
            a[0] = (T)this.myElem;
        }
        else {
            if (aLength < this.mySize) {
                final T[] array2 = Arrays.copyOf((Object[])this.myElem, this.mySize, (Class<? extends T[]>)a.getClass());
                if (array2 == null) {
                    $$$reportNull$$$0(6);
                }
                return array2;
            }
            if (this.mySize != 0) {
                System.arraycopy(this.myElem, 0, a, 0, this.mySize);
            }
        }
        if (aLength > this.mySize) {
            a[this.mySize] = null;
        }
        if (a == null) {
            $$$reportNull$$$0(7);
        }
        return a;
    }
    
    private static /* synthetic */ void $$$reportNull$$$0(final int n) {
        final Object[] array = new Object[switch (n) {
            default -> 3;
            case 2,  3,  5,  6,  7 -> 2;
        }];
        switch (n) {
            default: {
                array[0] = "elements";
                break;
            }
            case 2:
            case 3:
            case 5:
            case 6:
            case 7: {
                array[0] = "kotlin/reflect/jvm/internal/impl/utils/SmartList";
                break;
            }
            case 4: {
                array[0] = "a";
                break;
            }
        }
        switch (n) {
            default: {
                array[1] = "kotlin/reflect/jvm/internal/impl/utils/SmartList";
                break;
            }
            case 2:
            case 3: {
                array[1] = "iterator";
                break;
            }
            case 5:
            case 6:
            case 7: {
                array[1] = "toArray";
                break;
            }
        }
        switch (n) {
            default: {
                array[2] = "<init>";
                break;
            }
            case 2:
            case 3:
            case 5:
            case 6:
            case 7: {
                break;
            }
            case 4: {
                array[2] = "toArray";
                break;
            }
        }
        final String format = String.format(switch (n) {
            default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            case 2,  3,  5,  6,  7 -> "@NotNull method %s.%s must not return null";
        }, array);
        throw switch (n) {
            default -> new IllegalArgumentException(format);
            case 2,  3,  5,  6,  7 -> new IllegalStateException(format);
        };
    }
    
    private static class EmptyIterator<T> implements Iterator<T>
    {
        private static final EmptyIterator INSTANCE;
        
        public static <T> EmptyIterator<T> getInstance() {
            return EmptyIterator.INSTANCE;
        }
        
        @Override
        public boolean hasNext() {
            return false;
        }
        
        @Override
        public T next() {
            throw new NoSuchElementException();
        }
        
        @Override
        public void remove() {
            throw new IllegalStateException();
        }
        
        static {
            INSTANCE = new EmptyIterator();
        }
    }
    
    private abstract static class SingletonIteratorBase<T> implements Iterator<T>
    {
        private boolean myVisited;
        
        @Override
        public final boolean hasNext() {
            return !this.myVisited;
        }
        
        @Override
        public final T next() {
            if (this.myVisited) {
                throw new NoSuchElementException();
            }
            this.myVisited = true;
            this.checkCoModification();
            return this.getElement();
        }
        
        protected abstract void checkCoModification();
        
        protected abstract T getElement();
    }
    
    private class SingletonIterator extends SingletonIteratorBase<E>
    {
        private final int myInitialModCount;
        
        public SingletonIterator() {
            this.myInitialModCount = SmartList.this.modCount;
        }
        
        @Override
        protected E getElement() {
            return (E)SmartList.this.myElem;
        }
        
        @Override
        protected void checkCoModification() {
            if (SmartList.this.modCount != this.myInitialModCount) {
                throw new ConcurrentModificationException("ModCount: " + SmartList.this.modCount + "; expected: " + this.myInitialModCount);
            }
        }
        
        @Override
        public void remove() {
            this.checkCoModification();
            SmartList.this.clear();
        }
    }
}
