// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.api;

import com.google.common.collect.ImmutableList;

public interface IIngredientFilter
{
    void setFilterText(final String p0);
    
    String getFilterText();
    
    ImmutableList<Object> getFilteredIngredients();
}
