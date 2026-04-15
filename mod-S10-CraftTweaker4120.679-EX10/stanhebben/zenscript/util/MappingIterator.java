// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.util;

import java.util.Iterator;

public abstract class MappingIterator<T, U> implements Iterator<U>
{
    private final Iterator<T> iterator;
    
    public MappingIterator(final Iterator<T> iterator) {
        this.iterator = iterator;
    }
    
    public abstract U map(final T p0);
    
    @Override
    public boolean hasNext() {
        return this.iterator.hasNext();
    }
    
    @Override
    public U next() {
        return this.map(this.iterator.next());
    }
    
    @Override
    public void remove() {
        this.iterator.remove();
    }
}
