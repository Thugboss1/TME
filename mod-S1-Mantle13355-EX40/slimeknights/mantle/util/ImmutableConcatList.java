// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.util;

import java.util.NoSuchElementException;
import com.google.common.base.Preconditions;
import com.google.common.collect.UnmodifiableListIterator;
import java.util.ListIterator;
import java.util.Collection;
import javax.annotation.Nonnull;
import java.util.Iterator;
import com.google.common.collect.Iterables;
import com.google.common.collect.FluentIterable;
import java.util.List;

public class ImmutableConcatList<E> implements List<E>
{
    protected final FluentIterable<E> iterable;
    
    public ImmutableConcatList(final List<E>... lists) {
        this.iterable = (FluentIterable<E>)FluentIterable.from(Iterables.concat((Iterable[])lists));
    }
    
    public ImmutableConcatList(final List<List<E>> lists) {
        this.iterable = (FluentIterable<E>)FluentIterable.from(Iterables.concat((Iterable)lists));
    }
    
    @Override
    public int size() {
        return this.iterable.size();
    }
    
    @Override
    public boolean isEmpty() {
        return this.iterable.isEmpty();
    }
    
    @Override
    public boolean contains(final Object o) {
        return this.iterable.contains(o);
    }
    
    @Nonnull
    @Override
    public Iterator<E> iterator() {
        return this.iterable.iterator();
    }
    
    @Nonnull
    @Override
    public Object[] toArray() {
        return this.iterable.toList().toArray();
    }
    
    @Nonnull
    @Override
    public <T> T[] toArray(@Nonnull final T[] a) {
        return (T[])this.iterable.toList().toArray((Object[])a);
    }
    
    @Override
    public boolean add(final E e) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public boolean remove(final Object o) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public boolean containsAll(@Nonnull final Collection<?> c) {
        for (final Object e : c) {
            if (!this.contains(e)) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public boolean addAll(@Nonnull final Collection<? extends E> c) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public boolean addAll(final int index, @Nonnull final Collection<? extends E> c) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public boolean removeAll(@Nonnull final Collection<?> c) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public boolean retainAll(@Nonnull final Collection<?> c) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void clear() {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public E get(final int index) {
        return (E)this.iterable.get(index);
    }
    
    @Override
    public E set(final int index, final E element) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void add(final int index, final E element) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public E remove(final int index) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public int indexOf(final Object o) {
        final Iterator<E> iterator = this.iterable.iterator();
        int i = 0;
        while (iterator.hasNext()) {
            if (o == iterator.next()) {
                return i;
            }
            ++i;
        }
        return -1;
    }
    
    @Override
    public int lastIndexOf(final Object o) {
        final Iterator<E> iterator = this.iterable.iterator();
        int j = -1;
        int i = 0;
        while (iterator.hasNext()) {
            if (o == iterator.next()) {
                j = i;
            }
            ++i;
        }
        return j;
    }
    
    @Nonnull
    @Override
    public ListIterator<E> listIterator() {
        return this.listIterator(0);
    }
    
    @Nonnull
    @Override
    public ListIterator<E> listIterator(final int index) {
        return (ListIterator<E>)new ListItr<E>(this.size(), index) {
            @Override
            protected E get(final int index) {
                return ImmutableConcatList.this.get(index);
            }
        };
    }
    
    @Nonnull
    @Override
    public List<E> subList(final int fromIndex, final int toIndex) {
        throw new UnsupportedOperationException();
    }
    
    private abstract static class ListItr<E> extends UnmodifiableListIterator<E>
    {
        private final int size;
        private int position;
        
        public ListItr(final int size, final int position) {
            Preconditions.checkPositionIndex(position, size);
            this.size = size;
            this.position = position;
        }
        
        protected abstract E get(final int p0);
        
        public final boolean hasNext() {
            return this.position < this.size;
        }
        
        public final E next() {
            if (!this.hasNext()) {
                throw new NoSuchElementException();
            }
            return this.get(this.position++);
        }
        
        public final int nextIndex() {
            return this.position;
        }
        
        public final boolean hasPrevious() {
            return this.position > 0;
        }
        
        public final E previous() {
            if (!this.hasPrevious()) {
                throw new NoSuchElementException();
            }
            final int position = this.position - 1;
            this.position = position;
            return this.get(position);
        }
        
        public final int previousIndex() {
            return this.position - 1;
        }
    }
}
