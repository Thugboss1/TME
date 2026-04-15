// 
// Decompiled by Procyon v0.6.0
// 

package appeng.util.prioritylist;

import appeng.api.storage.data.IItemList;
import appeng.api.storage.data.IAEStack;

public class PrecisePriorityList<T extends IAEStack<T>> implements IPartitionList<T>
{
    private final IItemList<T> list;
    
    public PrecisePriorityList(final IItemList<T> in) {
        this.list = in;
    }
    
    @Override
    public boolean isListed(final T input) {
        return this.list.findPrecise(input) != null;
    }
    
    @Override
    public boolean isEmpty() {
        return this.list.isEmpty();
    }
    
    @Override
    public Iterable<T> getItems() {
        return this.list;
    }
}
