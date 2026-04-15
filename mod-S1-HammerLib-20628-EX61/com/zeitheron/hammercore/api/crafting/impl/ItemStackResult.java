// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.api.crafting.impl;

import net.minecraft.item.ItemStack;
import com.zeitheron.hammercore.api.crafting.ICraftingResult;

public class ItemStackResult implements ICraftingResult<ItemStack>
{
    protected ItemStack output;
    
    public ItemStackResult(final ItemStack output) {
        this.output = output;
    }
    
    @Override
    public ItemStack getBaseOutput() {
        return this.output.func_77946_l();
    }
    
    @Override
    public Class<ItemStack> getType() {
        return ItemStack.class;
    }
}
