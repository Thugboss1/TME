// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.arboriculture;

import forestry.api.genetics.IAlleleSpecies;
import net.minecraftforge.common.EnumPlantType;
import forestry.api.genetics.IFruitFamily;
import forestry.api.genetics.IAlleleSpeciesBuilder;

public interface IAlleleTreeSpeciesBuilder extends IAlleleSpeciesBuilder
{
    IAlleleTreeSpecies build();
    
    IAlleleTreeSpeciesBuilder addFruitFamily(final IFruitFamily p0);
    
    IAlleleTreeSpeciesBuilder setPlantType(final EnumPlantType p0);
    
    IAlleleTreeSpeciesBuilder setRarity(final float p0);
    
    IAlleleTreeSpeciesBuilder setGrowthProvider(final IGrowthProvider p0);
}
