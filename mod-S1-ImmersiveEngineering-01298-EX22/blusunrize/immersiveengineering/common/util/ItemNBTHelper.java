// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util;

import java.util.Iterator;
import java.util.regex.Pattern;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.nbt.NBTTagList;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;

public class ItemNBTHelper
{
    public static NBTTagCompound getTag(final ItemStack stack) {
        if (!stack.func_77942_o()) {
            stack.func_77982_d(new NBTTagCompound());
        }
        return stack.func_77978_p();
    }
    
    public static boolean hasTag(final ItemStack stack) {
        return stack.func_77942_o();
    }
    
    public static boolean hasKey(final ItemStack stack, final String key) {
        return hasTag(stack) && getTag(stack).func_74764_b(key);
    }
    
    public static void remove(final ItemStack stack, final String key) {
        if (hasKey(stack, key)) {
            getTag(stack).func_82580_o(key);
            if (getTag(stack).func_82582_d()) {
                stack.func_77982_d((NBTTagCompound)null);
            }
        }
    }
    
    public static void setInt(final ItemStack stack, final String key, final int val) {
        getTag(stack).func_74768_a(key, val);
    }
    
    public static void modifyInt(final ItemStack stack, final String key, final int mod) {
        modifyInt(getTag(stack), key, mod);
    }
    
    public static void modifyInt(final NBTTagCompound tagCompound, final String key, final int mod) {
        tagCompound.func_74768_a(key, tagCompound.func_74762_e(key) + mod);
    }
    
    public static int getInt(final ItemStack stack, final String key) {
        return hasTag(stack) ? getTag(stack).func_74762_e(key) : 0;
    }
    
    public static void setString(final ItemStack stack, final String key, final String val) {
        getTag(stack).func_74778_a(key, val);
    }
    
    public static String getString(final ItemStack stack, final String key) {
        return hasTag(stack) ? getTag(stack).func_74779_i(key) : "";
    }
    
    public static void setLong(final ItemStack stack, final String key, final long val) {
        getTag(stack).func_74772_a(key, val);
    }
    
    public static long getLong(final ItemStack stack, final String key) {
        return hasTag(stack) ? getTag(stack).func_74763_f(key) : 0L;
    }
    
    public static void setIntArray(final ItemStack stack, final String key, final int[] val) {
        getTag(stack).func_74783_a(key, val);
    }
    
    public static int[] getIntArray(final ItemStack stack, final String key) {
        return hasTag(stack) ? getTag(stack).func_74759_k(key) : new int[0];
    }
    
    public static void setFloat(final ItemStack stack, final String key, final float val) {
        getTag(stack).func_74776_a(key, val);
    }
    
    public static void modifyFloat(final NBTTagCompound tagCompound, final String key, final float mod) {
        tagCompound.func_74776_a(key, tagCompound.func_74760_g(key) + mod);
    }
    
    public static float getFloat(final ItemStack stack, final String key) {
        return hasTag(stack) ? getTag(stack).func_74760_g(key) : 0.0f;
    }
    
    public static void setBoolean(final ItemStack stack, final String key, final boolean val) {
        getTag(stack).func_74757_a(key, val);
    }
    
    public static boolean getBoolean(final ItemStack stack, final String key) {
        return hasTag(stack) && getTag(stack).func_74767_n(key);
    }
    
    public static void setTagCompound(final ItemStack stack, final String key, final NBTTagCompound val) {
        getTag(stack).func_74782_a(key, (NBTBase)val);
    }
    
    public static NBTTagCompound getTagCompound(final ItemStack stack, final String key) {
        return hasTag(stack) ? getTag(stack).func_74775_l(key) : new NBTTagCompound();
    }
    
    public static void setFluidStack(final ItemStack stack, final String key, final FluidStack val) {
        if (val != null && val.getFluid() != null) {
            setTagCompound(stack, key, val.writeToNBT(new NBTTagCompound()));
        }
        else {
            remove(stack, key);
        }
    }
    
    public static FluidStack getFluidStack(final ItemStack stack, final String key) {
        if (hasTag(stack)) {
            return FluidStack.loadFluidStackFromNBT(getTagCompound(stack, key));
        }
        return null;
    }
    
    public static void setItemStack(final ItemStack stack, final String key, final ItemStack val) {
        getTag(stack).func_74782_a(key, (NBTBase)val.func_77955_b(new NBTTagCompound()));
    }
    
    public static ItemStack getItemStack(final ItemStack stack, final String key) {
        if (hasTag(stack) && getTag(stack).func_74764_b(key)) {
            return new ItemStack(getTagCompound(stack, key));
        }
        return ItemStack.field_190927_a;
    }
    
    public static void setLore(final ItemStack stack, final String... lore) {
        final NBTTagCompound displayTag = getTagCompound(stack, "display");
        final NBTTagList list = new NBTTagList();
        for (final String s : lore) {
            list.func_74742_a((NBTBase)new NBTTagString(s));
        }
        displayTag.func_74782_a("Lore", (NBTBase)list);
        setTagCompound(stack, "display", displayTag);
    }
    
    public static int insertFluxItem(final ItemStack container, final int energy, final int maxEnergy, final boolean simulate) {
        int stored = getFluxStoredInItem(container);
        final int accepted = Math.min(energy, maxEnergy - stored);
        if (!simulate) {
            stored += accepted;
            setInt(container, "energy", stored);
        }
        return accepted;
    }
    
    public static int extractFluxFromItem(final ItemStack container, final int energy, final boolean simulate) {
        int stored = getFluxStoredInItem(container);
        final int extracted = Math.min(energy, stored);
        if (!simulate) {
            stored -= extracted;
            setInt(container, "energy", stored);
        }
        return extracted;
    }
    
    public static int getFluxStoredInItem(final ItemStack container) {
        return getInt(container, "energy");
    }
    
    public static ItemStack stackWithData(final ItemStack stack, final Object... data) {
        assert data.length % 2 == 0;
        for (int i = 0; i < data.length / 2; ++i) {
            final Object key = data[i];
            final Object value = data[i + 1];
            if (key instanceof String) {
                if (value instanceof Boolean) {
                    setBoolean(stack, (String)key, (boolean)value);
                }
                else if (value instanceof Integer) {
                    setInt(stack, (String)key, (int)value);
                }
                else if (value instanceof Float) {
                    setFloat(stack, (String)key, (float)value);
                }
                else if (value instanceof Long) {
                    setLong(stack, (String)key, (long)value);
                }
                else if (value instanceof String) {
                    setString(stack, (String)key, (String)value);
                }
                else if (value instanceof NBTTagCompound) {
                    setTagCompound(stack, (String)key, (NBTTagCompound)value);
                }
                else if (value instanceof int[]) {
                    setIntArray(stack, (String)key, (int[])value);
                }
                else if (value instanceof ItemStack) {
                    setItemStack(stack, (String)key, (ItemStack)value);
                }
                else if (value instanceof FluidStack) {
                    setFluidStack(stack, (String)key, (FluidStack)value);
                }
            }
        }
        return stack;
    }
    
    public static NBTTagCompound combineTags(final NBTTagCompound target, final NBTTagCompound add, final Pattern pattern, final boolean multiplyDecimals) {
        if (target == null || target.func_82582_d()) {
            return add.func_74737_b();
        }
        for (final String key : add.func_150296_c()) {
            if (pattern == null || pattern.matcher(key).matches()) {
                if (!target.func_74764_b(key)) {
                    target.func_74782_a(key, add.func_74781_a(key));
                }
                else {
                    switch (add.func_150299_b(key)) {
                        case 1: {
                            target.func_74774_a(key, (byte)(target.func_74771_c(key) + add.func_74771_c(key)));
                            continue;
                        }
                        case 2: {
                            target.func_74777_a(key, (short)(target.func_74765_d(key) + add.func_74765_d(key)));
                            continue;
                        }
                        case 3: {
                            target.func_74768_a(key, target.func_74762_e(key) + add.func_74762_e(key));
                            continue;
                        }
                        case 4: {
                            target.func_74772_a(key, target.func_74763_f(key) + add.func_74763_f(key));
                            continue;
                        }
                        case 5: {
                            if (multiplyDecimals) {
                                target.func_74776_a(key, target.func_74760_g(key) * add.func_74760_g(key));
                                continue;
                            }
                            target.func_74776_a(key, target.func_74760_g(key) + add.func_74760_g(key));
                            continue;
                        }
                        case 6: {
                            if (multiplyDecimals) {
                                target.func_74780_a(key, target.func_74769_h(key) * add.func_74769_h(key));
                                continue;
                            }
                            target.func_74780_a(key, target.func_74769_h(key) + add.func_74769_h(key));
                            continue;
                        }
                        case 7: {
                            final byte[] bytesTarget = target.func_74770_j(key);
                            final byte[] bytesAdd = add.func_74770_j(key);
                            final byte[] bytes = new byte[bytesTarget.length + bytesAdd.length];
                            System.arraycopy(bytesTarget, 0, bytes, 0, bytesTarget.length);
                            System.arraycopy(bytesAdd, 0, bytes, bytesTarget.length, bytesAdd.length);
                            target.func_74773_a(key, bytes);
                            continue;
                        }
                        case 8: {
                            target.func_74778_a(key, target.func_74779_i(key) + add.func_74779_i(key));
                            continue;
                        }
                        case 9: {
                            final NBTTagList listTarget = (NBTTagList)target.func_74781_a(key);
                            final NBTTagList listAdd = (NBTTagList)add.func_74781_a(key);
                            for (int i = 0; i < listAdd.func_74745_c(); ++i) {
                                listTarget.func_74742_a(listAdd.func_179238_g(i));
                            }
                            target.func_74782_a(key, (NBTBase)listTarget);
                            continue;
                        }
                        case 10: {
                            combineTags(target.func_74775_l(key), add.func_74775_l(key), null, multiplyDecimals);
                            continue;
                        }
                        case 11: {
                            final int[] intsTarget = target.func_74759_k(key);
                            final int[] intsAdd = add.func_74759_k(key);
                            final int[] ints = new int[intsTarget.length + intsAdd.length];
                            System.arraycopy(intsTarget, 0, ints, 0, intsTarget.length);
                            System.arraycopy(intsAdd, 0, ints, intsTarget.length, intsAdd.length);
                            target.func_74783_a(key, ints);
                            continue;
                        }
                    }
                }
            }
        }
        return target;
    }
}
