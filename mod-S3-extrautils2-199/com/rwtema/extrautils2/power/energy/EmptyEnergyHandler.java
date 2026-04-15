// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.power.energy;

import net.minecraftforge.energy.IEnergyStorage;

public class EmptyEnergyHandler implements IEnergyStorage
{
    public static final EmptyEnergyHandler INSTANCE;
    
    public int receiveEnergy(final int maxReceive, final boolean simulate) {
        return 0;
    }
    
    public int extractEnergy(final int maxExtract, final boolean simulate) {
        return 0;
    }
    
    public int getEnergyStored() {
        return 0;
    }
    
    public int getMaxEnergyStored() {
        return 0;
    }
    
    public boolean canExtract() {
        return false;
    }
    
    public boolean canReceive() {
        return false;
    }
    
    static {
        INSTANCE = new EmptyEnergyHandler();
    }
}
