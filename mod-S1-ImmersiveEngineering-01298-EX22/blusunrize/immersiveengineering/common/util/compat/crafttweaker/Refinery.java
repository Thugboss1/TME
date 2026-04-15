// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util.compat.crafttweaker;

import java.util.Collection;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;
import stanhebben.zenscript.annotations.ZenMethod;
import net.minecraftforge.fluids.FluidStack;
import crafttweaker.IAction;
import crafttweaker.CraftTweakerAPI;
import blusunrize.immersiveengineering.api.crafting.RefineryRecipe;
import crafttweaker.api.liquid.ILiquidStack;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.immersiveengineering.Refinery")
public class Refinery
{
    @ZenMethod
    public static void addRecipe(final ILiquidStack output, final ILiquidStack input0, final ILiquidStack input1, final int energy) {
        final FluidStack fOut = CraftTweakerHelper.toFluidStack(output);
        final FluidStack fIn0 = CraftTweakerHelper.toFluidStack(input0);
        final FluidStack fIn2 = CraftTweakerHelper.toFluidStack(input1);
        if (fOut == null || fIn0 == null || fIn2 == null) {
            return;
        }
        final RefineryRecipe r = new RefineryRecipe(fOut, fIn0, fIn2, energy);
        CraftTweakerAPI.apply((IAction)new Add(r));
    }
    
    @ZenMethod
    public static void removeRecipe(final ILiquidStack output) {
        if (CraftTweakerHelper.toFluidStack(output) != null) {
            CraftTweakerAPI.apply((IAction)new Remove(CraftTweakerHelper.toFluidStack(output)));
        }
    }
    
    @ZenMethod
    public static void removeAll() {
        CraftTweakerAPI.apply((IAction)new RemoveAll());
    }
    
    private static class Add implements IAction
    {
        private final RefineryRecipe recipe;
        
        public Add(final RefineryRecipe recipe) {
            this.recipe = recipe;
        }
        
        public void apply() {
            RefineryRecipe.recipeList.add(this.recipe);
        }
        
        public String describe() {
            return "Adding Refinery Recipe for " + this.recipe.output.getLocalizedName();
        }
    }
    
    private static class Remove implements IAction
    {
        private final FluidStack output;
        ArrayList<RefineryRecipe> removedRecipes;
        
        public Remove(final FluidStack output) {
            this.removedRecipes = new ArrayList<RefineryRecipe>();
            this.output = output;
        }
        
        public void apply() {
            final Iterator<RefineryRecipe> it = RefineryRecipe.recipeList.iterator();
            while (it.hasNext()) {
                final RefineryRecipe r = it.next();
                if (r != null && r.output.isFluidEqual(this.output)) {
                    this.removedRecipes.add(r);
                    it.remove();
                }
            }
        }
        
        public String describe() {
            return "Removing Refinery Recipes for " + this.output.getLocalizedName();
        }
    }
    
    private static class RemoveAll implements IAction
    {
        List<RefineryRecipe> removedRecipes;
        
        public RemoveAll() {
        }
        
        public void apply() {
            this.removedRecipes = new ArrayList<RefineryRecipe>(RefineryRecipe.recipeList);
            RefineryRecipe.recipeList.clear();
        }
        
        public String describe() {
            return "Removing all Refinery Recipes";
        }
    }
}
