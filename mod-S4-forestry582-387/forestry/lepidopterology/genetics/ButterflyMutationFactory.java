// 
// Decompiled by Procyon v0.6.0
// 

package forestry.lepidopterology.genetics;

import forestry.api.genetics.IMutation;
import forestry.api.lepidopterology.ButterflyManager;
import forestry.api.genetics.IAlleleSpecies;
import forestry.api.lepidopterology.IButterflyMutationBuilder;
import forestry.api.genetics.IAllele;
import forestry.api.lepidopterology.IAlleleButterflySpecies;
import forestry.api.lepidopterology.IButterflyMutationFactory;

public class ButterflyMutationFactory implements IButterflyMutationFactory
{
    @Override
    public IButterflyMutationBuilder createMutation(final IAlleleButterflySpecies parentButterfly0, final IAlleleButterflySpecies parentButterfly1, final IAllele[] result, final int chance) {
        final ButterflyMutation butterflyMutation = new ButterflyMutation(parentButterfly0, parentButterfly1, result, chance);
        ButterflyManager.butterflyRoot.registerMutation(butterflyMutation);
        return butterflyMutation;
    }
}
