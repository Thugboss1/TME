// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.mtlib.utils;

import java.util.Iterator;
import java.util.List;
import java.util.ArrayList;
import forestry.api.recipes.ICraftingProvider;
import forestry.api.recipes.IForestryRecipe;

public abstract class BaseRemoveForestry<R extends IForestryRecipe> extends BaseAction
{
    protected ICraftingProvider<R> provider;
    
    protected BaseRemoveForestry(final String name, final ICraftingProvider<R> provider) {
        super(name);
        this.provider = provider;
    }
    
    public void apply() {
        final List<R> toRemove = new ArrayList<R>();
        for (final R recipe : this.provider.recipes()) {
            if (this.checkIsRecipe(recipe)) {
                toRemove.add(recipe);
            }
        }
        for (final R recipe : toRemove) {
            this.provider.removeRecipe((IForestryRecipe)recipe);
        }
    }
    
    public abstract boolean checkIsRecipe(final R p0);
}
