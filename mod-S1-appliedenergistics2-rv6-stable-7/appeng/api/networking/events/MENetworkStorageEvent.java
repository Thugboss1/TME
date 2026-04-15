// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.networking.events;

import appeng.api.storage.IStorageChannel;
import appeng.api.storage.IMEMonitor;

public class MENetworkStorageEvent extends MENetworkEvent
{
    public final IMEMonitor monitor;
    public final IStorageChannel channel;
    
    public MENetworkStorageEvent(final IMEMonitor o, final IStorageChannel chan) {
        this.monitor = o;
        this.channel = chan;
    }
}
