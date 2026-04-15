// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.storage.data;

import java.util.Iterator;

public interface IItemList<T extends IAEStack<T>> extends IItemContainer<T>, Iterable<T>
{
    void addStorage(final T p0);
    
    void addCrafting(final T p0);
    
    void addRequestable(final T p0);
    
    T getFirstItem();
    
    int size();
    
    Iterator<T> iterator();
    
    void resetStatus();
}
