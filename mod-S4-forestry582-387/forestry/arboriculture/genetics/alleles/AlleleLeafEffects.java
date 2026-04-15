// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.genetics.alleles;

import forestry.api.genetics.IAllele;
import forestry.api.arboriculture.EnumTreeChromosome;
import forestry.api.genetics.IChromosomeType;
import forestry.api.genetics.AlleleManager;
import forestry.core.genetics.alleles.Allele;

public class AlleleLeafEffects
{
    public static final Allele leavesNone;
    
    public static void registerAlleles() {
        AlleleManager.alleleRegistry.registerAllele(AlleleLeafEffects.leavesNone, EnumTreeChromosome.EFFECT);
    }
    
    static {
        leavesNone = new AlleleLeafEffectNone();
    }
}
