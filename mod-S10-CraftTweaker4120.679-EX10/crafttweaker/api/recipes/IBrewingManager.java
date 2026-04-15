// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.recipes;

import stanhebben.zenscript.annotations.ZenMethod;
import stanhebben.zenscript.annotations.Optional;
import crafttweaker.api.item.IItemStack;
import crafttweaker.api.item.IIngredient;

public interface IBrewingManager
{
    @ZenMethod
    void addBrew(final IIngredient p0, final IIngredient p1, final IItemStack p2, @Optional final boolean p3);
    
    @ZenMethod
    void addBrew(final IIngredient p0, final IIngredient[] p1, final IItemStack p2, @Optional final boolean p3);
    
    @ZenMethod
    void removeRecipe(final IItemStack p0, final IItemStack p1);
    
    @ZenMethod
    void removeRecipe(final IItemStack p0);
}
