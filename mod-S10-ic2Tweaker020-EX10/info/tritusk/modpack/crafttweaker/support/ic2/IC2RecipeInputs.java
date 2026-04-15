// 
// Decompiled by Procyon v0.6.0
// 

package info.tritusk.modpack.crafttweaker.support.ic2;

import crafttweaker.api.oredict.IOreDictEntry;
import crafttweaker.api.item.IIngredient;
import crafttweaker.api.minecraft.CraftTweakerMC;
import ic2.api.recipe.Recipes;
import ic2.api.recipe.IRecipeInput;
import crafttweaker.api.item.IItemStack;

final class IC2RecipeInputs
{
    static IRecipeInput of(final IItemStack item) {
        return Recipes.inputFactory.forStack(CraftTweakerMC.getItemStack(item));
    }
    
    static IRecipeInput of(final IIngredient ingredient) {
        if (ingredient instanceof IItemStack) {
            return of((IItemStack)ingredient);
        }
        if (ingredient instanceof IOreDictEntry) {
            return Recipes.inputFactory.forOreDict(((IOreDictEntry)ingredient).getName(), ingredient.getAmount());
        }
        return (IRecipeInput)new CraftTweakerIngredientInput(ingredient);
    }
}
