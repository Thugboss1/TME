// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.mtlib.utils;

import java.util.Iterator;
import java.util.Map;
import java.util.HashMap;

public abstract class BaseMapModification<K, V> extends BaseAction
{
    protected final HashMap<K, V> recipes;
    protected final HashMap<K, V> successful;
    protected Map<K, V> map;
    
    protected BaseMapModification(final String name, final Map<K, V> map) {
        super(name);
        this.map = map;
        this.recipes = new HashMap<K, V>();
        this.successful = new HashMap<K, V>();
    }
    
    @Override
    protected String getRecipeInfo() {
        if (!this.recipes.isEmpty()) {
            final StringBuilder sb = new StringBuilder();
            for (final Map.Entry<K, V> recipe : this.recipes.entrySet()) {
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
    
    protected abstract String getRecipeInfo(final Map.Entry<K, V> p0);
}
