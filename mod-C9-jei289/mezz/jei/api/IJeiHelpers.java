// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.api;

import mezz.jei.api.recipe.IVanillaRecipeFactory;
import mezz.jei.api.recipe.transfer.IRecipeTransferHandlerHelper;
import mezz.jei.api.ingredients.IIngredientBlacklist;
import mezz.jei.api.recipe.IStackHelper;

public interface IJeiHelpers
{
    IGuiHelper getGuiHelper();
    
    IStackHelper getStackHelper();
    
    IIngredientBlacklist getIngredientBlacklist();
    
    IRecipeTransferHandlerHelper recipeTransferHandlerHelper();
    
    IVanillaRecipeFactory getVanillaRecipeFactory();
    
    @Deprecated
    IItemBlacklist getItemBlacklist();
    
    @Deprecated
    void reload();
}
