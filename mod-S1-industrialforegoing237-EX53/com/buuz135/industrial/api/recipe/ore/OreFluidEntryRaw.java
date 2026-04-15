// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.api.recipe.ore;

import java.util.ArrayList;
import java.util.Iterator;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.FluidStack;
import java.util.List;

public class OreFluidEntryRaw
{
    public static List<OreFluidEntryRaw> ORE_RAW_ENTRIES;
    private String ore;
    private FluidStack input;
    private FluidStack output;
    private List<ItemStack> cachedOres;
    
    public OreFluidEntryRaw(final String ore, final FluidStack input, final FluidStack output) {
        this.ore = ore;
        this.input = input;
        this.output = output;
        this.cachedOres = (List<ItemStack>)OreDictionary.getOres(ore);
    }
    
    public String getOre() {
        return this.ore;
    }
    
    public FluidStack getInput() {
        return this.input;
    }
    
    public FluidStack getOutput() {
        return this.output;
    }
    
    public boolean matches(final ItemStack item, final FluidStack fluid) {
        for (final ItemStack cachedOre : this.cachedOres) {
            if (cachedOre.func_77969_a(item) && this.input.isFluidEqual(fluid)) {
                return true;
            }
        }
        return false;
    }
    
    static {
        OreFluidEntryRaw.ORE_RAW_ENTRIES = new ArrayList<OreFluidEntryRaw>();
    }
}
