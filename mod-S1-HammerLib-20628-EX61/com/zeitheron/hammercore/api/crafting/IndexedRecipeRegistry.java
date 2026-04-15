// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.api.crafting;

import java.util.Collection;
import java.util.Objects;
import com.google.common.collect.HashBiMap;
import java.util.Collections;
import java.util.ArrayList;
import com.google.common.collect.BiMap;
import java.util.List;
import javax.annotation.Nullable;
import java.util.concurrent.atomic.AtomicInteger;
import net.minecraft.util.ResourceLocation;
import java.util.function.IntSupplier;

public class IndexedRecipeRegistry<T extends IGeneralRecipe> extends AbstractRecipeRegistry<T, IndexedRecipeContainer<T>, IntSupplier>
{
    public IndexedRecipeRegistry(final Class<T> type, final ResourceLocation id) {
        super(type, new IndexedRecipeContainer(type), id);
    }
    
    @Override
    public IntSupplier addRecipe(final T recipe) {
        final AtomicInteger id = ((IndexedRecipeContainer)this.container).register(recipe);
        return id::get;
    }
    
    @Override
    public void removeRecipe(final T recipe) {
        ((IndexedRecipeContainer)this.container).unregister(recipe);
    }
    
    @Override
    public T getRecipe(final IntSupplier identifier) {
        return this.getRecipe(identifier.getAsInt());
    }
    
    @Nullable
    public T getRecipe(final int id) {
        if (((IndexedRecipeContainer<IGeneralRecipe>)this.container).elements.size() > id) {
            return ((IndexedRecipeContainer<IGeneralRecipe>)this.container).elements.get(id);
        }
        return null;
    }
    
    protected static class IndexedRecipeContainer<T extends IGeneralRecipe> implements IRecipeContainer<T>
    {
        private final Class<T> type;
        private final List<T> elements;
        private final List<T> elementView;
        private final BiMap<AtomicInteger, T> indices;
        private final BiMap<T, AtomicInteger> indicesInv;
        
        public IndexedRecipeContainer(final Class<T> type) {
            this.elements = new ArrayList<T>();
            this.elementView = Collections.unmodifiableList((List<? extends T>)this.elements);
            this.indices = (BiMap<AtomicInteger, T>)HashBiMap.create();
            this.indicesInv = (BiMap<T, AtomicInteger>)this.indices.inverse();
            this.type = type;
        }
        
        public AtomicInteger register(final T elem) {
            Objects.requireNonNull(elem, "Recipe element must not be null!");
            final AtomicInteger id = new AtomicInteger(this.elements.size());
            this.elements.add(elem);
            this.indices.put((Object)id, (Object)elem);
            return id;
        }
        
        public boolean unregister(final T elem) {
            if (elem != null && this.elements.contains(elem)) {
                this.elements.remove(elem);
                this.sort();
                return true;
            }
            return false;
        }
        
        public void sort() {
            T e = null;
            this.indices.values().removeIf(e -> !this.elements.contains(e));
            for (int i = 0; i < this.elements.size(); ++i) {
                e = this.elements.get(i);
                if (!this.indices.containsValue((Object)e)) {
                    this.indices.put((Object)new AtomicInteger(i), (Object)e);
                }
                else {
                    ((AtomicInteger)this.indicesInv.get((Object)e)).set(i);
                }
            }
        }
        
        @Override
        public Collection<T> getRecipes() {
            return this.elementView;
        }
        
        @Override
        public Class<T> getType() {
            return this.type;
        }
    }
}
