// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.recipes;

import crafttweaker.annotations.ZenDoc;
import stanhebben.zenscript.annotations.Optional;
import crafttweaker.api.item.IItemStack;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.api.item.IIngredient;
import stanhebben.zenscript.annotations.ZenGetter;
import java.util.List;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.recipes.IRecipeManager")
@ZenRegister
public interface IRecipeManager
{
    @ZenGetter("all")
    List<ICraftingRecipe> getAll();
    
    @ZenMethod
    List<ICraftingRecipe> getRecipesFor(final IIngredient p0);
    
    @ZenMethod
    void addShaped(final IItemStack p0, final IIngredient[][] p1, @Optional final IRecipeFunction p2, @Optional final IRecipeAction p3);
    
    @ZenDoc("Adds a shaped recipe.")
    @ZenMethod
    void addShaped(final String p0, final IItemStack p1, final IIngredient[][] p2, @Optional final IRecipeFunction p3, @Optional final IRecipeAction p4);
    
    @ZenMethod
    void addShapedMirrored(final IItemStack p0, final IIngredient[][] p1, @Optional final IRecipeFunction p2, @Optional final IRecipeAction p3);
    
    @ZenMethod
    void addShapedMirrored(final String p0, final IItemStack p1, final IIngredient[][] p2, @Optional final IRecipeFunction p3, @Optional final IRecipeAction p4);
    
    @ZenMethod
    void addShapeless(final IItemStack p0, final IIngredient[] p1, @Optional final IRecipeFunction p2, @Optional final IRecipeAction p3);
    
    @ZenMethod
    void addShapeless(final String p0, final IItemStack p1, final IIngredient[] p2, @Optional final IRecipeFunction p3, @Optional final IRecipeAction p4);
    
    @ZenMethod
    void addHiddenShapeless(final String p0, final IItemStack p1, final IIngredient[] p2, @Optional final IRecipeFunction p3, @Optional final IRecipeAction p4);
    
    @ZenMethod
    void addHiddenShaped(final String p0, final IItemStack p1, final IIngredient[][] p2, @Optional final IRecipeFunction p3, @Optional final IRecipeAction p4, @Optional final boolean p5);
    
    @ZenMethod
    void removeAll();
    
    @ZenMethod
    void remove(final IIngredient p0, @Optional final boolean p1);
    
    @ZenMethod
    void removeByRecipeName(final String p0, @Optional final IItemStack p1);
    
    @ZenMethod
    void removeByRegex(final String p0, @Optional final IItemStack p1);
    
    @ZenMethod
    void removeByMod(final String p0);
    
    @ZenMethod
    void removeShaped(final IIngredient p0, @Optional final IIngredient[][] p1);
    
    @ZenMethod
    void removeShapeless(final IIngredient p0, @Optional final IIngredient[] p1, @Optional final boolean p2);
    
    @ZenMethod
    IItemStack craft(final IItemStack[][] p0);
    
    @ZenMethod
    void replaceAllOccurences(final IIngredient p0, final IIngredient p1, @Optional final IIngredient p2);
}
