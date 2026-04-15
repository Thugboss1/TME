// 
// Decompiled by Procyon v0.6.0
// 

package binnie.botany.api.genetics;

import forestry.api.genetics.IAlleleSpecies;
import forestry.api.core.EnumTemperature;
import binnie.botany.api.gardening.EnumMoisture;
import binnie.botany.api.gardening.EnumAcidity;
import forestry.api.genetics.EnumTolerance;
import forestry.api.genetics.IGenome;

public interface IFlowerGenome extends IGenome
{
    IAlleleFlowerSpecies getPrimary();
    
    IAlleleFlowerSpecies getSecondary();
    
    IFlowerColor getPrimaryColor();
    
    IFlowerColor getSecondaryColor();
    
    IFlowerColor getStemColor();
    
    int getFertility();
    
    int getLifespan();
    
    IFlowerType getType();
    
    EnumTolerance getToleranceTemperature();
    
    EnumTolerance getToleranceMoisture();
    
    EnumTolerance getTolerancePH();
    
    float getAgeChance();
    
    float getSappiness();
    
    boolean canTolerate(final EnumAcidity p0);
    
    boolean canTolerate(final EnumMoisture p0);
    
    boolean canTolerate(final EnumTemperature p0);
}
