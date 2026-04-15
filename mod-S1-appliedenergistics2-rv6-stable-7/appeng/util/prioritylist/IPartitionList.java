// 
// Decompiled by Procyon v0.6.0
// 

package appeng.util.prioritylist;

import appeng.api.storage.data.IAEStack;

public interface IPartitionList<T extends IAEStack<T>>
{
    boolean isListed(final T p0);
    
    boolean isEmpty();
    
    Iterable<T> getItems();
}
