// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.networking.events;

import appeng.api.networking.energy.IAEPowerStorage;

public class MENetworkPowerStorage extends MENetworkEvent
{
    public final IAEPowerStorage storage;
    public final PowerEventType type;
    
    public MENetworkPowerStorage(final IAEPowerStorage t, final PowerEventType y) {
        this.storage = t;
        this.type = y;
    }
    
    public enum PowerEventType
    {
        REQUEST_POWER, 
        PROVIDE_POWER;
    }
}
