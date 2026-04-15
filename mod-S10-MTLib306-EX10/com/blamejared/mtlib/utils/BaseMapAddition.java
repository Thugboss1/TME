// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.mtlib.utils;

import java.util.Iterator;
import com.blamejared.mtlib.helpers.LogHelper;
import java.util.AbstractMap;
import java.util.Map;
import java.util.HashMap;

public abstract class BaseMapAddition<K, V> extends BaseMapModification<K, V>
{
    protected final HashMap<K, V> overwritten;
    
    protected BaseMapAddition(final String name, final Map<K, V> map) {
        super(name, map);
        this.overwritten = new HashMap<K, V>();
    }
    
    protected BaseMapAddition(final String name, final Map<K, V> map, final Map<K, V> recipes) {
        this(name, map);
        this.recipes.putAll((Map<? extends K, ? extends V>)recipes);
    }
    
    public void apply() {
        if (this.recipes.isEmpty()) {
            return;
        }
        for (final Map.Entry<K, V> entry : this.recipes.entrySet()) {
            final K key = entry.getKey();
            final V value = entry.getValue();
            final V oldValue = this.map.put(key, value);
            if (oldValue != null) {
                LogHelper.logInfo(String.format("Overwritten %s Recipe for %s", this.name, this.getRecipeInfo(new AbstractMap.SimpleEntry<K, V>(entry.getKey(), value))));
                this.overwritten.put(key, oldValue);
            }
            this.successful.put(key, value);
        }
    }
    
    @Override
    public String describe() {
        return String.format("Adding %d %s Recipe(s) for %s", this.recipes.size(), this.name, this.getRecipeInfo());
    }
}
