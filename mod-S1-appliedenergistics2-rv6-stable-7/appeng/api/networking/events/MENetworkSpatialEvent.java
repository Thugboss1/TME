// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.networking.events;

import appeng.api.networking.IGridHost;

public class MENetworkSpatialEvent extends MENetworkEvent
{
    public final IGridHost host;
    public final double spatialEnergyUsage;
    
    public MENetworkSpatialEvent(final IGridHost SpatialIO, final double EnergyUsage) {
        this.host = SpatialIO;
        this.spatialEnergyUsage = EnergyUsage;
    }
}
