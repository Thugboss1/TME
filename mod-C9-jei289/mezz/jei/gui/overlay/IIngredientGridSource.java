// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.gui.overlay;

import mezz.jei.gui.ingredients.IIngredientListElement;
import java.util.List;

public interface IIngredientGridSource
{
    List<IIngredientListElement> getIngredientList();
    
    int size();
    
    void addListener(final Listener p0);
    
    public interface Listener
    {
        void onChange();
    }
}
