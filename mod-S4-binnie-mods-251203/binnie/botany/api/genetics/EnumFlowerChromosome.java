// 
// Decompiled by Procyon v0.6.0
// 

package binnie.botany.api.genetics;

import forestry.api.genetics.IAlleleFloat;
import forestry.api.genetics.IAlleleTolerance;
import forestry.api.genetics.IAlleleArea;
import forestry.api.genetics.IAlleleInteger;
import forestry.api.genetics.AlleleManager;
import forestry.api.genetics.ISpeciesRoot;
import java.util.Locale;
import forestry.api.genetics.IAllele;
import forestry.api.genetics.IChromosomeType;

public enum EnumFlowerChromosome implements IChromosomeType
{
    SPECIES((Class<? extends IAllele>)IAlleleFlowerSpecies.class), 
    PRIMARY((Class<? extends IAllele>)IAlleleInteger.class), 
    SECONDARY((Class<? extends IAllele>)IAlleleInteger.class), 
    FERTILITY((Class<? extends IAllele>)IAlleleInteger.class), 
    TERRITORY((Class<? extends IAllele>)IAlleleArea.class), 
    EFFECT((Class<? extends IAllele>)IAlleleFlowerEffect.class), 
    LIFESPAN((Class<? extends IAllele>)IAlleleInteger.class), 
    TEMPERATURE_TOLERANCE((Class<? extends IAllele>)IAlleleTolerance.class), 
    HUMIDITY_TOLERANCE((Class<? extends IAllele>)IAlleleTolerance.class), 
    PH_TOLERANCE((Class<? extends IAllele>)IAlleleTolerance.class), 
    SAPPINESS((Class<? extends IAllele>)IAlleleFloat.class), 
    STEM((Class<? extends IAllele>)IAlleleInteger.class);
    
    private final Class<? extends IAllele> cls;
    
    private EnumFlowerChromosome(final Class<? extends IAllele> cls) {
        this.cls = cls;
    }
    
    public Class<? extends IAllele> getAlleleClass() {
        return this.cls;
    }
    
    public String getName() {
        return this.toString().toLowerCase(Locale.ENGLISH);
    }
    
    public ISpeciesRoot getSpeciesRoot() {
        return AlleleManager.alleleRegistry.getSpeciesRoot("rootFlowers");
    }
}
