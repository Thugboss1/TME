// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.features;

import appeng.api.recipes.IRecipeHandler;
import javax.annotation.Nullable;
import appeng.api.recipes.ISubItemResolver;
import appeng.api.recipes.ICraftHandler;

public interface IRecipeHandlerRegistry
{
    @Deprecated
    void addNewCraftHandler(final String p0, final Class<? extends ICraftHandler> p1);
    
    void addNewSubItemResolver(final ISubItemResolver p0);
    
    @Nullable
    @Deprecated
    ICraftHandler getCraftHandlerFor(final String p0);
    
    @Deprecated
    IRecipeHandler createNewRecipehandler();
    
    @Nullable
    Object resolveItem(final String p0, final String p1);
}
