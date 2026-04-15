// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.backend.entries;

import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraft.item.ItemStack;
import java.util.function.Supplier;

public interface IItemStackMaker extends Supplier<ItemStack>
{
    ItemStack newStack();
    
    default ItemStack get() {
        return this.newStack();
    }
    
    default ItemStack newStack(final int amount) {
        final ItemStack stack = this.newStack();
        return ItemHandlerHelper.copyStackWithSize(stack, amount);
    }
}
