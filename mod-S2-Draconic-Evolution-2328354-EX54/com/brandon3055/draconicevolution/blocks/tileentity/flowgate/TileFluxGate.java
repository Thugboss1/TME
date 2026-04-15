// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.blocks.tileentity.flowgate;

import com.brandon3055.brandonscore.lib.EnergyHandlerWrapper;
import net.minecraftforge.energy.CapabilityEnergy;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.tileentity.TileEntity;
import com.brandon3055.brandonscore.lib.EnergyHelper;
import net.minecraft.util.EnumFacing;
import cofh.redstoneflux.api.IEnergyReceiver;

public class TileFluxGate extends TileFlowGate implements IEnergyReceiver
{
    @Override
    public String getUnits() {
        return "RF/t";
    }
    
    public boolean canConnectEnergy(final EnumFacing from) {
        return from == this.getDirection() || from == this.getDirection().func_176734_d();
    }
    
    public int getEnergyStored(final EnumFacing from) {
        if (this.getTarget() == null) {
            return 0;
        }
        return EnergyHelper.getEnergyStored(this.getTarget(), this.getDirection().func_176734_d());
    }
    
    public int getMaxEnergyStored(final EnumFacing from) {
        if (this.getTarget() == null) {
            return 0;
        }
        return EnergyHelper.getMaxEnergyStored(this.getTarget(), this.getDirection().func_176734_d());
    }
    
    public int receiveEnergy(final EnumFacing from, final int maxReceive, final boolean simulate) {
        if (from != this.getDirection().func_176734_d()) {
            return 0;
        }
        final TileEntity target = this.getTarget();
        if (target == null) {
            return 0;
        }
        final int sim = EnergyHelper.insertEnergy(target, maxReceive, this.getDirection().func_176734_d(), true);
        final int transfer = EnergyHelper.insertEnergy(target, Math.min(Math.max(0, this.getFlow() - this.transferThisTick), sim), this.getDirection().func_176734_d(), simulate);
        if (!simulate) {
            this.transferThisTick += transfer;
        }
        return transfer;
    }
    
    public boolean hasCapability(final Capability<?> capability, final EnumFacing facing) {
        return capability == CapabilityEnergy.ENERGY || super.hasCapability((Capability)capability, facing);
    }
    
    public <T> T getCapability(final Capability<T> capability, final EnumFacing facing) {
        if (capability == CapabilityEnergy.ENERGY) {
            return (T)CapabilityEnergy.ENERGY.cast((Object)new EnergyHandlerWrapper((TileEntity)this, facing));
        }
        return (T)super.getCapability((Capability)capability, facing);
    }
    
    public String getPeripheralName() {
        return "flux_gate";
    }
}
