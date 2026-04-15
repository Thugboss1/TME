// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.networking.storage;

import appeng.api.storage.IMEMonitorHandlerReceiver;
import appeng.api.storage.data.IAEStack;

public interface IBaseMonitor<T extends IAEStack<T>>
{
    void addListener(final IMEMonitorHandlerReceiver<T> p0, final Object p1);
    
    void removeListener(final IMEMonitorHandlerReceiver<T> p0);
}
