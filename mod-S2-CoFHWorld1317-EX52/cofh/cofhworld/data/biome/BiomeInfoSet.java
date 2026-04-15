// 
// Decompiled by Procyon v0.6.0
// 

package cofh.cofhworld.data.biome;

import java.util.ConcurrentModificationException;
import java.util.NoSuchElementException;
import java.util.Iterator;
import java.util.Random;
import net.minecraft.world.biome.Biome;
import java.util.Arrays;
import java.util.Collection;
import java.util.Set;

public class BiomeInfoSet implements Set<BiomeInfo>
{
    protected BiomeInfo[] elementData;
    protected int size;
    protected int modCount;
    
    public BiomeInfoSet() {
        this(10);
    }
    
    public BiomeInfoSet(final int size) {
        this.elementData = new BiomeInfo[size];
    }
    
    public BiomeInfoSet(final Collection<? extends BiomeInfo> c) {
        this.elementData = c.toArray(new BiomeInfo[c.size()]);
    }
    
    public void ensureCapacity(final int minCapacity) {
        ++this.modCount;
        final int oldCapacity = this.elementData.length;
        if (minCapacity > oldCapacity) {
            int newCapacity = oldCapacity * 3 / 2 + 1;
            if (newCapacity < minCapacity) {
                newCapacity = minCapacity;
            }
            this.elementData = Arrays.copyOf(this.elementData, newCapacity);
        }
    }
    
    @Override
    public int size() {
        return this.size;
    }
    
    @Override
    public boolean isEmpty() {
        return this.size == 0;
    }
    
    @Override
    public boolean contains(final Object o) {
        final BiomeInfo[] oldData = this.elementData;
        if (o instanceof Biome) {
            final Biome bgb = (Biome)o;
            for (int i = 0, e = this.size; i < e; ++i) {
                if (oldData[i] != null && oldData[i].isBiomeEqual(bgb, null)) {
                    return true;
                }
            }
            return false;
        }
        for (int j = 0, e2 = this.size; j < e2; ++j) {
            if (oldData[j] == o || (oldData[j] != null && o != null && oldData[j].equals(o))) {
                return true;
            }
        }
        return false;
    }
    
    public boolean contains(final Biome bgb, final Random rand) {
        final BiomeInfo[] oldData = this.elementData;
        for (int i = 0, e = this.size; i < e; ++i) {
            if (oldData[i] != null && oldData[i].isBiomeEqual(bgb, rand)) {
                return true;
            }
        }
        return false;
    }
    
    public BiomeInfo get(final int i) {
        if (i < 0 | i >= this.size) {
            throw new IndexOutOfBoundsException();
        }
        return this.elementData[i];
    }
    
    @Override
    public Iterator<BiomeInfo> iterator() {
        return new Itr();
    }
    
    @Override
    public Object[] toArray() {
        return Arrays.copyOf(this.elementData, this.size, (Class<? extends Object[]>)Object[].class);
    }
    
    @Override
    public <T> T[] toArray(final T[] a) {
        if (a.length < this.size) {
            return Arrays.copyOf(this.elementData, this.size, (Class<? extends T[]>)a.getClass());
        }
        System.arraycopy(this.elementData, 0, a, 0, this.size);
        if (a.length > this.size) {
            a[this.size] = null;
        }
        return a;
    }
    
    @Override
    public boolean add(final BiomeInfo e) {
        final int i = this.size;
        this.ensureCapacity(this.size = i + 1);
        this.elementData[i] = e;
        return true;
    }
    
    @Override
    public boolean remove(final Object o) {
        for (int i = 0, e = this.size; i < e; ++i) {
            if (this.elementData[i] == o) {
                this.fastRemove(i);
                return true;
            }
        }
        return false;
    }
    
    protected void fastRemove(final int index) {
        ++this.modCount;
        final int numMoved = this.size - index - 1;
        if (numMoved > 0) {
            System.arraycopy(this.elementData, index + 1, this.elementData, index, numMoved);
        }
        this.elementData[--this.size] = null;
    }
    
    @Override
    public boolean containsAll(final Collection<?> c) {
        boolean r = true;
        for (final Object i : c) {
            r |= this.contains(i);
        }
        return r;
    }
    
    @Override
    public boolean addAll(final Collection<? extends BiomeInfo> c) {
        final int oSize = c.size();
        if (oSize == 0) {
            return false;
        }
        final BiomeInfo[] a = c.toArray(new BiomeInfo[oSize]);
        this.ensureCapacity(this.size + oSize);
        System.arraycopy(a, 0, this.elementData, this.size, oSize);
        this.size += oSize;
        return true;
    }
    
    @Override
    public boolean retainAll(final Collection<?> c) {
        final BiomeInfo[] oldData = this.elementData;
        final int e = oldData.length;
        this.elementData = new BiomeInfo[c.size() / 2];
        this.size = 0;
        boolean r = true;
        for (final Object o : c) {
            for (int i = 0; i < e; ++i) {
                if (oldData[i] == o || (oldData[i] != null && o != null && oldData[i].equals(o))) {
                    r |= this.add(oldData[i]);
                }
            }
        }
        return r;
    }
    
    @Override
    public boolean removeAll(final Collection<?> c) {
        boolean r = true;
        for (final Object i : c) {
            r |= this.remove(i);
        }
        return r;
    }
    
    @Override
    public void clear() {
        ++this.modCount;
        for (int i = 0; i < this.size; ++i) {
            this.elementData[i] = null;
        }
        this.size = 0;
    }
    
    protected class Itr implements Iterator<BiomeInfo>
    {
        protected int cursor;
        protected int expectedModCount;
        protected boolean lastRet;
        
        protected Itr() {
            this.cursor = 0;
            this.expectedModCount = BiomeInfoSet.this.modCount;
            this.lastRet = false;
        }
        
        @Override
        public boolean hasNext() {
            return this.cursor != BiomeInfoSet.this.size;
        }
        
        @Override
        public BiomeInfo next() {
            this.checkForComodification();
            try {
                if (this.cursor < BiomeInfoSet.this.size) {
                    this.lastRet = true;
                    return BiomeInfoSet.this.elementData[this.cursor++];
                }
            }
            catch (final IndexOutOfBoundsException e) {
                this.checkForComodification();
            }
            throw new NoSuchElementException();
        }
        
        @Override
        public void remove() {
            if (!this.lastRet) {
                throw new IllegalStateException();
            }
            this.checkForComodification();
            try {
                this.lastRet = false;
                final BiomeInfoSet this$0 = BiomeInfoSet.this;
                final int cursor = this.cursor - 1;
                this.cursor = cursor;
                this$0.remove(cursor);
                this.expectedModCount = BiomeInfoSet.this.modCount;
            }
            catch (final IndexOutOfBoundsException e) {
                throw new ConcurrentModificationException();
            }
        }
        
        protected final void checkForComodification() {
            if (BiomeInfoSet.this.modCount != this.expectedModCount) {
                throw new ConcurrentModificationException();
            }
        }
    }
}
