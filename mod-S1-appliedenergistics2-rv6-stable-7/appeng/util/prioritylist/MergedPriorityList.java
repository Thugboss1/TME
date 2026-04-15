// 
// Decompiled by Procyon v0.6.0
// 

package appeng.util.prioritylist;

import java.util.Iterator;
import java.util.ArrayList;
import java.util.Collection;
import appeng.api.storage.data.IAEStack;

public final class MergedPriorityList<T extends IAEStack<T>> implements IPartitionList<T>
{
    private final Collection<IPartitionList<T>> positive;
    private final Collection<IPartitionList<T>> negative;
    
    public MergedPriorityList() {
        this.positive = new ArrayList<IPartitionList<T>>();
        this.negative = new ArrayList<IPartitionList<T>>();
    }
    
    public void addNewList(final IPartitionList<T> list, final boolean isWhitelist) {
        if (isWhitelist) {
            this.positive.add(list);
        }
        else {
            this.negative.add(list);
        }
    }
    
    @Override
    public boolean isListed(final T input) {
        for (final IPartitionList<T> l : this.negative) {
            if (l.isListed(input)) {
                return false;
            }
        }
        if (!this.positive.isEmpty()) {
            for (final IPartitionList<T> l : this.positive) {
                if (l.isListed(input)) {
                    return true;
                }
            }
            return false;
        }
        return true;
    }
    
    @Override
    public boolean isEmpty() {
        return this.positive.isEmpty() && this.negative.isEmpty();
    }
    
    @Override
    public Iterable<T> getItems() {
        throw new UnsupportedOperationException();
    }
}
