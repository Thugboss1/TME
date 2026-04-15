// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.api.recipe;

import java.util.ArrayList;
import net.minecraftforge.fluids.FluidStack;
import java.util.List;

public class FluidDictionaryEntry
{
    public static final List<FluidDictionaryEntry> FLUID_DICTIONARY_RECIPES;
    private String fluidOrigin;
    private String fluidResult;
    private double ratio;
    
    public FluidDictionaryEntry(final String fluidOrigin, final String fluidResult, final double ratio) {
        this.fluidOrigin = fluidOrigin;
        this.fluidResult = fluidResult;
        this.ratio = ratio;
    }
    
    public boolean doesStackMatch(final FluidStack fluidStack) {
        return fluidStack.getFluid().getName().equals(this.fluidOrigin);
    }
    
    public String getFluidOrigin() {
        return this.fluidOrigin;
    }
    
    public String getFluidResult() {
        return this.fluidResult;
    }
    
    public double getRatio() {
        return this.ratio;
    }
    
    static {
        FLUID_DICTIONARY_RECIPES = new ArrayList<FluidDictionaryEntry>();
    }
}
