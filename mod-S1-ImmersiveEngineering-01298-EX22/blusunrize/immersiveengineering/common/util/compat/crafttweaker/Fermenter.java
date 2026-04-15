// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util.compat.crafttweaker;

import java.util.Collection;
import java.util.List;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.item.ItemStack;
import java.util.Iterator;
import java.util.ArrayList;
import net.minecraftforge.fluids.FluidStack;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.IAction;
import crafttweaker.CraftTweakerAPI;
import blusunrize.immersiveengineering.api.crafting.FermenterRecipe;
import crafttweaker.api.item.IIngredient;
import crafttweaker.api.liquid.ILiquidStack;
import crafttweaker.api.item.IItemStack;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.immersiveengineering.Fermenter")
public class Fermenter
{
    @ZenMethod
    public static void addRecipe(final IItemStack output, final ILiquidStack fluid, final IIngredient input, final int energy) {
        if (CraftTweakerHelper.toObject(input) == null) {
            return;
        }
        if (CraftTweakerHelper.toStack(output).func_190926_b() && (CraftTweakerHelper.toFluidStack(fluid) == null || CraftTweakerHelper.toFluidStack(fluid).getFluid() == null)) {
            return;
        }
        final FermenterRecipe r = new FermenterRecipe(CraftTweakerHelper.toFluidStack(fluid), CraftTweakerHelper.toStack(output), CraftTweakerHelper.toObject(input), energy);
        CraftTweakerAPI.apply((IAction)new Add(r));
    }
    
    @ZenMethod
    public static void removeFluidRecipe(final ILiquidStack fluid) {
        if (CraftTweakerHelper.toFluidStack(fluid) != null) {
            CraftTweakerAPI.apply((IAction)new RemoveFluid(CraftTweakerHelper.toFluidStack(fluid)));
        }
    }
    
    @ZenMethod
    public static void removeItemRecipe(final IItemStack stack) {
        if (!CraftTweakerHelper.toStack(stack).func_190926_b()) {
            CraftTweakerAPI.apply((IAction)new RemoveStack(CraftTweakerHelper.toStack(stack)));
        }
    }
    
    @ZenMethod
    public static void removeByInput(final IItemStack stack) {
        if (CraftTweakerHelper.toStack(stack) != null) {
            CraftTweakerAPI.apply((IAction)new RemoveByInput(CraftTweakerHelper.toStack(stack)));
        }
    }
    
    @ZenMethod
    public static void removeAll() {
        CraftTweakerAPI.apply((IAction)new RemoveAll());
    }
    
    private static class Add implements IAction
    {
        private final FermenterRecipe recipe;
        
        public Add(final FermenterRecipe recipe) {
            this.recipe = recipe;
        }
        
        public void apply() {
            FermenterRecipe.recipeList.add(this.recipe);
        }
        
        public String describe() {
            final String fluid = (this.recipe.fluidOutput != null) ? this.recipe.fluidOutput.getLocalizedName() : "null";
            final String out = this.recipe.itemOutput.func_190926_b() ? "null" : this.recipe.itemOutput.func_82833_r();
            return "Adding Fermenter Recipe for Fluid " + fluid + " and Item " + out;
        }
    }
    
    private static class RemoveFluid implements IAction
    {
        private final FluidStack output;
        ArrayList<FermenterRecipe> removedRecipes;
        
        public RemoveFluid(final FluidStack output) {
            this.removedRecipes = new ArrayList<FermenterRecipe>();
            this.output = output;
        }
        
        public void apply() {
            final Iterator<FermenterRecipe> it = FermenterRecipe.recipeList.iterator();
            while (it.hasNext()) {
                final FermenterRecipe r = it.next();
                if (r != null && r.fluidOutput != null && r.fluidOutput.isFluidEqual(this.output)) {
                    this.removedRecipes.add(r);
                    it.remove();
                }
            }
        }
        
        public String describe() {
            return "Removing Fermenter Recipes for Fluid " + this.output.getLocalizedName();
        }
    }
    
    private static class RemoveStack implements IAction
    {
        private final ItemStack output;
        ArrayList<FermenterRecipe> removedRecipes;
        
        public RemoveStack(final ItemStack output) {
            this.removedRecipes = new ArrayList<FermenterRecipe>();
            this.output = output;
        }
        
        public void apply() {
            final Iterator<FermenterRecipe> it = FermenterRecipe.recipeList.iterator();
            while (it.hasNext()) {
                final FermenterRecipe r = it.next();
                if (r != null && OreDictionary.itemMatches(this.output, r.itemOutput, false)) {
                    this.removedRecipes.add(r);
                    it.remove();
                }
            }
        }
        
        public String describe() {
            return "Removing Fermenter Recipes for ItemStack " + this.output.func_82833_r();
        }
    }
    
    private static class RemoveByInput implements IAction
    {
        private final ItemStack input;
        ArrayList<FermenterRecipe> removedRecipes;
        
        public RemoveByInput(final ItemStack input) {
            this.removedRecipes = new ArrayList<FermenterRecipe>();
            this.input = input;
        }
        
        public void apply() {
            final Iterator<FermenterRecipe> it = FermenterRecipe.recipeList.iterator();
            while (it.hasNext()) {
                final FermenterRecipe r = it.next();
                if (r != null && r.input.matchesItemStack(this.input)) {
                    this.removedRecipes.add(r);
                    it.remove();
                }
            }
        }
        
        public String describe() {
            return "Removing Fermenter Recipes for input " + this.input.func_82833_r();
        }
    }
    
    private static class RemoveAll implements IAction
    {
        List<FermenterRecipe> removedRecipes;
        
        public RemoveAll() {
        }
        
        public void apply() {
            this.removedRecipes = new ArrayList<FermenterRecipe>(FermenterRecipe.recipeList);
            FermenterRecipe.recipeList.clear();
        }
        
        public String describe() {
            return "Removing all Fermenter Recipes";
        }
    }
}
