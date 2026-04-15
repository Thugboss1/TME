// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.util;

import net.minecraft.nbt.NBTTagList;
import java.util.UUID;
import net.minecraft.nbt.NBTTagCompound;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;

public class ItemNBTUtils
{
    public static boolean hasTag(@Nonnull final ItemStack stack) {
        return stack.func_77942_o();
    }
    
    public static void setTag(@Nonnull final ItemStack stack, final NBTTagCompound tagCompound) {
        stack.func_77982_d(tagCompound);
    }
    
    public static NBTTagCompound getTag(@Nonnull final ItemStack stack) {
        return stack.func_77978_p();
    }
    
    public static NBTTagCompound validateTagExists(@Nonnull final ItemStack stack) {
        if (!hasTag(stack)) {
            setTag(stack, new NBTTagCompound());
        }
        return getTag(stack);
    }
    
    public static boolean hasKey(@Nonnull final ItemStack stack, final String key) {
        return hasTag(stack) && getTag(stack).func_74764_b(key);
    }
    
    public static boolean hasKey(@Nonnull final ItemStack stack, final String key, final int nbtType) {
        return hasTag(stack) && getTag(stack).func_150297_b(key, nbtType);
    }
    
    public static void removeTag(@Nonnull final ItemStack stack, final String key) {
        if (hasTag(stack)) {
            getTag(stack).func_82580_o(key);
        }
    }
    
    public static void setByte(@Nonnull final ItemStack stack, final String key, final byte b) {
        validateTagExists(stack);
        getTag(stack).func_74774_a(key, b);
    }
    
    public static void setShort(@Nonnull final ItemStack stack, final String key, final short s) {
        validateTagExists(stack);
        getTag(stack).func_74777_a(key, s);
    }
    
    public static void setInteger(@Nonnull final ItemStack stack, final String key, final int i) {
        validateTagExists(stack);
        getTag(stack).func_74768_a(key, i);
    }
    
    public static void setLong(@Nonnull final ItemStack stack, final String key, final long l) {
        validateTagExists(stack);
        getTag(stack).func_74772_a(key, l);
    }
    
    public static void setUUID(@Nonnull final ItemStack stack, final String key, final UUID uuid) {
        validateTagExists(stack);
        getTag(stack).func_186854_a(key, uuid);
    }
    
    public static void setFloat(@Nonnull final ItemStack stack, final String key, final float f) {
        validateTagExists(stack);
        getTag(stack).func_74776_a(key, f);
    }
    
    public static void setDouble(@Nonnull final ItemStack stack, final String key, final double d) {
        validateTagExists(stack);
        getTag(stack).func_74780_a(key, d);
    }
    
    public static void setString(@Nonnull final ItemStack stack, final String key, final String s) {
        validateTagExists(stack);
        getTag(stack).func_74778_a(key, s);
    }
    
    public static void setByteArray(@Nonnull final ItemStack stack, final String key, final byte[] b) {
        validateTagExists(stack);
        getTag(stack).func_74773_a(key, b);
    }
    
    public static void setIntArray(@Nonnull final ItemStack stack, final String key, final int[] i) {
        validateTagExists(stack);
        getTag(stack).func_74783_a(key, i);
    }
    
    public static void setBoolean(@Nonnull final ItemStack stack, final String key, final boolean b) {
        validateTagExists(stack);
        getTag(stack).func_74757_a(key, b);
    }
    
    public static byte getByte(@Nonnull final ItemStack stack, final String key) {
        validateTagExists(stack);
        return getTag(stack).func_74771_c(key);
    }
    
    public static short getShort(@Nonnull final ItemStack stack, final String key) {
        validateTagExists(stack);
        return getTag(stack).func_74765_d(key);
    }
    
    public static int getInteger(@Nonnull final ItemStack stack, final String key) {
        validateTagExists(stack);
        return getTag(stack).func_74762_e(key);
    }
    
    public static long getLong(@Nonnull final ItemStack stack, final String key) {
        validateTagExists(stack);
        return getTag(stack).func_74763_f(key);
    }
    
    public static UUID getUUID(@Nonnull final ItemStack stack, final String key) {
        validateTagExists(stack);
        return getTag(stack).func_186857_a(key);
    }
    
    public static float getFloat(@Nonnull final ItemStack stack, final String key) {
        validateTagExists(stack);
        return getTag(stack).func_74760_g(key);
    }
    
    public static double getDouble(@Nonnull final ItemStack stack, final String key) {
        validateTagExists(stack);
        return getTag(stack).func_74769_h(key);
    }
    
    public static String getString(@Nonnull final ItemStack stack, final String key) {
        validateTagExists(stack);
        return getTag(stack).func_74779_i(key);
    }
    
    public static byte[] getByteArray(@Nonnull final ItemStack stack, final String key) {
        validateTagExists(stack);
        return getTag(stack).func_74770_j(key);
    }
    
    public static int[] getIntArray(@Nonnull final ItemStack stack, final String key) {
        validateTagExists(stack);
        return getTag(stack).func_74759_k(key);
    }
    
    public static boolean getBoolean(@Nonnull final ItemStack stack, final String key) {
        validateTagExists(stack);
        return getTag(stack).func_74767_n(key);
    }
    
    public static NBTTagCompound getCompoundTag(@Nonnull final ItemStack stack, final String key) {
        validateTagExists(stack);
        return getTag(stack).func_74775_l(key);
    }
    
    public static NBTTagList getTagList(@Nonnull final ItemStack stack, final String key, final int type) {
        validateTagExists(stack);
        return getTag(stack).func_150295_c(key, type);
    }
}
