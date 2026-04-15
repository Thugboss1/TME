// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.apiculture;

import forestry.api.genetics.IAlleleArea;
import forestry.api.genetics.IAlleleFlowers;
import forestry.api.genetics.IAlleleBoolean;
import forestry.api.genetics.IAlleleTolerance;
import forestry.api.genetics.IAlleleInteger;
import forestry.api.genetics.IAlleleFloat;
import forestry.api.genetics.ISpeciesRoot;
import java.util.Locale;
import forestry.api.genetics.IAllele;
import forestry.api.genetics.IChromosomeType;

public enum EnumBeeChromosome implements IChromosomeType
{
    SPECIES((Class<? extends IAllele>)IAlleleBeeSpecies.class), 
    SPEED((Class<? extends IAllele>)IAlleleFloat.class), 
    LIFESPAN((Class<? extends IAllele>)IAlleleInteger.class), 
    FERTILITY((Class<? extends IAllele>)IAlleleInteger.class), 
    TEMPERATURE_TOLERANCE((Class<? extends IAllele>)IAlleleTolerance.class), 
    NEVER_SLEEPS((Class<? extends IAllele>)IAlleleBoolean.class), 
    HUMIDITY_TOLERANCE((Class<? extends IAllele>)IAlleleTolerance.class), 
    TOLERATES_RAIN((Class<? extends IAllele>)IAlleleBoolean.class), 
    CAVE_DWELLING((Class<? extends IAllele>)IAlleleBoolean.class), 
    FLOWER_PROVIDER((Class<? extends IAllele>)IAlleleFlowers.class), 
    FLOWERING((Class<? extends IAllele>)IAlleleInteger.class), 
    TERRITORY((Class<? extends IAllele>)IAlleleArea.class), 
    EFFECT((Class<? extends IAllele>)IAlleleBeeEffect.class);
    
    private final Class<? extends IAllele> alleleClass;
    
    private EnumBeeChromosome(final Class<? extends IAllele> alleleClass) {
        this.alleleClass = alleleClass;
    }
    
    @Override
    public Class<? extends IAllele> getAlleleClass() {
        return this.alleleClass;
    }
    
    @Override
    public String getName() {
        return this.toString().toLowerCase(Locale.ENGLISH);
    }
    
    @Override
    public ISpeciesRoot getSpeciesRoot() {
        return BeeManager.beeRoot;
    }
}
