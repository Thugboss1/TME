// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.arboriculture;

import forestry.api.genetics.IAlleleBoolean;
import forestry.api.genetics.IAlleleInteger;
import forestry.api.genetics.IAlleleFloat;
import forestry.api.genetics.ISpeciesRoot;
import java.util.Locale;
import forestry.api.genetics.IAllele;
import forestry.api.genetics.IChromosomeType;

public enum EnumTreeChromosome implements IChromosomeType
{
    SPECIES((Class<? extends IAllele>)IAlleleTreeSpecies.class), 
    HEIGHT((Class<? extends IAllele>)IAlleleFloat.class), 
    FERTILITY((Class<? extends IAllele>)IAlleleFloat.class), 
    FRUITS((Class<? extends IAllele>)IAlleleFruit.class), 
    YIELD((Class<? extends IAllele>)IAlleleFloat.class), 
    SAPPINESS((Class<? extends IAllele>)IAlleleFloat.class), 
    EFFECT((Class<? extends IAllele>)IAlleleLeafEffect.class), 
    MATURATION((Class<? extends IAllele>)IAlleleInteger.class), 
    GIRTH((Class<? extends IAllele>)IAlleleInteger.class), 
    FIREPROOF((Class<? extends IAllele>)IAlleleBoolean.class);
    
    private final Class<? extends IAllele> alleleClass;
    
    private EnumTreeChromosome(final Class<? extends IAllele> alleleClass) {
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
        return TreeManager.treeRoot;
    }
}
