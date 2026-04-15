// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.recipe.entry;

import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;

public class StackedEntry extends RecipeEntry
{
    public Object item;
    public NBTTagCompound nbt;
    public int minStackSize;
    
    public StackedEntry(final Object item, final int stackSize) {
        this.nbt = null;
        this.minStackSize = 1;
        this.minStackSize = stackSize;
    }
    
    public StackedEntry(final Object item, final int stackSize, final NBTTagCompound nbt) {
        this(item, stackSize);
        this.nbt = nbt;
    }
    
    @Override
    public boolean isEntry(final ItemStack stack) {
        return !RecipeEntry.isObject(stack, this.item) && stack.func_190916_E() >= this.minStackSize && (this.nbt == null || (stack.func_77942_o() && stack.func_77978_p().equals((Object)this.nbt)));
    }
    
    @Override
    public int getStackSize(final ItemStack stack) {
        if (this.minStackSize == 0) {
            return Integer.MAX_VALUE;
        }
        return stack.func_190916_E() / this.minStackSize;
    }
}
