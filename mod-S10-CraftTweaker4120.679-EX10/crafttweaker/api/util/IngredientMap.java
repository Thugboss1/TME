// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.util;

import java.util.function.Supplier;
import java.util.Collections;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import crafttweaker.api.item.IItemStack;
import java.util.Set;
import crafttweaker.api.item.IIngredient;
import java.util.List;
import crafttweaker.api.item.IItemDefinition;
import java.util.HashMap;

public class IngredientMap<T>
{
    private final HashMap<IItemDefinition, List<IngredientMapEntry<T>>> entries;
    
    public IngredientMap() {
        this.entries = new HashMap<IItemDefinition, List<IngredientMapEntry<T>>>();
    }
    
    public IngredientMapEntry<T> register(final IIngredient ingredient, final T entry) {
        final Set<IItemDefinition> items = ingredient.getItems().stream().map((Function<? super Object, ?>)IItemStack::getDefinition).collect((Collector<? super Object, ?, Set<IItemDefinition>>)Collectors.toSet());
        final IngredientMapEntry<T> actualEntry = new IngredientMapEntry<T>(ingredient, entry);
        for (final IItemDefinition item : items) {
            if (!this.entries.containsKey(item)) {
                this.entries.put(item, new ArrayList<IngredientMapEntry<T>>());
            }
            this.entries.get(item).add(actualEntry);
        }
        return actualEntry;
    }
    
    public void unregister(final IngredientMapEntry<T> entry) {
        final Set<IItemDefinition> items = ((IngredientMapEntry<Object>)entry).ingredient.getItems().stream().map((Function<? super Object, ?>)IItemStack::getDefinition).collect((Collector<? super Object, ?, Set<IItemDefinition>>)Collectors.toSet());
        for (final IItemDefinition item : items) {
            if (this.entries.containsKey(item)) {
                this.entries.get(item).remove(entry);
            }
        }
    }
    
    public T getFirstEntry(final IItemStack item) {
        for (final IngredientMapEntry<T> entry : this.entries.get(item.getDefinition())) {
            if (((IngredientMapEntry<Object>)entry).ingredient.matches(item)) {
                return (T)((IngredientMapEntry<Object>)entry).entry;
            }
        }
        return null;
    }
    
    public List<T> getEntries(final IItemStack item) {
        if (item == null || item.getDefinition() == null) {
            return Collections.emptyList();
        }
        final List<IngredientMapEntry<T>> entries = this.entries.get(item.getDefinition());
        if (entries != null) {
            return entries.stream().filter(entry -> entry.ingredient.matches(item)).map(entry -> entry.entry).collect((Collector<? super Object, ?, List<T>>)Collectors.toCollection((Supplier<R>)ArrayList::new));
        }
        return Collections.emptyList();
    }
    
    public static class IngredientMapEntry<T>
    {
        private final IIngredient ingredient;
        private final T entry;
        
        public IngredientMapEntry(final IIngredient ingredient, final T entry) {
            this.ingredient = ingredient;
            this.entry = entry;
        }
    }
}
