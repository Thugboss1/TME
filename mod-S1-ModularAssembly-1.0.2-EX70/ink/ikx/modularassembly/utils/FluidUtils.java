// 
// Decompiled by Procyon v0.6.0
// 

package ink.ikx.modularassembly.utils;

import net.minecraftforge.fluids.capability.IFluidTankProperties;
import net.minecraftforge.fluids.FluidStack;
import java.util.function.Predicate;
import java.util.Arrays;
import java.util.Objects;
import net.minecraftforge.fluids.FluidUtil;
import net.minecraft.item.ItemStack;

public class FluidUtils
{
    public static boolean isFluidHandler(final ItemStack stack) {
        return StackUtils.isNotEmpty(stack) && Objects.nonNull(FluidUtil.getFluidHandler(stack));
    }
    
    public static boolean areFluidHandler(final ItemStack... stacks) {
        return Arrays.stream(stacks).allMatch(FluidUtils::isFluidHandler);
    }
    
    public static FluidStack getFluidFromHandler(final ItemStack stack) {
        if (isFluidHandler(stack)) {
            final IFluidTankProperties[] tank = FluidUtil.getFluidHandler(stack).getTankProperties();
            return (tank.length <= 0) ? null : tank[0].getContents();
        }
        return null;
    }
    
    public static boolean equalsFluidFromStack(final ItemStack stackA, final ItemStack stackB) {
        final FluidStack fluidA = getFluidFromHandler(stackA);
        final FluidStack fluidB = getFluidFromHandler(stackB);
        return !MiscUtils.areNull(fluidA, fluidB) && fluidA.containsFluid(fluidB);
    }
}
