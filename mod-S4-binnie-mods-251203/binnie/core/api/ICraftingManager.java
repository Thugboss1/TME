// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.api;

import java.util.Collection;

public interface ICraftingManager<T extends IBinnieRecipe>
{
    boolean addRecipe(final T p0);
    
    boolean removeRecipe(final T p0);
    
    Collection<T> recipes();
}
