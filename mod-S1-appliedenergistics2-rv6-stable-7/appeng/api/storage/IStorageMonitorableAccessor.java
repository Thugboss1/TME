// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.storage;

import javax.annotation.Nullable;
import appeng.api.networking.security.IActionSource;

public interface IStorageMonitorableAccessor
{
    @Nullable
    IStorageMonitorable getInventory(final IActionSource p0);
}
