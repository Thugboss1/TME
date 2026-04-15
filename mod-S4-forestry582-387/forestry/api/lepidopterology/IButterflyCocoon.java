// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.lepidopterology;

import forestry.api.genetics.IHousing;

public interface IButterflyCocoon extends IHousing
{
    IButterfly getCaterpillar();
    
    void setCaterpillar(final IButterfly p0);
    
    boolean isSolid();
}
