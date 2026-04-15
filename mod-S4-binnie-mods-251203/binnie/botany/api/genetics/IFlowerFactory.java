// 
// Decompiled by Procyon v0.6.0
// 

package binnie.botany.api.genetics;

import java.awt.Color;
import forestry.api.genetics.IAllele;
import forestry.api.genetics.IClassification;

public interface IFlowerFactory
{
    IAlleleFlowerSpeciesBuilder createSpecies(final String p0, final String p1, final String p2, final String p3, final String p4, final boolean p5, final IClassification p6, final String p7, final IFlowerType p8);
    
    IFlowerMutationBuilder createMutation(final IAlleleFlowerSpecies p0, final IAlleleFlowerSpecies p1, final IAllele[] p2, final int p3);
    
    IAlleleFlowerColor createFlowerColorAllele(final String p0, final int p1, final Color p2, final Color p3, final String p4, final String p5, final boolean p6);
}
