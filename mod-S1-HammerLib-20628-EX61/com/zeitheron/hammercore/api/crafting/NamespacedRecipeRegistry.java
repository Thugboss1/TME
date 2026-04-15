// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.api.crafting;

import java.util.Collections;
import com.google.common.collect.HashBiMap;
import java.util.Collection;
import com.google.common.collect.BiMap;
import net.minecraft.util.ResourceLocation;

public class NamespacedRecipeRegistry<T extends INameableRecipe> extends AbstractRecipeRegistry<T, NamespacedRecipeContainer<T>, ResourceLocation>
{
    public NamespacedRecipeRegistry(final Class<T> type, final ResourceLocation id) {
        super(type, new NamespacedRecipeContainer(type), id);
    }
    
    @Override
    public ResourceLocation addRecipe(final T recipe) {
        final ResourceLocation loc = recipe.getRecipeName();
        if (loc == null) {
            throw new IllegalArgumentException("Attempted to register a recipe with null recipe name!");
        }
        if (((NamespacedRecipeContainer<INameableRecipe>)this.container).elements.containsKey((Object)loc)) {
            throw new IllegalArgumentException("Attempted to register a recipe with registry name that is already taken!");
        }
        ((NamespacedRecipeContainer<INameableRecipe>)this.container).elements.put((Object)loc, (Object)recipe);
        return loc;
    }
    
    @Override
    public void removeRecipe(final T recipe) {
        final ResourceLocation loc = (ResourceLocation)((NamespacedRecipeContainer<INameableRecipe>)this.container).elementsInv.get((Object)recipe);
        if (loc != null) {
            ((NamespacedRecipeContainer)this.container).remove(loc);
        }
    }
    
    @Override
    public T getRecipe(final ResourceLocation identifier) {
        return (T)((NamespacedRecipeContainer<INameableRecipe>)this.container).elements.get((Object)identifier);
    }
    
    protected static class NamespacedRecipeContainer<T extends INameableRecipe> implements IRecipeContainer<T>
    {
        private final Class<T> type;
        private final BiMap<ResourceLocation, T> elements;
        private final BiMap<T, ResourceLocation> elementsInv;
        private final Collection<T> elementsView;
        
        public NamespacedRecipeContainer(final Class<T> type) {
            this.elements = (BiMap<ResourceLocation, T>)HashBiMap.create();
            this.elementsInv = (BiMap<T, ResourceLocation>)this.elements.inverse();
            this.elementsView = Collections.unmodifiableCollection((Collection<? extends T>)this.elements.values());
            this.type = type;
        }
        
        @Override
        public Collection<T> getRecipes() {
            return this.elementsView;
        }
        
        @Override
        public Class<T> getType() {
            return this.type;
        }
        
        public void remove(final ResourceLocation loc) {
            this.elements.remove((Object)loc);
        }
    }
}
