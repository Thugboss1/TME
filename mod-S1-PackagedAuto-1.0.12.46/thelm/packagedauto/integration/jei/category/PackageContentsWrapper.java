// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packagedauto.integration.jei.category;

import mezz.jei.api.ingredients.IIngredients;
import thelm.packagedauto.api.IPackagePattern;
import mezz.jei.api.recipe.IRecipeWrapper;

public class PackageContentsWrapper implements IRecipeWrapper
{
    public final IPackagePattern pattern;
    
    public PackageContentsWrapper(final IPackagePattern pattern) {
        this.pattern = pattern;
    }
    
    public void getIngredients(final IIngredients ingredients) {
    }
}
