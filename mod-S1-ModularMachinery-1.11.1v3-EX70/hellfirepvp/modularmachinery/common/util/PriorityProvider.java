// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.util;

import com.google.common.collect.Iterables;
import com.google.common.collect.Lists;
import java.util.Iterator;
import java.util.function.Function;
import java.util.Collection;

public class PriorityProvider<T> implements Iterable<T>
{
    private Collection<T> backingList;
    private Function<Collection<T>, T> priorityFunction;
    
    public PriorityProvider(final Collection<T> backingList, final Function<Collection<T>, T> priorityProvider) {
        this.backingList = backingList;
        this.priorityFunction = priorityProvider;
    }
    
    @Override
    public Iterator<T> iterator() {
        return new PriorityIterator<T>((Collection)Lists.newArrayList((Iterable)this.backingList), (Function)this.priorityFunction);
    }
    
    private static class PriorityIterator<T> implements Iterator<T>
    {
        private Collection<T> backingList;
        private Function<Collection<T>, T> priorityFunction;
        private boolean prioritized;
        
        private PriorityIterator(final Collection<T> backingList, final Function<Collection<T>, T> priorityProvider) {
            this.prioritized = true;
            this.backingList = backingList;
            this.priorityFunction = priorityProvider;
        }
        
        @Override
        public boolean hasNext() {
            return !this.backingList.isEmpty();
        }
        
        @Override
        public T next() {
            if (this.prioritized) {
                final T element = this.priorityFunction.apply(this.backingList);
                if (element != null) {
                    this.backingList.remove(element);
                    return element;
                }
                this.prioritized = false;
            }
            final T next = (T)Iterables.getFirst((Iterable)this.backingList, (Object)null);
            if (next != null) {
                this.backingList.remove(next);
            }
            return next;
        }
    }
}
