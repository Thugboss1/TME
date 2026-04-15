// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.utils;

import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.Fluid;
import java.util.HashMap;

public class FluidUtils
{
    public static HashMap<Fluid, Integer> colorCache;
    
    public static int getFluidColor(final FluidStack stack) {
        int color = -1;
        if (stack != null && stack.getFluid() != null) {
            color = FluidUtils.colorCache.getOrDefault(stack.getFluid().getStill(stack), (stack.getFluid().getColor(stack) != -1) ? stack.getFluid().getColor(stack) : ColorUtils.getColorFrom(stack.getFluid().getStill(stack)));
            if (!FluidUtils.colorCache.containsKey(stack.getFluid())) {
                FluidUtils.colorCache.put(stack.getFluid(), color);
            }
        }
        return color;
    }
    
    public static int getFluidColor(final Fluid fluid) {
        int color = -1;
        if (fluid != null) {
            color = FluidUtils.colorCache.getOrDefault(fluid.getStill(), (fluid.getColor() != -1) ? fluid.getColor() : ColorUtils.getColorFrom(fluid.getStill()));
            if (!FluidUtils.colorCache.containsKey(fluid)) {
                FluidUtils.colorCache.put(fluid, color);
            }
        }
        return color;
    }
    
    static {
        FluidUtils.colorCache = new HashMap<Fluid, Integer>();
    }
}
