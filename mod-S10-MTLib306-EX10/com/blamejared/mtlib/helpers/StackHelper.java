// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.mtlib.helpers;

import java.util.Iterator;
import crafttweaker.api.liquid.ILiquidStack;
import crafttweaker.api.item.IItemStack;
import crafttweaker.api.item.IIngredient;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.item.ItemStack;

public class StackHelper
{
    public static boolean areEqual(final ItemStack stack1, final ItemStack stack2) {
        return !stack1.func_190926_b() && !stack2.func_190926_b() && stack1.func_77969_a(stack2);
    }
    
    public static boolean areEqual(final FluidStack stack1, final FluidStack stack2) {
        return stack1 != null && stack2 != null && stack1.isFluidEqual(stack2);
    }
    
    public static boolean areEqualOrNull(final ItemStack stack1, final ItemStack stack2) {
        return stack1 == stack2 || areEqual(stack1, stack2);
    }
    
    public static boolean areEqualOrNull(final FluidStack stack1, final FluidStack stack2) {
        return stack1 == stack2 || areEqual(stack1, stack2);
    }
    
    public static boolean matches(final IIngredient ingredient, final IItemStack itemStack) {
        return ingredient != null && ingredient.matches(itemStack);
    }
    
    public static boolean matches(final IIngredient ingredient, final IItemStack[] itemStack) {
        if (ingredient == null) {
            return false;
        }
        for (final IItemStack stack : itemStack) {
            if (!ingredient.matches(stack)) {
                return false;
            }
        }
        return true;
    }
    
    public static boolean matches(final IIngredient ingredient, final ILiquidStack liquidStack) {
        if (ingredient == null) {
            return false;
        }
        if (ingredient.matches(liquidStack)) {
            return true;
        }
        if (ingredient.getLiquids() != null) {
            for (final ILiquidStack liquid : ingredient.getLiquids()) {
                if (InputHelper.toFluid(liquid).isFluidEqual(InputHelper.toFluid(liquidStack))) {
                    return true;
                }
            }
        }
        return false;
    }
}
