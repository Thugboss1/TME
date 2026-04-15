// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.recipes;

import java.util.Collection;

public interface ICraftingProvider<T extends IForestryRecipe>
{
    boolean addRecipe(final T p0);
    
    boolean removeRecipe(final T p0);
    
    Collection<T> recipes();
}
