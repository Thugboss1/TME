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
import blusunrize.immersiveengineering.api.crafting.AlloyRecipe;
import crafttweaker.api.item.IIngredient;
import crafttweaker.api.item.IItemStack;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.immersiveengineering.AlloySmelter")
public class AlloySmelter
{
    @ZenMethod
    public static void addRecipe(final IItemStack output, final IIngredient first, final IIngredient second, final int time) {
        final Object oFirst = CraftTweakerHelper.toObject(first);
        final Object oSecond = CraftTweakerHelper.toObject(second);
        if (oFirst == null || oSecond == null) {
            return;
        }
        final AlloyRecipe r = new AlloyRecipe(CraftTweakerHelper.toStack(output), oFirst, oSecond, time);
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
        private final AlloyRecipe recipe;
        
        public Add(final AlloyRecipe recipe) {
            this.recipe = recipe;
        }
        
        public void apply() {
            AlloyRecipe.recipeList.add(this.recipe);
        }
        
        public String describe() {
            return "Adding Alloy Smelter Recipe for " + this.recipe.output.func_82833_r();
        }
    }
    
    private static class Remove implements IAction
    {
        private final ItemStack output;
        List<AlloyRecipe> removedRecipes;
        
        public Remove(final ItemStack output) {
            this.output = output;
        }
        
        public void apply() {
            this.removedRecipes = AlloyRecipe.removeRecipes(this.output);
        }
        
        public String describe() {
            return "Removing Alloy Smelter Recipe for " + this.output.func_82833_r();
        }
    }
    
    private static class RemoveAll implements IAction
    {
        List<AlloyRecipe> removedRecipes;
        
        public RemoveAll() {
        }
        
        public void apply() {
            this.removedRecipes = new ArrayList<AlloyRecipe>(AlloyRecipe.recipeList);
            AlloyRecipe.recipeList.clear();
        }
        
        public String describe() {
            return "Removing all Alloy Smelter Recipes";
        }
    }
}
