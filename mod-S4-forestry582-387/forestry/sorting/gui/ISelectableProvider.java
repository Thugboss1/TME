// 
// Decompiled by Procyon v0.6.0
// 

package forestry.sorting.gui;

import forestry.core.gui.GuiForestry;
import java.util.Collection;

public interface ISelectableProvider<S>
{
    Collection<S> getEntries();
    
    void onSelect(final S p0);
    
    void draw(final GuiForestry p0, final S p1, final int p2, final int p3);
    
    String getName(final S p0);
}
