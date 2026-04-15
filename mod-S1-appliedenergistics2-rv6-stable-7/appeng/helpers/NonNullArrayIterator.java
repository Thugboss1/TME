// 
// Decompiled by Procyon v0.6.0
// 

package appeng.helpers;

import java.util.Iterator;

public class NonNullArrayIterator<E> implements Iterator<E>
{
    private final E[] g;
    private int offset;
    
    public NonNullArrayIterator(final E[] o) {
        this.offset = 0;
        this.g = o;
    }
    
    @Override
    public boolean hasNext() {
        while (this.offset < this.g.length && this.g[this.offset] == null) {
            ++this.offset;
        }
        return this.offset != this.g.length;
    }
    
    @Override
    public E next() {
        final E result = this.g[this.offset];
        ++this.offset;
        return result;
    }
    
    @Override
    public void remove() {
        throw new UnsupportedOperationException();
    }
}
