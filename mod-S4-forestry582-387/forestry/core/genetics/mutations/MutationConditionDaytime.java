// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.genetics.mutations;

import forestry.core.utils.Translator;
import forestry.api.climate.IClimateProvider;
import forestry.api.genetics.IGenome;
import forestry.api.genetics.IAllele;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import forestry.api.genetics.IMutationCondition;

public class MutationConditionDaytime implements IMutationCondition
{
    private final boolean daytime;
    
    public MutationConditionDaytime(final boolean daytime) {
        this.daytime = daytime;
    }
    
    @Override
    public float getChance(final World world, final BlockPos pos, final IAllele allele0, final IAllele allele1, final IGenome genome0, final IGenome genome1, final IClimateProvider climate) {
        if (world.func_72935_r() == this.daytime) {
            return 1.0f;
        }
        return 0.0f;
    }
    
    @Override
    public String getDescription() {
        if (this.daytime) {
            return Translator.translateToLocal("for.mutation.condition.daytime.day");
        }
        return Translator.translateToLocal("for.mutation.condition.daytime.night");
    }
}
