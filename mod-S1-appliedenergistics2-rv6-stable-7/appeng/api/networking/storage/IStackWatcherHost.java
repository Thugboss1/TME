// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.networking.storage;

import appeng.api.storage.IStorageChannel;
import appeng.api.networking.security.IActionSource;
import appeng.api.storage.data.IAEStack;
import appeng.api.storage.data.IItemList;

public interface IStackWatcherHost
{
    void updateWatcher(final IStackWatcher p0);
    
    void onStackChange(final IItemList<?> p0, final IAEStack<?> p1, final IAEStack<?> p2, final IActionSource p3, final IStorageChannel<?> p4);
}
