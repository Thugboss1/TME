// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.recipes;

import crafttweaker.api.item.IIngredient;
import crafttweaker.api.player.IPlayer;
import crafttweaker.api.item.IItemStack;
import stanhebben.zenscript.annotations.ZenGetter;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.recipes.ICraftingRecipe")
@ZenRegister
public interface ICraftingRecipe
{
    @ZenMethod
    @ZenGetter("name")
    String getName();
    
    @ZenGetter("fullResourceDomain")
    String getFullResourceName();
    
    @ZenGetter("resourceDomain")
    String getResourceDomain();
    
    @ZenGetter("commandString")
    String toCommandString();
    
    @ZenGetter
    boolean hasTransformers();
    
    @ZenGetter
    boolean hasRecipeAction();
    
    @ZenGetter
    boolean hasRecipeFunction();
    
    @Deprecated
    boolean matches(final ICraftingInventory p0);
    
    @Deprecated
    IItemStack getCraftingResult(final ICraftingInventory p0);
    
    @Deprecated
    void applyTransformers(final ICraftingInventory p0, final IPlayer p1);
    
    @ZenGetter("ingredients1D")
    IIngredient[] getIngredients1D();
    
    @ZenGetter("ingredients2D")
    IIngredient[][] getIngredients2D();
    
    @ZenGetter("hidden")
    boolean isHidden();
    
    @ZenGetter("shaped")
    boolean isShaped();
    
    @ZenGetter("output")
    IItemStack getOutput();
}
