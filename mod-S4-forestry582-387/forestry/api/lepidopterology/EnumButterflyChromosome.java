// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.lepidopterology;

import forestry.api.genetics.IAlleleFlowers;
import forestry.api.genetics.IAlleleBoolean;
import forestry.api.genetics.IAlleleTolerance;
import forestry.api.genetics.IAlleleInteger;
import forestry.api.genetics.IAlleleFloat;
import forestry.api.genetics.ISpeciesRoot;
import java.util.Locale;
import forestry.api.genetics.IAllele;
import forestry.api.genetics.IChromosomeType;

public enum EnumButterflyChromosome implements IChromosomeType
{
    SPECIES((Class<? extends IAllele>)IAlleleButterflySpecies.class), 
    SIZE((Class<? extends IAllele>)IAlleleFloat.class), 
    SPEED((Class<? extends IAllele>)IAlleleFloat.class), 
    LIFESPAN((Class<? extends IAllele>)IAlleleInteger.class), 
    METABOLISM((Class<? extends IAllele>)IAlleleInteger.class), 
    FERTILITY((Class<? extends IAllele>)IAlleleInteger.class), 
    TEMPERATURE_TOLERANCE((Class<? extends IAllele>)IAlleleTolerance.class), 
    HUMIDITY_TOLERANCE((Class<? extends IAllele>)IAlleleTolerance.class), 
    NOCTURNAL((Class<? extends IAllele>)IAlleleBoolean.class), 
    TOLERANT_FLYER((Class<? extends IAllele>)IAlleleBoolean.class), 
    FIRE_RESIST((Class<? extends IAllele>)IAlleleBoolean.class), 
    FLOWER_PROVIDER((Class<? extends IAllele>)IAlleleFlowers.class), 
    EFFECT((Class<? extends IAllele>)IAlleleButterflyEffect.class), 
    COCOON((Class<? extends IAllele>)IAlleleButterflyCocoon.class);
    
    private final Class<? extends IAllele> alleleClass;
    
    private EnumButterflyChromosome(final Class<? extends IAllele> alleleClass) {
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
        return ButterflyManager.butterflyRoot;
    }
}
