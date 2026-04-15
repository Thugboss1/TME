// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.mtlib.utils;

import java.util.Iterator;
import com.blamejared.mtlib.helpers.LogHelper;
import java.util.Collection;
import java.util.List;

public abstract class BaseListAddition<T> extends BaseListModification<T>
{
    protected BaseListAddition(final String name, final List<T> list) {
        super(name, list);
    }
    
    protected BaseListAddition(final String name, final List<T> list, final List<T> recipies) {
        this(name, list);
        if (this.recipes != null) {
            this.recipes.addAll((Collection<? extends T>)recipies);
        }
    }
    
    public void apply() {
        if (this.recipes.isEmpty()) {
            return;
        }
        for (final T recipe : this.recipes) {
            if (recipe != null) {
                if (this.list.add(recipe)) {
                    this.successful.add(recipe);
                }
                else {
                    LogHelper.logError(String.format("Error adding %s Recipe for %s", this.name, this.getRecipeInfo(recipe)));
                }
            }
            else {
                LogHelper.logError(String.format("Error adding %s Recipe: null object", this.name));
            }
        }
    }
    
    @Override
    public String describe() {
        return String.format("Adding %d %s Recipe(s) for %s", this.recipes.size(), this.name, this.getRecipeInfo());
    }
}
