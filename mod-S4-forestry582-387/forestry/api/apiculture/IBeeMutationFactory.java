// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.apiculture;

import forestry.api.genetics.IAllele;

public interface IBeeMutationFactory
{
    IBeeMutationBuilder createMutation(final IAlleleBeeSpecies p0, final IAlleleBeeSpecies p1, final IAllele[] p2, final int p3);
}
