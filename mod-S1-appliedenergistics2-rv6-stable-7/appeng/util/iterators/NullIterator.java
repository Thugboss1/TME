// 
// Decompiled by Procyon v0.6.0
// 

package appeng.util.iterators;

import java.util.Iterator;

public class NullIterator<T> implements Iterator<T>
{
    @Override
    public boolean hasNext() {
        return false;
    }
    
    @Override
    public T next() {
        return null;
    }
    
    @Override
    public void remove() {
    }
}
