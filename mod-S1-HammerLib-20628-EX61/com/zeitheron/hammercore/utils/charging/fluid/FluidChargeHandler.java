// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils.charging.fluid;

import com.zeitheron.hammercore.utils.charging.AbstractCharge;
import net.minecraftforge.fluids.capability.IFluidHandlerItem;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraft.item.ItemStack;
import com.zeitheron.hammercore.utils.charging.IChargeHandler;

public class FluidChargeHandler implements IChargeHandler<FluidCharge>
{
    @Override
    public String getId() {
        return "Fluid";
    }
    
    @Override
    public boolean canCharge(final ItemStack stack, final FluidCharge charge) {
        final IFluidHandlerItem cap = stack.hasCapability(CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY, (EnumFacing)null) ? ((IFluidHandlerItem)stack.getCapability(CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY, (EnumFacing)null)) : null;
        return cap != null && cap.fill(charge.fluid.copy(), false) > 0;
    }
    
    @Override
    public FluidCharge charge(final ItemStack stack, final FluidCharge charge, final boolean simulate) {
        final IFluidHandlerItem cap = stack.hasCapability(CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY, (EnumFacing)null) ? ((IFluidHandlerItem)stack.getCapability(CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY, (EnumFacing)null)) : null;
        return (cap != null) ? charge.discharge(cap.fill(charge.fluid.copy(), !simulate)) : charge;
    }
}
