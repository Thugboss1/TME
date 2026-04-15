// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.transfernodes;

import javax.annotation.Nullable;
import net.minecraftforge.fluids.FluidStack;
import com.rwtema.extrautils2.utils.ItemStackNonNull;
import net.minecraft.item.ItemStack;

public interface IBuffer
{
    @ItemStackNonNull
    ItemStack getItem();
    
    @Nullable
    FluidStack getFluid();
    
    Type getBufferType();
    
    public enum Type
    {
        FLUID, 
        ITEM;
    }
}
