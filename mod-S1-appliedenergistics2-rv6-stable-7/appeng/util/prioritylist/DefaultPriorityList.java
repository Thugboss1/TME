// 
// Decompiled by Procyon v0.6.0
// 

package appeng.util.prioritylist;

import java.util.Collections;
import appeng.api.storage.data.IAEStack;

public class DefaultPriorityList<T extends IAEStack<T>> implements IPartitionList<T>
{
    @Override
    public boolean isListed(final T input) {
        return false;
    }
    
    @Override
    public boolean isEmpty() {
        return true;
    }
    
    @Override
    public Iterable<T> getItems() {
        return (Iterable<T>)Collections.emptyList();
    }
}
