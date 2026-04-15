// 
// Decompiled by Procyon v0.6.0
// 

package appeng.me.storage;

import appeng.api.networking.security.IActionSource;
import appeng.api.networking.ticking.TickRateModulation;

public interface ITickingMonitor
{
    TickRateModulation onTick();
    
    void setActionSource(final IActionSource p0);
}
