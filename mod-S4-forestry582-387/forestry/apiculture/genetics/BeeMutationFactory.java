// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.genetics;

import forestry.api.genetics.IMutation;
import forestry.api.apiculture.BeeManager;
import forestry.api.apiculture.IBeeMutationBuilder;
import forestry.api.genetics.IAllele;
import forestry.api.apiculture.IAlleleBeeSpecies;
import forestry.api.apiculture.IBeeMutationFactory;

public class BeeMutationFactory implements IBeeMutationFactory
{
    @Override
    public IBeeMutationBuilder createMutation(final IAlleleBeeSpecies parentBee0, final IAlleleBeeSpecies parentBee1, final IAllele[] result, final int chance) {
        final BeeMutation beeMutation = new BeeMutation(parentBee0, parentBee1, result, chance);
        BeeManager.beeRoot.registerMutation(beeMutation);
        return beeMutation;
    }
}
