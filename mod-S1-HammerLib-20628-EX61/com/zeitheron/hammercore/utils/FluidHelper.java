// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils;

import net.minecraftforge.fluids.capability.IFluidTankProperties;
import net.minecraftforge.fluids.capability.IFluidHandlerItem;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraftforge.fluids.FluidStack;

public class FluidHelper
{
    private static final FluidStack[] EMPTY;
    
    public static boolean canAccept(final IFluidHandler handler, final FluidStack fluid) {
        return handler.fill(fluid, false) > 0;
    }
    
    public static boolean containsFluid(final Fluid fluid, final FluidStack[] stacks) {
        for (final FluidStack stack : stacks) {
            if (stack != null && stack.getFluid() == fluid) {
                return true;
            }
        }
        return false;
    }
    
    public static int getFluidAmount(final Fluid fluid, final FluidStack[] stacks) {
        int quant = 0;
        for (final FluidStack stack : stacks) {
            if (stack != null && stack.getFluid() == fluid) {
                quant += stack.amount;
            }
        }
        return quant;
    }
    
    public static boolean drainFluid(final Fluid fluid, final int amount, final ItemStack stack) {
        if (stack.hasCapability(CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY, (EnumFacing)null)) {
            final IFluidHandlerItem ihfi = (IFluidHandlerItem)stack.getCapability(CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY, (EnumFacing)null);
            if (ihfi != null) {
                final FluidStack f = ihfi.drain(new FluidStack(fluid, amount), false);
                if (f != null && f.amount == amount) {
                    ihfi.drain(new FluidStack(fluid, amount), true);
                    return true;
                }
            }
        }
        return false;
    }
    
    public static int drainAvaliable(final Fluid fluid, final int amount, final ItemStack stack) {
        int quant = 0;
        if (stack.hasCapability(CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY, (EnumFacing)null)) {
            final IFluidHandlerItem ihfi = (IFluidHandlerItem)stack.getCapability(CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY, (EnumFacing)null);
            if (ihfi != null) {
                final FluidStack f = ihfi.drain(new FluidStack(fluid, amount), true);
                if (f != null) {
                    quant += f.amount;
                }
            }
        }
        return quant;
    }
    
    public static FluidStack[] getFluids(final ItemStack stack) {
        if (stack.hasCapability(CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY, (EnumFacing)null)) {
            final IFluidHandlerItem ihfi = (IFluidHandlerItem)stack.getCapability(CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY, (EnumFacing)null);
            if (ihfi != null) {
                final IFluidTankProperties[] props = ihfi.getTankProperties();
                final FluidStack[] stacks = new FluidStack[props.length];
                for (int i = 0; i < props.length; ++i) {
                    stacks[i] = props[i].getContents();
                }
                return stacks;
            }
        }
        return FluidHelper.EMPTY;
    }
    
    static {
        EMPTY = new FluidStack[0];
    }
}
