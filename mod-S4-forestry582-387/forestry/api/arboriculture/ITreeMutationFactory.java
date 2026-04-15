// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.arboriculture;

import forestry.api.genetics.IAllele;

public interface ITreeMutationFactory
{
    ITreeMutationBuilder createMutation(final IAlleleTreeSpecies p0, final IAlleleTreeSpecies p1, final IAllele[] p2, final int p3);
}
