// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.utils;

import net.minecraft.item.ItemStack;
import net.minecraft.util.WeightedRandom;

public class ItemStackWeightedItem extends WeightedRandom.Item
{
    private ItemStack stack;
    
    public ItemStackWeightedItem(final ItemStack stack, final int itemWeightIn) {
        super(itemWeightIn);
        this.stack = stack;
    }
    
    public ItemStack getStack() {
        return this.stack;
    }
}
