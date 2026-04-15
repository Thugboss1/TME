// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.storage;

import appeng.api.storage.data.IAEStack;

public interface IStorageMonitorable
{
     <T extends IAEStack<T>> IMEMonitor<T> getInventory(final IStorageChannel<T> p0);
}
