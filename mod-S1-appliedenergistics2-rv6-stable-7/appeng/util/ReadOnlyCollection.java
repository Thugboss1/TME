// 
// Decompiled by Procyon v0.6.0
// 

package appeng.util;

import java.util.Iterator;
import java.util.Collection;
import appeng.api.util.IReadOnlyCollection;

public class ReadOnlyCollection<T> implements IReadOnlyCollection<T>
{
    private final Collection<T> c;
    
    public ReadOnlyCollection(final Collection<T> in) {
        this.c = in;
    }
    
    @Override
    public Iterator<T> iterator() {
        return this.c.iterator();
    }
    
    @Override
    public int size() {
        return this.c.size();
    }
    
    @Override
    public boolean isEmpty() {
        return this.c.isEmpty();
    }
    
    @Override
    public boolean contains(final Object node) {
        return this.c.contains(node);
    }
}
