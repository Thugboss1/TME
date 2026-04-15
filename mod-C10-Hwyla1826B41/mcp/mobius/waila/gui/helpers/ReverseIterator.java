// 
// Decompiled by Procyon v0.6.0
// 

package mcp.mobius.waila.gui.helpers;

import java.util.Iterator;
import java.util.List;
import com.google.common.collect.Lists;
import java.util.Collection;
import java.util.ListIterator;

public class ReverseIterator<T> implements Iterable<T>
{
    private ListIterator<T> listIterator;
    
    public ReverseIterator(final Collection<T> wrappedList) {
        final List list = Lists.newArrayList((Iterable)wrappedList);
        this.listIterator = list.listIterator(wrappedList.size());
    }
    
    @Override
    public Iterator<T> iterator() {
        return new Iterator<T>() {
            @Override
            public boolean hasNext() {
                return ReverseIterator.this.listIterator.hasPrevious();
            }
            
            @Override
            public T next() {
                return ReverseIterator.this.listIterator.previous();
            }
            
            @Override
            public void remove() {
                ReverseIterator.this.listIterator.remove();
            }
        };
    }
}
