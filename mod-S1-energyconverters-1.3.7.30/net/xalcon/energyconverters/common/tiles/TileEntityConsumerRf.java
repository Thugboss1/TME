// 
// Decompiled by Procyon v0.6.0
// 

package net.xalcon.energyconverters.common.tiles;

import net.xalcon.energyconverters.common.EnergyConvertersConfig;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.fml.common.Optional;
import cofh.redstoneflux.api.IEnergyReceiver;

@Optional.Interface(iface = "cofh.redstoneflux.api.IEnergyReceiver", modid = "redstoneflux", striprefs = true)
public class TileEntityConsumerRf extends TileEntityEnergyConvertersConsumer implements IEnergyReceiver
{
    public boolean canConnectEnergy(final EnumFacing from) {
        return true;
    }
    
    public int getEnergyStored(final EnumFacing from) {
        return Integer.MAX_VALUE;
    }
    
    public int getMaxEnergyStored(final EnumFacing from) {
        return Integer.MAX_VALUE;
    }
    
    public int receiveEnergy(final EnumFacing from, final int maxReceive, final boolean simulate) {
        final double ratio = EnergyConvertersConfig.rfConversion;
        return (int)(this.addEnergyToBridge(maxReceive * ratio, simulate) / ratio);
    }
}
