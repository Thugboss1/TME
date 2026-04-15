// 
// Decompiled by Procyon v0.6.0
// 

package appeng.items.tools.powered.powersink;

import net.darkhax.tesla.api.ITeslaHolder;
import net.darkhax.tesla.api.ITeslaConsumer;
import appeng.api.config.Actionable;
import appeng.api.config.PowerUnits;
import javax.annotation.Nullable;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import appeng.capabilities.Capabilities;
import appeng.api.implementations.items.IAEItemPowerStorage;
import net.minecraft.item.ItemStack;
import net.minecraftforge.energy.IEnergyStorage;
import net.minecraftforge.common.capabilities.ICapabilityProvider;

class PoweredItemCapabilities implements ICapabilityProvider, IEnergyStorage
{
    private final ItemStack is;
    private final IAEItemPowerStorage item;
    private final Object teslaAdapter;
    
    PoweredItemCapabilities(final ItemStack is, final IAEItemPowerStorage item) {
        this.is = is;
        this.item = item;
        if (Capabilities.TESLA_CONSUMER != null || Capabilities.TESLA_HOLDER != null) {
            this.teslaAdapter = new TeslaAdapter();
        }
        else {
            this.teslaAdapter = null;
        }
    }
    
    public boolean hasCapability(final Capability<?> capability, @Nullable final EnumFacing facing) {
        return capability == Capabilities.FORGE_ENERGY || capability == Capabilities.TESLA_CONSUMER || capability == Capabilities.TESLA_HOLDER;
    }
    
    public <T> T getCapability(final Capability<T> capability, @Nullable final EnumFacing facing) {
        if (capability == Capabilities.FORGE_ENERGY) {
            return (T)this;
        }
        if (capability == Capabilities.TESLA_CONSUMER || capability == Capabilities.TESLA_HOLDER) {
            return (T)this.teslaAdapter;
        }
        return null;
    }
    
    public int receiveEnergy(final int maxReceive, final boolean simulate) {
        final double convertedOffer = PowerUnits.RF.convertTo(PowerUnits.AE, maxReceive);
        final double overflow = this.item.injectAEPower(this.is, convertedOffer, simulate ? Actionable.SIMULATE : Actionable.MODULATE);
        return maxReceive - (int)PowerUnits.AE.convertTo(PowerUnits.RF, overflow);
    }
    
    public int extractEnergy(final int maxExtract, final boolean simulate) {
        return 0;
    }
    
    public int getEnergyStored() {
        return (int)PowerUnits.AE.convertTo(PowerUnits.RF, this.item.getAECurrentPower(this.is));
    }
    
    public int getMaxEnergyStored() {
        return (int)PowerUnits.AE.convertTo(PowerUnits.RF, this.item.getAEMaxPower(this.is));
    }
    
    public boolean canExtract() {
        return false;
    }
    
    public boolean canReceive() {
        return true;
    }
    
    private class TeslaAdapter implements ITeslaConsumer, ITeslaHolder
    {
        public long givePower(final long power, final boolean simulated) {
            return PoweredItemCapabilities.this.receiveEnergy((int)power, simulated);
        }
        
        public long getStoredPower() {
            return PoweredItemCapabilities.this.getEnergyStored();
        }
        
        public long getCapacity() {
            return PoweredItemCapabilities.this.getMaxEnergyStored();
        }
    }
}
