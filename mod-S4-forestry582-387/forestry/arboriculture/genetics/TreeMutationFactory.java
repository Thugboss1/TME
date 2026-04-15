// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.genetics;

import forestry.api.genetics.IMutation;
import forestry.api.arboriculture.TreeManager;
import forestry.api.arboriculture.ITreeMutationBuilder;
import forestry.api.genetics.IAllele;
import forestry.api.arboriculture.IAlleleTreeSpecies;
import forestry.api.arboriculture.ITreeMutationFactory;

public class TreeMutationFactory implements ITreeMutationFactory
{
    @Override
    public ITreeMutationBuilder createMutation(final IAlleleTreeSpecies parent0, final IAlleleTreeSpecies parent1, final IAllele[] result, final int chance) {
        final TreeMutation treeMutation = new TreeMutation(parent0, parent1, result, chance);
        TreeManager.treeRoot.registerMutation(treeMutation);
        return treeMutation;
    }
}
