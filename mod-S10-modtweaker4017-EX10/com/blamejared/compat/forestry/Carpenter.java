// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.compat.forestry;

import net.minecraftforge.fluids.FluidStack;
import net.minecraft.item.ItemStack;
import com.blamejared.mtlib.utils.BaseRemoveForestry;
import forestry.api.recipes.IForestryRecipe;
import forestry.api.recipes.ICraftingProvider;
import forestry.api.recipes.RecipeManagers;
import com.blamejared.mtlib.utils.BaseAddForestry;
import java.util.Arrays;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.IAction;
import forestry.api.recipes.ICarpenterRecipe;
import forestry.factory.recipes.CarpenterRecipe;
import forestry.core.recipes.ShapedRecipeCustom;
import com.blamejared.mtlib.helpers.InputHelper;
import com.blamejared.ModTweaker;
import stanhebben.zenscript.annotations.Optional;
import crafttweaker.api.liquid.ILiquidStack;
import crafttweaker.api.item.IIngredient;
import crafttweaker.api.item.IItemStack;
import crafttweaker.annotations.ZenRegister;
import crafttweaker.annotations.ModOnly;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.forestry.Carpenter")
@ModOnly("forestry")
@ZenRegister
public class Carpenter
{
    public static final String name = "Forestry Carpenter";
    
    @ZenMethod
    public static void addRecipe(final IItemStack output, final IIngredient[][] ingredients, final int packagingTime, @Optional final ILiquidStack fluidInput, @Optional final IItemStack box) {
        ModTweaker.LATE_ADDITIONS.add((IAction)new Add((ICarpenterRecipe)new CarpenterRecipe(packagingTime, InputHelper.toFluid(fluidInput), InputHelper.toStack(box), new ShapedRecipeCustom(InputHelper.toStack(output), InputHelper.toShapedObjects(ingredients)))));
    }
    
    private static IItemStack[][] transform(final IItemStack[] arr, final int N) {
        final int M = (arr.length + N - 1) / N;
        final IItemStack[][] mat = new IItemStack[M][];
        int start = 0;
        for (int r = 0; r < M; ++r) {
            final int L = Math.min(N, arr.length - start);
            mat[r] = Arrays.copyOfRange(arr, start, start + L);
            start += L;
        }
        return mat;
    }
    
    @ZenMethod
    public static void removeRecipe(final IItemStack output, @Optional final ILiquidStack fluidInput) {
        ModTweaker.LATE_REMOVALS.add((IAction)new Remove(output, fluidInput));
    }
    
    private static class Add extends BaseAddForestry<ICarpenterRecipe>
    {
        protected Add(final ICarpenterRecipe recipe) {
            super("Forestry Carpenter", (ICraftingProvider)RecipeManagers.carpenterManager, (IForestryRecipe)recipe);
        }
        
        protected String getRecipeInfo() {
            return ((ICarpenterRecipe)this.recipe).getCraftingGridRecipe().getOutput().func_82833_r();
        }
    }
    
    private static class Remove extends BaseRemoveForestry<ICarpenterRecipe>
    {
        private ItemStack output;
        private FluidStack fluidInput;
        
        public Remove(final IItemStack output, final ILiquidStack fluidInput) {
            super("Forestry Carpenter", (ICraftingProvider)RecipeManagers.carpenterManager);
            this.output = InputHelper.toStack(output);
            this.fluidInput = InputHelper.toFluid(fluidInput);
        }
        
        public boolean checkIsRecipe(final ICarpenterRecipe recipe) {
            return recipe.getCraftingGridRecipe().getOutput().func_77969_a(this.output) && (this.fluidInput == null || this.fluidInput.isFluidEqual(recipe.getFluidResource()));
        }
        
        protected String getRecipeInfo() {
            return this.output.func_82833_r();
        }
    }
}
