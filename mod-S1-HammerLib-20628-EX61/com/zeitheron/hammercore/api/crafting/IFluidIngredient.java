// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.api.crafting;

import net.minecraftforge.fluids.FluidStack;
import java.util.List;
import net.minecraftforge.fluids.IFluidTank;

public interface IFluidIngredient<T extends IFluidIngredient<T>> extends IBaseIngredient
{
    boolean canTakeFrom(final IFluidTank p0, final IngredientStack<T> p1);
    
    boolean takeFrom(final IFluidTank p0, final IngredientStack<T> p1);
    
    List<FluidStack> asIngredient();
}
