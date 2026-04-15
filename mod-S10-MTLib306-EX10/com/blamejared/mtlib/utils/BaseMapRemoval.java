// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.mtlib.utils;

import java.util.Iterator;
import com.blamejared.mtlib.helpers.LogHelper;
import java.util.Map;

public abstract class BaseMapRemoval<K, V> extends BaseMapModification<K, V>
{
    protected BaseMapRemoval(final String name, final Map<K, V> map) {
        super(name, map);
    }
    
    protected BaseMapRemoval(final String name, final Map<K, V> map, final Map<K, V> recipes) {
        this(name, map);
        if (recipes != null) {
            this.recipes.putAll((Map<? extends K, ? extends V>)recipes);
        }
    }
    
    public void apply() {
        if (this.recipes.isEmpty()) {
            return;
        }
        for (final K key : this.recipes.keySet()) {
            final V oldValue = this.map.remove(key);
            if (oldValue != null) {
                this.successful.put(key, oldValue);
            }
            else {
                LogHelper.logError(String.format("Error removing %s Recipe : null object", this.name));
            }
        }
    }
    
    @Override
    public String describe() {
        return String.format("Removing %d %s Recipe(s) for %s", this.recipes.size(), this.name, this.getRecipeInfo());
    }
}
