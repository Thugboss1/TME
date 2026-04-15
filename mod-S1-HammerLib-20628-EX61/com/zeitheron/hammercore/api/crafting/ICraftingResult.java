// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.api.crafting;

import net.minecraft.item.ItemStack;

public interface ICraftingResult<R>
{
    default R getOutput(final ICraftingExecutor executor) {
        return this.getBaseOutput();
    }
    
    default Object[] getAllOutputs(final ICraftingExecutor executor) {
        return new Object[] { this.getOutput(executor) };
    }
    
    default Object[] getAllBaseOutputs() {
        return this.hasBaseOutput() ? new Object[] { this.getBaseOutput() } : new Object[0];
    }
    
    R getBaseOutput();
    
    Class<R> getType();
    
    default boolean hasBaseOutput() {
        final R out = this.getBaseOutput();
        return out != null && (!(out instanceof ItemStack) || !((ItemStack)out).func_190926_b());
    }
}
