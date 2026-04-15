// 
// Decompiled by Procyon v0.6.0
// 

package appeng.capabilities;

import appeng.api.storage.IStorageMonitorable;
import appeng.api.networking.security.IActionSource;
import appeng.api.storage.IStorageMonitorableAccessor;

class NullMENetworkAccessor implements IStorageMonitorableAccessor
{
    @Override
    public IStorageMonitorable getInventory(final IActionSource src) {
        return null;
    }
}
