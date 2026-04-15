// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.api.extractor;

import java.util.ArrayList;
import java.util.Iterator;
import net.minecraft.item.Item;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.item.ItemStack;
import java.util.List;

public class ExtractorEntry
{
    public static List<ExtractorEntry> EXTRACTOR_ENTRIES;
    private final ItemStack itemStack;
    private final FluidStack fluidStack;
    private final float breakChance;
    
    public ExtractorEntry(final ItemStack itemStack, final FluidStack fluidStack) {
        this(itemStack, fluidStack, 0.005f);
    }
    
    public ExtractorEntry(final ItemStack itemStack, final FluidStack fluidStack, final float breakChance) {
        this.itemStack = itemStack;
        this.fluidStack = fluidStack;
        this.breakChance = breakChance;
    }
    
    public static ExtractorEntry getExtractorEntry(final World world, final BlockPos pos) {
        final ItemStack stack = new ItemStack(Item.func_150898_a(world.func_180495_p(pos).func_177230_c()), 1, world.func_180495_p(pos).func_177230_c().func_180651_a(world.func_180495_p(pos)));
        if (!stack.func_190926_b()) {
            for (final ExtractorEntry extractorEntry : ExtractorEntry.EXTRACTOR_ENTRIES) {
                if (extractorEntry.isEqual(stack)) {
                    return extractorEntry;
                }
            }
        }
        return null;
    }
    
    public ItemStack getItemStack() {
        return this.itemStack;
    }
    
    public FluidStack getFluidStack() {
        return this.fluidStack;
    }
    
    public boolean isEqual(final ItemStack stack) {
        return stack.func_77969_a(this.getItemStack());
    }
    
    public float getBreakChance() {
        return this.breakChance;
    }
    
    static {
        ExtractorEntry.EXTRACTOR_ENTRIES = new ArrayList<ExtractorEntry>();
    }
}
