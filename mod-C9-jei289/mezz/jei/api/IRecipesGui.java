// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.api;

import javax.annotation.Nullable;
import java.util.List;
import mezz.jei.api.recipe.IFocus;

public interface IRecipesGui
{
     <V> void show(final IFocus<V> p0);
    
    void showCategories(final List<String> p0);
    
    @Nullable
    Object getIngredientUnderMouse();
}
