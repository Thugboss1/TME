// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.base;

import net.minecraftforge.fluids.capability.IFluidTankProperties;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraftforge.common.capabilities.Capability;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.capability.FluidTankProperties;
import net.minecraftforge.fluids.capability.IFluidHandlerItem;
import mekanism.common.capabilities.ItemCapabilityWrapper;

public class FluidItemWrapper extends ItemCapabilityWrapper.ItemCapability implements IFluidHandlerItem
{
    public FluidTankProperties[] getTankProperties() {
        return new FluidTankProperties[] { new FluidTankProperties(this.getItem().getFluid(this.getStack()), this.getItem().getCapacity(this.getStack())) };
    }
    
    public int fill(final FluidStack resource, final boolean doFill) {
        if (this.getStack().func_190916_E() != 1) {
            return 0;
        }
        return this.getItem().fill(this.getStack(), resource, doFill);
    }
    
    public FluidStack drain(final FluidStack resource, final boolean doDrain) {
        if (this.getStack().func_190916_E() != 1 || resource == null) {
            return null;
        }
        final FluidStack canDrain = this.drain(resource.amount, false);
        if (canDrain != null && canDrain.isFluidEqual(resource)) {
            return this.drain(resource.amount, doDrain);
        }
        return null;
    }
    
    public FluidStack drain(final int maxDrain, final boolean doDrain) {
        if (this.getStack().func_190916_E() != 1) {
            return null;
        }
        return this.getItem().drain(this.getStack(), maxDrain, doDrain);
    }
    
    @Nonnull
    public ItemStack getContainer() {
        return this.getStack();
    }
    
    public IFluidItemWrapper getItem() {
        return (IFluidItemWrapper)this.getStack().func_77973_b();
    }
    
    @Override
    public boolean canProcess(final Capability<?> cap) {
        return cap == CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY;
    }
}
