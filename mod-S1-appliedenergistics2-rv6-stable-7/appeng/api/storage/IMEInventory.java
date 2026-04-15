// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.storage;

import appeng.api.storage.data.IItemList;
import appeng.api.networking.security.IActionSource;
import appeng.api.config.Actionable;
import appeng.api.storage.data.IAEStack;

public interface IMEInventory<T extends IAEStack<T>>
{
    T injectItems(final T p0, final Actionable p1, final IActionSource p2);
    
    T extractItems(final T p0, final Actionable p1, final IActionSource p2);
    
    IItemList<T> getAvailableItems(final IItemList<T> p0);
    
    IStorageChannel<T> getChannel();
}
