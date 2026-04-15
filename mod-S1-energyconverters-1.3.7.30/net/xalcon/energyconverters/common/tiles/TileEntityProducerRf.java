// 
// Decompiled by Procyon v0.6.0
// 

package net.xalcon.energyconverters.common.tiles;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import cofh.redstoneflux.api.IEnergyReceiver;
import net.xalcon.energyconverters.common.EnergyConvertersConfig;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.fml.common.Optional;
import net.minecraft.util.ITickable;
import cofh.redstoneflux.api.IEnergyProvider;

@Optional.Interface(iface = "cofh.redstoneflux.api.IEnergyProvider", modid = "redstoneflux", striprefs = true)
public class TileEntityProducerRf extends TileEntityEnergyConvertersProducer implements IEnergyProvider, ITickable
{
    public boolean canConnectEnergy(final EnumFacing from) {
        return true;
    }
    
    public int getEnergyStored(final EnumFacing from) {
        return (int)this.getBridgeEnergyStored();
    }
    
    public int getMaxEnergyStored(final EnumFacing from) {
        return (int)this.getBridgeEnergyStoredMax();
    }
    
    public int extractEnergy(final EnumFacing from, final int maxExtract, final boolean simulate) {
        return (int)(this.retrieveEnergyFromBridge(maxExtract, simulate) / EnergyConvertersConfig.rfConversion);
    }
    
    public void func_73660_a() {
        if (this.func_145831_w().field_72995_K) {
            return;
        }
        final double ratio = EnergyConvertersConfig.rfConversion;
        for (final EnumFacing facing : EnumFacing.field_82609_l) {
            final BlockPos pos = this.field_174879_c.func_177972_a(facing);
            final TileEntity te = this.func_145831_w().func_175625_s(pos);
            if (te != null) {
                if (te instanceof IEnergyReceiver) {
                    final IEnergyReceiver rcv = (IEnergyReceiver)te;
                    if (rcv.canConnectEnergy(facing.func_176734_d())) {
                        final int o = (int)this.getBridgeEnergyStored();
                        final double v = rcv.receiveEnergy(facing.func_176734_d(), (int)(o / ratio), false) * ratio;
                        this.retrieveEnergyFromBridge(v, false);
                    }
                }
            }
        }
    }
}
