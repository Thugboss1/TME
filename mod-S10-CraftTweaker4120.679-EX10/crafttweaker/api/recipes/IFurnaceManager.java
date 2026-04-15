// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.recipes;

import stanhebben.zenscript.annotations.ZenGetter;
import java.util.List;
import crafttweaker.api.item.IItemStack;
import stanhebben.zenscript.annotations.ZenMethod;
import stanhebben.zenscript.annotations.Optional;
import crafttweaker.api.item.IIngredient;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.recipes.IFurnaceManager")
@ZenRegister
public interface IFurnaceManager
{
    @ZenMethod
    void remove(final IIngredient p0, @Optional final IIngredient p1);
    
    @ZenMethod
    void removeAll();
    
    @ZenMethod
    void addRecipe(final IItemStack p0, final IIngredient p1, @Optional final double p2);
    
    @ZenMethod
    void setFuel(final IIngredient p0, final int p1);
    
    @ZenMethod
    int getFuel(final IItemStack p0);
    
    @ZenMethod
    default IItemStack getSmeltingResult(final IItemStack stack) {
        return null;
    }
    
    @ZenGetter("all")
    List<IFurnaceRecipe> getAll();
}
