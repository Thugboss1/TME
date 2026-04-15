// 
// Decompiled by Procyon v0.6.0
// 

package forestry.lepidopterology.genetics;

import forestry.api.genetics.IMutation;
import forestry.api.lepidopterology.ButterflyManager;
import forestry.api.genetics.ISpeciesRoot;
import forestry.api.climate.IClimateProvider;
import forestry.api.genetics.IGenome;
import forestry.api.lepidopterology.IButterflyNursery;
import net.minecraft.world.World;
import forestry.api.genetics.IAllele;
import forestry.api.genetics.IAlleleSpecies;
import forestry.api.lepidopterology.IButterflyMutationBuilder;
import forestry.api.lepidopterology.IButterflyMutation;
import forestry.core.genetics.mutations.Mutation;

public class ButterflyMutation extends Mutation implements IButterflyMutation, IButterflyMutationBuilder
{
    protected ButterflyMutation(final IAlleleSpecies species0, final IAlleleSpecies species1, final IAllele[] template, final int chance) {
        super(species0, species1, template, chance);
    }
    
    @Override
    public IButterflyMutation build() {
        return this;
    }
    
    @Override
    public float getChance(final World world, final IButterflyNursery housing, final IAllele allele0, final IAllele allele1, final IGenome genome0, final IGenome genome1) {
        final float processedChance = super.getChance(world, housing.getCoordinates(), allele0, allele1, genome0, genome1, housing);
        if (processedChance <= 0.0f) {
            return 0.0f;
        }
        return processedChance;
    }
    
    @Override
    public ISpeciesRoot getRoot() {
        return ButterflyManager.butterflyRoot;
    }
}
