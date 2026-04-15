// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.api.fluids;

import net.minecraftforge.fluids.FluidStack;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;

public interface IFluidFilter
{
    boolean isFluidFilter(@Nonnull final ItemStack p0);
    
    boolean matches(@Nonnull final ItemStack p0, final FluidStack p1);
}
