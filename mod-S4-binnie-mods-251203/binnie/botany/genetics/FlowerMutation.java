// 
// Decompiled by Procyon v0.6.0
// 

package binnie.botany.genetics;

import forestry.api.genetics.ISpeciesRoot;
import forestry.api.genetics.IGenome;
import forestry.api.climate.ClimateManager;
import binnie.botany.api.genetics.IFlowerGenome;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import forestry.api.genetics.IMutation;
import binnie.botany.core.BotanyCore;
import binnie.botany.api.genetics.IFlowerRoot;
import forestry.api.genetics.IAlleleSpecies;
import forestry.api.genetics.IAllele;
import binnie.botany.api.genetics.IAlleleFlowerSpecies;
import binnie.botany.api.genetics.IFlowerMutationBuilder;
import binnie.botany.api.genetics.IFlowerMutation;
import forestry.core.genetics.mutations.Mutation;

public class FlowerMutation extends Mutation implements IFlowerMutation, IFlowerMutationBuilder
{
    public FlowerMutation(final IAlleleFlowerSpecies allele0, final IAlleleFlowerSpecies allele1, final IAllele[] template, final int chance) {
        super((IAlleleSpecies)allele0, (IAlleleSpecies)allele1, template, chance);
    }
    
    public IFlowerRoot getRoot() {
        return BotanyCore.getFlowerRoot();
    }
    
    public IMutation build() {
        return (IMutation)this;
    }
    
    public float getChance(final World world, final BlockPos pos, final IAlleleFlowerSpecies allele0, final IAlleleFlowerSpecies allele1, final IFlowerGenome genome0, final IFlowerGenome genome1) {
        final float processedChance = this.getChance(world, pos, (IAllele)allele0, (IAllele)allele1, (IGenome)genome0, (IGenome)genome1, ClimateManager.climateRoot.getDefaultClimate(world, pos));
        if (processedChance <= 0.0f) {
            return 0.0f;
        }
        return processedChance;
    }
}
