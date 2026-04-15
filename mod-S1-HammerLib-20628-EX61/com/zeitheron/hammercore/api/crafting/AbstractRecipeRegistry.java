// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.api.crafting;

import java.util.Collections;
import java.util.ArrayList;
import java.util.Collection;
import net.minecraftforge.fml.common.LoaderState;
import net.minecraftforge.fml.common.Loader;
import net.minecraft.util.ResourceLocation;
import java.util.List;

public abstract class AbstractRecipeRegistry<T extends IGeneralRecipe, C extends IRecipeContainer<T>, A>
{
    private static final List<AbstractRecipeRegistry<?, ?, ?>> ALL_REGISTRIES;
    private static final List<AbstractRecipeRegistry<?, ?, ?>> ALL_REGISTRIES_VIEW;
    protected final Class<T> type;
    protected final C container;
    private final ResourceLocation id;
    
    public AbstractRecipeRegistry(final Class<T> type, final C container, final ResourceLocation id) {
        if (Loader.instance().hasReachedState(LoaderState.INITIALIZATION)) {
            throw new IllegalStateException("Attempted to create recipe registry for type " + type.getName() + " too late! Please do it in construct or preInit!");
        }
        this.id = id;
        this.type = type;
        this.container = container;
        AbstractRecipeRegistry.ALL_REGISTRIES.add(this);
    }
    
    public abstract A addRecipe(final T p0);
    
    public abstract void removeRecipe(final T p0);
    
    public abstract T getRecipe(final A p0);
    
    public Collection<T> getRecipes() {
        return this.container.getRecipes();
    }
    
    public static List<AbstractRecipeRegistry<?, ?, ?>> getAllRegistries() {
        return AbstractRecipeRegistry.ALL_REGISTRIES_VIEW;
    }
    
    public ResourceLocation getRegistryId() {
        return this.id;
    }
    
    static {
        ALL_REGISTRIES = new ArrayList<AbstractRecipeRegistry<?, ?, ?>>();
        ALL_REGISTRIES_VIEW = Collections.unmodifiableList((List<? extends AbstractRecipeRegistry<?, ?, ?>>)AbstractRecipeRegistry.ALL_REGISTRIES);
    }
}
