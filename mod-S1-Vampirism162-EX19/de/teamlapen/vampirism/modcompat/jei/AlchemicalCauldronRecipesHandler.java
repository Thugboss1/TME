// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.modcompat.jei;

import mezz.jei.api.recipe.IRecipeWrapper;
import mezz.jei.api.recipe.IStackHelper;
import de.teamlapen.vampirism.api.items.IAlchemicalCauldronRecipe;
import mezz.jei.api.recipe.IRecipeHandler;

public class AlchemicalCauldronRecipesHandler implements IRecipeHandler<IAlchemicalCauldronRecipe>
{
    private final IStackHelper stackHelper;
    
    public AlchemicalCauldronRecipesHandler(final IStackHelper stackHelper) {
        this.stackHelper = stackHelper;
    }
    
    public String getRecipeCategoryUid(final IAlchemicalCauldronRecipe recipe) {
        return "vampirism.alchemical_cauldron";
    }
    
    public Class<IAlchemicalCauldronRecipe> getRecipeClass() {
        return IAlchemicalCauldronRecipe.class;
    }
    
    public IRecipeWrapper getRecipeWrapper(final IAlchemicalCauldronRecipe recipe) {
        return (IRecipeWrapper)new AlchemicalCauldronRecipeWrapper(recipe, this.stackHelper);
    }
    
    public boolean isRecipeValid(final IAlchemicalCauldronRecipe recipe) {
        return true;
    }
}
