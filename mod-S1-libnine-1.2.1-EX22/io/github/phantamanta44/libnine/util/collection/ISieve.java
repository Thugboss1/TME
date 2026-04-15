// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.util.collection;

import java.util.NoSuchElementException;
import java.util.Iterator;
import java.util.List;

public interface ISieve<T> extends Iterable<T>
{
    T get(final int p0);
    
    ISieve<T> excluding(final int p0);
    
    int size();
    
    default <T> ISieve<T> over(final List<T> backing) {
        return new Impl<T>(backing);
    }
    
    public static class Impl<T> implements ISieve<T>
    {
        private final List<T> backing;
        
        Impl(final List<T> backing) {
            this.backing = backing;
        }
        
        @Override
        public T get(final int index) {
            return this.backing.get(index);
        }
        
        @Override
        public ISieve<T> excluding(final int index) {
            return new ExclusionVisor<T>(this, index);
        }
        
        @Override
        public int size() {
            return this.backing.size();
        }
        
        @Override
        public Iterator<T> iterator() {
            return new SieveIterator<T>(this);
        }
        
        private static class ExclusionVisor<T> implements ISieve<T>
        {
            private final ISieve<T> backing;
            private final int holeIndex;
            
            ExclusionVisor(final ISieve<T> backing, final int index) {
                if (index < 0 || index >= backing.size()) {
                    throw new IndexOutOfBoundsException();
                }
                this.backing = backing;
                this.holeIndex = index;
            }
            
            @Override
            public T get(final int index) {
                return (index >= this.holeIndex) ? this.backing.get(index + 1) : this.backing.get(index);
            }
            
            @Override
            public ISieve<T> excluding(final int index) {
                return new ExclusionVisor((ISieve<Object>)this, index);
            }
            
            @Override
            public int size() {
                return this.backing.size() - 1;
            }
            
            @Override
            public Iterator<T> iterator() {
                return new SieveIterator<T>(this);
            }
        }
        
        private static class SieveIterator<T> implements Iterator<T>
        {
            private final ISieve<T> sieve;
            private int index;
            
            SieveIterator(final ISieve<T> sieve) {
                this.sieve = sieve;
                this.index = 0;
            }
            
            @Override
            public boolean hasNext() {
                return this.index < this.sieve.size();
            }
            
            @Override
            public T next() {
                try {
                    return this.sieve.get(this.index++);
                }
                catch (final IndexOutOfBoundsException e) {
                    throw new NoSuchElementException();
                }
            }
        }
    }
}
