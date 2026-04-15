// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.api.fusioncrafting;

import java.util.List;

public interface FusionRegistry
{
    void add(final IFusionRecipe p0);
    
    void remove(final IFusionRecipe p0);
    
    List<IFusionRecipe> getRecipes();
}
