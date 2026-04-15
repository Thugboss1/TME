// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.util;

import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;

public class ItemStackMatcher
{
    public static ItemStackMatcher EMPTY;
    @Nonnull
    protected ItemStack stack;
    
    public ItemStackMatcher(@Nonnull final ItemStack stack) {
        this.stack = stack;
    }
    
    public boolean matches(@Nonnull final ItemStack stack) {
        return areItemsEqual(this.stack, stack);
    }
    
    public static boolean areItemsEqual(@Nonnull final ItemStack stack1, @Nonnull final ItemStack stack2) {
        return stack1.func_77969_a(stack2) && ItemStack.func_77970_a(stack1, stack2);
    }
    
    static {
        ItemStackMatcher.EMPTY = new ItemStackMatcher(ItemStack.field_190927_a);
    }
}
