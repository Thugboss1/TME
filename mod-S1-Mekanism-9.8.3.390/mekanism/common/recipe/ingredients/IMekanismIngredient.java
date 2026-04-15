// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.recipe.ingredients;

import javax.annotation.Nonnull;
import java.util.List;

public interface IMekanismIngredient<TYPE>
{
    @Nonnull
    List<TYPE> getMatching();
    
    boolean contains(@Nonnull final TYPE p0);
}
