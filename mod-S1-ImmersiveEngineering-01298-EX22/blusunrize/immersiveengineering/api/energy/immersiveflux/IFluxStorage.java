// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.api.energy.immersiveflux;

public interface IFluxStorage
{
    int receiveEnergy(final int p0, final boolean p1);
    
    int extractEnergy(final int p0, final boolean p1);
    
    int getEnergyStored();
    
    int getMaxEnergyStored();
}
