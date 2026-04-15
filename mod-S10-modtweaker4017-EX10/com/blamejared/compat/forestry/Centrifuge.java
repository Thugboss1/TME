// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.compat.forestry;

import com.blamejared.mtlib.helpers.StackHelper;
import com.blamejared.mtlib.utils.BaseRemoveForestry;
import com.blamejared.mtlib.helpers.LogHelper;
import forestry.api.recipes.IForestryRecipe;
import forestry.api.recipes.ICraftingProvider;
import forestry.api.recipes.RecipeManagers;
import com.blamejared.mtlib.utils.BaseAddForestry;
import crafttweaker.api.item.IIngredient;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.IAction;
import forestry.api.recipes.ICentrifugeRecipe;
import java.util.Map;
import forestry.factory.recipes.CentrifugeRecipe;
import com.blamejared.ModTweaker;
import com.blamejared.mtlib.helpers.InputHelper;
import net.minecraft.item.ItemStack;
import java.util.HashMap;
import crafttweaker.api.item.IItemStack;
import crafttweaker.api.item.WeightedItemStack;
import crafttweaker.annotations.ZenRegister;
import crafttweaker.annotations.ModOnly;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.forestry.Centrifuge")
@ModOnly("forestry")
@ZenRegister
public class Centrifuge
{
    public static final String name = "Forestry Centrifuge";
    
    @ZenMethod
    public static void addRecipe(final WeightedItemStack[] output, final IItemStack ingredients, final int packagingTime) {
        final Map<ItemStack, Float> products = new HashMap<ItemStack, Float>();
        for (final WeightedItemStack product : output) {
            products.put(InputHelper.toStack(product.getStack()), product.getChance());
        }
        ModTweaker.LATE_ADDITIONS.add((IAction)new Add((ICentrifugeRecipe)new CentrifugeRecipe(packagingTime, InputHelper.toStack(ingredients), (Map)products)));
    }
    
    @ZenMethod
    public static void removeRecipe(final IIngredient input) {
        ModTweaker.LATE_REMOVALS.add((IAction)new Remove(input));
    }
    
    private static class Add extends BaseAddForestry<ICentrifugeRecipe>
    {
        public Add(final ICentrifugeRecipe recipe) {
            super("Forestry Centrifuge", (ICraftingProvider)RecipeManagers.centrifugeManager, (IForestryRecipe)recipe);
        }
        
        protected String getRecipeInfo() {
            return LogHelper.getStackDescription((Object)((ICentrifugeRecipe)this.recipe).getInput());
        }
    }
    
    private static class Remove extends BaseRemoveForestry<ICentrifugeRecipe>
    {
        private IIngredient input;
        
        public Remove(final IIngredient input) {
            super("Forestry Centrifuge", (ICraftingProvider)RecipeManagers.centrifugeManager);
            this.input = input;
        }
        
        protected String getRecipeInfo() {
            return this.input.toString();
        }
        
        public boolean checkIsRecipe(final ICentrifugeRecipe recipe) {
            return recipe != null && StackHelper.matches(this.input, InputHelper.toIItemStack(recipe.getInput()));
        }
    }
}
