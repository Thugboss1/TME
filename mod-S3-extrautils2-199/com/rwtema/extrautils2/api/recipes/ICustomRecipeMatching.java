// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.api.recipes;

import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import java.util.Iterator;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagDouble;
import net.minecraft.nbt.NBTTagFloat;
import net.minecraft.nbt.NBTTagLong;
import net.minecraft.nbt.NBTTagInt;
import net.minecraft.nbt.NBTTagShort;
import net.minecraft.nbt.NBTTagByte;
import net.minecraft.nbt.NBTBase;

public interface ICustomRecipeMatching
{
    default boolean satisfies(final NBTBase target, final NBTBase inputTags) {
        if (inputTags == null) {
            return target == null || target.func_82582_d();
        }
        if (target == null) {
            return true;
        }
        final byte id = target.func_74732_a();
        final byte otherID = inputTags.func_74732_a();
        if (id > 0 && id <= 4) {
            if (otherID <= 0 || otherID > 4) {
                return false;
            }
            long a = 0L;
            switch (id) {
                case 1: {
                    a = ((NBTTagByte)target).func_150291_c();
                    break;
                }
                case 2: {
                    a = ((NBTTagShort)target).func_150291_c();
                    break;
                }
                case 3: {
                    a = ((NBTTagInt)target).func_150291_c();
                    break;
                }
                case 4: {
                    a = ((NBTTagLong)target).func_150291_c();
                    break;
                }
                default: {
                    throw new IllegalStateException();
                }
            }
            long b = 0L;
            switch (otherID) {
                case 1: {
                    b = ((NBTTagByte)inputTags).func_150291_c();
                    break;
                }
                case 2: {
                    b = ((NBTTagShort)inputTags).func_150291_c();
                    break;
                }
                case 3: {
                    b = ((NBTTagInt)inputTags).func_150291_c();
                    break;
                }
                case 4: {
                    b = ((NBTTagLong)inputTags).func_150291_c();
                    break;
                }
                default: {
                    throw new IllegalStateException();
                }
            }
            return a == b;
        }
        else if (id == 5 || id == 6) {
            if (otherID != 5 && otherID != 6) {
                return false;
            }
            double a2 = 0.0;
            switch (id) {
                case 5: {
                    a2 = ((NBTTagFloat)target).func_150286_g();
                    break;
                }
                case 6: {
                    a2 = ((NBTTagDouble)target).func_150286_g();
                    break;
                }
                default: {
                    throw new IllegalStateException();
                }
            }
            double b2 = 0.0;
            switch (otherID) {
                case 5: {
                    b2 = ((NBTTagFloat)inputTags).func_150286_g();
                    break;
                }
                case 6: {
                    b2 = ((NBTTagDouble)inputTags).func_150286_g();
                    break;
                }
                default: {
                    throw new IllegalStateException();
                }
            }
            return a2 == b2;
        }
        else {
            if (otherID != id) {
                return false;
            }
            if (id == 10) {
                final NBTTagCompound nbt_a = (NBTTagCompound)target;
                final NBTTagCompound nbt_b = (NBTTagCompound)inputTags;
                for (final String s : nbt_a.func_150296_c()) {
                    if (!satisfies(nbt_a.func_74781_a(s), nbt_b.func_74781_a(s))) {
                        return false;
                    }
                }
                return true;
            }
            if (id != 9) {
                return target.equals((Object)inputTags);
            }
            final NBTTagList a3 = (NBTTagList)target;
            final NBTTagList b3 = (NBTTagList)target;
            final int n = a3.func_74745_c();
            if (n != b3.func_74745_c()) {
                return false;
            }
            for (int i = 0; i < n; ++i) {
                if (!satisfies(a3.func_179238_g(i), b3.func_179238_g(i))) {
                    return false;
                }
            }
            return true;
        }
    }
    
    boolean itemsMatch(final ItemStack p0, @Nonnull final ItemStack p1);
}
