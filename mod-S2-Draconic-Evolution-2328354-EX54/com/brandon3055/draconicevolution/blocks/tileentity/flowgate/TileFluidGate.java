// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.blocks.tileentity.flowgate;

import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import javax.annotation.Nullable;
import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.capability.IFluidTankProperties;
import net.minecraftforge.fluids.capability.IFluidHandler;

public class TileFluidGate extends TileFlowGate implements IFluidHandler
{
    @Override
    public String getUnits() {
        return "MB/t";
    }
    
    public IFluidTankProperties[] getTankProperties() {
        return new IFluidTankProperties[0];
    }
    
    public int fill(final FluidStack resource, final boolean doFill) {
        final TileEntity tile = this.getTarget();
        if (tile == null || !tile.hasCapability(CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, this.getDirection().func_176734_d())) {
            return 0;
        }
        final IFluidHandler handler = (IFluidHandler)tile.getCapability(CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, this.getDirection().func_176734_d());
        final int transfer = Math.min(this.getFlow(), handler.fill(resource, false));
        if (transfer < resource.amount) {
            final FluidStack newStack = resource.copy();
            newStack.amount = transfer;
            resource.amount -= transfer;
            return handler.fill(newStack, doFill);
        }
        return handler.fill(resource, doFill);
    }
    
    @Nullable
    public FluidStack drain(final FluidStack resource, final boolean doDrain) {
        return null;
    }
    
    @Nullable
    public FluidStack drain(final int maxDrain, final boolean doDrain) {
        return null;
    }
    
    public boolean hasCapability(final Capability<?> capability, final EnumFacing facing) {
        return (capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY && facing == this.getDirection().func_176734_d()) || super.hasCapability((Capability)capability, facing);
    }
    
    public <T> T getCapability(final Capability<T> capability, final EnumFacing facing) {
        if (capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY && facing == this.getDirection().func_176734_d()) {
            return (T)CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY.cast((Object)this);
        }
        return (T)super.getCapability((Capability)capability, facing);
    }
    
    public String getPeripheralName() {
        return "fluid_gate";
    }
}
