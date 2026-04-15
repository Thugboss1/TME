// 
// Decompiled by Procyon v0.6.0
// 

package com.supermartijn642.trashcans.filter;

import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraftforge.fluids.FluidUtil;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;

public class FluidFilterManager implements IFilterManager
{
    @Override
    public ItemFilter createFilter(final ItemStack stack) {
        return new FluidFilter(stack);
    }
    
    @Override
    public ItemFilter readFilter(final NBTTagCompound compound) {
        return new FluidFilter(compound);
    }
    
    private static class FluidFilter extends ItemFilter
    {
        FluidStack stack;
        
        public FluidFilter(final ItemStack stack) {
            this.stack = getFluid(stack);
            if (this.stack != null) {
                this.stack = this.stack.copy();
            }
        }
        
        public FluidFilter(final NBTTagCompound compound) {
            this.stack = FluidStack.loadFluidStackFromNBT(compound);
        }
        
        @Override
        public boolean matches(final Object stack) {
            final FluidStack fluid = (FluidStack)((stack instanceof FluidStack) ? stack : ((stack instanceof ItemStack) ? getFluid((ItemStack)stack) : null));
            return fluid != null && fluid.isFluidEqual(this.stack);
        }
        
        @Override
        public ItemStack getRepresentingItem() {
            return FluidUtil.getFilledBucket(this.stack);
        }
        
        @Override
        public NBTTagCompound write() {
            return this.stack.writeToNBT(new NBTTagCompound());
        }
        
        @Override
        public boolean isValid() {
            return this.stack != null && this.stack.amount > 0;
        }
        
        public static FluidStack getFluid(final ItemStack stack) {
            if (!stack.hasCapability(CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY, (EnumFacing)null)) {
                return null;
            }
            final IFluidHandler fluidHandler = (IFluidHandler)stack.getCapability(CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY, (EnumFacing)null);
            return (fluidHandler == null || fluidHandler.getTankProperties() == null || fluidHandler.getTankProperties().length != 1 || fluidHandler.getTankProperties()[0].getContents() == null || fluidHandler.getTankProperties()[0].getContents().amount == 0) ? null : fluidHandler.getTankProperties()[0].getContents();
        }
    }
}
