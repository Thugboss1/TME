// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.base;

import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.capability.FluidTankProperties;
import java.util.Arrays;
import net.minecraftforge.fluids.capability.IFluidTankProperties;
import net.minecraftforge.fluids.FluidTankInfo;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.fluids.capability.IFluidHandler;

public class FluidHandlerWrapper implements IFluidHandler
{
    public IFluidHandlerWrapper wrapper;
    public EnumFacing side;
    
    public FluidHandlerWrapper(final IFluidHandlerWrapper w, final EnumFacing s) {
        this.wrapper = w;
        this.side = s;
    }
    
    private static IFluidTankProperties[] convertReadOnly(final FluidTankInfo[] fluidTankInfos) {
        return Arrays.stream(fluidTankInfos).map(t -> new FluidTankProperties(t.fluid, t.capacity, false, false)).toArray(IFluidTankProperties[]::new);
    }
    
    public IFluidTankProperties[] getTankProperties() {
        if (this.side == null) {
            return convertReadOnly(this.wrapper.getAllTanks());
        }
        return (IFluidTankProperties[])((this.wrapper.getTankInfo(this.side) != null) ? FluidTankProperties.convert(this.wrapper.getTankInfo(this.side)) : new IFluidTankProperties[0]);
    }
    
    public int fill(final FluidStack resource, final boolean doFill) {
        if (this.side == null || resource == null) {
            return 0;
        }
        if (this.wrapper.canFill(this.side, resource)) {
            return this.wrapper.fill(this.side, resource, doFill);
        }
        return 0;
    }
    
    public FluidStack drain(final FluidStack resource, final boolean doDrain) {
        if (this.side == null || resource == null) {
            return null;
        }
        if (this.wrapper.canDrain(this.side, resource)) {
            return this.wrapper.drain(this.side, resource, doDrain);
        }
        return null;
    }
    
    public FluidStack drain(final int maxDrain, final boolean doDrain) {
        if (this.side == null) {
            return null;
        }
        if (this.wrapper.canDrain(this.side, null)) {
            return this.wrapper.drain(this.side, maxDrain, doDrain);
        }
        return null;
    }
}
