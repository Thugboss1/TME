// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.storage;

import appeng.api.networking.security.IActionSource;
import appeng.api.networking.storage.IBaseMonitor;
import appeng.api.storage.data.IAEStack;

public interface IMEMonitorHandlerReceiver<T extends IAEStack<T>>
{
    boolean isValid(final Object p0);
    
    void postChange(final IBaseMonitor<T> p0, final Iterable<T> p1, final IActionSource p2);
    
    void onListUpdate();
}
