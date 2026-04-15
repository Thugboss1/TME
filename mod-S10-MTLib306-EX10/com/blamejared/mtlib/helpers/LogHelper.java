// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.mtlib.helpers;

import net.minecraft.item.crafting.ShapedRecipes;
import net.minecraft.item.crafting.ShapelessRecipes;
import net.minecraftforge.oredict.ShapedOreRecipe;
import net.minecraftforge.oredict.ShapelessOreRecipe;
import net.minecraft.item.crafting.IRecipe;
import java.util.Iterator;
import crafttweaker.api.oredict.IOreDictEntry;
import net.minecraft.item.crafting.Ingredient;
import java.util.Arrays;
import java.util.List;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.block.Block;
import net.minecraftforge.fluids.FluidStack;
import crafttweaker.mc1120.item.MCItemStack;
import net.minecraft.item.ItemStack;
import crafttweaker.api.item.IIngredient;
import crafttweaker.CraftTweakerAPI;
import crafttweaker.CrafttweakerImplementationAPI;
import crafttweaker.api.player.IPlayer;

public class LogHelper
{
    public static void logPrinted(final IPlayer player) {
        if (player != null) {
            player.sendChat(CrafttweakerImplementationAPI.platform.getMessage("List generated; see minetweaker.log in your minecraft dir"));
        }
    }
    
    public static void log(final IPlayer player, final String message) {
        if (player != null) {
            player.sendChat(CrafttweakerImplementationAPI.platform.getMessage(message));
        }
    }
    
    public static void print(final String string) {
        System.out.println(string);
        CraftTweakerAPI.logCommand(string);
    }
    
    public static void logError(final String message) {
        CraftTweakerAPI.logError(message);
    }
    
    public static void logError(final String message, final Throwable exception) {
        CraftTweakerAPI.logError(message, exception);
    }
    
    public static void logWarning(final String message) {
        CraftTweakerAPI.logWarning(message);
    }
    
    public static void logInfo(final String message) {
        CraftTweakerAPI.logInfo(message);
    }
    
    public static String getStackDescription(final Object object) {
        if (object instanceof IIngredient) {
            return getStackDescription((IIngredient)object);
        }
        if (object instanceof ItemStack) {
            return new MCItemStack((ItemStack)object).toString();
        }
        if (object instanceof FluidStack) {
            return getStackDescription((FluidStack)object);
        }
        if (object instanceof Block) {
            return new MCItemStack(new ItemStack((Block)object, 1, 0)).toString();
        }
        if (object instanceof String) {
            final List<ItemStack> ores = (List<ItemStack>)OreDictionary.getOres((String)object);
            if (!ores.isEmpty()) {
                return "<ore:" + (String)object + ">";
            }
            return "\"" + (String)object + "\"";
        }
        else {
            if (object instanceof List) {
                return getListDescription((List<?>)object);
            }
            if (object instanceof Object[]) {
                return getListDescription(Arrays.asList((Object[])object));
            }
            if (object != null) {
                return "\"" + object.toString() + "\"";
            }
            if (object instanceof Ingredient && !((Ingredient)object).apply(ItemStack.field_190927_a) && ((Ingredient)object).func_193365_a().length > 0) {
                return getStackDescription(((Ingredient)object).func_193365_a()[0]);
            }
            return "null";
        }
    }
    
    public static String getStackDescription(final IIngredient stack) {
        final Object internalObject = stack.getInternal();
        if (internalObject instanceof ItemStack) {
            return getStackDescription(internalObject);
        }
        if (internalObject instanceof FluidStack) {
            return getStackDescription((FluidStack)internalObject);
        }
        if (internalObject instanceof IOreDictEntry) {
            return getStackDescription(((IOreDictEntry)internalObject).getName());
        }
        return "null";
    }
    
    public static String getStackDescription(final FluidStack stack) {
        if (stack == null) {
            return "null";
        }
        final StringBuilder sb = new StringBuilder();
        sb.append("<liquid:").append(stack.getFluid().getName()).append('>');
        if (stack.amount > 1) {
            sb.append(" * ").append(stack.amount);
        }
        return sb.toString();
    }
    
    public static String getListDescription(final List<?> objects) {
        if (objects == null) {
            return "null";
        }
        final StringBuilder sb = new StringBuilder();
        if (objects.isEmpty()) {
            sb.append("[]");
        }
        else {
            sb.append('[');
            for (final Object object : objects) {
                if (object instanceof List) {
                    sb.append(getListDescription((List<?>)object)).append(", ");
                }
                else if (object instanceof Object[]) {
                    sb.append(getListDescription(Arrays.asList((Object[])object))).append(", ");
                }
                else {
                    sb.append(getStackDescription(object)).append(", ");
                }
            }
            sb.setLength(sb.length() - 2);
            sb.append(']');
        }
        return sb.toString();
    }
    
    public static String getCraftingDescription(final IRecipe recipe) {
        if (recipe instanceof ShapelessOreRecipe) {
            return getCraftingDescription((ShapelessOreRecipe)recipe);
        }
        if (recipe instanceof ShapedOreRecipe) {
            return getCraftingDescription((ShapedOreRecipe)recipe);
        }
        if (recipe instanceof ShapelessRecipes) {
            return getCraftingDescription((ShapelessRecipes)recipe);
        }
        if (recipe instanceof ShapedRecipes) {
            return getCraftingDescription((ShapedRecipes)recipe);
        }
        return recipe.toString();
    }
    
    public static String getCraftingDescription(final ShapelessOreRecipe recipe) {
        return getListDescription((List<?>)recipe.func_192400_c());
    }
    
    public static String getCraftingDescription(final ShapelessRecipes recipe) {
        return getListDescription((List<?>)recipe.field_77579_b);
    }
    
    public static String getCraftingDescription(final ShapedOreRecipe recipe) {
        final int height = recipe.getWidth();
        final int width = recipe.getHeight();
        final Ingredient[][] recipes = InputHelper.getMultiDimensionalArray(Ingredient.class, (Ingredient[])recipe.func_192400_c().toArray((Object[])new Ingredient[0]), height, width);
        return getListDescription(Arrays.asList(recipes));
    }
    
    public static String getCraftingDescription(final ShapedRecipes recipe) {
        final Ingredient[][] recipes = InputHelper.getMultiDimensionalArray(Ingredient.class, (Ingredient[])recipe.func_192400_c().toArray((Object[])new Ingredient[0]), recipe.field_77577_c, recipe.field_77576_b);
        return getListDescription(Arrays.asList(recipes));
    }
}
