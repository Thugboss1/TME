// 
// Decompiled by Procyon v0.6.0
// 

package binnie.design.api;

import java.util.List;

public interface IDesignCategory
{
    String getName();
    
    List<IDesign> getDesigns();
    
    void addDesign(final IDesign p0);
    
    String getId();
}
