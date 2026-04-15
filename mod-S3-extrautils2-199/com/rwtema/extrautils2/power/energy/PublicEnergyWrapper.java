// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.power.energy;

import net.minecraftforge.energy.IEnergyStorage;

public abstract class PublicEnergyWrapper implements IEnergyStorage
{
    final IEnergyStorage base;
    
    public PublicEnergyWrapper(final IEnergyStorage base) {
        this.base = base;
    }
    
    public int getEnergyStored() {
        return this.base.getEnergyStored();
    }
    
    public int getMaxEnergyStored() {
        return this.base.getMaxEnergyStored();
    }
    
    public static class View extends PublicEnergyWrapper
    {
        public View(final IEnergyStorage base) {
            super(base);
        }
        
        public int receiveEnergy(final int maxReceive, final boolean simulate) {
            return 0;
        }
        
        public int extractEnergy(final int maxExtract, final boolean simulate) {
            return 0;
        }
        
        public boolean canExtract() {
            return false;
        }
        
        public boolean canReceive() {
            return false;
        }
    }
    
    public static class Receive extends PublicEnergyWrapper
    {
        public Receive(final IEnergyStorage base) {
            super(base);
        }
        
        public int receiveEnergy(final int maxReceive, final boolean simulate) {
            return this.base.receiveEnergy(maxReceive, simulate);
        }
        
        public int extractEnergy(final int maxExtract, final boolean simulate) {
            return 0;
        }
        
        public boolean canExtract() {
            return false;
        }
        
        public boolean canReceive() {
            return true;
        }
    }
    
    public static class Extract extends PublicEnergyWrapper
    {
        public Extract(final IEnergyStorage base) {
            super(base);
        }
        
        public int receiveEnergy(final int maxReceive, final boolean simulate) {
            return 0;
        }
        
        public int extractEnergy(final int maxExtract, final boolean simulate) {
            return this.base.extractEnergy(maxExtract, simulate);
        }
        
        public boolean canExtract() {
            return true;
        }
        
        public boolean canReceive() {
            return false;
        }
    }
}
