// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.lib.lib.util;

import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import javax.annotation.Nullable;
import net.minecraftforge.fluids.FluidStack;

public class FluidLib
{
    public static boolean areFluidStacksEqual(@Nullable final FluidStack stackA, @Nullable final FluidStack stackB) {
        return (stackA == null && stackB == null) || (stackA != null && stackB != null && stackA.isFluidEqual(stackB));
    }
    
    public static boolean areFluidStacksIdentical(@Nullable final FluidStack stackA, @Nullable final FluidStack stackB) {
        return (stackA == null && stackB == null) || (stackA != null && stackB != null && stackA.isFluidStackIdentical(stackB));
    }
    
    public static boolean hasFluidItemCap(@Nonnull final ItemStack stack) {
        return stack.hasCapability(CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY, (EnumFacing)null);
    }
    
    public static IFluidHandler getFluidItemCap(@Nonnull final ItemStack stack) {
        return (IFluidHandler)stack.getCapability(CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY, (EnumFacing)null);
    }
    
    public static int getFluidAmount(@Nonnull final IFluidHandler handler, @Nullable final Fluid f) {
        final FluidStack s = (f == null) ? handler.drain(Integer.MAX_VALUE, false) : handler.drain(new FluidStack(f, Integer.MAX_VALUE), false);
        if (s != null) {
            return s.amount;
        }
        return 0;
    }
}
