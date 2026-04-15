// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util.compat.crafttweaker;

import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.item.ItemStack;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.IAction;
import crafttweaker.CraftTweakerAPI;
import blusunrize.immersiveengineering.api.crafting.CokeOvenRecipe;
import crafttweaker.api.item.IIngredient;
import crafttweaker.api.item.IItemStack;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.immersiveengineering.CokeOven")
public class CokeOven
{
    @ZenMethod
    public static void addRecipe(final IItemStack output, final int fuelOutput, final IIngredient input, final int time) {
        final Object oInput = CraftTweakerHelper.toObject(input);
        if (oInput == null) {
            return;
        }
        final CokeOvenRecipe r = new CokeOvenRecipe(CraftTweakerHelper.toStack(output), oInput, time, fuelOutput);
        CraftTweakerAPI.apply((IAction)new Add(r));
    }
    
    @ZenMethod
    public static void removeRecipe(final IItemStack output) {
        CraftTweakerAPI.apply((IAction)new Remove(CraftTweakerHelper.toStack(output)));
    }
    
    @ZenMethod
    public static void removeAll() {
        CraftTweakerAPI.apply((IAction)new RemoveAll());
    }
    
    private static class Add implements IAction
    {
        private final CokeOvenRecipe recipe;
        
        public Add(final CokeOvenRecipe recipe) {
            this.recipe = recipe;
        }
        
        public void apply() {
            CokeOvenRecipe.recipeList.add(this.recipe);
        }
        
        public String describe() {
            return "Adding Coke Oven Recipe for " + this.recipe.output.func_82833_r();
        }
    }
    
    private static class Remove implements IAction
    {
        private final ItemStack output;
        List<CokeOvenRecipe> removedRecipes;
        
        public Remove(final ItemStack output) {
            this.output = output;
        }
        
        public void apply() {
            this.removedRecipes = CokeOvenRecipe.removeRecipes(this.output);
        }
        
        public String describe() {
            return "Removing Coke Oven Recipe for " + this.output.func_82833_r();
        }
    }
    
    private static class RemoveAll implements IAction
    {
        List<CokeOvenRecipe> removedRecipes;
        
        public RemoveAll() {
        }
        
        public void apply() {
            this.removedRecipes = new ArrayList<CokeOvenRecipe>(CokeOvenRecipe.recipeList);
            CokeOvenRecipe.recipeList.clear();
        }
        
        public String describe() {
            return "Removing all Coke Oven Recipes";
        }
    }
}
