// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.networking.storage;

import appeng.api.storage.ICellProvider;
import appeng.api.networking.security.IActionSource;
import appeng.api.storage.data.IAEStack;
import appeng.api.storage.IStorageChannel;
import appeng.api.storage.IStorageMonitorable;
import appeng.api.networking.IGridCache;

public interface IStorageGrid extends IGridCache, IStorageMonitorable
{
    void postAlterationOfStoredItems(final IStorageChannel<?> p0, final Iterable<? extends IAEStack<?>> p1, final IActionSource p2);
    
    void registerCellProvider(final ICellProvider p0);
    
    void unregisterCellProvider(final ICellProvider p0);
}
