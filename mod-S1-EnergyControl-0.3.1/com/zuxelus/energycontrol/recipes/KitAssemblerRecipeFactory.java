// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.recipes;

import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.Ingredient;
import com.google.gson.JsonElement;
import net.minecraftforge.common.crafting.CraftingHelper;
import net.minecraft.util.JsonUtils;
import net.minecraft.item.crafting.IRecipe;
import com.google.gson.JsonObject;
import net.minecraftforge.common.crafting.JsonContext;
import net.minecraftforge.common.crafting.IRecipeFactory;

public class KitAssemblerRecipeFactory implements IRecipeFactory
{
    public IRecipe parse(final JsonContext context, final JsonObject json) {
        final Ingredient input1 = CraftingHelper.getIngredient((JsonElement)JsonUtils.func_152754_s(json, "input1"), context);
        final int count1 = JsonUtils.func_151208_a(JsonUtils.func_152754_s(json, "input1"), "count", 1);
        final Ingredient input2 = CraftingHelper.getIngredient((JsonElement)JsonUtils.func_152754_s(json, "input2"), context);
        final int count2 = JsonUtils.func_151208_a(JsonUtils.func_152754_s(json, "input2"), "count", 1);
        final Ingredient input3 = CraftingHelper.getIngredient((JsonElement)JsonUtils.func_152754_s(json, "input3"), context);
        final int count3 = JsonUtils.func_151208_a(JsonUtils.func_152754_s(json, "input3"), "count", 1);
        final ItemStack output = CraftingHelper.getItemStack(JsonUtils.func_152754_s(json, "result"), context);
        final int time = JsonUtils.func_151208_a(json, "time", 300);
        return (IRecipe)new KitAssemblerRecipe(input1, count1, input2, count2, input3, count3, output, time);
    }
}
