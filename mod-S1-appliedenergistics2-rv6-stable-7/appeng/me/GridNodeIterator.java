// 
// Decompiled by Procyon v0.6.0
// 

package appeng.me;

import appeng.api.networking.IGridHost;
import java.util.Map;
import appeng.api.networking.IGridNode;
import java.util.Iterator;

public class GridNodeIterator implements Iterator<IGridNode>
{
    private final Iterator<MachineSet> outerIterator;
    private Iterator<IGridNode> innerIterator;
    
    public GridNodeIterator(final Map<Class<? extends IGridHost>, MachineSet> machines) {
        this.outerIterator = machines.values().iterator();
        this.innerHasNext();
    }
    
    private boolean innerHasNext() {
        final boolean hasNext = this.outerIterator.hasNext();
        if (hasNext) {
            final MachineSet nextElem = this.outerIterator.next();
            this.innerIterator = nextElem.iterator();
        }
        return hasNext;
    }
    
    @Override
    public boolean hasNext() {
        while (!this.innerIterator.hasNext()) {
            if (!this.innerHasNext()) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public IGridNode next() {
        return this.innerIterator.next();
    }
    
    @Override
    public void remove() {
        this.innerIterator.remove();
    }
}
