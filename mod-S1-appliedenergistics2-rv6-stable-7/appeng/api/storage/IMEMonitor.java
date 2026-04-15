// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.storage;

import appeng.api.storage.data.IItemList;
import appeng.api.networking.storage.IBaseMonitor;
import appeng.api.storage.data.IAEStack;

public interface IMEMonitor<T extends IAEStack<T>> extends IMEInventoryHandler<T>, IBaseMonitor<T>
{
    @Deprecated
    IItemList<T> getAvailableItems(final IItemList<T> p0);
    
    IItemList<T> getStorageList();
}
