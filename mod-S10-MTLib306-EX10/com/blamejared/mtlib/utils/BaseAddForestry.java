// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.mtlib.utils;

import forestry.api.recipes.ICraftingProvider;
import forestry.api.recipes.IForestryRecipe;

public abstract class BaseAddForestry<R extends IForestryRecipe> extends BaseAction
{
    protected ICraftingProvider<R> provider;
    protected R recipe;
    
    protected BaseAddForestry(final String name, final ICraftingProvider<R> provider, final R recipe) {
        super(name);
        this.provider = provider;
        this.recipe = recipe;
    }
    
    public void apply() {
        this.provider.addRecipe((IForestryRecipe)this.recipe);
    }
}
