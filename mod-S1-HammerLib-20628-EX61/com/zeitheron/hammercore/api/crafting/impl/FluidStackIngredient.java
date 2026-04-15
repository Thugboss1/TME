// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.api.crafting.impl;

import java.util.Collections;
import java.util.List;
import com.zeitheron.hammercore.api.crafting.IngredientStack;
import net.minecraftforge.fluids.IFluidTank;
import net.minecraftforge.fluids.FluidStack;
import com.zeitheron.hammercore.api.crafting.IFluidIngredient;

public class FluidStackIngredient implements IFluidIngredient<FluidStackIngredient>
{
    public FluidStack stack;
    
    public FluidStackIngredient(final FluidStack stack) {
        this.stack = stack;
    }
    
    @Override
    public boolean canTakeFrom(final IFluidTank tank, final IngredientStack<FluidStackIngredient> stack) {
        final int total = stack.amount * stack.ingredient.stack.amount;
        final FluidStack drained = tank.drain(total, false);
        return drained != null && drained.getFluid() == stack.ingredient.stack.getFluid() && drained.amount >= total;
    }
    
    @Override
    public boolean takeFrom(final IFluidTank tank, final IngredientStack<FluidStackIngredient> stack) {
        if (this.canTakeFrom(tank, stack)) {
            final int total = stack.amount * stack.ingredient.stack.amount;
            final FluidStack drained = tank.drain(total, true);
            return drained != null && drained.getFluid() == stack.ingredient.stack.getFluid() && drained.amount >= total;
        }
        return false;
    }
    
    @Override
    public List<FluidStack> asIngredient() {
        return Collections.singletonList((this.stack != null) ? this.stack.copy() : null);
    }
}
