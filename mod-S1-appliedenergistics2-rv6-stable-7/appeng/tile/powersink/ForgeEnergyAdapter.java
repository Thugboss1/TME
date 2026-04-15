// 
// Decompiled by Procyon v0.6.0
// 

package appeng.tile.powersink;

import appeng.api.config.Actionable;
import appeng.api.config.PowerUnits;
import net.minecraftforge.energy.IEnergyStorage;

class ForgeEnergyAdapter implements IEnergyStorage
{
    private final IExternalPowerSink sink;
    
    ForgeEnergyAdapter(final IExternalPowerSink sink) {
        this.sink = sink;
    }
    
    public final int receiveEnergy(final int maxReceive, final boolean simulate) {
        final double offered = maxReceive;
        final double overflow = this.sink.injectExternalPower(PowerUnits.RF, offered, simulate ? Actionable.SIMULATE : Actionable.MODULATE);
        return (int)(maxReceive - overflow);
    }
    
    public final int getEnergyStored() {
        return (int)Math.floor(PowerUnits.AE.convertTo(PowerUnits.RF, this.sink.getAECurrentPower()));
    }
    
    public final int getMaxEnergyStored() {
        return (int)Math.floor(PowerUnits.AE.convertTo(PowerUnits.RF, this.sink.getAEMaxPower()));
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
