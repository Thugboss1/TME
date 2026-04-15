// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.genetics;

import forestry.api.genetics.IMutation;
import forestry.api.genetics.ISpeciesRoot;
import forestry.api.apiculture.IBeeModifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import forestry.api.climate.IClimateProvider;
import forestry.api.genetics.IGenome;
import forestry.api.apiculture.IBeeGenome;
import forestry.api.apiculture.IBeeHousing;
import forestry.api.apiculture.BeeManager;
import forestry.api.apiculture.IBeeRoot;
import forestry.api.genetics.IAlleleSpecies;
import forestry.api.genetics.IAllele;
import forestry.api.apiculture.IAlleleBeeSpecies;
import forestry.api.apiculture.IBeeMutationBuilder;
import forestry.api.apiculture.IBeeMutation;
import forestry.core.genetics.mutations.Mutation;

public class BeeMutation extends Mutation implements IBeeMutation, IBeeMutationBuilder
{
    public BeeMutation(final IAlleleBeeSpecies bee0, final IAlleleBeeSpecies bee1, final IAllele[] result, final int chance) {
        super(bee0, bee1, result, chance);
    }
    
    @Override
    public IBeeMutation build() {
        return this;
    }
    
    @Override
    public IBeeRoot getRoot() {
        return BeeManager.beeRoot;
    }
    
    @Override
    public float getChance(final IBeeHousing housing, final IAlleleBeeSpecies allele0, final IAlleleBeeSpecies allele1, final IBeeGenome genome0, final IBeeGenome genome1) {
        final World world = housing.getWorldObj();
        final BlockPos housingPos = housing.getCoordinates();
        float processedChance = super.getChance(world, housingPos, allele0, allele1, genome0, genome1, housing);
        if (processedChance <= 0.0f) {
            return 0.0f;
        }
        final IBeeModifier beeHousingModifier = BeeManager.beeRoot.createBeeHousingModifier(housing);
        final IBeeModifier beeModeModifier = BeeManager.beeRoot.getBeekeepingMode(world).getBeeModifier();
        processedChance *= beeHousingModifier.getMutationModifier(genome0, genome1, processedChance);
        processedChance *= beeModeModifier.getMutationModifier(genome0, genome1, processedChance);
        return processedChance;
    }
}
