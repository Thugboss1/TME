// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.genetics;

import forestry.api.genetics.IMutation;
import forestry.api.genetics.ISpeciesRoot;
import forestry.api.genetics.IGenome;
import forestry.api.climate.ClimateManager;
import forestry.api.arboriculture.ITreeGenome;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import forestry.api.arboriculture.TreeManager;
import forestry.api.arboriculture.ITreeRoot;
import forestry.api.genetics.IAlleleSpecies;
import forestry.api.genetics.IAllele;
import forestry.api.arboriculture.IAlleleTreeSpecies;
import forestry.api.arboriculture.ITreeMutationBuilder;
import forestry.api.arboriculture.ITreeMutation;
import forestry.core.genetics.mutations.Mutation;

public class TreeMutation extends Mutation implements ITreeMutation, ITreeMutationBuilder
{
    public TreeMutation(final IAlleleTreeSpecies allele0, final IAlleleTreeSpecies allele1, final IAllele[] template, final int chance) {
        super(allele0, allele1, template, chance);
    }
    
    @Override
    public ITreeMutation build() {
        return this;
    }
    
    @Override
    public ITreeRoot getRoot() {
        return TreeManager.treeRoot;
    }
    
    @Override
    public float getChance(final World world, final BlockPos pos, final IAlleleTreeSpecies allele0, final IAlleleTreeSpecies allele1, final ITreeGenome genome0, final ITreeGenome genome1) {
        float processedChance = super.getChance(world, pos, allele0, allele1, genome0, genome1, ClimateManager.climateRoot.getDefaultClimate(world, pos));
        if (processedChance <= 0.0f) {
            return 0.0f;
        }
        processedChance *= this.getRoot().getTreekeepingMode(world).getMutationModifier(genome0, genome1, 1.0f);
        return processedChance;
    }
}
