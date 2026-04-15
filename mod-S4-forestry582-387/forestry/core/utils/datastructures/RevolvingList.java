// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.utils.datastructures;

import java.util.Iterator;
import com.google.common.base.Preconditions;
import java.util.LinkedList;
import java.util.Collection;
import java.util.Deque;

public class RevolvingList<T>
{
    private final Deque<T> list;
    
    public RevolvingList(final Collection<? extends T> collection) {
        this.list = new LinkedList<T>();
        Preconditions.checkArgument(!collection.isEmpty());
        for (final T object : collection) {
            Preconditions.checkNotNull((Object)object);
            this.list.add(object);
        }
    }
    
    public void rotateLeft() {
        this.list.addFirst(this.list.removeLast());
    }
    
    public void rotateRight() {
        this.list.addLast(this.list.removeFirst());
    }
    
    public T getCurrent() {
        return this.list.getFirst();
    }
    
    public void setCurrent(final T e) {
        if (!this.list.contains(e)) {
            return;
        }
        while (!this.getCurrent().equals(e)) {
            this.rotateRight();
        }
    }
}
