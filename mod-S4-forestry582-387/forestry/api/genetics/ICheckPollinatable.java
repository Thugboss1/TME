// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.genetics;

import net.minecraftforge.common.EnumPlantType;

public interface ICheckPollinatable
{
    EnumPlantType getPlantType();
    
    IIndividual getPollen();
    
    boolean canMateWith(final IIndividual p0);
    
    boolean isPollinated();
}
