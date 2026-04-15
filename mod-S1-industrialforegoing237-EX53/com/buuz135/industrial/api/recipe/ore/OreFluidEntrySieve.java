// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.api.recipe.ore;

import java.util.ArrayList;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.FluidStack;
import java.util.List;

public class OreFluidEntrySieve
{
    public static List<OreFluidEntrySieve> ORE_FLUID_SIEVE;
    private final FluidStack input;
    private final ItemStack output;
    private final ItemStack sieveItem;
    
    public OreFluidEntrySieve(final FluidStack input, final ItemStack output, final ItemStack sieveItem) {
        this.input = input;
        this.output = output;
        this.sieveItem = sieveItem;
    }
    
    public FluidStack getInput() {
        return this.input;
    }
    
    public ItemStack getOutput() {
        return this.output;
    }
    
    public ItemStack getSieveItem() {
        return this.sieveItem;
    }
    
    static {
        OreFluidEntrySieve.ORE_FLUID_SIEVE = new ArrayList<OreFluidEntrySieve>();
    }
}
