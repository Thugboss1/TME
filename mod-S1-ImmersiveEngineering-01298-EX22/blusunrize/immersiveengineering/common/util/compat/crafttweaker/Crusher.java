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
import blusunrize.immersiveengineering.api.crafting.CrusherRecipe;
import crafttweaker.CraftTweakerAPI;
import stanhebben.zenscript.annotations.Optional;
import crafttweaker.api.item.IIngredient;
import crafttweaker.api.item.IItemStack;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.immersiveengineering.Crusher")
public class Crusher
{
    @ZenMethod
    public static void addRecipe(final IItemStack output, final IIngredient input, final int energy, @Optional final IItemStack secondaryOutput, @Optional final double secondaryChance) {
        final Object oInput = CraftTweakerHelper.toObject(input);
        if (oInput == null) {
            CraftTweakerAPI.getLogger().logError("Did not add crusher recipe for " + output.getDisplayName() + ", input was null");
            return;
        }
        final CrusherRecipe r = new CrusherRecipe(CraftTweakerHelper.toStack(output), oInput, energy);
        if (r.input == null) {
            CraftTweakerAPI.getLogger().logError("Did not add crusher recipe for " + output.getDisplayName() + ", converted input was null");
            return;
        }
        if (secondaryOutput != null) {
            r.addToSecondaryOutput(CraftTweakerHelper.toStack(secondaryOutput), (float)secondaryChance);
        }
        CraftTweakerAPI.apply((IAction)new Add(r));
    }
    
    @ZenMethod
    public static void removeRecipe(final IItemStack output) {
        CraftTweakerAPI.apply((IAction)new Remove(CraftTweakerHelper.toStack(output)));
    }
    
    @ZenMethod
    public static void removeRecipesForInput(final IItemStack input) {
        CraftTweakerAPI.apply((IAction)new RemoveForInput(CraftTweakerHelper.toStack(input)));
    }
    
    @ZenMethod
    public static void removeAll() {
        CraftTweakerAPI.apply((IAction)new RemoveAll());
    }
    
    private static class Add implements IAction
    {
        private final CrusherRecipe recipe;
        
        public Add(final CrusherRecipe recipe) {
            this.recipe = recipe;
        }
        
        public void apply() {
            CrusherRecipe.recipeList.add(this.recipe);
        }
        
        public String describe() {
            return "Adding Crusher Recipe for " + this.recipe.output.func_82833_r();
        }
    }
    
    private static class Remove implements IAction
    {
        private final ItemStack output;
        List<CrusherRecipe> removedRecipes;
        
        public Remove(final ItemStack output) {
            this.output = output;
        }
        
        public void apply() {
            this.removedRecipes = CrusherRecipe.removeRecipesForOutput(this.output);
        }
        
        public String describe() {
            return "Removing Crusher Recipe for output: " + this.output.func_82833_r();
        }
    }
    
    private static class RemoveForInput implements IAction
    {
        private final ItemStack input;
        List<CrusherRecipe> removedRecipes;
        
        public RemoveForInput(final ItemStack input) {
            this.input = input;
        }
        
        public void apply() {
            this.removedRecipes = CrusherRecipe.removeRecipesForInput(this.input);
        }
        
        public String describe() {
            return "Removing Crusher Recipe for input: " + this.input.func_82833_r();
        }
    }
    
    private static class RemoveAll implements IAction
    {
        List<CrusherRecipe> removedRecipes;
        
        public RemoveAll() {
        }
        
        public void apply() {
            this.removedRecipes = new ArrayList<CrusherRecipe>(CrusherRecipe.recipeList);
            CrusherRecipe.recipeList.clear();
        }
        
        public String describe() {
            return "Removing all Crusher Recipes";
        }
    }
}
