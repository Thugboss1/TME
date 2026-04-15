// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils.energy;

public interface IPowerStorage
{
    int receiveEnergy(final int p0, final boolean p1);
    
    int extractEnergy(final int p0, final boolean p1);
    
    int getEnergyStored();
    
    int getMaxEnergyStored();
}
