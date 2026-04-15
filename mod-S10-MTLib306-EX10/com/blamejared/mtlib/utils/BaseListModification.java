// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.mtlib.utils;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

public abstract class BaseListModification<T> extends BaseAction
{
    protected final List<T> list;
    protected final LinkedList<T> recipes;
    protected final LinkedList<T> successful;
    
    protected BaseListModification(final String name, final List<T> list) {
        super(name);
        this.list = list;
        this.recipes = new LinkedList<T>();
        this.successful = new LinkedList<T>();
    }
    
    @Override
    protected String getRecipeInfo() {
        if (!this.recipes.isEmpty()) {
            final StringBuilder sb = new StringBuilder();
            for (final T recipe : this.recipes) {
                if (recipe != null) {
                    sb.append(this.getRecipeInfo(recipe)).append(", ");
                }
            }
            if (sb.length() > 0) {
                sb.setLength(sb.length() - 2);
            }
            return sb.toString();
        }
        return super.getRecipeInfo();
    }
    
    protected abstract String getRecipeInfo(final T p0);
    
    @Override
    public int hashCode() {
        return 37 * super.hashCode() ^ ((this.list != null) ? (43 * this.list.hashCode()) : 0);
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (!super.equals(obj)) {
            return false;
        }
        if (!(obj instanceof BaseListModification)) {
            return false;
        }
        final BaseListModification<?> mod = (BaseListModification<?>)obj;
        if (this.list != mod.list) {
            return false;
        }
        if (this.recipes.size() != mod.recipes.size()) {
            return false;
        }
        for (final T recipe : this.recipes) {
            boolean found = false;
            for (final T otherRecipe : mod.recipes) {
                if (this.equals(recipe, otherRecipe)) {
                    found = true;
                    break;
                }
            }
            if (!found) {
                return false;
            }
        }
        return true;
    }
    
    protected boolean equals(final T recipe, final T otherRecipe) {
        return recipe == otherRecipe || recipe.equals(otherRecipe);
    }
}
