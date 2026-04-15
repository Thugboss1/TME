// 
// Decompiled by Procyon v0.6.0
// 

package net.xalcon.energyconverters.common.tiles;

import net.xalcon.energyconverters.common.EnergyConvertersConfig;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;

public class TileEntityEnergyBridge extends TileEntity
{
    private double energyStored;
    
    public void func_145839_a(final NBTTagCompound compound) {
        super.func_145839_a(compound);
        this.energyStored = compound.func_74769_h("energy");
    }
    
    public NBTTagCompound func_189515_b(final NBTTagCompound compound) {
        compound.func_74780_a("energy", this.energyStored);
        return super.func_189515_b(compound);
    }
    
    public double addEnergy(final double amountIn, final boolean simulate) {
        final double lossRate = 1.0 - EnergyConvertersConfig.conversionLoss / 100.0;
        double amount = amountIn * lossRate;
        final double maxBuffer = EnergyConvertersConfig.bridgeEnergyBuffer;
        if (amount + this.energyStored > maxBuffer) {
            amount = maxBuffer - this.energyStored;
        }
        if (!simulate) {
            this.energyStored += amount;
        }
        return amount / lossRate;
    }
    
    public double getEnergy(final double maxAmount, final boolean simulate) {
        double amount = maxAmount;
        if (this.energyStored - amount < 0.0) {
            amount = this.energyStored;
        }
        if (!simulate) {
            this.energyStored -= amount;
        }
        return amount;
    }
    
    public double getStoredEnergy() {
        return this.energyStored;
    }
    
    public double getStoredEnergyMax() {
        return EnergyConvertersConfig.bridgeEnergyBuffer;
    }
}
