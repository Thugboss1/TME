// 
// Decompiled by Procyon v0.6.0
// 

package net.xalcon.energyconverters.common.tiles;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.energy.IEnergyStorage;
import net.minecraftforge.energy.CapabilityEnergy;
import javax.annotation.Nullable;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import net.xalcon.energyconverters.common.energy.IEnergyBridgeOutputAccessProvider;
import net.xalcon.energyconverters.common.energy.ForgeEnergyProductionHandler;
import net.minecraft.util.ITickable;

public class TileEntityProducerFe extends TileEntityEnergyConvertersProducer implements ITickable
{
    private ForgeEnergyProductionHandler productionHandler;
    
    public TileEntityProducerFe() {
        this.productionHandler = new ForgeEnergyProductionHandler(this);
    }
    
    public boolean hasCapability(final Capability<?> capability, @Nullable final EnumFacing facing) {
        return capability == CapabilityEnergy.ENERGY || super.hasCapability((Capability)capability, facing);
    }
    
    public <T> T getCapability(final Capability<T> capability, @Nullable final EnumFacing facing) {
        return (T)((capability == CapabilityEnergy.ENERGY) ? CapabilityEnergy.ENERGY.cast((Object)this.productionHandler) : super.getCapability((Capability)capability, facing));
    }
    
    public void func_73660_a() {
        if (this.func_145831_w().field_72995_K) {
            return;
        }
        for (final EnumFacing facing : EnumFacing.field_82609_l) {
            final BlockPos pos = this.field_174879_c.func_177972_a(facing);
            final TileEntity te = this.func_145831_w().func_175625_s(pos);
            if (te != null) {
                if (te.hasCapability(CapabilityEnergy.ENERGY, facing.func_176734_d())) {
                    final IEnergyStorage energyStorage = (IEnergyStorage)te.getCapability(CapabilityEnergy.ENERGY, facing.func_176734_d());
                    if (energyStorage != null && energyStorage.canReceive()) {
                        final int o = (int)this.getBridgeEnergyStored();
                        final int v = energyStorage.receiveEnergy(o, false);
                        this.retrieveEnergyFromBridge(v, false);
                    }
                }
            }
        }
    }
}
