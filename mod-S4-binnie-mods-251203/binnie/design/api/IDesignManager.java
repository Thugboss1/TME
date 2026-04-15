// 
// Decompiled by Procyon v0.6.0
// 

package binnie.design.api;

import java.util.List;
import java.util.Collection;

public interface IDesignManager
{
    void registerDesignSystem(final IDesignSystem p0);
    
    Collection<IDesignSystem> getDesignSystems();
    
    boolean registerDesign(final int p0, final IDesign p1);
    
    int getDesignIndex(final IDesign p0);
    
    IDesign getDesign(final int p0);
    
    boolean registerDesignCategory(final IDesignCategory p0);
    
    Collection<IDesignCategory> getAllDesignCategories();
    
    List<IDesign> getSortedDesigns();
}
