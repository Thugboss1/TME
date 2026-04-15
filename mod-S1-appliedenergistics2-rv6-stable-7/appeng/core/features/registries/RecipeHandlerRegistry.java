// 
// Decompiled by Procyon v0.6.0
// 

package appeng.core.features.registries;

import java.util.Iterator;
import appeng.recipes.RecipeHandler;
import appeng.api.recipes.IRecipeHandler;
import javax.annotation.Nullable;
import appeng.core.AELog;
import java.util.Locale;
import java.util.ArrayList;
import java.util.HashMap;
import appeng.api.recipes.ISubItemResolver;
import java.util.Collection;
import appeng.api.recipes.ICraftHandler;
import java.util.Map;
import appeng.api.features.IRecipeHandlerRegistry;

public class RecipeHandlerRegistry implements IRecipeHandlerRegistry
{
    private final Map<String, Class<? extends ICraftHandler>> handlers;
    private final Collection<ISubItemResolver> resolvers;
    
    public RecipeHandlerRegistry() {
        this.handlers = new HashMap<String, Class<? extends ICraftHandler>>(20);
        this.resolvers = new ArrayList<ISubItemResolver>();
    }
    
    @Override
    public void addNewCraftHandler(final String name, final Class<? extends ICraftHandler> handler) {
        this.handlers.put(name.toLowerCase(Locale.ENGLISH), handler);
    }
    
    @Override
    public void addNewSubItemResolver(final ISubItemResolver sir) {
        this.resolvers.add(sir);
    }
    
    @Nullable
    @Override
    public ICraftHandler getCraftHandlerFor(final String name) {
        final Class<? extends ICraftHandler> clz = this.handlers.get(name);
        if (clz == null) {
            return null;
        }
        try {
            return (ICraftHandler)clz.newInstance();
        }
        catch (final Throwable e) {
            AELog.error("Error Caused when trying to construct " + clz.getName(), new Object[0]);
            AELog.debug(e);
            this.handlers.put(name, null);
            return null;
        }
    }
    
    @Override
    public IRecipeHandler createNewRecipehandler() {
        return new RecipeHandler();
    }
    
    @Nullable
    @Override
    public Object resolveItem(final String nameSpace, final String itemName) {
        for (final ISubItemResolver sir : this.resolvers) {
            Object rr = null;
            try {
                rr = sir.resolveItemByName(nameSpace, itemName);
            }
            catch (final Throwable t) {
                AELog.debug(t);
            }
            if (rr != null) {
                return rr;
            }
        }
        return null;
    }
}
