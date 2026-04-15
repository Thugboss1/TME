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
import blusunrize.immersiveengineering.api.crafting.BottlingMachineRecipe;
import crafttweaker.api.liquid.ILiquidStack;
import crafttweaker.api.item.IIngredient;
import crafttweaker.api.item.IItemStack;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.immersiveengineering.BottlingMachine")
public class BottlingMachine
{
    @ZenMethod
    public static void addRecipe(final IItemStack output, final IIngredient input, final ILiquidStack fluid) {
        final Object oInput = CraftTweakerHelper.toObject(input);
        if (oInput == null || output == null || fluid == null) {
            return;
        }
        final BottlingMachineRecipe r = new BottlingMachineRecipe(CraftTweakerHelper.toStack(output), oInput, CraftTweakerHelper.toFluidStack(fluid));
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
        private final BottlingMachineRecipe recipe;
        
        public Add(final BottlingMachineRecipe recipe) {
            this.recipe = recipe;
        }
        
        public void apply() {
            BottlingMachineRecipe.recipeList.add(this.recipe);
        }
        
        public String describe() {
            return "Adding Bottling Machine Recipe for " + this.recipe.output.func_82833_r();
        }
    }
    
    private static class Remove implements IAction
    {
        private final ItemStack output;
        List<BottlingMachineRecipe> removedRecipes;
        
        public Remove(final ItemStack output) {
            this.output = output;
        }
        
        public void apply() {
            this.removedRecipes = BottlingMachineRecipe.removeRecipes(this.output);
        }
        
        public String describe() {
            return "Removing Bottling Machine Recipe for " + this.output.func_82833_r();
        }
    }
    
    private static class RemoveAll implements IAction
    {
        List<BottlingMachineRecipe> removedRecipes;
        
        public RemoveAll() {
        }
        
        public void apply() {
            this.removedRecipes = new ArrayList<BottlingMachineRecipe>(BottlingMachineRecipe.recipeList);
            BottlingMachineRecipe.recipeList.clear();
        }
        
        public String describe() {
            return "Removing all Bottling Machine Recipes";
        }
    }
}
