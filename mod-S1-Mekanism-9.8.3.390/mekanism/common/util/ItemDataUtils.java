// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.util;

import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import javax.annotation.Nullable;
import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;

public final class ItemDataUtils
{
    public static final String DATA_ID = "mekData";
    
    @Nonnull
    public static NBTTagCompound getDataMap(final ItemStack stack) {
        initStack(stack);
        return stack.func_77978_p().func_74775_l("mekData");
    }
    
    @Nullable
    public static NBTTagCompound getDataMapIfPresent(final ItemStack stack) {
        return hasDataTag(stack) ? getDataMap(stack) : null;
    }
    
    @Nonnull
    public static NBTTagCompound getDataMapIfPresentNN(final ItemStack stack) {
        return hasDataTag(stack) ? getDataMap(stack) : new NBTTagCompound();
    }
    
    public static boolean hasData(final ItemStack stack, final String key) {
        return hasDataTag(stack) && getDataMap(stack).func_74764_b(key);
    }
    
    public static void removeData(final ItemStack stack, final String key) {
        if (!hasDataTag(stack)) {
            return;
        }
        getDataMap(stack).func_82580_o(key);
    }
    
    public static int getInt(final ItemStack stack, final String key) {
        if (!hasDataTag(stack)) {
            return 0;
        }
        return getDataMap(stack).func_74762_e(key);
    }
    
    public static boolean getBoolean(final ItemStack stack, final String key) {
        return hasDataTag(stack) && getDataMap(stack).func_74767_n(key);
    }
    
    public static double getDouble(final ItemStack stack, final String key) {
        if (!hasDataTag(stack)) {
            return 0.0;
        }
        return getDataMap(stack).func_74769_h(key);
    }
    
    public static String getString(final ItemStack stack, final String key) {
        if (!hasDataTag(stack)) {
            return "";
        }
        return getDataMap(stack).func_74779_i(key);
    }
    
    public static NBTTagCompound getCompound(final ItemStack stack, final String key) {
        if (!hasDataTag(stack)) {
            return new NBTTagCompound();
        }
        return getDataMap(stack).func_74775_l(key);
    }
    
    public static NBTTagList getList(final ItemStack stack, final String key) {
        if (!hasDataTag(stack)) {
            return new NBTTagList();
        }
        return getDataMap(stack).func_150295_c(key, 10);
    }
    
    public static void setInt(final ItemStack stack, final String key, final int i) {
        initStack(stack);
        getDataMap(stack).func_74768_a(key, i);
    }
    
    public static void setBoolean(final ItemStack stack, final String key, final boolean b) {
        initStack(stack);
        getDataMap(stack).func_74757_a(key, b);
    }
    
    public static void setDouble(final ItemStack stack, final String key, final double d) {
        initStack(stack);
        getDataMap(stack).func_74780_a(key, d);
    }
    
    public static void setString(final ItemStack stack, final String key, final String s) {
        initStack(stack);
        getDataMap(stack).func_74778_a(key, s);
    }
    
    public static void setCompound(final ItemStack stack, final String key, final NBTTagCompound tag) {
        initStack(stack);
        getDataMap(stack).func_74782_a(key, (NBTBase)tag);
    }
    
    public static void setList(final ItemStack stack, final String key, final NBTTagList tag) {
        initStack(stack);
        getDataMap(stack).func_74782_a(key, (NBTBase)tag);
    }
    
    private static boolean hasDataTag(final ItemStack stack) {
        return stack.func_77978_p() != null && stack.func_77978_p().func_74764_b("mekData");
    }
    
    private static void initStack(final ItemStack stack) {
        if (stack.func_77978_p() == null) {
            stack.func_77982_d(new NBTTagCompound());
        }
        if (!stack.func_77978_p().func_74764_b("mekData")) {
            stack.func_77978_p().func_74782_a("mekData", (NBTBase)new NBTTagCompound());
        }
    }
}
