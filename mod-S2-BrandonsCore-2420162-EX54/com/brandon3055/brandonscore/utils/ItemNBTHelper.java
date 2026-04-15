// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.utils;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;

public final class ItemNBTHelper
{
    public static NBTTagCompound getCompound(final ItemStack stack) {
        if (stack.func_77978_p() == null) {
            stack.func_77982_d(new NBTTagCompound());
        }
        return stack.func_77978_p();
    }
    
    public static ItemStack setByte(final ItemStack stack, final String tag, final byte b) {
        getCompound(stack).func_74774_a(tag, b);
        return stack;
    }
    
    public static ItemStack setBoolean(final ItemStack stack, final String tag, final boolean b) {
        getCompound(stack).func_74757_a(tag, b);
        return stack;
    }
    
    public static ItemStack setShort(final ItemStack stack, final String tag, final short s) {
        getCompound(stack).func_74777_a(tag, s);
        return stack;
    }
    
    public static ItemStack setInteger(final ItemStack stack, final String tag, final int i) {
        getCompound(stack).func_74768_a(tag, i);
        return stack;
    }
    
    public static ItemStack setLong(final ItemStack stack, final String tag, final long i) {
        getCompound(stack).func_74772_a(tag, i);
        return stack;
    }
    
    public static ItemStack setFloat(final ItemStack stack, final String tag, final float f) {
        getCompound(stack).func_74776_a(tag, f);
        return stack;
    }
    
    public static ItemStack setDouble(final ItemStack stack, final String tag, final double d) {
        getCompound(stack).func_74780_a(tag, d);
        return stack;
    }
    
    public static ItemStack setString(final ItemStack stack, final String tag, final String s) {
        getCompound(stack).func_74778_a(tag, s);
        return stack;
    }
    
    public static boolean verifyExistance(final ItemStack stack, final String tag) {
        final NBTTagCompound compound = stack.func_77978_p();
        return compound != null && stack.func_77978_p().func_74764_b(tag);
    }
    
    public static byte getByte(final ItemStack stack, final String tag, final byte defaultExpected) {
        return verifyExistance(stack, tag) ? stack.func_77978_p().func_74771_c(tag) : defaultExpected;
    }
    
    public static boolean getBoolean(final ItemStack stack, final String tag, final boolean defaultExpected) {
        return verifyExistance(stack, tag) ? stack.func_77978_p().func_74767_n(tag) : defaultExpected;
    }
    
    public static short getShort(final ItemStack stack, final String tag, final short defaultExpected) {
        return verifyExistance(stack, tag) ? stack.func_77978_p().func_74765_d(tag) : defaultExpected;
    }
    
    public static int getInteger(final ItemStack stack, final String tag, final int defaultExpected) {
        return verifyExistance(stack, tag) ? stack.func_77978_p().func_74762_e(tag) : defaultExpected;
    }
    
    public static long getLong(final ItemStack stack, final String tag, final long defaultExpected) {
        return verifyExistance(stack, tag) ? stack.func_77978_p().func_74763_f(tag) : defaultExpected;
    }
    
    public static float getFloat(final ItemStack stack, final String tag, final float defaultExpected) {
        return verifyExistance(stack, tag) ? stack.func_77978_p().func_74760_g(tag) : defaultExpected;
    }
    
    public static double getDouble(final ItemStack stack, final String tag, final double defaultExpected) {
        return verifyExistance(stack, tag) ? stack.func_77978_p().func_74769_h(tag) : defaultExpected;
    }
    
    public static String getString(final ItemStack stack, final String tag, final String defaultExpected) {
        return verifyExistance(stack, tag) ? stack.func_77978_p().func_74779_i(tag) : defaultExpected;
    }
}
