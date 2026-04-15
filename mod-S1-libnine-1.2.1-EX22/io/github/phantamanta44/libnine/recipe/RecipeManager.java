// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.recipe;

import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.Collection;
import io.github.phantamanta44.libnine.recipe.output.IRcpOut;
import io.github.phantamanta44.libnine.recipe.input.IRcpIn;
import io.github.phantamanta44.libnine.recipe.type.SmeltingRecipe;
import java.util.HashMap;
import java.util.Map;

public class RecipeManager implements IRecipeManager
{
    private final Map<Class<?>, RecipeListImpl> recipeLists;
    
    public RecipeManager() {
        this.recipeLists = new HashMap<Class<?>, RecipeListImpl>();
        this.addType(SmeltingRecipe.class);
    }
    
    @Override
    public <T, I extends IRcpIn<T>, O extends IRcpOut<?>, R extends IRcp<T, I, O>> IRecipeList<T, I, O, R> getRecipeList(final Class<R> type) {
        return this.recipeLists.get(type);
    }
    
    @Override
    public void addType(final Class<? extends IRcp<?, ?, ?>> type) {
        this.recipeLists.putIfAbsent(type, new RecipeListImpl());
    }
    
    private static class RecipeListImpl implements IRecipeList
    {
        private final Collection<IRcp> recipes;
        
        RecipeListImpl() {
            this.recipes = new ArrayList<IRcp>();
        }
        
        @Nullable
        @Override
        public IRcp findRecipe(final Object input) {
            return this.recipes.stream().filter(r -> r.input().matches(input)).findAny().orElse(null);
        }
        
        @Override
        public Collection recipes() {
            return this.recipes;
        }
        
        @Override
        public void add(final IRcp recipe) {
            this.recipes.add(recipe);
        }
    }
}
