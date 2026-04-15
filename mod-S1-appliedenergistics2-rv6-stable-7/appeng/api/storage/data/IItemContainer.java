// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.storage.data;

import java.util.Collection;
import appeng.api.config.FuzzyMode;

public interface IItemContainer<T extends IAEStack<T>>
{
    void add(final T p0);
    
    T findPrecise(final T p0);
    
    Collection<T> findFuzzy(final T p0, final FuzzyMode p1);
    
    boolean isEmpty();
}
