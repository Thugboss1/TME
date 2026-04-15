// 
// Decompiled by Procyon v0.6.0
// 

package magicbees.bees.mutation;

import forestry.api.climate.IClimateProvider;
import forestry.api.genetics.IGenome;
import forestry.api.genetics.IAllele;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import magicbees.elec332.corerepack.util.MoonPhase;

public class MoonPhaseMutationRestriction extends AbstractMoonPhaseMutationCondition
{
    public MoonPhaseMutationRestriction(final MoonPhase phase) {
        this(phase, phase);
    }
    
    public MoonPhaseMutationRestriction(final MoonPhase start, final MoonPhase end) {
        super(start, end);
    }
    
    @Override
    public float getChance(final World world, final BlockPos blockPos, final IAllele iAllele, final IAllele iAllele1, final IGenome iGenome, final IGenome iGenome1, final IClimateProvider iClimateProvider) {
        return this.isBetweenPhases(world) ? 1.0f : 0.0f;
    }
}
