// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.api.util;

import java.util.NoSuchElementException;
import java.util.Iterator;
import appeng.api.storage.data.IAEStack;

public class MeaningfulEssentiaIterator<T extends IAEStack> implements Iterator<T>
{
    private Iterator<T> parent;
    private T next;
    
    public MeaningfulEssentiaIterator(final Iterator<T> iterator) {
        this.parent = iterator;
    }
    
    @Override
    public boolean hasNext() {
        while (this.parent.hasNext()) {
            this.next = this.parent.next();
            if (this.next.isMeaningful()) {
                return true;
            }
            this.parent.remove();
        }
        this.next = null;
        return false;
    }
    
    @Override
    public T next() {
        if (this.next == null) {
            throw new NoSuchElementException();
        }
        return this.next;
    }
    
    @Override
    public void remove() {
        this.parent.remove();
    }
}
