// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.mtlib.helpers;

import java.util.Collection;
import java.util.Collections;
import net.minecraft.util.NonNullList;
import gnu.trove.set.TCharSet;
import gnu.trove.set.hash.TCharHashSet;
import net.minecraftforge.fluids.Fluid;
import crafttweaker.api.item.IngredientStack;
import crafttweaker.api.oredict.IOreDictEntry;
import crafttweaker.api.liquid.ILiquidStack;
import crafttweaker.mc1120.item.MCItemStack;
import crafttweaker.mc1120.liquid.MCLiquidStack;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import java.util.Iterator;
import java.util.ArrayList;
import crafttweaker.api.item.IIngredient;
import java.lang.reflect.Array;
import crafttweaker.api.item.IItemStack;

public class InputHelper
{
    public static boolean isABlock(final IItemStack block) {
        return isABlock(toStack(block));
    }
    
    public static <T> T[][] getMultiDimensionalArray(final Class<T> clazz, final T[] array, final int height, final int width) {
        final T[][] multiDim = (T[][])Array.newInstance(clazz, height, width);
        for (int y = 0; y < height; ++y) {
            for (int x = 0; x < width; ++x) {
                multiDim[y][x] = array[x + y * width];
            }
        }
        return multiDim;
    }
    
    public static IItemStack[] toStacks(final IIngredient[] iIngredient) {
        final ArrayList<IItemStack> stacks = new ArrayList<IItemStack>();
        for (final IIngredient ing : iIngredient) {
            for (final IItemStack stack : ing.getItems()) {
                stacks.add(stack);
            }
        }
        return stacks.toArray(new IItemStack[stacks.size()]);
    }
    
    public static boolean isABlock(final ItemStack block) {
        return block.func_77973_b() instanceof ItemBlock;
    }
    
    public static ItemStack toStack(final IItemStack iStack) {
        if (iStack == null) {
            return ItemStack.field_190927_a;
        }
        final Object internal = iStack.getInternal();
        if (!(internal instanceof ItemStack)) {
            LogHelper.logError("Not a valid item stack: " + iStack);
        }
        return (ItemStack)internal;
    }
    
    public static IIngredient toIngredient(final ItemStack stack) {
        return (IIngredient)toIItemStack(stack);
    }
    
    public static IIngredient toIngredient(final FluidStack stack) {
        if (stack == null) {
            return null;
        }
        return (IIngredient)new MCLiquidStack(stack);
    }
    
    public static IItemStack toIItemStack(final ItemStack stack) {
        if (stack.func_190926_b()) {
            return null;
        }
        return (IItemStack)new MCItemStack(stack);
    }
    
    public static ILiquidStack toILiquidStack(final FluidStack stack) {
        if (stack == null) {
            return null;
        }
        return (ILiquidStack)new MCLiquidStack(stack);
    }
    
    public static ItemStack[] toStacks(final IItemStack[] iStack) {
        if (iStack == null) {
            return null;
        }
        final ItemStack[] output = new ItemStack[iStack.length];
        for (int i = 0; i < iStack.length; ++i) {
            output[i] = toStack(iStack[i]);
        }
        return output;
    }
    
    public static Object toObject(final IIngredient iStack) {
        if (iStack == null) {
            return null;
        }
        if (iStack instanceof IOreDictEntry) {
            return toString((IOreDictEntry)iStack);
        }
        if (iStack instanceof IItemStack) {
            return toStack((IItemStack)iStack);
        }
        if (iStack instanceof IngredientStack) {
            return ((IngredientStack)iStack).getItems();
        }
        return null;
    }
    
    public static Object[] toObjects(final IIngredient[] ingredient) {
        if (ingredient == null) {
            return null;
        }
        final Object[] output = new Object[ingredient.length];
        for (int i = 0; i < ingredient.length; ++i) {
            if (ingredient[i] != null) {
                output[i] = toObject(ingredient[i]);
            }
            else {
                output[i] = "";
            }
        }
        return output;
    }
    
    public static String toString(final IOreDictEntry entry) {
        return entry.getName();
    }
    
    public static FluidStack toFluid(final ILiquidStack iStack) {
        if (iStack == null) {
            return null;
        }
        return (FluidStack)iStack.getInternal();
    }
    
    public static Fluid getFluid(final ILiquidStack iStack) {
        if (iStack == null) {
            return null;
        }
        return ((FluidStack)iStack.getInternal()).getFluid();
    }
    
    public static FluidStack[] toFluids(final ILiquidStack[] iStack) {
        final FluidStack[] stack = new FluidStack[iStack.length];
        for (int i = 0; i < stack.length; ++i) {
            stack[i] = toFluid(iStack[i]);
        }
        return stack;
    }
    
    public static Object[] toShapedObjects(final IIngredient[][] ingredients) {
        if (ingredients == null) {
            return null;
        }
        final ArrayList<Object> prep = new ArrayList<Object>();
        final TCharSet usedCharSet = (TCharSet)new TCharHashSet();
        prep.add("abc");
        prep.add("def");
        prep.add("ghi");
        final char[][] map = { { 'a', 'b', 'c' }, { 'd', 'e', 'f' }, { 'g', 'h', 'i' } };
        for (int x = 0; x < ingredients.length; ++x) {
            if (ingredients[x] != null) {
                for (int y = 0; y < ingredients[x].length; ++y) {
                    if (ingredients[x][y] != null && x < map.length && y < map[x].length) {
                        prep.add(map[x][y]);
                        usedCharSet.add(map[x][y]);
                        prep.add(toObject(ingredients[x][y]));
                    }
                }
            }
        }
        for (int i = 0; i < 3; ++i) {
            final StringBuilder sb = new StringBuilder();
            if (prep.get(i) instanceof String) {
                final String s = prep.get(i);
                for (int j = 0; j < 3; ++j) {
                    final char c = s.charAt(j);
                    if (usedCharSet.contains(c)) {
                        sb.append(c);
                    }
                    else {
                        sb.append(" ");
                    }
                }
                prep.set(i, sb.toString());
            }
        }
        return prep.toArray();
    }
    
    public static <R> NonNullList<R> toNonNullList(final R[] items) {
        final NonNullList<R> nonNullList = (NonNullList<R>)NonNullList.func_191196_a();
        Collections.addAll((Collection<? super R>)nonNullList, items);
        return nonNullList;
    }
}
