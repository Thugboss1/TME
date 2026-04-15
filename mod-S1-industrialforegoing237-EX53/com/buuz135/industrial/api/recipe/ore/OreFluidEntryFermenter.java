// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.api.recipe.ore;

import java.util.ArrayList;
import net.minecraftforge.fluids.FluidStack;
import java.util.List;

public class OreFluidEntryFermenter
{
    public static List<OreFluidEntryFermenter> ORE_FLUID_FERMENTER;
    private final FluidStack input;
    private final FluidStack output;
    
    public OreFluidEntryFermenter(final FluidStack input, final FluidStack output) {
        this.input = input;
        this.output = output;
    }
    
    public FluidStack getInput() {
        return this.input;
    }
    
    public FluidStack getOutput() {
        return this.output;
    }
    
    static {
        OreFluidEntryFermenter.ORE_FLUID_FERMENTER = new ArrayList<OreFluidEntryFermenter>();
    }
}
