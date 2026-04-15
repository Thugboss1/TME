// 
// Decompiled by Procyon v0.6.0
// 

package forestry.factory.recipes.jei.squeezer;

import forestry.core.recipes.jei.ForestryRecipeWrapper;

public abstract class AbstractSqueezerRecipeWrapper<R> extends ForestryRecipeWrapper<R>
{
    public AbstractSqueezerRecipeWrapper(final R recipe) {
        super(recipe);
    }
    
    public abstract float getRemnantsChance();
}
