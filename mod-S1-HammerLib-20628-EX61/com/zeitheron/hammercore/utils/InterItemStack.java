// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils;

import net.minecraft.item.ItemStack;

public class InterItemStack
{
    public static final ItemStack NULL_STACK;
    
    public static int getStackSize(final ItemStack stack) {
        return stack.func_190916_E();
    }
    
    public static void setStackSize(final ItemStack stack, final int size) {
        stack.func_190920_e(size);
    }
    
    public static boolean isStackNull(final ItemStack stack) {
        return stack == null || stack.func_190926_b() || getStackSize(stack) <= 0 || stack == InterItemStack.NULL_STACK;
    }
    
    static {
        NULL_STACK = ItemStack.field_190927_a;
    }
}
