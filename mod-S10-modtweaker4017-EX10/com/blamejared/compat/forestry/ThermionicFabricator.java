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
import forestry.api.recipes.IFabricatorRecipe;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import forestry.factory.recipes.FabricatorRecipe;
import forestry.core.recipes.ShapedRecipeCustom;
import stanhebben.zenscript.annotations.Optional;
import crafttweaker.api.item.IIngredient;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.IAction;
import forestry.api.recipes.IFabricatorSmeltingRecipe;
import forestry.factory.recipes.FabricatorSmeltingRecipe;
import com.blamejared.mtlib.helpers.InputHelper;
import com.blamejared.ModTweaker;
import crafttweaker.api.item.IItemStack;
import crafttweaker.api.liquid.ILiquidStack;
import crafttweaker.annotations.ZenRegister;
import crafttweaker.annotations.ModOnly;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.forestry.ThermionicFabricator")
@ModOnly("forestry")
@ZenRegister
public class ThermionicFabricator
{
    public static final String nameSmelting = "Forestry Thermionic Fabricator (Smelting)";
    public static final String nameCasting = "Forestry Thermionic Fabricator (Casting)";
    
    @ZenMethod
    public static void addSmelting(final ILiquidStack liquidStack, final IItemStack itemInput, final int meltingPoint) {
        ModTweaker.LATE_ADDITIONS.add((IAction)new AddSmelting((IFabricatorSmeltingRecipe)new FabricatorSmeltingRecipe(InputHelper.toStack(itemInput), InputHelper.toFluid(liquidStack), meltingPoint)));
    }
    
    @ZenMethod
    public static void addCast(final IItemStack output, final IIngredient[][] ingredients, final ILiquidStack liquidStack, @Optional final IItemStack plan) {
        final ShapedRecipeCustom patternRecipe = new ShapedRecipeCustom(InputHelper.toStack(output), InputHelper.toShapedObjects(ingredients));
        final NonNullList<NonNullList<ItemStack>> ingredientsList = (NonNullList<NonNullList<ItemStack>>)patternRecipe.getRawIngredients();
        final IFabricatorRecipe recipe = (IFabricatorRecipe)new FabricatorRecipe(InputHelper.toStack(plan), InputHelper.toFluid(liquidStack), InputHelper.toStack(output), (NonNullList)ingredientsList, patternRecipe.getOreDicts(), patternRecipe.getWidth(), patternRecipe.getHeight());
        ModTweaker.LATE_ADDITIONS.add((IAction)new AddCast(recipe));
    }
    
    @ZenMethod
    public static void removeSmelting(final IIngredient itemInput) {
        ModTweaker.LATE_REMOVALS.add((IAction)new RemoveSmelting(itemInput));
    }
    
    @ZenMethod
    public static void removeCast(final IIngredient product) {
        ModTweaker.LATE_REMOVALS.add((IAction)new RemoveCasts(product));
    }
    
    private static class AddSmelting extends BaseAddForestry<IFabricatorSmeltingRecipe>
    {
        public AddSmelting(final IFabricatorSmeltingRecipe recipe) {
            super("Forestry Thermionic Fabricator (Smelting)", (ICraftingProvider)RecipeManagers.fabricatorSmeltingManager, (IForestryRecipe)recipe);
        }
        
        public String getRecipeInfo() {
            return LogHelper.getStackDescription((Object)((IFabricatorSmeltingRecipe)this.recipe).getResource());
        }
    }
    
    private static class AddCast extends BaseAddForestry<IFabricatorRecipe>
    {
        public AddCast(final IFabricatorRecipe recipe) {
            super("Forestry Thermionic Fabricator (Casting)", (ICraftingProvider)RecipeManagers.fabricatorManager, (IForestryRecipe)recipe);
        }
        
        public String getRecipeInfo() {
            return LogHelper.getStackDescription((Object)((IFabricatorRecipe)this.recipe).getRecipeOutput());
        }
    }
    
    private static class RemoveSmelting extends BaseRemoveForestry<IFabricatorSmeltingRecipe>
    {
        private IIngredient itemInput;
        
        public RemoveSmelting(final IIngredient itemInput) {
            super("Forestry Thermionic Fabricator (Smelting)", (ICraftingProvider)RecipeManagers.fabricatorSmeltingManager);
            this.itemInput = itemInput;
        }
        
        public String getRecipeInfo() {
            return this.itemInput.toString();
        }
        
        public boolean checkIsRecipe(final IFabricatorSmeltingRecipe recipe) {
            return recipe != null && StackHelper.matches(this.itemInput, InputHelper.toIItemStack(recipe.getResource()));
        }
    }
    
    private static class RemoveCasts extends BaseRemoveForestry<IFabricatorRecipe>
    {
        private IIngredient product;
        
        public RemoveCasts(final IIngredient product) {
            super("Forestry Thermionic Fabricator (Casting)", (ICraftingProvider)RecipeManagers.fabricatorManager);
            this.product = product;
        }
        
        public String getRecipeInfo() {
            return this.product.toString();
        }
        
        public boolean checkIsRecipe(final IFabricatorRecipe recipe) {
            return recipe != null && StackHelper.matches(this.product, InputHelper.toIItemStack(recipe.getRecipeOutput()));
        }
    }
}
