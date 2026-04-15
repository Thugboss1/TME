// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.crossmod.jei;

import net.minecraft.item.crafting.Ingredient;
import java.util.List;
import mezz.jei.api.ingredients.VanillaTypes;
import java.util.Collection;
import net.minecraft.item.ItemStack;
import java.util.ArrayList;
import mezz.jei.api.ingredients.IIngredients;
import com.zuxelus.energycontrol.recipes.KitAssemblerRecipe;
import mezz.jei.api.recipe.IRecipeWrapper;

public class KitAssemblerRecipeWrapper implements IRecipeWrapper
{
    public final KitAssemblerRecipe recipe;
    
    public KitAssemblerRecipeWrapper(final KitAssemblerRecipe recipe) {
        this.recipe = recipe;
    }
    
    public void getIngredients(final IIngredients ingredients) {
        final List<ItemStack> items = new ArrayList<ItemStack>();
        items.addAll(this.getInputList(1));
        items.addAll(this.getInputList(2));
        items.addAll(this.getInputList(3));
        ingredients.setInputs(VanillaTypes.ITEM, (List)items);
        ingredients.setOutput(VanillaTypes.ITEM, (Object)this.recipe.output);
    }
    
    public List<ItemStack> getInputList(final int slot) {
        if (slot == 2) {
            return getStackList(this.recipe.input2, this.recipe.count2);
        }
        if (slot == 3) {
            return getStackList(this.recipe.input3, this.recipe.count3);
        }
        return getStackList(this.recipe.input1, this.recipe.count1);
    }
    
    public ItemStack getOutput() {
        return this.recipe.output;
    }
    
    private static List<ItemStack> getStackList(final Ingredient ingredient, final int count) {
        final List<ItemStack> list = new ArrayList<ItemStack>();
        for (final ItemStack stack : ingredient.func_193365_a()) {
            if (count == 1) {
                list.add(stack);
            }
            else {
                final ItemStack copy = stack.func_77946_l();
                copy.func_190920_e(count);
                list.add(copy);
            }
        }
        return list;
    }
}
