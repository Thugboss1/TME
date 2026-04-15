// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture;

import java.util.Collection;
import forestry.api.arboriculture.IWoodType;
import forestry.api.arboriculture.WoodBlockKind;

public interface IWoodTyped
{
    WoodBlockKind getBlockKind();
    
    boolean isFireproof();
    
    IWoodType getWoodType(final int p0);
    
    Collection<? extends IWoodType> getWoodTypes();
}
