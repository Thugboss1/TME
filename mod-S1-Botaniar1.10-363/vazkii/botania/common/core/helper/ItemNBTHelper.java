// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.core.helper;

import java.util.Iterator;
import javax.annotation.Nullable;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;

public final class ItemNBTHelper
{
    private static final int[] EMPTY_INT_ARRAY;
    
    public static NBTTagCompound getNBT(final ItemStack stack) {
        if (!stack.func_77942_o()) {
            stack.func_77982_d(new NBTTagCompound());
        }
        return stack.func_77978_p();
    }
    
    public static void setBoolean(final ItemStack stack, final String tag, final boolean b) {
        getNBT(stack).func_74757_a(tag, b);
    }
    
    public static void setByte(final ItemStack stack, final String tag, final byte b) {
        getNBT(stack).func_74774_a(tag, b);
    }
    
    public static void setShort(final ItemStack stack, final String tag, final short s) {
        getNBT(stack).func_74777_a(tag, s);
    }
    
    public static void setInt(final ItemStack stack, final String tag, final int i) {
        getNBT(stack).func_74768_a(tag, i);
    }
    
    public static void setIntArray(final ItemStack stack, final String tag, final int[] val) {
        getNBT(stack).func_74783_a(tag, val);
    }
    
    public static void setLong(final ItemStack stack, final String tag, final long l) {
        getNBT(stack).func_74772_a(tag, l);
    }
    
    public static void setFloat(final ItemStack stack, final String tag, final float f) {
        getNBT(stack).func_74776_a(tag, f);
    }
    
    public static void setDouble(final ItemStack stack, final String tag, final double d) {
        getNBT(stack).func_74780_a(tag, d);
    }
    
    public static void setCompound(final ItemStack stack, final String tag, final NBTTagCompound cmp) {
        if (!tag.equalsIgnoreCase("ench")) {
            getNBT(stack).func_74782_a(tag, (NBTBase)cmp);
        }
    }
    
    public static void setString(final ItemStack stack, final String tag, final String s) {
        getNBT(stack).func_74778_a(tag, s);
    }
    
    public static void setList(final ItemStack stack, final String tag, final NBTTagList list) {
        getNBT(stack).func_74782_a(tag, (NBTBase)list);
    }
    
    public static void removeEntry(final ItemStack stack, final String tag) {
        getNBT(stack).func_82580_o(tag);
    }
    
    public static boolean verifyExistance(final ItemStack stack, final String tag) {
        return !stack.func_190926_b() && getNBT(stack).func_74764_b(tag);
    }
    
    public static boolean getBoolean(final ItemStack stack, final String tag, final boolean defaultExpected) {
        return verifyExistance(stack, tag) ? getNBT(stack).func_74767_n(tag) : defaultExpected;
    }
    
    public static byte getByte(final ItemStack stack, final String tag, final byte defaultExpected) {
        return verifyExistance(stack, tag) ? getNBT(stack).func_74771_c(tag) : defaultExpected;
    }
    
    public static short getShort(final ItemStack stack, final String tag, final short defaultExpected) {
        return verifyExistance(stack, tag) ? getNBT(stack).func_74765_d(tag) : defaultExpected;
    }
    
    public static int getInt(final ItemStack stack, final String tag, final int defaultExpected) {
        return verifyExistance(stack, tag) ? getNBT(stack).func_74762_e(tag) : defaultExpected;
    }
    
    public static int[] getIntArray(final ItemStack stack, final String tag) {
        return verifyExistance(stack, tag) ? getNBT(stack).func_74759_k(tag) : ItemNBTHelper.EMPTY_INT_ARRAY;
    }
    
    public static long getLong(final ItemStack stack, final String tag, final long defaultExpected) {
        return verifyExistance(stack, tag) ? getNBT(stack).func_74763_f(tag) : defaultExpected;
    }
    
    public static float getFloat(final ItemStack stack, final String tag, final float defaultExpected) {
        return verifyExistance(stack, tag) ? getNBT(stack).func_74760_g(tag) : defaultExpected;
    }
    
    public static double getDouble(final ItemStack stack, final String tag, final double defaultExpected) {
        return verifyExistance(stack, tag) ? getNBT(stack).func_74769_h(tag) : defaultExpected;
    }
    
    public static NBTTagCompound getCompound(final ItemStack stack, final String tag, final boolean nullifyOnFail) {
        return verifyExistance(stack, tag) ? getNBT(stack).func_74775_l(tag) : (nullifyOnFail ? null : new NBTTagCompound());
    }
    
    public static String getString(final ItemStack stack, final String tag, final String defaultExpected) {
        return verifyExistance(stack, tag) ? getNBT(stack).func_74779_i(tag) : defaultExpected;
    }
    
    public static NBTTagList getList(final ItemStack stack, final String tag, final int objtype, final boolean nullifyOnFail) {
        return verifyExistance(stack, tag) ? getNBT(stack).func_150295_c(tag, objtype) : (nullifyOnFail ? null : new NBTTagList());
    }
    
    public static boolean matchTag(@Nullable final NBTBase template, @Nullable final NBTBase target) {
        if (template instanceof NBTTagCompound && target instanceof NBTTagCompound) {
            return matchTagCompound((NBTTagCompound)template, (NBTTagCompound)target);
        }
        if (template instanceof NBTTagList && target instanceof NBTTagList) {
            return matchTagList((NBTTagList)template, (NBTTagList)target);
        }
        return template == null || (target != null && target.equals((Object)template));
    }
    
    private static boolean matchTagCompound(final NBTTagCompound template, final NBTTagCompound target) {
        if (template.func_186856_d() > target.func_186856_d()) {
            return false;
        }
        for (final String key : template.func_150296_c()) {
            if (!matchTag(template.func_74781_a(key), target.func_74781_a(key))) {
                return false;
            }
        }
        return true;
    }
    
    private static boolean matchTagList(final NBTTagList template, final NBTTagList target) {
        if (template.func_74745_c() > target.func_74745_c()) {
            return false;
        }
        for (int i = 0; i < template.func_74745_c(); ++i) {
            if (!matchTag(template.func_179238_g(i), target.func_179238_g(i))) {
                return false;
            }
        }
        return true;
    }
    
    static {
        EMPTY_INT_ARRAY = new int[0];
    }
}
