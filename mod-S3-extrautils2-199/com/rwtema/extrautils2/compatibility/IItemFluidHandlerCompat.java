// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.compatibility;

import javax.annotation.Nullable;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.capability.IFluidTankProperties;
import net.minecraftforge.fluids.capability.IFluidHandlerItem;
import net.minecraftforge.fluids.FluidUtil;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.capability.IFluidHandler;

public interface IItemFluidHandlerCompat extends IFluidHandler
{
    @Nullable
    default IItemFluidHandlerCompat getFluidHandler(final ItemStack stack) {
        final IFluidHandlerItem fluidHandler = FluidUtil.getFluidHandler(stack);
        if (fluidHandler == null) {
            return null;
        }
        return new IItemFluidHandlerCompat() {
            @Override
            public ItemStack getModifiedStack() {
                return fluidHandler.getContainer();
            }
            
            public IFluidTankProperties[] getTankProperties() {
                return fluidHandler.getTankProperties();
            }
            
            public int fill(final FluidStack resource, final boolean doFill) {
                return fluidHandler.fill(resource, doFill);
            }
            
            @Nullable
            public FluidStack drain(final FluidStack resource, final boolean doDrain) {
                return fluidHandler.drain(resource, doDrain);
            }
            
            @Nullable
            public FluidStack drain(final int maxDrain, final boolean doDrain) {
                return fluidHandler.drain(maxDrain, doDrain);
            }
        };
    }
    
    ItemStack getModifiedStack();
}
