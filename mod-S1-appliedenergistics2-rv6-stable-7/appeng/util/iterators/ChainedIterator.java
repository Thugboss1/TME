// 
// Decompiled by Procyon v0.6.0
// 

package appeng.util.iterators;

import java.util.Iterator;

public final class ChainedIterator<T> implements Iterator<T>
{
    private final T[] list;
    private int offset;
    
    public ChainedIterator(final T... list) {
        this.offset = 0;
        this.list = list;
    }
    
    @Override
    public boolean hasNext() {
        return this.offset < this.list.length;
    }
    
    @Override
    public T next() {
        final T result = this.list[this.offset];
        ++this.offset;
        return result;
    }
    
    @Override
    public void remove() {
        throw new UnsupportedOperationException();
    }
}
