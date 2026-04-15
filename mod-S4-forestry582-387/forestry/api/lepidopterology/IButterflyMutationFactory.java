// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.lepidopterology;

import forestry.api.genetics.IAllele;

public interface IButterflyMutationFactory
{
    IButterflyMutationBuilder createMutation(final IAlleleButterflySpecies p0, final IAlleleButterflySpecies p1, final IAllele[] p2, final int p3);
}
