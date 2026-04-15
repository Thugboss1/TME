// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.util.helpers;

import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;

public final class NBTHelper
{
    private NBTHelper() {
    }
    
    public static NBTTagCompound getTagCompound(final ItemStack stack) {
        if (stack.func_190926_b()) {
            return null;
        }
        if (stack.func_77978_p() == null) {
            stack.func_77982_d(new NBTTagCompound());
        }
        return stack.func_77978_p();
    }
    
    public static boolean keyExists(final ItemStack stack, final String key) {
        return !stack.func_190926_b() && getTagCompound(stack).func_74764_b(key);
    }
    
    public static int getInt(final ItemStack stack, final String key, final int defaultValue) {
        if (!keyExists(stack, key)) {
            return defaultValue;
        }
        return getTagCompound(stack).func_74762_e(key);
    }
    
    public static void setInt(final ItemStack stack, final String key, final int value) {
        getTagCompound(stack).func_74768_a(key, value);
    }
    
    public static long getLong(final ItemStack stack, final String key, final long defaultValue) {
        if (!keyExists(stack, key)) {
            return defaultValue;
        }
        return getTagCompound(stack).func_74763_f(key);
    }
    
    public static void setLong(final ItemStack stack, final String key, final Long value) {
        getTagCompound(stack).func_74772_a(key, (long)value);
    }
    
    public static boolean getBoolean(final ItemStack stack, final String key, final boolean defaultValue) {
        if (!keyExists(stack, key)) {
            return defaultValue;
        }
        return getTagCompound(stack).func_74767_n(key);
    }
    
    public static void setBoolean(final ItemStack stack, final String key, final boolean value) {
        getTagCompound(stack).func_74757_a(key, value);
    }
    
    public static byte getByte(final ItemStack stack, final String key, final byte defaultValue) {
        if (!keyExists(stack, key)) {
            return defaultValue;
        }
        return getTagCompound(stack).func_74771_c(key);
    }
    
    public static void setByte(final ItemStack stack, final String key, final byte value) {
        getTagCompound(stack).func_74774_a(key, value);
    }
    
    public static byte[] getByteArray(final ItemStack stack, final String key, final byte[] defaultValue) {
        if (!keyExists(stack, key)) {
            return defaultValue;
        }
        return getTagCompound(stack).func_74770_j(key);
    }
    
    public static void setByteArray(final ItemStack stack, final String key, final byte[] value) {
        getTagCompound(stack).func_74773_a(key, value);
    }
    
    public static double getDouble(final ItemStack stack, final String key, final double defaultValue) {
        if (!keyExists(stack, key)) {
            return defaultValue;
        }
        return getTagCompound(stack).func_74769_h(key);
    }
    
    public static void setDouble(final ItemStack stack, final String key, final double value) {
        getTagCompound(stack).func_74780_a(key, value);
    }
    
    public static float getFloat(final ItemStack stack, final String key, final float defaultValue) {
        if (!keyExists(stack, key)) {
            return defaultValue;
        }
        return getTagCompound(stack).func_74760_g(key);
    }
    
    public static void setFloat(final ItemStack stack, final String key, final float value) {
        getTagCompound(stack).func_74776_a(key, value);
    }
    
    public static int[] getIntArray(final ItemStack stack, final String key, final int[] defaultValue) {
        if (!keyExists(stack, key)) {
            return defaultValue;
        }
        return getTagCompound(stack).func_74759_k(key);
    }
    
    public static void setIntArray(final ItemStack stack, final String key, final int[] value) {
        getTagCompound(stack).func_74783_a(key, value);
    }
    
    public static short getShort(final ItemStack stack, final String key, final short defaultValue) {
        if (!keyExists(stack, key)) {
            return defaultValue;
        }
        return getTagCompound(stack).func_74765_d(key);
    }
    
    public static void setShort(final ItemStack stack, final String key, final short value) {
        getTagCompound(stack).func_74777_a(key, value);
    }
    
    public static String getString(final ItemStack stack, final String key, final String defaultValue) {
        if (!keyExists(stack, key)) {
            return defaultValue;
        }
        return getTagCompound(stack).func_74779_i(key);
    }
    
    public static void setString(final ItemStack stack, final String key, final String value) {
        getTagCompound(stack).func_74778_a(key, value);
    }
    
    public static NBTBase getTag(final ItemStack stack, final String key) {
        if (!keyExists(stack, key)) {
            return null;
        }
        return getTagCompound(stack).func_74781_a(key);
    }
    
    public static void setTag(final ItemStack stack, final String key, final NBTBase value) {
        getTagCompound(stack).func_74782_a(key, value);
    }
    
    public static NBTTagCompound getCompoundTag(final ItemStack stack, final String key) {
        if (!keyExists(stack, key)) {
            return null;
        }
        return getTagCompound(stack).func_74775_l(key);
    }
    
    public static void removeTag(final ItemStack stack, final String key) {
        getTagCompound(stack).func_82580_o(key);
    }
}
