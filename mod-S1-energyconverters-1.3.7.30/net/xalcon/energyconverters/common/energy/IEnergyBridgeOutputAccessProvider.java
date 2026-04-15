// 
// Decompiled by Procyon v0.6.0
// 

package net.xalcon.energyconverters.common.energy;

public interface IEnergyBridgeOutputAccessProvider extends IEnergyBridge
{
    double retrieveEnergyFromBridge(final double p0, final boolean p1);
}
