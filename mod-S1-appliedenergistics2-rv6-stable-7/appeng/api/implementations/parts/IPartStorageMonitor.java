// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.implementations.parts;

import appeng.api.storage.data.IAEStack;
import appeng.api.util.INetworkToolAgent;
import appeng.api.networking.IGridHost;
import appeng.api.parts.IPart;

public interface IPartStorageMonitor extends IPartMonitor, IPart, IGridHost, INetworkToolAgent
{
    IAEStack<?> getDisplayed();
    
    boolean isLocked();
}
