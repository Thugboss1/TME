// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.compatibility;

import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.nbt.NBTTagCompound;
import com.rwtema.extrautils2.utils.ItemStackNonNull;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;

public class StackHelper
{
    public static boolean isNull(@Nullable final ItemStack stack) {
        return stack == null || stack.func_190926_b();
    }
    
    public static boolean isNonNull(@Nullable final ItemStack stack) {
        return stack != null && !stack.func_190926_b();
    }
    
    public static int getStacksize(@Nonnull final ItemStack stack) {
        return stack.func_190916_E();
    }
    
    public static void setStackSize(@Nonnull final ItemStack stack, final int amount) {
        stack.func_190920_e(amount);
    }
    
    public static void increase(@Nonnull final ItemStack stack) {
        stack.func_190917_f(1);
    }
    
    public static void decrease(@Nonnull final ItemStack stack) {
        stack.func_190918_g(1);
    }
    
    public static boolean isEmpty(@Nullable final ItemStack stack) {
        return stack == null || stack.func_190926_b();
    }
    
    public static void increase(@Nonnull final ItemStack stack, final int amount) {
        stack.func_190917_f(amount);
    }
    
    public static void decrease(@Nonnull final ItemStack stack, final int amount) {
        stack.func_190918_g(amount);
    }
    
    @ItemStackNonNull
    public static ItemStack empty() {
        return ItemStack.field_190927_a;
    }
    
    @ItemStackNonNull
    public static ItemStack loadFromNBT(@Nonnull final NBTTagCompound tag) {
        return new ItemStack(tag);
    }
    
    @ItemStackNonNull
    public static ItemStack safeCopy(final ItemStack stack) {
        if (stack == null) {
            return empty();
        }
        return stack.func_77946_l();
    }
    
    public static Item nullItem() {
        return Items.field_190931_a;
    }
    
    public static NBTTagCompound serializeSafe(final ItemStack stack) {
        if (stack == null) {
            return new NBTTagCompound();
        }
        return stack.serializeNBT();
    }
    
    public static ItemStack deserializeSafe(@Nonnull final NBTTagCompound tag) {
        final ItemStack stack = new ItemStack(tag);
        if (stack.func_190926_b()) {
            return ItemStack.field_190927_a;
        }
        return stack;
    }
}
