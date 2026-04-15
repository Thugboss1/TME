// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.api.registries;

import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.Fluid;

public interface IFluidSourceRegistry
{
    Fluid getFluid();
    
    boolean canAdd();
    
    boolean add(final ItemStack p0, final int p1);
    
    boolean add(final Item p0, final int p1);
    
    boolean add(final Block p0, final int p1);
    
    int get(final ItemStack p0);
    
    int get(final Item p0);
    
    int get(final Block p0);
}
